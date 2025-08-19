package com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util;

import X.C04DF;
import X.C0PS0;
import X.C0PWP;
import X.C1295704vQ;
import X.C1621630sBy;
import X.C269190Aa2;
import X.C269530Aaa;
import X.C269880Ab9;
import X.C270760AcZ;
import X.C270860Acj;
import X.C274780Aj3;
import X.C307620Buv;
import X.C309490Bxw;
import X.C650040PUx;
import X.C652210PbM;
import X.C658960PmF;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC269870Ab8;
import X.InterfaceC271390Ada;
import X.InterfaceC649050PRc;
import X.InterfaceC655010Pfs;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.karaokestation.model.PlaylistTabType;
import com.bytedance.android.live.ktv.common.karaokestation.model.UpdateTabType;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.KSongOrderSongDialog;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.model.CloseOrderSongDialogSource;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.model.ModeType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class KSongOrderSongUtilKt {
    public static final int LIZ = C652210PbM.LIZ(14.0f);

    public static final Function1<Context, C04DF> LIZ() {
        return AFLambdaS369S0000000_15.get$arr$(181);
    }

    public static final C270860Acj LIZJ(InterfaceC271390Ada interfaceC271390Ada) {
        int value;
        Pair<Integer, UpdateTabType> pairGX;
        if (interfaceC271390Ada != null && (pairGX = interfaceC271390Ada.GX()) != null) {
            value = pairGX.getFirst().intValue();
        } else {
            value = FirstLevelTab.Unknown.getValue();
            if (interfaceC271390Ada == null) {
                return null;
            }
        }
        return interfaceC271390Ada.Tj(value);
    }

    public static final int LJFF(ModeType modeType) {
        if (modeType == ModeType.VIDEO_CHORUS) {
            return 2;
        }
        if (modeType == ModeType.MUSIC_EFFECT) {
            return 7;
        }
        KtvContext.L1.getClass();
        InterfaceC649050PRc value = C0PWP.LJI().tl1().getValue();
        if (value == null) {
            return 2;
        }
        return value.LJIIIZ();
    }

    public static final boolean LJIILIIL(C270860Acj c270860Acj) {
        InterfaceC269870Ab8 interfaceC269870Ab8;
        InterfaceC269870Ab8 interfaceC269870Ab82;
        InterfaceC269870Ab8 interfaceC269870Ab83;
        if (C270760AcZ.LJIIIIZZ()) {
            int i = KtvOrderSongThemeManager.LIZ;
            InterfaceC269870Ab8 interfaceC269870Ab84 = C269880Ab9.LIZ;
            if ((interfaceC269870Ab84 == null || !interfaceC269870Ab84.LIZJ()) && (interfaceC269870Ab8 = C269880Ab9.LIZ) != null && interfaceC269870Ab8.LJII() && (((interfaceC269870Ab82 = C269880Ab9.LIZ) == null || !interfaceC269870Ab82.LIZJ()) && (interfaceC269870Ab83 = C269880Ab9.LIZ) != null && interfaceC269870Ab83.LJIIJJI() && (c270860Acj == null || c270860Acj.LJ != PlaylistTabType.TAB_TYPE_DRESS_LIST.getValue()))) {
                return true;
            }
        }
        return false;
    }

    public static final Integer LJ(InterfaceC655010Pfs interfaceC655010Pfs) {
        InterfaceC1162704Zy<List<MusicPanel>> interfaceC1162704ZyAl1;
        List<MusicPanel> value;
        int size;
        C0PS0 c0ps0Ij1;
        C307620Buv.f.getClass();
        if (!C269530Aaa.LIZLLL()) {
            if (interfaceC655010Pfs != null && (c0ps0Ij1 = interfaceC655010Pfs.ij1()) != null) {
                size = ((ArrayList) c0ps0Ij1.dl1()).size();
            } else {
                size = 0;
            }
            return Integer.valueOf(size);
        }
        C307620Buv c307620BuvLIZIZ = C269530Aaa.LIZIZ();
        if (c307620BuvLIZIZ != null && (interfaceC1162704ZyAl1 = c307620BuvLIZIZ.al1()) != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
            return Integer.valueOf(value.size());
        }
        return null;
    }

    public static final String LIZLLL(MusicPanel musicPanel) {
        String fromRequestType;
        String str;
        String str2;
        Long lValueOf;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtEl1;
        KtvMusic music;
        Map<String, String> map;
        Map<String, String> map2;
        if (musicPanel == null || (fromRequestType = musicPanel.getFromRequestType()) == null) {
            fromRequestType = "";
        }
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        Long value = null;
        if ((filter instanceof IMiddlewarePageFilter) && filter != null && (map2 = filter.getMap()) != null) {
            str = map2.get("enter_from_merge");
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "single_song")) {
            ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            if ((filter2 instanceof IMiddlewarePageFilter) && filter2 != null && (map = filter2.getMap()) != null) {
                str2 = map.get("enter_method");
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str2, "song")) {
                if (musicPanel != null && (music = musicPanel.getMusic()) != null) {
                    lValueOf = Long.valueOf(music.LJIILIIL());
                } else {
                    lValueOf = null;
                }
                C650040PUx.o.getClass();
                C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
                if (c650040PUxLIZ != null && (interfaceC1162204ZtEl1 = c650040PUxLIZ.el1()) != null) {
                    value = interfaceC1162204ZtEl1.getValue();
                }
                if (Intrinsics.areEqual(lValueOf, value)) {
                    return "from_detail_pop_music";
                }
                return fromRequestType;
            }
            return fromRequestType;
        }
        return fromRequestType;
    }

    public static final boolean LJIIIZ(InterfaceC271390Ada interfaceC271390Ada, FirstLevelTab currentFirstLevelTab) {
        Pair<Integer, UpdateTabType> pairGX;
        Intrinsics.checkNotNullParameter(currentFirstLevelTab, "currentFirstLevelTab");
        if (interfaceC271390Ada == null || (pairGX = interfaceC271390Ada.GX()) == null || pairGX.getFirst().intValue() != currentFirstLevelTab.getValue()) {
            return false;
        }
        return true;
    }

    public static final void LIZIZ(Context context, CloseOrderSongDialogSource source) {
        DialogFragment dialogFragment;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dismissOrderSongDialog ;; source == ");
        sb.append(source.getValue());
        ALogger.i("KSongOrderSongDialog", StringBuilderCache.release(sb));
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
        Fragment fragmentFindFragmentByTag = null;
        if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null) {
            fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("KSongOrderSongDialog");
        }
        if ((fragmentFindFragmentByTag instanceof KSongOrderSongDialog) && (dialogFragment = (DialogFragment) fragmentFindFragmentByTag) != null) {
            dialogFragment.dismissAllowingStateLoss();
        }
    }

    public static final void LJIIIIZZ(Context context, CloseOrderSongDialogSource source) {
        KSongOrderSongDialog kSongOrderSongDialog;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideOrderSongDialog ;; source == ");
        sb.append(source.getValue());
        ALogger.i("KSongOrderSongDialog", StringBuilderCache.release(sb));
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
        Fragment fragmentFindFragmentByTag = null;
        if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null) {
            fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("KSongOrderSongDialog");
        }
        if ((fragmentFindFragmentByTag instanceof KSongOrderSongDialog) && (kSongOrderSongDialog = (KSongOrderSongDialog) fragmentFindFragmentByTag) != null) {
            kSongOrderSongDialog.hideDialog();
        }
    }

    public static final void LJI(C270860Acj c270860Acj, ConstraintLayout constraintLayout, TextView textView, ModeType modeType) {
        int size;
        List<MusicPanel> list;
        if (modeType != ModeType.MUSIC_EFFECT && modeType != ModeType.VIDEO_CHORUS) {
            if (LJIILIIL(c270860Acj)) {
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(0);
                }
                if (c270860Acj != null && (list = c270860Acj.LJFF) != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                if (LJIILIIL(c270860Acj)) {
                    if (size > 0) {
                        if (constraintLayout != null) {
                            constraintLayout.setVisibility(0);
                        }
                        if (textView != null) {
                            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119ea6, Integer.valueOf(size)));
                            return;
                        }
                        return;
                    }
                    if (constraintLayout == null) {
                        return;
                    }
                    constraintLayout.setVisibility(8);
                    return;
                }
                return;
            }
            if (constraintLayout == null) {
                return;
            }
            constraintLayout.setVisibility(8);
            return;
        }
        if (constraintLayout == null) {
            return;
        }
        constraintLayout.setVisibility(8);
    }

    public static final void LJII(InterfaceC271390Ada interfaceC271390Ada, Long l, String tabName, FirstLevelTab firstLevelTab) {
        List<C270860Acj> listZi1;
        Object next;
        boolean z;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(firstLevelTab, "firstLevelTab");
        String str = null;
        if (interfaceC271390Ada != null && (listZi1 = interfaceC271390Ada.Zi1(firstLevelTab.getValue())) != null) {
            Iterator<T> it = listZi1.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C270860Acj) next).LIZ, tabName)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C270860Acj c270860Acj = (C270860Acj) next;
            if (c270860Acj != null) {
                C270860Acj c270860AcjTj = interfaceC271390Ada.Tj(firstLevelTab.getValue());
                if (c270860AcjTj != null) {
                    str = c270860AcjTj.LIZ;
                }
                if (!Intrinsics.areEqual(str, tabName) && l != null && l.longValue() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (c270860Acj.LJIIL != z) {
                    c270860Acj.LJIIL = z;
                    if (1 != 0 && interfaceC271390Ada != null) {
                        interfaceC271390Ada.JL(c270860Acj);
                    }
                }
            }
        }
    }

    public static final void LJIIJ(MusicPanel musicPanel, View view, View view2, View view3, Context context) {
        if (musicPanel != null && view != null && context != null && view3 != null && view3.getVisibility() == 0) {
            if (view2 == null) {
                view2 = view3;
            }
            C658960PmF.LIZ(musicPanel, view, view2, context, AFLambdaS301S0000000_5.get$arr$(1141));
        }
    }

    public static final void LJIIJJI(MusicPanel musicPanel, View view, View view2, View view3, Context context) {
        if (musicPanel != null && view != null && context != null && view3 != null && view3.getVisibility() == 0) {
            if (view2 == null) {
                view2 = view3;
            }
            C658960PmF.LIZ(musicPanel, view, view2, context, AFLambdaS301S0000000_5.get$arr$(1142));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0041 A[PHI: r5
      0x0041: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String), (r5v5 java.lang.String), (r5v4 java.lang.String) binds: [B:6:0x0022, B:8:0x002a, B:71:0x0186, B:12:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x018a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIL(java.lang.String r8, int r9, java.lang.String r10, java.lang.String r11, com.bytedance.android.livesdkapi.model.ModeType r12) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt.LJIIL(java.lang.String, int, java.lang.String, java.lang.String, com.bytedance.android.livesdkapi.model.ModeType):void");
    }

    public static void LJIILJJIL(ModeType modeType, InterfaceC271390Ada interfaceC271390Ada, FirstLevelTab firstLevelTab, String str, boolean z, String str2, int i) {
        String defaultLabelName = str2;
        boolean z2 = z;
        String str3 = null;
        if ((i & 8) == 0) {
            str3 = str;
        }
        if ((i & 16) != 0) {
            z2 = false;
        }
        if ((i & 32) != 0) {
            defaultLabelName = "";
        }
        Intrinsics.checkNotNullParameter(firstLevelTab, "firstLevelTab");
        Intrinsics.checkNotNullParameter(defaultLabelName, "defaultLabelName");
        if ((firstLevelTab.getValue() == FirstLevelTab.OrderSongTab.getValue() || firstLevelTab.getValue() == FirstLevelTab.MySongTab.getValue()) && interfaceC271390Ada != null) {
            List<C270860Acj> listZi1 = interfaceC271390Ada.Zi1(firstLevelTab.getValue());
            if ((listZi1 == null || listZi1.isEmpty() || z2) && interfaceC271390Ada != null) {
                interfaceC271390Ada.Vt(C309490Bxw.LIZJ().getRoomId(), firstLevelTab.getValue(), defaultLabelName, LJFF(modeType), 0L, 0L, z2, str3, (KSongOrderSongUtilKt$syncSecondLevelTabListIfNeed$1) new Function1<Boolean, Unit>() { // from class: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt$syncSecondLevelTabListIfNeed$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        boolean zBooleanValue = bool.booleanValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("requestCallback = ");
                        sb.append(zBooleanValue);
                        ALogger.i("KtvModeOrderSongUtil", StringBuilderCache.release(sb));
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }
}
