package X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.OptExitPeriodLongBeat;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.OptExitPeriodShortBeat;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.OptNormalFreRoundBeat;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.OptShowNoClickTimesBeat;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushBannerFrequencyControl;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushBannerStructCache;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.awemepushapi.BannerStruct;
import com.ss.android.ugc.awemepushapi.PushGuideResponse;
import com.ss.android.ugc.awemepushapi.SettingAction;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.15Hg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20536115Hg extends IMPushBannerManager {
    public static C20536515Hk LIZIZ;
    public static C20536515Hk LIZJ;
    public static int LIZLLL;
    public static int LJ;
    public static Runnable LJFF;
    public static boolean LJI;

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
    public final String LIZLLL() {
        return "enter_message_tab_banner";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
    public final void LJII() {
        Runnable runnable = LJFF;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
    public final C20536515Hk LIZ() {
        if (LJIILJJIL()) {
            return LIZJ;
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
    public final int LIZIZ() {
        if (LJIILJJIL()) {
            return LJ;
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
    public final Observable<PushGuideResponse> LJFF() {
        PushGuideManager.LIZ.getClass();
        return PushGuideManager.LJIIJJI("enter_message_tab_banner");
    }

    public static boolean LJIILJJIL() {
        if (C15HG.LIZIZ() && C1754270vdu.LJI().LJIIIIZZ()) {
            return true;
        }
        return false;
    }

    public final boolean LJIILL() {
        String incentiveType;
        BannerStruct bannerStruct;
        if (!C15HG.LIZIZ()) {
            return false;
        }
        C20536515Hk c20536515HkLIZ = LIZ();
        if (c20536515HkLIZ != null && (bannerStruct = c20536515HkLIZ.LJ) != null) {
            incentiveType = bannerStruct.getIncentiveType();
        } else {
            incentiveType = null;
        }
        return Intrinsics.areEqual(incentiveType, "cash");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
    public final void LJIIIZ(Runnable runnable) {
        LJFF = runnable;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
    public final void LJIIJJI(int i) {
        if (LJIILJJIL()) {
            LJ = i;
        } else {
            LIZLLL = i;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
    public final void LJIIIIZZ(Map<String, String> map) {
        BannerStruct bannerStruct;
        if (!LJI) {
            PushGuideManager pushGuideManager = PushGuideManager.LIZ;
            C20536515Hk c20536515HkLIZ = LIZ();
            pushGuideManager.getClass();
            PushGuideManager.LJIJ("enter_message_tab_banner", c20536515HkLIZ, map);
            LJI = true;
        }
        C20536515Hk c20536515HkLIZ2 = LIZ();
        if (c20536515HkLIZ2 != null && (bannerStruct = c20536515HkLIZ2.LJ) != null) {
            boolean z = PushBannerStructCache.LIZ;
            PushBannerStructCache.LIZ = true;
            try {
                ((Keva) PushBannerStructCache.LIZIZ.getValue()).storeString("banner_struct_cache", GsonUtil.LJIIJJI(bannerStruct));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.be.gu.pus51", "pu", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.e(e);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0077 A[Catch: Exception -> 0x0092, TryCatch #0 {Exception -> 0x0092, blocks: (B:18:0x0032, B:20:0x0038, B:22:0x0046, B:23:0x004a, B:25:0x0050, B:27:0x005e, B:38:0x0077, B:39:0x007b, B:35:0x0070, B:32:0x0069, B:40:0x0085), top: B:50:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c2  */
    @Override // com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJ(com.ss.android.ugc.awemepushapi.PushGuideMessage r19) {
        /*
            r18 = this;
            java.lang.String r0 = "data"
            r6 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r8 = r18
            boolean r0 = r8.LIZJ()
            r7 = 0
            if (r0 != 0) goto L11
            return r7
        L11:
            com.ss.android.ugc.aweme.im.internal.IMessageListService r0 = X.C1754270vdu.LJI()
            boolean r10 = r0.LJIIIIZZ()
            boolean r0 = X.C15HG.LIZIZ()
            if (r0 == 0) goto L2b
            if (r10 == 0) goto L26
            X.15Hk r0 = X.C20536115Hg.LIZJ
            if (r0 == 0) goto L30
            return r7
        L26:
            X.15Hk r0 = X.C20536115Hg.LIZIZ
            if (r0 == 0) goto L30
            return r7
        L2b:
            X.15Hk r0 = X.C20536115Hg.LIZIZ
            if (r0 == 0) goto L30
            return r7
        L30:
            r5 = 1
            r9 = 0
            boolean r0 = X.C15HG.LIZIZ()     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L85
            java.lang.String r1 = r6.getExtraStr()     // Catch: java.lang.Exception -> L92
            java.lang.Class<com.ss.android.ugc.awemepushapi.BannerStructFromPsort> r0 = com.ss.android.ugc.awemepushapi.BannerStructFromPsort.class
            java.lang.Object r4 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJ(r0, r1)     // Catch: java.lang.Exception -> L92
            com.ss.android.ugc.awemepushapi.BannerStructFromPsort r4 = (com.ss.android.ugc.awemepushapi.BannerStructFromPsort) r4     // Catch: java.lang.Exception -> L92
            if (r4 == 0) goto L65
            java.lang.Integer r3 = r4.getOptStrategy()     // Catch: java.lang.Exception -> L92
        L4a:
            boolean r0 = X.C20536315Hi.LIZ()     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L67
            com.bytedance.ies.abmock.ABManager r2 = com.bytedance.ies.abmock.ABManager.getInstance()     // Catch: java.lang.Exception -> L92
            java.lang.String r1 = "push_banner_opt_ui_strategy"
            r0 = 31744(0x7c00, float:4.4483E-41)
            int r1 = r2.getIntValue(r5, r1, r0, r7)     // Catch: java.lang.Exception -> L92
            if (r3 == 0) goto L70
            int r0 = r3.intValue()     // Catch: java.lang.Exception -> L92
            if (r0 != r1) goto L70
            goto L75
        L65:
            r3 = r9
            goto L4a
        L67:
            if (r3 == 0) goto L75
            int r0 = r3.intValue()     // Catch: java.lang.Exception -> L92
            if (r0 != 0) goto L70
            goto L75
        L70:
            r0 = 4
            r8.LJIIJJI(r0)     // Catch: java.lang.Exception -> L92
            return r7
        L75:
            if (r4 == 0) goto L7b
            com.ss.android.ugc.awemepushapi.BannerStruct r9 = r4.convertToBannerStruct()     // Catch: java.lang.Exception -> L92
        L7b:
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ     // Catch: java.lang.Exception -> L92
            X.0yYy r0 = r0.getAwemePush()     // Catch: java.lang.Exception -> L92
            r0.LJIIJJI()     // Catch: java.lang.Exception -> L92
            goto La1
        L85:
            java.lang.String r1 = r6.getExtraStr()     // Catch: java.lang.Exception -> L92
            java.lang.Class<com.ss.android.ugc.awemepushapi.BannerStruct> r0 = com.ss.android.ugc.awemepushapi.BannerStruct.class
            java.lang.Object r1 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJ(r0, r1)     // Catch: java.lang.Exception -> L92
            com.ss.android.ugc.awemepushapi.BannerStruct r1 = (com.ss.android.ugc.awemepushapi.BannerStruct) r1     // Catch: java.lang.Exception -> L92
            goto La2
        L92:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.sd.no.be.gu.mes32"
            java.lang.String r2 = "semed"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.e(r4)
        La1:
            r1 = r9
        La2:
            java.lang.String r12 = ""
            com.ss.android.ugc.awemepushapi.PushGuideSelection r13 = new com.ss.android.ugc.awemepushapi.PushGuideSelection
            r13.<init>()
            java.lang.String r0 = "only_friend"
            r13.setSelectionType(r0)
            double r14 = r6.getGroupId()
            java.lang.String r16 = r6.getExtraStr()
            X.15Hk r11 = new X.15Hk
            r17 = r1
            r11.<init>(r12, r13, r14, r16, r17)
            if (r10 == 0) goto Lc2
            X.C20536115Hg.LIZJ = r11
            return r5
        Lc2:
            X.C20536115Hg.LIZIZ = r11
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20536115Hg.LJIIJ(com.ss.android.ugc.awemepushapi.PushGuideMessage):boolean");
    }

    public final void LJIILIIL(View v, LifecycleOwner lifecycle) {
        LinkedHashMap linkedHashMap;
        BannerStruct bannerStruct;
        List<SettingAction> settingActions;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Lazy lazy = PushBannerFrequencyControl.LIZ;
        if (C20536215Hh.LIZ()) {
            OptShowNoClickTimesBeat.LJ.LIZLLL();
            OptNormalFreRoundBeat.LJ.LIZLLL();
            OptExitPeriodShortBeat.LJ.LIZLLL();
            OptExitPeriodLongBeat.LJ.LIZLLL();
        }
        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
        pushGuideManager.getClass();
        PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ("enter_message_tab_banner");
        if (pushGuideLJIIJ != null) {
            pushGuideLJIIJ.LJ();
        }
        C20536515Hk c20536515HkLIZ = LIZ();
        if (c20536515HkLIZ != null && (bannerStruct = c20536515HkLIZ.LJ) != null && (settingActions = bannerStruct.getSettingActions()) != null) {
            linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(settingActions, 10)), 16));
            for (SettingAction settingAction : settingActions) {
                String key = settingAction.getKey();
                if (key == null) {
                    key = "";
                }
                linkedHashMap.put(key, Integer.valueOf(settingAction.getValue()));
            }
        } else {
            linkedHashMap = null;
        }
        PushGuideManager.LJII(pushGuideManager, linkedHashMap);
        PushGuideManager pushGuideManager2 = PushGuideManager.LIZ;
        Context context = v.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        PushGuideManager.LJIIIIZZ(pushGuideManager2, "enter_message_tab_banner", context, lifecycle, LIZ());
    }
}
