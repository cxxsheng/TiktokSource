package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.slideuptip.LiveSlideUpTipsGuideUtil;
import com.bytedance.android.livesdk.slideuptip.SlideUpTipsTriggerSource;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ail, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C274600Ail {
    public static final List<String> LIZ = Arrays.asList("ad_reward_stream", "ad_reward_link_stream");
    public static final List<String> LIZIZ = Arrays.asList("homepage_follow", "homepage_follow_ecom", "homepage_ecom_follow");
    public static final String LIZJ = "live.pref.SHOW_SCROLL_TIPS";
    public static final String LIZLLL = "live.pref.SHOW_SCROLL_TIPS_GOLDBOOSTER";
    public static final String LJ = "live.pref.SHOW_SCROLL_TIPS_LAST_TIME";
    public static int LJFF = 0;
    public static boolean LJI = false;
    public static TransmitHandler LJII;

    public static boolean LJ() {
        if (LIZJ() != null) {
            return true;
        }
        return false;
    }

    public static boolean LJFF() {
        if (LJFF == 2) {
            return true;
        }
        return false;
    }

    public static void LJIIIIZZ() {
        TransmitHandler transmitHandler = LJII;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            LJII = null;
        }
    }

    public static long LIZIZ() {
        if (LIZJ() != null) {
            return LIZJ().LIZJ;
        }
        return 7L;
    }

    public static C274630Aio LIZJ() {
        C278030AoI c278030AoI;
        C277940Ao9 c277940Ao9 = C277940Ao9.LIZ;
        String str = null;
        if (c277940Ao9.getValue() == null) {
            return null;
        }
        Map<String, ? extends C274630Aio> value = c277940Ao9.getValue();
        C278020AoH c278020AoHLJIILL = C278020AoH.LJIILL();
        if (c278020AoHLJIILL.LIZ && (c278030AoI = c278020AoHLJIILL.LIZIZ) != null) {
            str = c278030AoI.LIZ;
        }
        return value.get(str);
    }

    public static void LJIIIZ() {
        if (LJFF != 0) {
            LJFF = 0;
            SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(C1621630sBy.LJI());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZJ);
            sb.append("_time");
            String strRelease = StringBuilderCache.release(sb);
            sharedPrefHelperLIZIZ.LJIIIZ(Integer.valueOf(sharedPrefHelperLIZIZ.LJFF(strRelease, 0) + 1), strRelease);
            sharedPrefHelperLIZIZ.LIZ();
        }
    }

    public static boolean LIZ(String source) {
        int iLIZIZ;
        C274640Aip c274640Aip;
        if (!LiveSlideUpTipsGuideUtil.LIZ(source)) {
            return false;
        }
        SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(C1621630sBy.LJI());
        if (sharedPrefHelperLIZIZ.LJ(LIZJ, true)) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - sharedPrefHelperLIZIZ.LJI(LJ, System.currentTimeMillis());
        Intrinsics.checkNotNullParameter(source, "source");
        Map map = (Map) LiveSlideUpTipsGuideUtil.LIZ.getValue();
        if (map != null && (c274640Aip = (C274640Aip) map.get(source)) != null) {
            iLIZIZ = c274640Aip.LIZIZ();
        } else {
            iLIZIZ = 5184000;
        }
        if (jCurrentTimeMillis < iLIZIZ * 1000) {
            return false;
        }
        return true;
    }

    public static long LIZLLL(String str, String str2) {
        Map map = (Map) LiveSlideUpTipsGuideUtil.LIZ.getValue();
        if (map != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            sb.append(str2);
            C274640Aip c274640Aip = (C274640Aip) map.get(StringBuilderCache.release(sb));
            if (c274640Aip != null) {
                return c274640Aip.LIZ();
            }
            return 7L;
        }
        return 7L;
    }

    public static void LJII(final String str, final String str2, SlideUpTipsTriggerSource slideUpTipsTriggerSource) {
        if (LiveFlavorUtils.isDouyin) {
            if (LJII == null) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "SlideUpTipABUtilV2_logDrawGuideShow_sHandler");
                LJII = transmitHandler;
            }
            final HashMap map = new HashMap();
            if (slideUpTipsTriggerSource == SlideUpTipsTriggerSource.STRATEGY_TRIGGER) {
                map.put("from_stategy", "no_slide_user");
            } else {
                map.put("from_stategy", "");
            }
            LJII.post(new Runnable() { // from class: X.0Aim
                @Override // java.lang.Runnable
                public final void run() {
                    C274600Ail.LJI("livesdk_draw_guide_show_new", str, str2, map);
                }
            });
        }
    }

    public static void LJI(String str, String str2, String str3, Map<String, String> map) {
        if (!LiveFlavorUtils.isDouyin) {
            return;
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Mob.Extra extraObtain = Mob.Extra.obtain();
        extraObtain.put("enter_from_merge", str2);
        extraObtain.put("enter_method", str3);
        extraObtain.putAll(map);
        iLiveLoggerLIZLLL.sendLog(str, extraObtain.map(), new C274780Aj3(), Room.class);
    }

    public static void LJIIJJI(Activity activity, AbstractC272200Aet abstractC272200Aet, boolean z, InterfaceC274340AiL interfaceC274340AiL, String str, String str2, SlideUpTipsTriggerSource slideUpTipsTriggerSource, InterfaceC274590Aik interfaceC274590Aik) {
        boolean z2;
        if (LiveFlavorUtils.isDouyin && LJ()) {
            if (activity != null && OrientationUtils.LJIIIIZZ(activity)) {
                return;
            }
            if (interfaceC274590Aik != null && interfaceC274590Aik.LIZ()) {
                ALogger.i("LiveSlideUpTipsGuideStrategy", "conflict from guide page view");
                return;
            }
            if (LJFF == 2) {
                return;
            }
            LJI = false;
            LJFF = 0;
            Room currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
            if (currentRoom != null) {
                if (currentRoom.isD3Room()) {
                    LJFF = 1;
                    return;
                }
                RoomAuthStatus roomAuthStatus = currentRoom.mRoomAuthStatus;
                if (roomAuthStatus != null && !roomAuthStatus.isEnableStrokeUpDownGuide()) {
                    LJFF = 1;
                    return;
                }
            }
            C1774606qT.LIZIZ().getClass();
            if (C1774606qT.LIZJ()) {
                LJFF = 1;
                return;
            }
            if (abstractC272200Aet != null && abstractC272200Aet.size() > 1 && interfaceC274340AiL != null) {
                if (z) {
                    LJFF = 1;
                    return;
                }
                SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(C1621630sBy.LJI());
                if (str.equals("1455_new_channel_v2")) {
                    String str3 = LIZLLL;
                    if (sharedPrefHelperLIZIZ.LJ(str3, true)) {
                        C274620Ain c274620Ain = C274620Ain.LIZ;
                        if (c274620Ain.getValue() != null && c274620Ain.getValue().booleanValue()) {
                            sharedPrefHelperLIZIZ.LJIIIZ(Boolean.FALSE, str3);
                            sharedPrefHelperLIZIZ.LIZ();
                        }
                    }
                    interfaceC274340AiL.LIZ(false, slideUpTipsTriggerSource);
                    return;
                }
                if (LIZ.contains(str)) {
                    if (!sharedPrefHelperLIZIZ.LJ("live.pref.SHOW_SCROLL_TIPS_AD_TASK", true)) {
                        interfaceC274340AiL.LIZ(false, slideUpTipsTriggerSource);
                        return;
                    } else {
                        sharedPrefHelperLIZIZ.LJIIIZ(Boolean.FALSE, "live.pref.SHOW_SCROLL_TIPS_AD_TASK");
                        sharedPrefHelperLIZIZ.LIZ();
                    }
                } else {
                    C465201kl c465201kl = C465201kl.LIZ;
                    if (c465201kl.getValue() != null && c465201kl.getValue().contains(str)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    long j = 1;
                    if (z2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(LIZJ);
                        sb.append("_time");
                        sb.append(str);
                        String strRelease = StringBuilderCache.release(sb);
                        int iLJFF = sharedPrefHelperLIZIZ.LJFF(strRelease, 1);
                        if (LIZJ() != null) {
                            j = LIZJ().LIZIZ;
                        }
                        if (iLJFF <= j) {
                            sharedPrefHelperLIZIZ.LJIIIZ(Integer.valueOf(iLJFF + 1), strRelease);
                            sharedPrefHelperLIZIZ.LIZ();
                        } else {
                            interfaceC274340AiL.LIZ(false, slideUpTipsTriggerSource);
                            return;
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append("_");
                        sb2.append(str2);
                        String strRelease2 = StringBuilderCache.release(sb2);
                        String str4 = LIZJ;
                        if (!sharedPrefHelperLIZIZ.LJ(str4, true) && (slideUpTipsTriggerSource != SlideUpTipsTriggerSource.STRATEGY_TRIGGER || !LIZ(strRelease2))) {
                            interfaceC274340AiL.LIZ(false, slideUpTipsTriggerSource);
                            return;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(str4);
                        sb3.append("_time");
                        int iLJFF2 = sharedPrefHelperLIZIZ.LJFF(StringBuilderCache.release(sb3), 0) + 1;
                        sharedPrefHelperLIZIZ.LJIIIZ(Long.valueOf(System.currentTimeMillis()), LJ);
                        sharedPrefHelperLIZIZ.LIZ();
                        if (LIZJ() != null) {
                            j = LIZJ().LIZIZ;
                        }
                        if (iLJFF2 >= j) {
                            sharedPrefHelperLIZIZ.LJIIIZ(Boolean.FALSE, str4);
                            sharedPrefHelperLIZIZ.LIZ();
                        }
                        if (activity instanceof FragmentActivity) {
                            ((C04ZS) ViewModelProviders.of((FragmentActivity) activity).get(C04ZS.class)).k = true;
                        }
                    }
                }
                interfaceC274340AiL.LIZ(true, slideUpTipsTriggerSource);
                LJFF = 2;
                return;
            }
            LJFF = 1;
            if (!SharedPrefHelper.LIZIZ(C1621630sBy.LJI()).LJ(LIZJ, true) || abstractC272200Aet == null || abstractC272200Aet.size() > 1) {
                return;
            }
            LJI = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJ(final android.app.Activity r13, android.os.Bundle r14, final X.AbstractC272200Aet r15, final boolean r16, final X.InterfaceC274340AiL r17, final java.lang.String r18, final java.lang.String r19, final com.bytedance.android.livesdk.slideuptip.SlideUpTipsTriggerSource r20, final X.InterfaceC274590Aik r21) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C274600Ail.LJIIJ(android.app.Activity, android.os.Bundle, X.0Aet, boolean, X.0AiL, java.lang.String, java.lang.String, com.bytedance.android.livesdk.slideuptip.SlideUpTipsTriggerSource, X.0Aik):void");
    }
}
