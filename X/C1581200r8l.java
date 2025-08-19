package X;

import Y.ACListenerS40S0100000_2;
import android.text.SpannableString;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r8l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581200r8l extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int d = 0;
    public final TextView a;
    public View.OnClickListener b;
    public InterfaceC1218320hhT c;

    public final void h2(C1586890rHw renderText) {
        Intrinsics.checkNotNullParameter(renderText, "renderText");
        C1589500rM9.LIZJ(renderText, new InterfaceC1589520rMB() { // from class: X.0r8m
            @Override // X.InterfaceC1589520rMB
            public final void LIZ(IImageModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
            }

            @Override // X.InterfaceC1589520rMB
            public final void LIZIZ(C1592980rRl rendResult) {
                Intrinsics.checkNotNullParameter(rendResult, "rendResult");
            }

            @Override // X.InterfaceC1589520rMB
            public final void LIZLLL(C1592980rRl rendResult) {
                Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                C1581200r8l c1581200r8l = this.LIZ;
                TextView textView = c1581200r8l.a;
                if (textView != null) {
                    SpannableString spannableString = rendResult.LIZ;
                    Object[] spans = spannableString.getSpans(0, spannableString.length(), C1586850rHs.class);
                    Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
                    for (Object obj : spans) {
                        ((C1218330hhU) obj).b = c1581200r8l.c;
                    }
                    textView.setText(spannableString);
                }
            }

            @Override // X.InterfaceC1589520rMB
            public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                Intrinsics.checkNotNullParameter(spannable, "spannable");
                Intrinsics.checkNotNullParameter(info, "info");
                C1581200r8l c1581200r8l = this.LIZ;
                TextView textView = c1581200r8l.a;
                if (textView != null) {
                    Object[] spans = spannable.getSpans(0, spannable.length(), C1586850rHs.class);
                    Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
                    for (Object obj : spans) {
                        ((C1218330hhU) obj).b = c1581200r8l.c;
                    }
                    textView.setText(spannable);
                }
            }
        }, null, false, 28);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1581200r8l(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.content);
        this.a = textView;
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 723);
        if (textView != null) {
            textView.setMovementMethod(C1214250hau.LIZ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, aCListenerS40S0100000_2);
        }
        if (C1580900r8H.LIZ.booleanValue() && textView != null) {
            textView.setShadowLayer(C1580900r8H.LIZJ, 0.0f, 0.0f, C1580900r8H.LIZIZ);
        }
    }
}
