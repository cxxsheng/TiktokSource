package X;

import Y.AObjectS65S0200000_3;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.castscreen.views.bytecast.LiveCastControlLayout;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.common.AnchorPauseTipsView;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_ADJUST_FULL_DISPLAY;
import com.bytedance.android.livesdk.landscape.ILandscapeSpiltManager;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.preinflate.LiveNitaViewInfo;
import com.bytedance.android.livesdk.utils.LiveInflateUtil;
import com.bytedance.android.livesdk.utils.landscape.LandscapePublicScreenUtils;
import com.bytedance.android.livesdk.widget.GestureDetectLayout;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.061W, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C061W extends AbstractC1569505yU implements InterfaceC1558805wl {
    public Map<LayerType, ViewGroup> b;
    public View c;
    public View d;
    public C06OO e;
    public int f;
    public int g;
    public C061Z h;
    public C1593530rSe i;
    public Disposable j;

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC1558805wl
    public final C06OO O50() {
        return this.e;
    }

    @Override // X.InterfaceC1558805wl
    public final View getRootView() {
        return this.c;
    }

    @Override // X.InterfaceC1558805wl
    public final View jf0() {
        return this.d;
    }

    @Override // X.InterfaceC1558805wl
    public final C1593530rSe ua1() {
        return this.i;
    }

    @Override // X.InterfaceC1558805wl
    public final View Ac0() {
        View view = this.c;
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x0e);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final TextView Ag0() {
        View view = this.c;
        if (view != null) {
            return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ipf);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final View At0() {
        View view = this.c;
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o32);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final ViewGroup BP() {
        Map<LayerType, ViewGroup> map = this.b;
        if (map != null) {
            return map.get(C15821061g.LJ);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final View Cs0() {
        View view = this.c;
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4n5_res_0x7f0ac6e0);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final View Cz0() {
        View view = this.c;
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vce);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final View Gm0() {
        View view = this.c;
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n9b);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final View IF() {
        View view = this.c;
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e9w);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final FrameLayout Iy0() {
        View view = this.c;
        if (view != null) {
            return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ca3);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final HSImageView PD0() {
        View view = this.c;
        if (view != null) {
            return (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bw1);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final View Qa1() {
        View view = this.c;
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wm);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final ViewGroup Sz() {
        Map<LayerType, ViewGroup> map = this.b;
        if (map != null) {
            return map.get(C15821061g.LIZLLL);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final View Ua1() {
        View view = this.c;
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oze);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final View WY0() {
        View view = this.c;
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b5m);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final GestureDetectLayout XS() {
        View view = this.c;
        if (view != null) {
            return (GestureDetectLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s32);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final ViewGroup XU() {
        Map<LayerType, ViewGroup> map = this.b;
        if (map != null) {
            return map.get(C15821061g.LIZJ);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final View Xe0() {
        View view = this.c;
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tfa);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final ViewGroup Za1() {
        Map<LayerType, ViewGroup> map = this.b;
        if (map != null) {
            return map.get(C15821061g.LIZIZ);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final View Ze1() {
        View view = this.c;
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jnz);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final View ap() {
        View view = this.c;
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nzi);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final LiveCastControlLayout bg0() {
        View view = this.d;
        if (view != null) {
            return (LiveCastControlLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c7p);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final View bm0() {
        View view = this.c;
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4j1_res_0x7f0ac63c);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final TextView eS() {
        View view = this.c;
        if (view != null) {
            return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.amd);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final View fm0() {
        View view = this.c;
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r_w_res_0x7f0a78ea);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final View j01() {
        View view = this.c;
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a8m);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final int jv0() {
        View view = this.c;
        if (view != null) {
            return view.getHeight();
        }
        return 0;
    }

    @Override // X.InterfaceC1558805wl
    public final View ks0() {
        View view = this.c;
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4n4_res_0x7f0ac6df);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final AnchorPauseTipsView lr0() {
        View view = this.c;
        if (view != null) {
            return (AnchorPauseTipsView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.am2);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final View m01() {
        View view = this.c;
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ipe);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final LottieAnimationView sG() {
        View view = this.d;
        if (view != null) {
            return (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._42q_res_0x7f0ac92d);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final View tK0() {
        View view = this.c;
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.knm);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final LinearLayout un0() {
        View view = this.d;
        if (view != null) {
            return (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._42r_res_0x7f0ac92e);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final ViewGroup uq() {
        View view = this.c;
        if (view != null) {
            return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ami);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final View yg1() {
        View view = this.c;
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s0e);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final View yw0() {
        View view = this.c;
        if (view != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qs__res_0x7f0a6f60);
        }
        return null;
    }

    @Override // X.InterfaceC1558805wl
    public final int Hb0() {
        int height;
        int i;
        View view = this.c;
        if (view != null) {
            height = view.getHeight();
        } else {
            height = 0;
        }
        int i2 = this.f;
        if (i2 > 0) {
            i = i2;
        } else {
            i = height;
        }
        if (i2 != height && height > C1621630sBy.LIZJ(200.0f)) {
            this.f = height;
        } else {
            height = i;
        }
        if (height <= 0) {
            int screenHeight = UIUtils.getScreenHeight(LIZLLL().LIZ.getContext());
            ALogger.w("AbsInteractionFragment.adjustTextMessage", "failed to obtain iaHeight");
            return screenHeight;
        }
        return height;
    }

    @Override // X.AbstractC1569505yU
    public final void LJIIIIZZ() {
        int iHashCode;
        RoomContext roomContextLIZLLL;
        InterfaceC1162704Zy<ILandscapeSpiltManager> interfaceC1162704ZyLo1;
        View view;
        ViewTreeObserver viewTreeObserver;
        C061Z c061z = this.h;
        if (c061z != null && (view = this.c) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, c061z);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DisposeRoomContext this=");
        sb.append(hashCode());
        sb.append(" context=");
        C1593530rSe c1593530rSe = this.i;
        if (c1593530rSe != null) {
            iHashCode = c1593530rSe.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        ALogger.i("LiveRoomLayoutManager", StringBuilderCache.release(sb));
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        this.j = null;
        this.i = null;
        this.c = null;
        this.d = null;
        if (this.e != null && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (interfaceC1162704ZyLo1 = roomContextLIZLLL.lo1()) != null) {
            interfaceC1162704ZyLo1.setValue(null);
        }
        this.e = null;
        Map<LayerType, ViewGroup> map = this.b;
        if (map != null) {
            ((LinkedHashMap) map).clear();
        }
        this.b = null;
        C1567305y8 c1567305y8 = LIZLLL().LJFF;
        if (c1567305y8 != null) {
            C1572805z1.LJIILL(c1567305y8, InterfaceC1558805wl.class);
        }
    }

    /* JADX WARN: Type inference failed for: r0v40, types: [X.061Z] */
    @Override // X.AbstractC1569505yU
    public final void LJ() {
        Pair pairLIZ;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewTreeObserver viewTreeObserver;
        int iHashCode;
        if (C1525805rR.LIZ && C1525805rR.LIZJ) {
            Object objLookup = C2273021DrF.b.lookup(C1525805rR.LIZLLL, Pair.class, AFLambdaS299S0000000_3.get$arr$(178));
            Intrinsics.checkNotNull(objLookup, "null cannot be cast to non-null type kotlin.Pair<com.bytedance.android.livesdk.chatroom.InteractionWidgetsPosContext, io.reactivex.disposables.Disposable>");
            pairLIZ = (Pair) objLookup;
        } else {
            pairLIZ = C183P.LIZ(AFLambdaS299S0000000_3.get$arr$(179));
        }
        this.i = (C1593530rSe) pairLIZ.getFirst();
        this.j = (Disposable) pairLIZ.getSecond();
        C1593530rSe c1593530rSe = this.i;
        if (c1593530rSe != null) {
            C183Q.LIZ(C1593530rSe.class, c1593530rSe);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CreateRoomContext this=");
            sb.append(hashCode());
            sb.append(" context=");
            C1593530rSe c1593530rSe2 = this.i;
            if (c1593530rSe2 != null) {
                iHashCode = c1593530rSe2.hashCode();
            } else {
                iHashCode = 0;
            }
            sb.append(iHashCode);
            ALogger.i("LiveRoomLayoutManager", StringBuilderCache.release(sb));
        }
        if ((!LIZLLL().LIZIZ) && LIVE_ENABLE_ADJUST_FULL_DISPLAY.INSTANCE.getValue().booleanValue()) {
            this.g = ScreenUtils.getRealNavigationBarHeight(LIZLLL().LIZ.getContext());
            if (this.h == null) {
                this.h = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.061Z
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        Context context = this.a.LIZLLL().LIZ.getContext();
                        DataCenter dataCenterLIZIZ = this.a.LIZLLL().LIZIZ();
                        if (context == null) {
                            return;
                        }
                        int realNavigationBarHeight = ScreenUtils.getRealNavigationBarHeight(context);
                        Object obj = dataCenterLIZIZ.get("data_link_state", (String) 0);
                        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                        int iIntValue = ((Number) obj).intValue();
                        C061W c061w = this.a;
                        if (realNavigationBarHeight != c061w.g && iIntValue == 0) {
                            c061w.g = realNavigationBarHeight;
                            C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(dataCenterLIZIZ.hashCode()));
                            if (c1631206KdLIZ != null) {
                                c1631206KdLIZ.LIZIZ(new C15831061q());
                            }
                        }
                    }
                };
            }
            View view2 = this.c;
            if (view2 != null && (viewTreeObserver = view2.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.h);
            }
        }
        if (LIZLLL().LIZIZ && (!LIZLLL().LIZJ) && !C15825061k.LIZ.getValue().booleanValue() && (roomSpecificSceneTypeInfo = LIZLLL().LIZJ().sceneTypeInfo) != null && roomSpecificSceneTypeInfo.isCommentaryRoom() && (view = this.d) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c7u)) != null) {
            new C15836061v(LIZLLL().LIZIZ()).a.observe(LIZLLL().LIZ, new AObjectS65S0200000_3(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 9));
        }
    }

    @Override // X.AbstractC1569505yU
    public final void LJFF(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        if (PadConfigUtils.LIZJ()) {
            this.f = 0;
        }
    }

    @Override // X.InterfaceC1558805wl
    public final void R11(C1638706Na c1638706Na) {
        ViewGroup viewGroup;
        if (c1638706Na != null && (viewGroup = (ViewGroup) this.c) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c1638706Na);
        }
    }

    @Override // X.InterfaceC1558805wl
    public final void rN0(C1638706Na c1638706Na) {
        ViewGroup viewGroup = (ViewGroup) this.c;
        if (viewGroup != null) {
            viewGroup.addView(c1638706Na);
        }
    }

    public final View LJIIZILJ(ViewGroup viewGroup) throws InterruptedException {
        Context contextRequireContext = LIZLLL().LIZ.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Intrinsics.checkNotNull(viewGroup);
        View viewLIZJ = AnonymousClass0798.LIZJ(contextRequireContext, viewGroup);
        this.c = viewLIZJ;
        this.d = viewLIZJ;
        return viewLIZJ;
    }

    @Override // X.InterfaceC1558805wl
    public final void XE0(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        View view = this.c;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pj1)) != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        }
    }

    @Override // X.InterfaceC1558805wl
    public final ViewGroup pa0(LayerType layerType) {
        Intrinsics.checkNotNullParameter(layerType, "layerType");
        Map<LayerType, ViewGroup> map = this.b;
        if (map != null) {
            return map.get(layerType);
        }
        return null;
    }

    @Override // X.AbstractC1569505yU
    public final void LJIILL(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        View view2 = this.c;
        if (view2 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (!LIZLLL().LIZIZ) {
                linkedHashMap.put(C15821061g.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._5gi_res_0x7f0acc00));
                linkedHashMap.put(C15821061g.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.irx));
                linkedHashMap.put(C15821061g.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jfr));
                linkedHashMap.put(C15821061g.LIZLLL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.l34));
                linkedHashMap.put(C15821061g.LJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.o7d));
                linkedHashMap.put(C15821061g.LJFF, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.i_z_res_0x7f0a3fcb));
                linkedHashMap.put(C15821061g.LJI, view2);
            } else {
                linkedHashMap.put(C15821061g.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.e4s));
                linkedHashMap.put(C15821061g.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.fs4));
                linkedHashMap.put(C15821061g.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jfr));
                linkedHashMap.put(C15821061g.LIZLLL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.l34));
                linkedHashMap.put(C15821061g.LJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.o7d));
                linkedHashMap.put(C15821061g.LJFF, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.i_z_res_0x7f0a3fcb));
                linkedHashMap.put(C15821061g.LJI, view2);
            }
            this.b = linkedHashMap;
        }
        if (C15822061h.LIZ.getValue().booleanValue() && LIZLLL().LIZIZ && (!LIZLLL().LIZJ)) {
            ViewGroup viewGroupXU = XU();
            if (viewGroupXU != null) {
                viewGroupXU.setClipChildren(false);
            }
            ViewGroup viewGroupBP = BP();
            if (viewGroupBP != null) {
                viewGroupBP.setClipChildren(false);
            }
        }
        C1567305y8 c1567305y8 = LIZLLL().LJFF;
        if (c1567305y8 != null) {
            C1572805z1.LJIILJJIL(c1567305y8, InterfaceC1558805wl.class, this);
        }
    }

    public final View LJIILLIIL(LayoutInflater inflater, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (!LIZLLL().LIZIZ) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(LIZLLL().LIZ.getContext()), R.layout.__res_0x7f0d3bb0, viewGroup, false);
            this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        if (LIZLLL().LIZIZ && LIZLLL().LIZJ) {
            return LJIIZILJ(viewGroup);
        }
        if (LIZLLL().LIZIZ && (!LIZLLL().LIZJ)) {
            C076D.LIZIZ("landscape_interaction_show", LIZLLL().LIZIZ(), LIZLLL().LIZJ(), null);
            if (LandscapePublicScreenUtils.isSpiltMode(false, LIZLLL().LIZJ())) {
                C1633706Lc.LIZIZ("create view: [AudienceSplitLandscape]");
                LiveNitaViewInfo liveNitaViewInfo = LiveNitaViewInfo.TTLIVE_FRAGMENT_LANDSCAPE_INTERACTION;
                FragmentActivity activity = LIZLLL().LIZ.getActivity();
                Intrinsics.checkNotNull(activity);
                View viewLIZIZ = LiveInflateUtil.LIZIZ("AudienceLandscapeInteractionFragment", liveNitaViewInfo, activity, viewGroup);
                C06OO c06oo = new C06OO(viewLIZIZ);
                c06oo.LJFF();
                View view = c06oo.LIZIZ;
                this.c = view;
                this.d = viewLIZIZ;
                this.e = c06oo;
                return view;
            }
            C1633706Lc.LIZIZ("create view: [AudienceNormalLandscape]");
            LiveNitaViewInfo liveNitaViewInfo2 = LiveNitaViewInfo.TTLIVE_FRAGMENT_LANDSCAPE_INTERACTION;
            FragmentActivity activity2 = LIZLLL().LIZ.getActivity();
            Intrinsics.checkNotNull(activity2);
            View viewLIZIZ2 = LiveInflateUtil.LIZIZ("AudienceLandscapeInteractionFragment", liveNitaViewInfo2, activity2, viewGroup);
            this.c = viewLIZIZ2;
            this.d = viewLIZIZ2;
            return viewLIZIZ2;
        }
        C1633706Lc.LIZIZ("create view: [AudiencePortrait]");
        return LJIIZILJ(viewGroup);
    }
}
