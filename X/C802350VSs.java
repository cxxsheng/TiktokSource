package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.business.accountmanager.ui.TtDuplicateProfileDialog;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VSs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C802350VSs extends AbstractC802420VSz {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C802350VSs(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC802420VSz
    public final void LIZ(final InterfaceC802200VSd interfaceC802200VSd) {
        super.LIZ(interfaceC802200VSd);
        LIZJ();
        C802390VSw.LIZJ(new InterfaceC802400VSx() { // from class: X.0VSt
            @Override // X.InterfaceC802400VSx
            public final void LIZ(boolean z) {
                this.LIZ.LIZIZ();
                InterfaceC802200VSd interfaceC802200VSd2 = interfaceC802200VSd;
                if (interfaceC802200VSd2 != null) {
                    interfaceC802200VSd2.onSuccess(new C802210VSe(z, null));
                }
            }

            @Override // X.InterfaceC802400VSx
            public final void onFailure(JSONObject jSONObject) {
                Activity activity;
                this.LIZ.LIZIZ();
                C802410VSy c802410VSy = new Object() { // from class: X.0VSy
                };
                Context context = this.LIZ.b;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                InterfaceC802200VSd interfaceC802200VSd2 = interfaceC802200VSd;
                c802410VSy.getClass();
                if (jSONObject == null) {
                    AccountLog.LIZJ("TtSyncAuthErrorHandler", "handle avatar error failure because data is null");
                    return;
                }
                int iOptInt = jSONObject.optInt("error_code");
                boolean zOptBoolean = jSONObject.optBoolean("switch_status");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handle avatar error: ");
                sb.append(iOptInt);
                sb.append(", status: ");
                sb.append(zOptBoolean);
                AccountLog.LIZJ("TtSyncAuthErrorHandler", StringBuilderCache.release(sb));
                if (iOptInt == 1020) {
                    if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                        c802410VSy.getClass();
                        String strOptString = jSONObject.optString("sync_ticket");
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("recommend_name_list");
                        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                            try {
                                String string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, 0);
                                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(string)) {
                                    Intrinsics.checkNotNull(strOptString);
                                    Intrinsics.checkNotNull(string);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new TtDuplicateProfileDialog(activity, strOptString, string));
                                }
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.acc6.tts2", "sttdupdi", "org/json/JSONException", ProfileManager.VERSION);
                                EnsureManager.ensureNotReachHere(e, "show tt duplicate dialog failure when hint 1020");
                            }
                        }
                    }
                    if (interfaceC802200VSd2 == null) {
                        return;
                    }
                    interfaceC802200VSd2.onSuccess(new C802210VSe(zOptBoolean, jSONObject.optString(MiPushMessage.KEY_DESC)));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ignore avatar sync error because errorCode: ");
                sb2.append(iOptInt);
                AccountLog.LIZJ("TtSyncAuthErrorHandler", StringBuilderCache.release(sb2));
            }
        }, true);
    }

    @Override // X.AbstractC802420VSz
    public final void LIZLLL(InterfaceC802200VSd interfaceC802200VSd) {
        super.LIZLLL(interfaceC802200VSd);
        LIZJ();
        final C802370VSu c802370VSu = (C802370VSu) interfaceC802200VSd;
        C802390VSw.LIZJ(new InterfaceC802400VSx() { // from class: X.0VSr
            @Override // X.InterfaceC802400VSx
            public final void LIZ(boolean z) {
                this.LIZ.LIZIZ();
                InterfaceC802200VSd interfaceC802200VSd2 = c802370VSu;
                if (interfaceC802200VSd2 != null) {
                    interfaceC802200VSd2.onSuccess(new C802210VSe(z, null));
                }
            }

            @Override // X.InterfaceC802400VSx
            public final void onFailure(JSONObject jSONObject) {
                this.LIZ.LIZIZ();
                InterfaceC802200VSd interfaceC802200VSd2 = c802370VSu;
                if (interfaceC802200VSd2 != null) {
                    interfaceC802200VSd2.onFailure(new C802210VSe(false, null));
                }
            }
        }, false);
    }
}
