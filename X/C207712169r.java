package X;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.poi.anchor.common.ui.MinorTag;
import com.ss.android.ugc.aweme.poi.anchor.goods.GoodsAnchor;
import com.ss.android.ugc.aweme.poi.anchor.utils.PoiAnchorLargeFontUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.169r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207712169r implements InterfaceC20772416Ad {
    public final View a;
    public final C207710169p b;
    public final C168T c;
    public final C16AK d;
    public final C168V e;
    public final LinearLayout f;
    public final RemoteImageView g;
    public final DmtTextView h;
    public final DmtTextView i;
    public final DmtTextView j;
    public final LinearLayout k;

    @Override // X.AnonymousClass1689
    public final void reset() {
        LIZ();
        this.j.setVisibility(8);
        this.k.setVisibility(8);
    }

    @Override // X.AnonymousClass1689
    public final void LIZIZ(AnonymousClass1688 anonymousClass1688) {
        boolean z;
        boolean z2;
        String strRelease;
        Resources resources;
        int i;
        boolean z3;
        boolean z4;
        C16A5 state = (C16A5) anonymousClass1688;
        Intrinsics.checkNotNullParameter(state, "state");
        if (!C16B0.LJFF(this.c.LIZLLL) && !C16B0.LJ(this.c.LIZLLL)) {
            z = false;
        } else {
            z = true;
        }
        QUIModuleBusinessScene qUIModuleBusinessScene = this.b.a;
        QUIModuleBusinessScene qUIModuleBusinessScene2 = QUIModuleBusinessScene.FEED_LAYER_MASK;
        if (qUIModuleBusinessScene == qUIModuleBusinessScene2) {
            z2 = true;
        } else {
            z2 = false;
        }
        C16AK c16ak = this.d;
        if (c16ak instanceof C16AL) {
            c16ak.i = z;
            c16ak.k = z2;
            if (qUIModuleBusinessScene == QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
                z4 = true;
            } else {
                z4 = false;
            }
            c16ak.j = z4;
        }
        if (z) {
            c16ak.LIZIZ(C16AJ.LIZ(state.LIZ, C20772216Ab.LJ, 47));
        } else if (z2) {
            c16ak.LIZIZ(C16AJ.LIZ(state.LIZ, C16AZ.LJ, 47));
        } else {
            c16ak.LIZIZ(state.LIZ);
        }
        C16AK c16ak2 = this.d;
        if (c16ak2 instanceof C16AL) {
            if (state.LIZLLL && !TextUtils.isEmpty(state.LIZJ) && !z) {
                z3 = true;
            } else {
                z3 = false;
            }
            c16ak2.LIZLLL(z3, state.LIZ);
        }
        LIZIZ(state.LIZIZ);
        if (state.LIZLLL && !TextUtils.isEmpty(state.LIZJ) && !C16B0.LJFF(this.c.LIZLLL) && !C16B0.LJ(this.c.LIZLLL)) {
            C1013310cMo c1013310cMo = state.LIZ.LJFF;
            if (c1013310cMo != null) {
                if (c1013310cMo.LJ() == 2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((char) 183);
                    sb.append(state.LIZJ);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = state.LIZJ;
                }
                C1214150hak.LJI(this.j, UnitUtils.sp2px(4.0d));
                DmtTextView dmtTextView = this.j;
                if (this.b.a == qUIModuleBusinessScene2) {
                    resources = this.a.getResources();
                    i = R.color.TextReverse;
                } else {
                    resources = this.a.getResources();
                    i = R.color.__res_0x7f060096;
                }
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i));
                this.j.setText(strRelease);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((char) 183);
                sb2.append(state.LIZJ);
                this.j.setText(StringBuilderCache.release(sb2));
            }
            this.j.setVisibility(0);
        } else {
            this.j.setVisibility(8);
        }
        if (PoiAnchorLargeFontUtil.LIZ()) {
            this.j.setTextSize(0, DuxUnitExtensionKt.dp2px(14));
            this.h.setTextSize(0, DuxUnitExtensionKt.dp2px(16));
            this.i.setTextSize(0, DuxUnitExtensionKt.dp2px(16));
            ViewGroup.LayoutParams layoutParams = this.g.getLayoutParams();
            layoutParams.height = DimensUtilKt.getDp(23);
            layoutParams.width = DimensUtilKt.getDp(23);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, layoutParams);
            ViewGroup.LayoutParams layoutParams2 = this.f.getLayoutParams();
            layoutParams2.height = DimensUtilKt.getDp(35);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, layoutParams2);
            ViewGroup.LayoutParams layoutParams3 = this.k.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
            marginLayoutParams.topMargin = DimensUtilKt.getDp(-7);
            marginLayoutParams.leftMargin = DimensUtilKt.getDp(29);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.k, marginLayoutParams);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.168V] */
    public C207712169r(View origin, final GoodsAnchor anchor, final C207710169p vm, final C168T et) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(et, "et");
        this.a = origin;
        this.b = vm;
        this.c = et;
        this.d = new C16AK(origin);
        this.e = new AbstractC207701169g(anchor, vm, et) { // from class: X.168V
            @Override // X.AbstractC207701169g
            public final void LIZJ() {
            }

            @Override // X.AbstractC207701169g
            public final void LJII(List<MinorTag> tags) {
                Intrinsics.checkNotNullParameter(tags, "tags");
            }

            @Override // X.AbstractC207701169g
            public final ViewGroup LJIIIZ() {
                return this.j.k;
            }

            @Override // X.AbstractC207701169g
            public final void LJFF(int i) {
                this.e = true;
                this.j.c.LJI();
            }
        };
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(origin, R.id.t5__res_0x7f0a8427), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(origin, R.id.t59);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(origin, R.id.m9u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(origin, R.id.pzr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.h = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(origin, R.id._3p9_res_0x7f0ac0eb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.i = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(origin, R.id._3p__res_0x7f0ac0ed);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.j = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(origin, R.id.t3t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.k = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        origin.getContext();
        C16A5 c16a5 = C16A5.LJFF;
        C16AU.LIZ();
    }
}
