package X;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ratio.AspectRatio;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewBorderView;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewBoxView;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewPinchView;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.PreviewViewLayout;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U0t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C769600U0t implements Handler.Callback {
    public final PreviewPinchView a;
    public final PreviewBoxView b;
    public final PreviewBorderView c;
    public C0U16 d;
    public final TransmitHandler e;
    public AspectRatio f;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message msg) {
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (msg.what == 0) {
                Object obj = msg.obj;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                ((Integer) obj).intValue();
                C0U16 c0u16 = this.d;
                if (c0u16 != null) {
                    c0u16.LIZ();
                }
            }
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    public final void LIZ(int i, boolean z) {
        QmiHandler.removeMessages2(this.e, 0);
        if (z) {
            TransmitHandler transmitHandler = this.e;
            transmitHandler.sendMessageDelayed(Message.obtain(transmitHandler, 0, Integer.valueOf(i)), 500L);
            this.b.LIZJ(300);
            return;
        }
        this.b.LIZJ(0);
    }

    public C769600U0t(Context context, PreviewViewLayout parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(transmitHandler, "ImageViewPreview_<init>_previewHandler");
        this.e = transmitHandler;
        this.f = AspectRatio.RatioNone.INSTANCE;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d030b, parent);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.ugi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        PreviewPinchView previewPinchView = (PreviewPinchView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = previewPinchView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.uge);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        PreviewBoxView previewBoxView = (PreviewBoxView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = previewBoxView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.ugd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        PreviewBorderView previewBorderView = (PreviewBorderView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.c = previewBorderView;
        C759160TjT.LIZIZ(previewBorderView);
        C759160TjT.LIZIZ(previewPinchView);
        C759160TjT.LIZIZ(previewBoxView);
        C0U19 c0u19 = new C0U19() { // from class: X.0U15
            @Override // X.C0U19
            public final void LIZ() {
                this.LIZ.LIZ(4, false);
            }
        };
        if (previewPinchView.f12467t == 0) {
            if (previewPinchView.r == null) {
                previewPinchView.r = new ArrayList();
            }
            previewPinchView.r.add(c0u19);
        } else {
            if (previewPinchView.s == null) {
                if (previewPinchView.r != null) {
                    previewPinchView.s = new ArrayList(previewPinchView.r);
                } else {
                    previewPinchView.s = new ArrayList();
                }
            }
            ((ArrayList) previewPinchView.s).add(c0u19);
        }
    }
}
