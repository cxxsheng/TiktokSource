package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.ugc.aweme.book.book.comment.presenter.BaseCommentPresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Ep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19255210Ep extends BaseCommentPresenter {
    public DuxCheckBox e;
    public View f;

    @Override // X.C10FX
    public final void W() {
        ((TextView) V(R.id.b2r)).setText(BrandService.INSTANCE.getString(R.string.__res_0x7f115034));
        DuxCheckBox duxCheckBox = (DuxCheckBox) V(R.id.b2p);
        this.e = duxCheckBox;
        View view = null;
        if (duxCheckBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkBox");
            duxCheckBox = null;
        }
        duxCheckBox.setAlwaysLight(true);
        this.f = V(R.id.b2q);
        DuxCheckBox duxCheckBox2 = this.e;
        if (duxCheckBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkBox");
            duxCheckBox2 = null;
        }
        duxCheckBox2.setOnCheckedChangeListener(new InterfaceC675100QTh() { // from class: X.10Eo
            @Override // X.InterfaceC675100QTh
            public final void LIZ(DuxCheckBox buttonView, boolean z) {
                Intrinsics.checkNotNullParameter(buttonView, "buttonView");
                this.LIZ.a0().c = z;
            }
        });
        DuxCheckBox duxCheckBox3 = this.e;
        if (duxCheckBox3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkBox");
            duxCheckBox3 = null;
        }
        duxCheckBox3.setChecked(false);
        View view2 = this.f;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("expandArea");
        } else {
            view = view2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 1091));
    }
}
