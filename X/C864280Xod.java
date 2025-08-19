package X;

import Y.ACListenerS42S0100000_4;
import Y.AObjectS144S0100000_4;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.helper.DrawableCacheHelper;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xod, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C864280Xod extends AbstractC870630Xys<SearchCardParams, C864310Xog> {
    public View d;
    public ImageView e;
    public TextView f;
    public final DrawableCacheHelper g;
    public final AObjectS144S0100000_4 h;

    @Override // X.AbstractC870630Xys, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QLiveData<String> qLiveData;
        super.onUnBind();
        C864420Xor c864420Xor = (C864420Xor) getQContext().vmOfManager(C864420Xor.class);
        if (c864420Xor != null && (qLiveData = c864420Xor.e) != null) {
            qLiveData.removeObserver(this.h);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C864280Xod(InterfaceC864550Xp4<SearchCardParams, C864310Xog> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.g = new DrawableCacheHelper();
        this.h = new AObjectS144S0100000_4(this, 0);
    }

    @Override // X.AbstractC870630Xys
    public final void T(C864310Xog c864310Xog) {
        TextView textView;
        C864310Xog moduleModel = c864310Xog;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        C864420Xor c864420Xor = (C864420Xor) getQContext().vmOfManager(C864420Xor.class);
        if (c864420Xor != null) {
            c864420Xor.e.observe(getQContext().lifecycleOwner(), this.h);
        }
        View view = getView();
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oac);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mr4);
        this.e = imageView;
        this.g.LIZ(R.drawable.__res_0x7f082dc5, R.color.TextPrimary, imageView);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1y6_res_0x7f0ab5b5);
        View view2 = this.d;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS42S0100000_4(this, 1));
        }
        C0Y0K c0y0k = new C0Y0K(R.string.__res_0x7f117884, this.f, null);
        View view3 = this.d;
        if (view3 != null) {
            ViewCompat.setAccessibilityDelegate(view3, c0y0k);
        }
        if (!C433901fi.LIZIZ(moduleModel.b)) {
            if (StringExtKt.isNotNullOrEmpty(moduleModel.a) && (textView = this.f) != null) {
                textView.setText(moduleModel.a);
            }
            C861630XkM.LIZ(this.d, Integer.valueOf((int) C938603ev.LIZ(48)), UGCMonitor.EVENT_COMMENT);
        }
    }
}
