package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05FX, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05FX extends C1069070dok {
    public final String n;

    public C05FX() {
        this(null, null, 7);
    }

    @Override // X.C1069070dok
    public final C1069070dok LIZIZ(int i, AbstractC1069140dor channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return this;
    }

    @Override // X.C1069070dok
    public final C1069070dok LIZJ(C1069070dok item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        return this;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C05FX(QPresenter presenter, String title, int i) {
        int i2;
        if ((i & 1) != 0) {
            i2 = R.layout.__res_0x7f0d33bf;
        } else {
            i2 = 0;
        }
        presenter = (i & 2) != 0 ? new QPresenter() { // from class: X.052j
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                if (!(qModel instanceof C1069070dok)) {
                    return;
                }
                QModel qModel2 = (QModel) ((LinkedHashMap) ((C1069070dok) qModel).j).get(this);
                if (!(qModel2 instanceof C05FX)) {
                    return;
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x5b);
                if (textView != null) {
                    C05FX c05fx = (C05FX) qModel2;
                    if (c05fx.n.length() > 0) {
                        textView.setText(c05fx.n);
                    }
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.c1__res_0x7f0a17f9);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(qModel, 27));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x59);
            }
        } : presenter;
        title = (i & 4) != 0 ? "" : title;
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(title, "title");
        super(i2, presenter, 4);
        this.n = title;
    }
}
