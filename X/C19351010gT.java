package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.contact.experiment.ContactsDialogClickRefuseMaxTimes;
import com.ss.android.ugc.aweme.experiment.TouchEventOptAB;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.concurrent.TimeUnit;

/* renamed from: X.10gT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19351010gT {
    public static boolean LIZ;
    public static EventJsonBuilder LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40, types: [T, java.lang.Boolean] */
    public static boolean LIZIZ() {
        String bindPhone;
        int i;
        boolean z;
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("action", "checkout_auto_show_dialog_condition");
        eventJsonBuilderNewBuilder.addValuePair(Scene.SCENE_SERVICE, "cold_launch");
        LIZIZ = eventJsonBuilderNewBuilder;
        if (!LocalTest.get().isOscarRun(AppContextManager.INSTANCE.getApplicationContext())) {
            if (!AccountProxyService.userService().isLogin()) {
                EventJsonBuilder eventJsonBuilder = LIZIZ;
                if (eventJsonBuilder != null) {
                    eventJsonBuilder.addValuePair("result", "user don't login");
                }
            } else {
                User curUser = AccountProxyService.userService().getCurUser();
                if (curUser != null && (bindPhone = curUser.getBindPhone()) != null && bindPhone.length() != 0) {
                    if (!C1381380lwT.LIZ()) {
                        EventJsonBuilder eventJsonBuilder2 = LIZIZ;
                        if (eventJsonBuilder2 != null) {
                            eventJsonBuilder2.addValuePair("result", "user fail to pass privacy check");
                            return false;
                        }
                    } else if (C19343610fH.LIZIZ.LIZIZ().LIZ()) {
                        EventJsonBuilder eventJsonBuilder3 = LIZIZ;
                        if (eventJsonBuilder3 != null) {
                            eventJsonBuilder3.addValuePair("result", "user have got full contact permission, there is no need to show dialog");
                            return false;
                        }
                    } else if (System.currentTimeMillis() - C19351810gb.LIZIZ().getLong("key_long_last_show_timestamp", 0L) < TimeUnit.DAYS.toMillis(1L)) {
                        EventJsonBuilder eventJsonBuilder4 = LIZIZ;
                        if (eventJsonBuilder4 != null) {
                            eventJsonBuilder4.addValuePair("result", "today has shown feed contact-permission-card");
                            return false;
                        }
                    } else {
                        SharePrefCache sharePrefCacheInst = SharePrefCache.inst();
                        if (!TextUtils.isEmpty(C19350910gS.LIZ())) {
                            i = C19350910gS.LIZJ.getInt(C19350910gS.LIZ(), 0);
                        } else {
                            i = 0;
                        }
                        if (i >= sharePrefCacheInst.getUploadContactsPolicyTimes().getCache().intValue()) {
                            EventJsonBuilder eventJsonBuilder5 = LIZIZ;
                            if (eventJsonBuilder5 != null) {
                                eventJsonBuilder5.addValuePair("result", "total show dialog count over the limit");
                                return false;
                            }
                        } else {
                            if ((TouchEventOptAB.LIZ() & 2) == 2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                if (((int) ((System.currentTimeMillis() - C19350910gS.LIZIZ()) / 1000)) <= SharePrefCache.inst().getUploadContactsPolicyInterval().getCache().intValue()) {
                                    EventJsonBuilder eventJsonBuilder6 = LIZIZ;
                                    if (eventJsonBuilder6 != null) {
                                        eventJsonBuilder6.addValuePair("result", "it must wait for x days to show dialog after last time");
                                    }
                                    return false;
                                }
                            }
                            if (C19350910gS.LIZJ() >= ContactsDialogClickRefuseMaxTimes.LIZ() && ContactsDialogClickRefuseMaxTimes.LIZ() > 0) {
                                EventJsonBuilder eventJsonBuilder7 = LIZIZ;
                                if (eventJsonBuilder7 != null) {
                                    eventJsonBuilder7.addValuePair("result", "refuse count over the limit");
                                }
                                return false;
                            }
                            SharePrefCache sharePrefCacheInst2 = SharePrefCache.inst();
                            if ((TouchEventOptAB.LIZ() & 2) != 2 && ((int) ((System.currentTimeMillis() - C19350910gS.LIZIZ()) / 1000)) <= sharePrefCacheInst2.getUploadContactsPolicyInterval().getCache().intValue()) {
                                EventJsonBuilder eventJsonBuilder8 = LIZIZ;
                                if (eventJsonBuilder8 != null) {
                                    eventJsonBuilder8.addValuePair("result", "it must wait for x days to show dialog after last time");
                                }
                                return false;
                            }
                            CallScope callScope = new CallScope();
                            AwemePaasTargetUtilsKt.getCurrentAppTarget();
                            if (!callScope.getHasMatched()) {
                                callScope.getCallResult().value = Boolean.TRUE;
                            }
                            if (!((Boolean) callScope.getCallResult().value).booleanValue()) {
                                EventJsonBuilder eventJsonBuilder9 = LIZIZ;
                                if (eventJsonBuilder9 != null) {
                                    eventJsonBuilder9.addValuePair("result", "hit the [not show dialog when cold launch] exp");
                                }
                                return false;
                            }
                            EventJsonBuilder eventJsonBuilder10 = LIZIZ;
                            if (eventJsonBuilder10 != null) {
                                eventJsonBuilder10.addValuePair("result", "success and show douyin contact dialog");
                            }
                            return true;
                        }
                    }
                } else {
                    EventJsonBuilder eventJsonBuilder11 = LIZIZ;
                    if (eventJsonBuilder11 != null) {
                        eventJsonBuilder11.addValuePair("result", "user hasn't bind phone number");
                        return false;
                    }
                }
            }
        }
        return false;
    }

    public static void LIZ(boolean z) {
        EventJsonBuilder eventJsonBuilder = LIZIZ;
        if (eventJsonBuilder == null) {
            return;
        }
        if (z) {
            ALog.i("douyin_contact_dialog_auto_show", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eventJsonBuilder.build()));
        } else {
            ALog.e("douyin_contact_dialog_auto_show", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eventJsonBuilder.build()));
        }
    }
}
