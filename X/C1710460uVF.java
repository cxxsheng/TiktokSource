package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uVF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1710460uVF {
    public static final C1710440uVD LIZ(final View containerView, final SessionInfo sessionInfo, final Function0 onReset, final Function0 onShow, final Function1 function1) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(onReset, "onReset");
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        if (C568870MCs.LIZ) {
            return new C1710440uVD(containerView, sessionInfo, onReset, onShow, function1) { // from class: X.0uVE
                public final SmartImageView k;
                public final TextView l;

                /* renamed from: m, reason: collision with root package name */
                public final View f3697m;

                @Override // X.C1710440uVD, X.InterfaceC1716930ufg
                public final View getDividerLine() {
                    return this.f3697m;
                }

                @Override // X.C1710440uVD
                public final void LIZ(Message msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    SmartImageView smartImageView = this.k;
                    if (smartImageView != null) {
                        smartImageView.setVisibility(8);
                    }
                    TextView textView = this.l;
                    if (textView != null) {
                        textView.setVisibility(0);
                    }
                    TextView textView2 = this.l;
                    if (textView2 != null) {
                        textView2.setText("编辑消息");
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(containerView, sessionInfo, onReset, onShow, function1);
                    Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                    Intrinsics.checkNotNullParameter(containerView, "containerView");
                    Intrinsics.checkNotNullParameter(onReset, "onReset");
                    Intrinsics.checkNotNullParameter(onShow, "onShow");
                    this.k = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.b3);
                    this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id._249_res_0x7f0abcf5);
                    this.f3697m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(containerView, R.id.line);
                }
            };
        }
        return new C1710440uVD(containerView, sessionInfo, onReset, onShow, function1);
    }
}
