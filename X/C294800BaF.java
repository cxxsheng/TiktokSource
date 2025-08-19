package X;

import Y.ACListenerS43S0100000_6;
import Y.AObjectS146S0100000_6;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0BaF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294800BaF extends LiveWidget {
    public final C294740Ba9 a;
    public final IRoom b;
    public final int c;
    public TextView d;
    public TextView e;
    public final C294820BaH f = new InterfaceC1698806eF() { // from class: X.0BaH
        @Override // X.InterfaceC1698806eF
        public final void onChanged(Object obj) {
            TextView textView;
            Integer num = (Integer) obj;
            if (num != null) {
                C294800BaF c294800BaF = this.a;
                int iIntValue = num.intValue();
                if (iIntValue != 0) {
                    if (iIntValue == 1 && (textView = c294800BaF.e) != null) {
                        textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119aa9));
                        return;
                    }
                    return;
                }
                TextView textView2 = c294800BaF.e;
                if (textView2 != null) {
                    textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119aba));
                }
                c294800BaF.Ig(null);
            }
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d398d;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        MutableLiveData<IText> mutableLiveData;
        super.onDestroy();
        C294740Ba9 c294740Ba9 = this.a;
        if (c294740Ba9 != null && (mutableLiveData = c294740Ba9.i) != null) {
            mutableLiveData.removeObservers(this);
        }
        C0C7H.LJIIJ().LJIIIZ(this.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        MutableLiveData<IText> mutableLiveData;
        super.onCreate();
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.tv_title);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1uj_res_0x7f0ab4fe);
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num == null || num.intValue() != 2) {
            C0C7H.LJIIJ().LJI(this.f);
        }
        TextView textView = this.e;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS43S0100000_6(this, 161));
        }
        C294740Ba9 c294740Ba9 = this.a;
        if (c294740Ba9 != null && (mutableLiveData = c294740Ba9.i) != null) {
            mutableLiveData.observe(this, new AObjectS146S0100000_6(this, 23));
        }
    }

    public final void Ig(IText iText) {
        TextView textView;
        if (iText == null) {
            if (C0C7H.LJIIJ().LJIIJJI() && (textView = this.d) != null) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119abc));
                return;
            }
            return;
        }
        TextView textView2 = this.d;
        if (textView2 == null) {
            return;
        }
        textView2.setText(C1596160rWt.LJII(iText, "", false));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0BaH] */
    public C294800BaF(C294740Ba9 c294740Ba9, IRoom iRoom, int i) {
        this.a = c294740Ba9;
        this.b = iRoom;
        this.c = i;
    }
}
