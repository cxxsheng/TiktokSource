package X;

import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import bytekn.foundation.logger.Log;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.FloatWindowBusinessLine;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cUJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1017960cUJ implements InterfaceC972570bJ6 {
    public static boolean LIZIZ;
    public static Function0<Unit> LIZLLL;
    public static Function0<Unit> LJ;
    public static NearbyPageType LJFF;
    public static InnerContextEntity.InnerFloatExtra LJI;
    public static InterfaceC1017990cUM LJII;
    public static final C1017960cUJ LIZ = new C1017960cUJ();
    public static final ILiveVideoFloatWindowService LIZJ = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class);
    public static final C1017980cUL LJIIIIZZ = new IVideoFloatManager.VideoFloatManagerListener() { // from class: X.0cUL
        @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
        public final void onMuteButtonClick(boolean z) {
        }

        @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
        public final void onReturnClick() {
        }

        @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
        public final void LJI() {
            IVideoFloatManager.VideoFloatManagerListener.DefaultImpls.onViewReleased(this);
        }

        @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
        public final void onClick() {
            Log.INSTANCE.d("NearbyLiveWindow", "onClick");
            C1017960cUJ c1017960cUJ = C1017960cUJ.LIZ;
            C1017960cUJ.LJFF("2");
            InterfaceC1017990cUM interfaceC1017990cUM = C1017960cUJ.LJII;
            if (interfaceC1017990cUM != null) {
                interfaceC1017990cUM.onClick();
            }
        }

        @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
        public final void onShow() {
            Log.INSTANCE.d("NearbyLiveWindow", "onShow");
            C1017960cUJ c1017960cUJ = C1017960cUJ.LIZ;
            C1017960cUJ.LIZIZ = true;
            Function0<Unit> function0 = C1017960cUJ.LIZLLL;
            if (function0 != null) {
                function0.invoke();
            }
            C1017960cUJ.LJFF(ProfileManager.VERSION);
            InterfaceC1017990cUM interfaceC1017990cUM = C1017960cUJ.LJII;
            if (interfaceC1017990cUM != null) {
                interfaceC1017990cUM.onShow();
            }
        }

        @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
        public final void onClose(boolean z) {
            Log.INSTANCE.d("NearbyLiveWindow", "onClose");
            C1017960cUJ c1017960cUJ = C1017960cUJ.LIZ;
            C1017960cUJ.LIZIZ = false;
            Function0<Unit> function0 = C1017960cUJ.LJ;
            if (function0 != null) {
                function0.invoke();
            }
            C1017960cUJ.LJFF("0");
            C1017960cUJ.LJFF = null;
        }

        @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
        public final void LIZIZ(int i, int i2, int i3, int i4) {
            IVideoFloatManager.VideoFloatManagerListener.DefaultImpls.onShow(this, i, i2, i3, i4);
        }

        @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
        public final void LJJIJLIJ(int i, int i2, int i3, int i4) {
            IVideoFloatManager.VideoFloatManagerListener.DefaultImpls.onViewPositionChanged(this, i, i2, i3, i4);
        }
    };

    @Override // X.InterfaceC972570bJ6
    public final void LIZ() {
    }

    @Override // X.InterfaceC972570bJ6
    public final boolean LIZIZ() {
        return !LJ();
    }

    public static boolean LJ() {
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = LIZJ;
        if (iLiveVideoFloatWindowService != null) {
            return iLiveVideoFloatWindowService.isFloatWindowShowing();
        }
        return LIZIZ;
    }

    public static JSONObject LIZJ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        NearbyPageType nearbyPageType = NearbyPageType.TAB_GROUP_BUY;
        if (pageType != nearbyPageType) {
            return null;
        }
        Map mapLIZ = C987290bgq.LIZ(nearbyPageType);
        mapLIZ.put("is_life_mini_window", ProfileManager.VERSION);
        try {
            return new JSONObject(C02A8.LIZJ(mapLIZ));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.groupon.ut.JsonObjectExtKt", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(java.lang.String r6) {
        /*
            java.lang.String r5 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r5)
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r1 = X.C1017960cUJ.LJFF
            r3 = 0
            if (r1 == 0) goto L4e
            boolean r0 = com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper.LIZLLL
            com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper r0 = X.C975750bOE.LIZ(r1)
            if (r0 == 0) goto L4e
            X.0bi5 r2 = r0.LIZ()
            if (r2 == 0) goto L1f
            java.lang.String r3 = r2.LIZJ
        L1f:
            java.lang.String r1 = ""
            if (r3 != 0) goto L24
            r3 = r1
        L24:
            if (r2 == 0) goto L2a
            java.lang.String r0 = r2.LIZJ
            if (r0 != 0) goto L2b
        L2a:
            r0 = r1
        L2b:
            int r0 = r0.length()
            if (r0 != 0) goto L39
            if (r2 == 0) goto L38
            java.lang.String r0 = r2.LIZ
            if (r0 == 0) goto L38
            r1 = r0
        L38:
            r3 = r1
        L39:
            java.lang.String r0 = "enter_from"
            r4.put(r0, r3)
            java.lang.String r1 = "nearby_guide_type"
            java.lang.String r0 = "live_window"
            r4.put(r1, r0)
            r4.put(r5, r6)
            java.lang.String r0 = "nearby_guide_tans_result"
            X.C1002310c54.LIZJ(r0, r4)
            return
        L4e:
            r2 = r3
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1017960cUJ.LJFF(java.lang.String):void");
    }

    public static void LJI(C1017970cUK param) {
        HashMap<String, String> mapInvoke;
        Intrinsics.checkNotNullParameter(param, "param");
        long j = param.LIZ;
        if (j <= 0 || LJ()) {
            return;
        }
        LJII = param.LJII;
        LJFF = param.LIZLLL;
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService = LIZJ;
        if (iLiveVideoFloatWindowService != null) {
            iLiveVideoFloatWindowService.addVideoFloatManagerListener(LJIIIIZZ);
            Fragment fragment = param.LIZIZ;
            FrameLayout frameLayout = param.LIZJ;
            InnerContextEntity.InnerFloatExtra innerFloatExtra = new InnerContextEntity.InnerFloatExtra();
            innerFloatExtra.setBusinessLine(FloatWindowBusinessLine.Life);
            innerFloatExtra.setEnterRoomId(Long.valueOf(j));
            innerFloatExtra.setMute(param.LJ);
            Function0<Unit> function0 = param.LJFF;
            if (function0 != null) {
                InnerContextEntity.UserCustomJump userCustomJump = new InnerContextEntity.UserCustomJump();
                userCustomJump.setEnable(true);
                userCustomJump.setAction(function0);
                innerFloatExtra.setUserCustomJump(userCustomJump);
            }
            Function0<HashMap<String, String>> function02 = param.LJIIIIZZ;
            if (function02 != null && (mapInvoke = function02.invoke()) != null) {
                NearbyPageType nearbyPageType = LJFF;
                if (nearbyPageType == null) {
                    nearbyPageType = NearbyPageType.TAB_GROUP_BUY;
                }
                mapInvoke.put("life_extra_info", String.valueOf(LIZJ(nearbyPageType)));
                innerFloatExtra.setMobParams(mapInvoke);
            }
            RelativeLayout.LayoutParams layoutParams = param.LJIIIZ;
            if (layoutParams != null) {
                innerFloatExtra.setParams(layoutParams);
            }
            innerFloatExtra.setEnableChangePosition(true);
            LJI = innerFloatExtra;
            iLiveVideoFloatWindowService.showFloatWindow(fragment, frameLayout, innerFloatExtra);
        }
    }

    public static void LIZLLL(Fragment fragment, FrameLayout rootView, NearbyPageType pageType) {
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (pageType != LJFF) {
            return;
        }
        try {
            if (LJ() && (iLiveVideoFloatWindowService = LIZJ) != null) {
                iLiveVideoFloatWindowService.hideFloatWindow(fragment, rootView);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.com.liv29.nea160", "hiflwi", "java/lang/Exception", ProfileManager.VERSION);
        }
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService2 = LIZJ;
        if (iLiveVideoFloatWindowService2 != null) {
            iLiveVideoFloatWindowService2.removeVideoFloatManagerListener(LJIIIIZZ);
        }
        LJI = null;
        LJII = null;
    }
}
