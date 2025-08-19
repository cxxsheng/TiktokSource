package X;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$InteractType;
import com.bytedance.android.livesdk.chatroom.clearscreen.IClearScreenManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.Sequence;

/* renamed from: X.06WE, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06WE implements IClearScreenManager {
    public static ViewGroup LIZIZ;
    public static ViewGroup.LayoutParams LIZJ;
    public static View LIZLLL;
    public static int LJI;
    public static long LJII;
    public static long LJIIIIZZ;
    public static long LJIIIZ;
    public static long LJIIJ;
    public static final C06WE LIZ = new C06WE();
    public static int LJ = -1;
    public static final HashMap<ToolbarButton, Pair<ElementType, String>> LJFF = new HashMap<>();
    public static String LJIIJJI = "none";
    public static final String LJIIL = "CleanScreenManager";

    public static boolean LJI() {
        int i = LJI;
        if (i == 1 || i == 2 || i == 3) {
            return true;
        }
        return false;
    }

    public static void LJIIJ() {
        LJIIIZ();
        LJ(ClearScreenConst$InteractType.INTERACT_SHOW);
        LIZIZ = null;
        LIZJ = null;
        LJ = -1;
        LIZLLL = null;
        LJIIJJI = "none";
        LJIIIIZZ = 0L;
        LJIIIZ = 0L;
        LJII = 0L;
        LJIIJ = 0L;
        ClearScreenUtils.LJIIL();
    }

    public static void LJIIIZ() {
        String value;
        InterfaceC1162204Zt<String> interfaceC1162204ZtFl1;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = LJI;
        if (i == 2) {
            LJIIIZ += jCurrentTimeMillis - LJII;
        } else if (i == 3) {
            LJIIIIZZ += jCurrentTimeMillis - LJII;
        } else if (i == 1) {
            LJIIJ += jCurrentTimeMillis - LJII;
        }
        if (((int) LJIIIIZZ) != 0 || ((int) LJIIIZ) != 0 || ((int) LJIIJ) != 0) {
            int i2 = (int) LJIIIIZZ;
            int i3 = (int) LJIIIZ;
            int i4 = (int) LJIIJ;
            HashMap map = new HashMap();
            if (i2 == 0 && i3 == 0) {
                map.put("simple_mode_duration", "0");
                map.put("pure_mode_duration", "0");
                map.put("duration", String.valueOf(i4));
            } else {
                map.put("simple_mode_duration", String.valueOf(i2));
                map.put("pure_mode_duration", String.valueOf(i3));
                map.put("duration", String.valueOf(i2 + i3));
            }
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL == null || (interfaceC1162204ZtFl1 = roomContextLIZLLL.Fl1()) == null || (value = interfaceC1162204ZtFl1.getValue()) == null) {
                value = "";
            }
            map.put("clear_type", value);
            C2359291HGy.LIZLLL().sendLog("livesdk_live_duration_under_screen_clear", map, new C274780Aj3(), Room.class);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.clearscreen.IClearScreenManager
    public final void LIZ(ClearScreenConst$InteractType interactType) {
        Intrinsics.checkNotNullParameter(interactType, "interactType");
        ClearScreenUtils.LJI().remove(interactType);
    }

    @Deprecated(message = "推荐使用另外一个传ClearType的方法，外部不要使用该方法")
    public static void LIZLLL(int i) {
        for (ClearScreenConst$InteractType clearScreenConst$InteractType : ClearScreenConst$InteractType.values()) {
            if (i == clearScreenConst$InteractType.getId()) {
                LJ(clearScreenConst$InteractType);
                return;
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.clearscreen.IClearScreenManager
    public final void LIZIZ(C06WK assistant) {
        Intrinsics.checkNotNullParameter(assistant, "assistant");
        ClearScreenUtils.LJI().put(assistant.getInteractType(), assistant);
    }

    public static void LJII(SparseArray map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (map.get(1) == null) {
            map.put(1, new HashSet());
        }
        if (map.get(3) == null) {
            map.put(3, new HashSet());
        }
        if (map.get(2) == null) {
            map.put(2, new HashSet());
        }
    }

    public static void LJ(ClearScreenConst$InteractType status) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI;
        InterfaceC1162204Zt<Integer> cleanMode;
        Intrinsics.checkNotNullParameter(status, "status");
        LJI = status.getId();
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (cleanMode = roomContextLIZLLL.getCleanMode()) != null) {
            cleanMode.setValue(Integer.valueOf(status.getId()));
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1162204ZtLJI = roomContextLIZLLL2.LJI()) != null) {
            Lazy lazy = ClearScreenHelper.LIZ;
            interfaceC1162204ZtLJI.setValue(Boolean.valueOf(status.getCanShowClearLayer()));
        }
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null) {
            iLinkServiceExternal.notifyCleanModeChanged(status.getId());
        }
        ILinkServiceExternal iLinkServiceExternal2 = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal2 != null) {
            Lazy lazy2 = ClearScreenHelper.LIZ;
            iLinkServiceExternal2.notifyIsCleanModeChanged(status.getCanShowClearLayer());
        }
        Lazy lazy3 = ClearScreenHelper.LIZ;
        if (status.getCanShowClearLayer()) {
            if (!LiveInfraSettingKeys.LIVE_CLEAR_SCREEN_WIDGET_GONE_OPTIMIZE_SWITCHER.getValue().booleanValue()) {
                RxBus.LIZJ().LIZ(new C06KR(true, 1));
            }
            if (ServiceManager.getService(IPerformanceManager.class) != null) {
                if (status != ClearScreenConst$InteractType.ORIGIN_CLEAR && status != ClearScreenConst$InteractType.PURE_CLEAR) {
                    ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onLeaveFullScreenClean();
                    return;
                } else {
                    ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onEnterFullScreenClean();
                    return;
                }
            }
            return;
        }
        if (status != ClearScreenConst$InteractType.INTERACT_SHOW) {
            return;
        }
        if (!LiveInfraSettingKeys.LIVE_CLEAR_SCREEN_WIDGET_GONE_OPTIMIZE_SWITCHER.getValue().booleanValue()) {
            RxBus.LIZJ().LIZ(new C06KR(false, 1));
        }
        if (ServiceManager.getService(IPerformanceManager.class) == null) {
            return;
        }
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onLeaveFullScreenClean();
    }

    public static void LJFF(C1567305y8 c1567305y8) {
        View view;
        View view2;
        C078V c078vLJFF = C1673506aA.LJFF();
        Intrinsics.checkNotNull(c078vLJFF, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarManager");
        Iterator<Map.Entry<ToolbarButton, Pair<ElementType, String>>> it = LJFF.entrySet().iterator();
        while (true) {
            view = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<ToolbarButton, Pair<ElementType, String>> next = it.next();
            ToolbarButton key = next.getKey();
            Pair<ElementType, String> value = next.getValue();
            if (c078vLJFF.LJIJJLI(key)) {
                if (CleanScreenABUtils.enableIntroduceCard()) {
                    boolean z = ClearScreenUtils.LIZ;
                    ClearScreenUtils.LJIIJJI(3, value.getFirst());
                    if (CleanScreenABUtils.enterWithSimpleMode()) {
                        TypeIntrinsics.asMutableCollection(ClearScreenUtils.LIZJ).remove(ClearScreenUtils.LJFF.get(value.getFirst().LIZ));
                    }
                }
                LJIIJJI = value.getSecond();
                Map<ExtendedToolbarButton, View> map = c078vLJFF.LIZJ;
                ExtendedToolbarButton.g.getClass();
                view = (View) ((HashMap) map).get(C1673706aC.LIZ(key));
            }
        }
        LIZLLL = view;
        if (view != null) {
            boolean z2 = ClearScreenUtils.LIZ;
            ClearScreenUtils.LJIIJ(3, new ElementType("T_ICON_CONTAINER", ""));
            C06WG c06wg = ClearScreenUtils.LJFF.get("T_ICON_CONTAINER");
            if (c06wg != null && (view2 = c06wg.LIZLLL) != null) {
                ClearScreenUtils.LJIILJJIL(new ElementType("T_ICON_CONTAINER", ""), view2, c1567305y8);
            }
        }
    }

    public static void LJIIIIZZ(boolean z) {
        View view;
        Sequence<View> sequenceLJII;
        ViewGroup viewGroup;
        ViewGroup.LayoutParams layoutParams;
        Object parent;
        int iIndexOfChild;
        C06WG c06wg = ClearScreenUtils.LJFF.get("T_ICON_CONTAINER");
        ViewGroup viewGroup2 = null;
        if (c06wg != null) {
            view = c06wg.LIZLLL;
        } else {
            view = null;
        }
        ViewGroup viewGroup3 = (ViewGroup) view;
        if (z) {
            View view2 = LIZLLL;
            if (view2 == null || Intrinsics.areEqual(view2.getParent(), viewGroup3)) {
                return;
            }
            View view3 = LIZLLL;
            if (view3 != null) {
                layoutParams = view3.getLayoutParams();
            } else {
                layoutParams = null;
            }
            LIZJ = layoutParams;
            View view4 = LIZLLL;
            if (view4 != null) {
                parent = view4.getParent();
            } else {
                parent = null;
            }
            if (parent instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) parent;
            }
            LIZIZ = viewGroup2;
            if (viewGroup2 != null) {
                iIndexOfChild = viewGroup2.indexOfChild(LIZLLL);
            } else {
                iIndexOfChild = 1;
            }
            LJ = iIndexOfChild;
            ViewGroup viewGroup4 = LIZIZ;
            if (viewGroup4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup4, LIZLLL);
            }
            if (viewGroup3 != null) {
                viewGroup3.addView(LIZLLL);
                return;
            }
            return;
        }
        if (viewGroup3 != null && (sequenceLJII = UtilityKotlinExtentionsKt.LJII(viewGroup3)) != null) {
            for (View view5 : sequenceLJII) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, view5);
                ViewGroup.LayoutParams layoutParams2 = LIZJ;
                if (layoutParams2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, layoutParams2);
                }
                int i = LJ;
                if (i != -1 && (viewGroup = LIZIZ) != null) {
                    viewGroup.addView(view5, i);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(boolean r13) {
        /*
            Method dump skipped, instructions count: 533
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C06WE.LIZJ(boolean):void");
    }
}
