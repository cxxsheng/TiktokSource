package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.experiment.PushGuideReverseExperiment;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.main.experiment.BackFakeQuitExp;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0fBc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121690fBc {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ug_low_mau_user_optimize_repo", 1);
    public static boolean LIZIZ = true;
    public static boolean LIZJ;

    public static void LIZIZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "lowmau_push_back");
        eventMapBuilderNewBuilder.appendParam("target", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("snack_bar_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.lowmau.UGLowMauUserBackHandler", "com.bytedance.android.ug.expore.lowmau.UGLowMauUserBackHandler", "mobClick", "(Ljava/lang/String;)V", "0");
    }

    public static boolean LIZJ(Activity activity, C1121740fBh c1121740fBh) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryBackToFeedAndScrollNextPage() called with: activity = ");
        sb.append(activity);
        sb.append(", nonFeedBackOptimizeConfig = ");
        sb.append(c1121740fBh);
        CrashlyticsWrapper.log(4, "UGLowMauUserBackHandler", StringBuilderCache.release(sb));
        if (c1121740fBh == null || !c1121740fBh.LIZ()) {
            return false;
        }
        InterfaceC1676770tcu mainFragmentAbility = EzHomePage.INSTANCE.getMainFragmentAbility();
        if (mainFragmentAbility != null && mainFragmentAbility.tb1()) {
            z = true;
        } else {
            z = false;
        }
        if (!(activity instanceof IMainActivity)) {
            return false;
        }
        boolean zIsUnderMainTab = MainActivityTabServiceImpl.LJI().isUnderMainTab(activity);
        if (z && zIsUnderMainTab) {
            return false;
        }
        LIZJ = true;
        return true;
    }

    @JvmStatic
    public static final void LIZ(Activity activity, final C12H4 mainHelper) {
        boolean z;
        boolean zLIZ;
        int i;
        String strLJFF;
        String strLJ;
        long j;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mainHelper, "mainHelper");
        C1121720fBf c1121720fBf = (C1121720fBf) ABManager.getInstance().getValueSafely(true, "ug_low_mau_optimize_experiment", 31744, C1121720fBf.class, C1121750fBi.LIZ);
        if (c1121720fBf != null && !LIZJ(activity, c1121720fBf.LIZIZ())) {
            C1121700fBd c1121700fBdLIZJ = c1121720fBf.LIZJ();
            InterfaceC1676770tcu mainFragmentAbility = EzHomePage.INSTANCE.getMainFragmentAbility();
            if (mainFragmentAbility != null && mainFragmentAbility.tb1()) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryShowPushPermissionBar() called, isFeedTab = [");
            sb.append(z);
            sb.append("], pushPermissionNoticeBarConfig = [");
            sb.append(c1121700fBdLIZJ);
            sb.append(']');
            CrashlyticsWrapper.log(4, "UGLowMauUserBackHandler", StringBuilderCache.release(sb));
            if (c1121700fBdLIZJ != null && z && c1121700fBdLIZJ.LIZ() && !PushGuideReverseExperiment.LIZ()) {
                int iLIZJ = c1121700fBdLIZJ.LIZJ();
                long jLIZLLL = c1121700fBdLIZJ.LIZLLL();
                long jCurrentTimeMillis = System.currentTimeMillis();
                String string = LIZ.getString("push_permission_bar_show_timestamp_list", "");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listSplit$default) {
                    if (((String) obj).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    try {
                        j = Long.parseLong((String) it.next());
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ug.exp.low3.ugl5", "canspuspebar", "java/lang/Throwable", ProfileManager.VERSION);
                        j = -1;
                    }
                    arrayList2.add(Long.valueOf(j));
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (((Number) next).longValue() > 0) {
                        arrayList3.add(next);
                    }
                }
                int size = arrayList3.size();
                if (size < iLIZJ) {
                    i = 1;
                } else {
                    int i2 = size - 1;
                    while (true) {
                        i = -1;
                        if (i2 < 0) {
                            break;
                        }
                        if (jCurrentTimeMillis - ((Number) arrayList3.get(i2)).longValue() > jLIZLLL) {
                            i = 1;
                            if ((size - i2) - 1 >= iLIZJ) {
                                i = -1;
                            }
                        } else {
                            i2--;
                        }
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("canShowPushPermissionBar() called with: intervalMatched = ");
                sb2.append(i);
                sb2.append(", title = ");
                sb2.append(c1121700fBdLIZJ.LJFF());
                sb2.append(", subTitle=");
                sb2.append(c1121700fBdLIZJ.LJ());
                CrashlyticsWrapper.log(4, "UGLowMauUserBackHandler", StringBuilderCache.release(sb2));
                if (i == 1 && (strLJFF = c1121700fBdLIZJ.LJFF()) != null && strLJFF.length() != 0 && (strLJ = c1121700fBdLIZJ.LJ()) != null && strLJ.length() != 0 && 1 != 0) {
                    IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
                    String strLJFF2 = c1121700fBdLIZJ.LJFF();
                    Intrinsics.checkNotNull(strLJFF2);
                    String strLJ2 = c1121700fBdLIZJ.LJ();
                    Intrinsics.checkNotNull(strLJ2);
                    if (iPushApiCreateIPushApibyMonsterPlugin.tryShowPushPermissionNoticeBar(activity, strLJFF2, strLJ2, c1121700fBdLIZJ.LIZIZ(), new Runnable() { // from class: X.0fBg
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C12H4 c12h4 = mainHelper;
                            c12h4.getClass();
                            if (BackFakeQuitExp.LIZ()) {
                                c12h4.LIZ();
                            } else {
                                c12h4.LIZIZ();
                            }
                        }
                    }, AFLambdaS383S0000000_25.get$arr$(188))) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", "lowmau_push_back");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("snack_bar_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.lowmau.UGLowMauUserBackHandler", "com.bytedance.android.ug.expore.lowmau.UGLowMauUserBackHandler", "mobShow", "()V", "0");
                        Keva keva = LIZ;
                        String string2 = keva.getString("push_permission_bar_show_timestamp_list", "");
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) StringsKt__StringsKt.split$default((CharSequence) string2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
                        mutableList.add(String.valueOf(System.currentTimeMillis()));
                        keva.storeString("push_permission_bar_show_timestamp_list", CollectionsKt___CollectionsKt.joinToString$default(mutableList, Constants.ACCEPT_TIME_SEPARATOR_SP, "", "", 0, null, null, 56, null));
                        return;
                    }
                }
            }
            C1121760fBj c1121760fBjLIZ = c1121720fBf.LIZ();
            if (c1121760fBjLIZ == null) {
                zLIZ = false;
            } else {
                zLIZ = c1121760fBjLIZ.LIZ();
            }
            LIZIZ = zLIZ;
        }
    }
}
