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
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.MemberSchema;
import com.ss.android.ugc.aweme.live.goodsshelves.topbar.creator.LynxTopBarCreator;
import com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesContentFragment;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08de, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2204708de {
    public final LynxTopBarCreator LIZ;
    public final C2204608dd LIZIZ;
    public final C08Y6 LIZJ;
    public final C08Y4 LIZLLL;
    public boolean LJ;
    public final List<? extends AbstractC2341881Gf1<? extends FrameLayout>> LJFF;
    public C08Y7 LJI;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.08Y4] */
    public C2204708de(C1GS9 c1gs9, final String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LynxTopBarCreator lynxTopBarCreator = new LynxTopBarCreator(c1gs9, uniqueKey);
        this.LIZ = lynxTopBarCreator;
        C2204608dd c2204608dd = new C2204608dd(c1gs9);
        this.LIZIZ = c2204608dd;
        C08Y6 c08y6 = new C08Y6(c1gs9);
        this.LIZJ = c08y6;
        ?? r2 = new AbstractC2341881Gf1<C2159908Rm>(uniqueKey) { // from class: X.08Y4
            @Override // X.AbstractC2341881Gf1
            public final boolean LIZIZ(LiveGoodsShelvesResponse liveGoodsShelvesResponse) {
                Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
                return true;
            }

            @Override // X.AbstractC2341881Gf1
            public final C08Y7 LIZLLL() {
                C2159908Rm c2159908Rm = (C2159908Rm) this.LIZ;
                if (c2159908Rm != null) {
                    return c2159908Rm.getLiveLifeTopbarShowInfo();
                }
                return null;
            }

            {
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            }

            @Override // X.AbstractC2341881Gf1
            public final View LIZJ(Context context, LiveGoodsShelvesResponse liveGoodsShelvesResponse) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
                return new C2159908Rm(context);
            }

            @Override // X.AbstractC2341881Gf1
            public final void LIZ(LiveGoodsShelvesResponse liveGoodsShelvesResponse, String anchorId, Fragment fragment, int i, LiveGoodsShelvesViewModel liveGoodsShelvesViewModel) {
                int i2;
                Object obj;
                ViewGroup.LayoutParams layoutParams;
                GoodsShelvesContentFragment goodsShelvesContentFragment;
                int i3;
                Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
                Intrinsics.checkNotNullParameter(anchorId, "anchorId");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                C2159908Rm c2159908Rm = (C2159908Rm) this.LIZ;
                if (c2159908Rm != null) {
                    C08Y7 c08y7 = new C08Y7();
                    c08y7.LIZIZ = true;
                    c2159908Rm.setLiveLifeTopbarShowInfo(c08y7);
                    Boolean hide_consult_btn = liveGoodsShelvesResponse.getHide_consult_btn();
                    C08Y7 c08y72 = c2159908Rm.f;
                    if (c08y72 != null) {
                        c08y72.LIZLLL = !Intrinsics.areEqual(hide_consult_btn, Boolean.TRUE);
                    }
                    LinearLayout linearLayout = c2159908Rm.c;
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
                        LinearLayout linearLayout2 = c2159908Rm.e;
                        if (linearLayout2 != null) {
                            if (member_schema.getShow_member_entrance()) {
                                i4 = 0;
                            }
                            linearLayout2.setVisibility(i4);
                        }
                        LinearLayout linearLayout3 = c2159908Rm.d;
                        if (linearLayout3 != null) {
                            layoutParams = linearLayout3.getLayoutParams();
                        } else {
                            layoutParams = null;
                        }
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        if (member_schema.getShow_member_entrance()) {
                            marginLayoutParams.setMarginEnd(UnitUtils.dp2px(12.0d));
                        } else {
                            marginLayoutParams.setMarginEnd(UnitUtils.dp2px(16.0d));
                        }
                        LinearLayout linearLayout4 = c2159908Rm.e;
                        if (linearLayout4 != null && linearLayout4.getVisibility() == 0) {
                            C08Y7 c08y73 = c2159908Rm.f;
                            if (c08y73 != null) {
                                c08y73.LJ = true;
                            }
                            if (i2 == 0) {
                                C2340401Gcd.LIZ("life_member_entrance_show", MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "livebroadcasting"), TuplesKt.to("entrance_type", "icon")), true);
                            }
                            LinearLayout linearLayout5 = c2159908Rm.e;
                            if (linearLayout5 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout5, new ACListenerS18S0200000_4(c2159908Rm, member_schema, 211));
                            }
                        }
                    }
                    Map<String, Object> lynx_topbar_data = liveGoodsShelvesResponse.getLynx_topbar_data();
                    C08Y7 c08y74 = c2159908Rm.f;
                    if (c08y74 != null) {
                        c08y74.LIZJ = true;
                    }
                    if (lynx_topbar_data != null && (obj = lynx_topbar_data.get("order_center_url")) != null) {
                        string = obj.toString();
                    }
                    LinearLayout linearLayout6 = c2159908Rm.d;
                    if (linearLayout6 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout6, new ACListenerS31S1100000_4(c2159908Rm, string, 7));
                    }
                    c2159908Rm.setAnchorId(anchorId);
                }
            }
        };
        this.LIZLLL = r2;
        this.LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC2341881Gf1[]{lynxTopBarCreator, c2204608dd, c08y6, r2});
    }
}
