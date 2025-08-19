package X;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0QBS, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QBS {
    public static WeakReference<DataCenter> LIZ;
    public static int LIZIZ;
    public static int LIZJ;
    public static JSONObject LIZLLL = new JSONObject();

    public static final boolean LJIIIZ(int i) {
        return i == 11 || i == 9 || i == 13 || i == 16 || i == 17 || i == 31 || i == 32 || i == 33;
    }

    public static final boolean LJIILL(int i) {
        return i == 8 || i == 10 || i == 12 || i == 15;
    }

    public static final int LJFF() {
        DataCenter dataCenter;
        Integer num;
        DataCenter dataCenter2;
        Integer num2;
        WeakReference<DataCenter> weakReference = LIZ;
        if (weakReference != null && (dataCenter = weakReference.get()) != null && (num = (Integer) dataCenter.get("feed_live_enter_ui_layout")) != null && num.intValue() != 0) {
            WeakReference<DataCenter> weakReference2 = LIZ;
            if (weakReference2 == null || (dataCenter2 = weakReference2.get()) == null || (num2 = (Integer) dataCenter2.get("feed_live_enter_ui_layout")) == null) {
                return 0;
            }
            return num2.intValue();
        }
        return LIZJ;
    }

    public static final int LJI() {
        DataCenter dataCenter;
        Integer num;
        DataCenter dataCenter2;
        Integer num2;
        WeakReference<DataCenter> weakReference = LIZ;
        if (weakReference != null && (dataCenter = weakReference.get()) != null && (num = (Integer) dataCenter.get("feed_live_enter_sei_version")) != null && num.intValue() != 0) {
            WeakReference<DataCenter> weakReference2 = LIZ;
            if (weakReference2 == null || (dataCenter2 = weakReference2.get()) == null || (num2 = (Integer) dataCenter2.get("feed_live_enter_sei_version")) == null) {
                return 0;
            }
            return num2.intValue();
        }
        return LIZIZ;
    }

    public static final boolean LJII(int i) {
        if (LJI() != 0) {
            if (LJI() == 15) {
                return true;
            }
            return false;
        }
        if (i == 7) {
            return true;
        }
        return false;
    }

    public static final int LJ(Activity activity) {
        if (activity == null) {
            return C1621630sBy.LJIILLIIL();
        }
        boolean zIsNavBarVisible = ScreenUtils.isNavBarVisible(activity);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isNavBarVisible == ");
        sb.append(zIsNavBarVisible);
        sb.append(" ;; realScreenHeightV1 == ");
        sb.append(C1621630sBy.LJIILLIIL());
        sb.append(" ;;  realScreenHeightV2== ");
        sb.append(C1621630sBy.LJIIZILJ(activity) - C1621630sBy.LJJII());
        sb.append(" ;;  navBarHeight == ");
        sb.append(C1621630sBy.LJIIL());
        ALogger.w("MultiLinkmicVideoAdjustRenderViewUtil", StringBuilderCache.release(sb));
        if (zIsNavBarVisible) {
            return C1621630sBy.LJIILLIIL();
        }
        return C1621630sBy.LJIIZILJ(activity) - C1621630sBy.LJJII();
    }

    public static final Pair<Integer, String> LIZLLL(C0ZKL c0zkl) {
        int i;
        LinkerDetail linkerDetail;
        Object objFirstOrNull;
        Map<String, Long> map;
        Set<String> setKeySet;
        Map<String, Long> map2;
        Set<String> setKeySet2;
        if (c0zkl.LIZJ().LJI != 0) {
            i = c0zkl.LIZJ().LJI;
        } else {
            Room roomLJJJ = c0zkl.LJJJ();
            if (roomLJJJ != null && (linkerDetail = roomLJJJ.linkerDetail) != null) {
                i = linkerDetail.uiLayout;
            } else {
                i = 0;
            }
        }
        String str = "";
        if (c0zkl.LIZJ().LIZJ != null) {
            String str2 = c0zkl.LIZJ().LIZJ;
            if (str2 != null) {
                str = str2;
            }
        } else {
            Room roomLJJJ2 = c0zkl.LJJJ();
            Object objFirstOrNull2 = null;
            if (roomLJJJ2 != null && (map2 = roomLJJJ2.linkMap) != null && (setKeySet2 = map2.keySet()) != null) {
                objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull(setKeySet2);
            } else {
                objFirstOrNull = null;
            }
            if (Intrinsics.areEqual(objFirstOrNull, "8")) {
                str = "video_talk_room";
            } else {
                Room roomLJJJ3 = c0zkl.LJJJ();
                if (roomLJJJ3 != null && (map = roomLJJJ3.linkMap) != null && (setKeySet = map.keySet()) != null) {
                    objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull(setKeySet);
                }
                if (Intrinsics.areEqual(objFirstOrNull2, "12")) {
                    str = "equal_talk_room";
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLinkerMapAndUILayout ;; linkerMap == ");
        sb.append(str);
        sb.append(" ;; uiLayout == ");
        sb.append(i);
        sb.append("  ;; enterMerge ==  ");
        sb.append(c0zkl.LIZJ().LIZLLL);
        sb.append(" ;; seiVersion ==  ");
        sb.append(LJI());
        ALogger.w("MultiLinkmicVideoAdjustRenderViewUtil", StringBuilderCache.release(sb));
        return new Pair<>(Integer.valueOf(i), str);
    }

    public static final boolean LJIIL(int i, int i2) {
        return ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isVideoEqualCenterDynamicLayout(i, i2);
    }

    public static final boolean LJIILIIL(int i, int i2) {
        return ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isVideoEqualCenterNewLayout(i, i2);
    }

    public static final boolean LJIIJ(C0ZKL session, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (!C670270QAs.LIZ()) {
            return false;
        }
        LIZ = new WeakReference<>(dataCenter);
        Pair<Integer, String> pairLIZLLL = LIZLLL(session);
        int iIntValue = pairLIZLLL.getFirst().intValue();
        String second = pairLIZLLL.getSecond();
        if (!LJIIIIZZ(iIntValue, second) && !LJIILJJIL(iIntValue, second) && !LJIILIIL(LJI(), iIntValue)) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIJJI(C0ZKL session, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(session, "session");
        LIZ = new WeakReference<>(dataCenter);
        int iIntValue = LIZLLL(session).getFirst().intValue();
        if (LJI() == 3) {
            if (LJFF() == 25 || iIntValue == 25) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJIILJJIL(int i, String str) {
        if (LJI() != 0) {
            return LJIILL(LJI());
        }
        if ((str == null || !str.equals("video_talk_room")) && i != 1 && i != 6 && i != 7 && i != 8 && i != 9) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIIIZZ(int i, String str) {
        if (LJI() != 0) {
            return LJIIIZ(LJI());
        }
        if ((str != null && str.equals("equal_talk_room")) || i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108 || i == 5 || i == 2 || i == 3 || i == 4 || i == 5 || i == 51 || i == 58 || i == 56 || i == 57) {
            return true;
        }
        return false;
    }

    public static final void LIZ(String str, int i, LivePlayerView livePlayerView, FrameLayout.LayoutParams layoutParams) {
        ViewGroup.LayoutParams layoutParams2;
        FrameLayout.LayoutParams layoutParams3;
        View view;
        View view2;
        ViewGroup.LayoutParams layoutParams4;
        FrameLayout.LayoutParams layoutParams5;
        View view3;
        FrameLayout.LayoutParams layoutParams6;
        Integer numValueOf;
        View view4;
        ViewGroup.LayoutParams layoutParams7;
        FrameLayout.LayoutParams layoutParams8;
        View view5;
        View view6;
        ViewGroup.LayoutParams layoutParams9;
        FrameLayout.LayoutParams layoutParams10;
        View view7;
        FrameLayout.LayoutParams layoutParams11;
        Integer numValueOf2;
        View view8;
        if (LJIIIIZZ(i, str)) {
            livePlayerView.setScaleType(3);
            layoutParams.gravity = 48;
            return;
        }
        ViewGroup.LayoutParams layoutParams12 = null;
        if (LJIILJJIL(i, str)) {
            livePlayerView.setScaleType(2);
            if (C670270QAs.LIZ() && !LJII(i)) {
                layoutParams.gravity = 8388693;
                layoutParams.bottomMargin = C1621630sBy.LIZJ(48.0f);
            } else {
                layoutParams.gravity = 8388613;
                if (LJII(i)) {
                    Object parent = livePlayerView.getParent();
                    if ((parent instanceof ViewGroup) && (view6 = (View) parent) != null) {
                        layoutParams7 = view6.getLayoutParams();
                    } else {
                        layoutParams7 = null;
                    }
                    if ((layoutParams7 instanceof FrameLayout.LayoutParams) && (layoutParams8 = (FrameLayout.LayoutParams) layoutParams7) != null) {
                        layoutParams8.gravity = 8388613;
                        Object parent2 = livePlayerView.getParent();
                        if ((parent2 instanceof ViewGroup) && (view5 = (View) parent2) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, layoutParams8);
                        }
                    }
                }
            }
            Object parent3 = livePlayerView.getParent();
            if ((parent3 instanceof View) && (view8 = (View) parent3) != null) {
                layoutParams9 = view8.getLayoutParams();
            } else {
                layoutParams9 = null;
            }
            if ((layoutParams9 instanceof FrameLayout.LayoutParams) && (layoutParams11 = (FrameLayout.LayoutParams) layoutParams9) != null && (numValueOf2 = Integer.valueOf(layoutParams11.rightMargin)) != null && numValueOf2.intValue() == 0) {
                return;
            }
            Object parent4 = livePlayerView.getParent();
            if ((parent4 instanceof View) && (view7 = (View) parent4) != null) {
                layoutParams12 = view7.getLayoutParams();
            }
            if (!(layoutParams12 instanceof FrameLayout.LayoutParams) || (layoutParams10 = (FrameLayout.LayoutParams) layoutParams12) == null) {
                return;
            }
            layoutParams10.rightMargin = 0;
            return;
        }
        if (LJIILIIL(LJI(), i)) {
            livePlayerView.setScaleType(2);
            if (C670270QAs.LIZ() && !LJIIL(LJI(), i)) {
                layoutParams.gravity = 8388693;
                layoutParams.bottomMargin = C1621630sBy.LIZJ(48.0f);
            } else {
                layoutParams.gravity = 8388613;
                if (LJIIL(LJI(), i)) {
                    Object parent5 = livePlayerView.getParent();
                    if ((parent5 instanceof ViewGroup) && (view2 = (View) parent5) != null) {
                        layoutParams2 = view2.getLayoutParams();
                    } else {
                        layoutParams2 = null;
                    }
                    if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams3 = (FrameLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams3.gravity = 8388613;
                        Object parent6 = livePlayerView.getParent();
                        if ((parent6 instanceof ViewGroup) && (view = (View) parent6) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams3);
                        }
                    }
                }
            }
            Object parent7 = livePlayerView.getParent();
            if ((parent7 instanceof View) && (view4 = (View) parent7) != null) {
                layoutParams4 = view4.getLayoutParams();
            } else {
                layoutParams4 = null;
            }
            if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams6 = (FrameLayout.LayoutParams) layoutParams4) != null && (numValueOf = Integer.valueOf(layoutParams6.rightMargin)) != null && numValueOf.intValue() == 0) {
                return;
            }
            Object parent8 = livePlayerView.getParent();
            if ((parent8 instanceof View) && (view3 = (View) parent8) != null) {
                layoutParams12 = view3.getLayoutParams();
            }
            if (!(layoutParams12 instanceof FrameLayout.LayoutParams) || (layoutParams5 = (FrameLayout.LayoutParams) layoutParams12) == null) {
                return;
            }
            layoutParams5.rightMargin = 0;
            return;
        }
        livePlayerView.setScaleType(2);
        layoutParams.gravity = 17;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01bb A[PHI: r1 r3
      0x01bb: PHI (r1v2 int) = (r1v0 int), (r1v0 int), (r1v0 int), (r1v11 int) binds: [B:48:0x013a, B:58:0x0194, B:60:0x0197, B:61:0x0199] A[DONT_GENERATE, DONT_INLINE]
      0x01bb: PHI (r3v8 int) = (r3v7 int), (r3v16 int), (r3v16 int), (r3v16 int) binds: [B:48:0x013a, B:58:0x0194, B:60:0x0197, B:61:0x0199] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0230 A[PHI: r3
      0x0230: PHI (r3v4 int) = (r3v3 int), (r3v32 int) binds: [B:81:0x022c, B:14:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.graphics.Rect LIZJ(com.bytedance.android.livesdk.config.InteractPlayViewConfig r14, android.app.Activity r15, int r16, com.bytedance.android.livesdkapi.depend.model.live.Room r17) {
        /*
            Method dump skipped, instructions count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0QBS.LIZJ(com.bytedance.android.livesdk.config.InteractPlayViewConfig, android.app.Activity, int, com.bytedance.android.livesdkapi.depend.model.live.Room):android.graphics.Rect");
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x0217  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.widget.FrameLayout.LayoutParams LIZIZ(android.widget.FrameLayout.LayoutParams r14, com.bytedance.android.livesdkapi.roomplayer.LivePlayerView r15, com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r16, android.content.Context r17, X.C0ZKL r18, com.bytedance.ies.sdk.widgets.DataCenter r19) {
        /*
            Method dump skipped, instructions count: 870
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0QBS.LIZIZ(android.widget.FrameLayout$LayoutParams, com.bytedance.android.livesdkapi.roomplayer.LivePlayerView, com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient, android.content.Context, X.0ZKL, com.bytedance.ies.sdk.widgets.DataCenter):android.widget.FrameLayout$LayoutParams");
    }
}
