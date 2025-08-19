package X;

import Y.ACListenerS42S0100000_4;
import Y.AObjectS144S0100000_4;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.helper.DrawableCacheHelper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C864260Xob extends AbstractC870630Xys<SearchCardParams, C864250Xoa> {
    public View d;
    public ImageView e;
    public TextView f;
    public C0Y0K g;
    public final DrawableCacheHelper h;
    public final AObjectS144S0100000_4 i;

    @Override // X.AbstractC870630Xys, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QLiveData<String> qLiveData;
        super.onUnBind();
        C864270Xoc c864270Xoc = (C864270Xoc) getQContext().vmOfManager(C864270Xoc.class);
        if (c864270Xoc != null && (qLiveData = c864270Xoc.b) != null) {
            qLiveData.removeObserver(this.i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C864260Xob(InterfaceC864550Xp4<SearchCardParams, C864250Xoa> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.h = new DrawableCacheHelper();
        this.i = new AObjectS144S0100000_4(this, 278);
    }

    @Override // X.AbstractC870630Xys
    public final void T(C864250Xoa c864250Xoa) {
        C864250Xoa moduleModel = c864250Xoa;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        C864270Xoc c864270Xoc = (C864270Xoc) getQContext().vmOfManager(C864270Xoc.class);
        if (c864270Xoc != null) {
            c864270Xoc.b.observe(getQContext().lifecycleOwner(), this.i);
        }
        View view = getView();
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ohf);
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x37);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2_6_res_0x7f0abde6);
        View view2 = this.d;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS42S0100000_4(this, 600));
        }
        this.g = new C0Y0K(R.string.__res_0x7f11b76a, this.f, null);
        ImageView imageView = this.e;
        if (imageView != null) {
            this.h.LIZ(R.drawable.__res_0x7f082ad5, R.color.TextPrimary, imageView);
            if (moduleModel.a) {
                imageView.setAlpha(0.5f);
                imageView.setEnabled(false);
            } else {
                imageView.setAlpha(1.0f);
                imageView.setEnabled(true);
            }
        }
        TextView textView = this.f;
        if (textView != null) {
            Integer num = moduleModel.b;
            if (num != null && num.intValue() == 2) {
                textView.setVisibility(0);
                textView.setText(R.string.__res_0x7f11b76a);
            } else {
                String str = moduleModel.c;
                textView.setVisibility(0);
                textView.setText(str);
            }
        }
        C861630XkM.LIZ(this.d, Integer.valueOf((int) C938603ev.LIZ(48)), "share");
        View view3 = this.d;
        if (view3 != null) {
            ViewCompat.setAccessibilityDelegate(view3, this.g);
        }
    }
}
