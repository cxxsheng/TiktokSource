package X;

import Y.ACListenerS18S0200000_4;
import Y.ACListenerS31S1100000_4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.bytedance.locallife.live.goodsshelves.bean.MemberSchema;
import com.bytedance.locallife.live.goodsshelves.topbar.creator.LynxTopBarCreator;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesContentFragment;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08iT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2234608iT {
    public final LynxTopBarCreator LIZ;
    public final C2234508iS LIZIZ;
    public final C08YC LIZJ;
    public final C08Y9 LIZLLL;
    public boolean LJ;
    public final List<? extends AbstractC2341871Gf0<? extends FrameLayout>> LJFF;
    public C08YD LJI;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.08Y9] */
    public C2234608iT(C1GSS c1gss, final String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LynxTopBarCreator lynxTopBarCreator = new LynxTopBarCreator(c1gss, uniqueKey);
        this.LIZ = lynxTopBarCreator;
        C2234508iS c2234508iS = new C2234508iS(c1gss);
        this.LIZIZ = c2234508iS;
        C08YC c08yc = new C08YC(c1gss);
        this.LIZJ = c08yc;
        ?? r2 = new AbstractC2341871Gf0<C2160008Rn>(uniqueKey) { // from class: X.08Y9
            @Override // X.AbstractC2341871Gf0
            public final boolean LIZIZ(LiveGoodsShelvesResponse liveGoodsShelvesResponse) {
                Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
                return true;
            }

            @Override // X.AbstractC2341871Gf0
            public final C08YD LIZLLL() {
                C2160008Rn c2160008Rn = (C2160008Rn) this.LIZ;
                if (c2160008Rn != null) {
                    return c2160008Rn.getLiveLifeTopbarShowInfo();
                }
                return null;
            }

            {
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            }

            @Override // X.AbstractC2341871Gf0
            public final View LIZJ(Context context, LiveGoodsShelvesResponse liveGoodsShelvesResponse) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
                return new C2160008Rn(context);
            }

            @Override // X.AbstractC2341871Gf0
            public final void LIZ(LiveGoodsShelvesResponse liveGoodsShelvesResponse, String anchorId, Fragment fragment, int i, LiveGoodsShelvesViewModel liveGoodsShelvesViewModel) {
                int i2;
                Object obj;
                ViewGroup.LayoutParams layoutParams;
                GoodsShelvesContentFragment goodsShelvesContentFragment;
                int i3;
                Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
                Intrinsics.checkNotNullParameter(anchorId, "anchorId");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                C2160008Rn c2160008Rn = (C2160008Rn) this.LIZ;
                if (c2160008Rn != null) {
                    C08YD c08yd = new C08YD();
                    c08yd.LIZIZ = true;
                    c2160008Rn.setLiveLifeTopbarShowInfo(c08yd);
                    Boolean hide_consult_btn = liveGoodsShelvesResponse.getHide_consult_btn();
                    C08YD c08yd2 = c2160008Rn.f;
                    if (c08yd2 != null) {
                        c08yd2.LIZLLL = !Intrinsics.areEqual(hide_consult_btn, Boolean.TRUE);
                    }
                    LinearLayout linearLayout = c2160008Rn.c;
                    int i4 = 8;
                    if (linearLayout != null) {
                        if (Intrinsics.areEqual(hide_consult_btn, Boolean.TRUE)) {
                            i3 = 8;
                        } else {
                            i3 = 0;
                        }
                        linearLayout.setVisibility(i3);
                    }
                    MemberSchema member_schema = liveGoodsShelvesResponse.getMember_schema();
                    String string = null;
                    if ((fragment instanceof GoodsShelvesContentFragment) && (goodsShelvesContentFragment = (GoodsShelvesContentFragment) fragment) != null) {
                        i2 = goodsShelvesContentFragment.y;
                    } else {
                        i2 = 0;
                    }
                    if (member_schema != null) {
                        LinearLayout linearLayout2 = c2160008Rn.e;
                        if (linearLayout2 != null) {
                            if (member_schema.getShow_member_entrance()) {
                                i4 = 0;
                            }
                            linearLayout2.setVisibility(i4);
                        }
                        LinearLayout linearLayout3 = c2160008Rn.d;
                        if (linearLayout3 != null) {
                            layoutParams = linearLayout3.getLayoutParams();
                        } else {
                            layoutParams = null;
                        }
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        if (member_schema.getShow_member_entrance()) {
                            marginLayoutParams.setMarginEnd(C2321321Fmx.LIZJ(12));
                        } else {
                            marginLayoutParams.setMarginEnd(C2321321Fmx.LIZJ(16));
                        }
                        LinearLayout linearLayout4 = c2160008Rn.e;
                        if (linearLayout4 != null && linearLayout4.getVisibility() == 0) {
                            C08YD c08yd3 = c2160008Rn.f;
                            if (c08yd3 != null) {
                                c08yd3.LJ = true;
                            }
                            if (i2 == 0) {
                                C2340411Gce.LIZ("life_member_entrance_show", MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "livebroadcasting"), TuplesKt.to("entrance_type", "icon")), true);
                            }
                            LinearLayout linearLayout5 = c2160008Rn.e;
                            if (linearLayout5 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout5, new ACListenerS18S0200000_4(c2160008Rn, member_schema, 64));
                            }
                        }
                    }
                    Map<String, Object> lynx_topbar_data = liveGoodsShelvesResponse.getLynx_topbar_data();
                    C08YD c08yd4 = c2160008Rn.f;
                    if (c08yd4 != null) {
                        c08yd4.LIZJ = true;
                    }
                    if (lynx_topbar_data != null && (obj = lynx_topbar_data.get("order_center_url")) != null) {
                        string = obj.toString();
                    }
                    LinearLayout linearLayout6 = c2160008Rn.d;
                    if (linearLayout6 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout6, new ACListenerS31S1100000_4(c2160008Rn, string, 2));
                    }
                    c2160008Rn.setAnchorId(anchorId);
                }
            }
        };
        this.LIZLLL = r2;
        this.LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC2341871Gf0[]{lynxTopBarCreator, c2234508iS, c08yc, r2});
    }
}
