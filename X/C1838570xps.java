package X;

import Y.ACListenerS9S0400000_13;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.widget.DuxCheckBox;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.picker.LOCATION;
import com.ss.android.ugc.aweme.im.picker.params.PickerTheme;
import com.ss.android.ugc.aweme.im.picker.rips.list.content.viewholder.ContentViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1838570xps extends ContentViewHolder {
    public final DuxCheckBox u;
    public final Space v;

    @Override // com.ss.android.ugc.aweme.im.picker.rips.list.content.viewholder.ContentViewHolder
    public final void i2() {
        InterfaceC1838030xp0 interfaceC1838030xp0LIZIZ;
        C1838550xpq c1838550xpqLIZ;
        super.i2();
        InterfaceC1838040xp1 interfaceC1838040xp1 = this.c;
        if (interfaceC1838040xp1 != null && (interfaceC1838030xp0LIZIZ = interfaceC1838040xp1.LIZIZ()) != null && (c1838550xpqLIZ = interfaceC1838030xp0LIZIZ.LIZ()) != null) {
            C0ZN5.LIZ(this.u, Integer.valueOf(c1838550xpqLIZ.LJIIL), Integer.valueOf(c1838550xpqLIZ.LJIIL));
            if (c1838550xpqLIZ.LJIILJJIL) {
                if (this.a.LJIIIIZZ() != 2 && this.a.LJIIIIZZ() != 2) {
                    DuxCheckBox checkbox = this.u;
                    Intrinsics.checkNotNullExpressionValue(checkbox, "checkbox");
                    LayoutParamsExtKt.setLayoutMarginRight(checkbox, 0);
                    LayoutParamsExtKt.setLayoutMarginRight(this.g, c1838550xpqLIZ.LIZJ);
                } else {
                    DuxCheckBox checkbox2 = this.u;
                    Intrinsics.checkNotNullExpressionValue(checkbox2, "checkbox");
                    LayoutParamsExtKt.setLayoutMarginRight(checkbox2, c1838550xpqLIZ.LIZJ);
                    LayoutParamsExtKt.setLayoutMarginRight(this.g, 0);
                }
            } else {
                DuxCheckBox checkbox3 = this.u;
                Intrinsics.checkNotNullExpressionValue(checkbox3, "checkbox");
                LayoutParamsExtKt.setLayoutMarginRight(checkbox3, 0);
                LayoutParamsExtKt.setLayoutMarginRight(this.g, 0);
            }
            C0ZN5.LIZ(this.v, Integer.valueOf(c1838550xpqLIZ.LIZLLL), Integer.valueOf(c1838550xpqLIZ.LIZLLL));
            if (c1838550xpqLIZ.LJ == LOCATION.TOP) {
                ViewGroup.LayoutParams layoutParams = this.v.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                layoutParams2.topToTop = 0;
                layoutParams2.bottomToBottom = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = c1838550xpqLIZ.LIZIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.v, layoutParams2);
                ViewGroup.LayoutParams layoutParams3 = this.u.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                layoutParams4.topToTop = this.v.getId();
                layoutParams4.bottomToBottom = this.v.getId();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.u, layoutParams4);
            }
        }
        if (this.b.LIZJ.LIZ == PickerTheme.LIGHT) {
            this.u.setAlwaysLight(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.list.content.viewholder.ContentViewHolder
    public final void j2(int i, C1842120xvb model) {
        Intrinsics.checkNotNullParameter(model, "model");
        super.j2(i, model);
        this.e = model;
        this.u.setChecked(model.LJ);
        this.u.setEnabled(model.LJFF);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1838570xps(View itemView, AbstractC549510La6 cellRender, C1841180xu5 params, InterfaceC1838040xp1 interfaceC1838040xp1) {
        super(itemView, cellRender, params, interfaceC1838040xp1);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(cellRender, "cellRender");
        Intrinsics.checkNotNullParameter(params, "params");
        DuxCheckBox duxCheckBox = (DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.checkbox);
        duxCheckBox.setSize(1);
        duxCheckBox.setEnableToggle(false);
        this.u = duxCheckBox;
        this.v = (Space) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bf7);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxCheckBox, new ACListenerS9S0400000_13(duxCheckBox, this, cellRender, itemView, 3));
    }
}
