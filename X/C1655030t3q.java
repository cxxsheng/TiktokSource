package X;

import android.os.Message;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t3q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1655030t3q extends AbstractC1654920t3f implements WeakHandler.IHandler {
    public final FrameLayout o;
    public final View p;
    public final View q;
    public final View r;

    @Override // X.InterfaceC1652670t02
    public final int getViewHolderType() {
        return 7;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null && message.what == 1001) {
            this.o.animate().alpha(1.0f).setDuration(200L).start();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1655030t3q(VideoViewHolderProducerParams params, InterfaceC1652900t0P interfaceC1652900t0P) {
        FrameLayout frameLayout;
        super(params, interfaceC1652900t0P);
        Intrinsics.checkNotNullParameter(params, "params");
        if (C2248551Css.LIZIZ.LJIILL()) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.iff);
        } else {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.y9_);
        }
        this.o = frameLayout;
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.jm);
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.wdv);
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.wdw);
        QmiHandler.setName2(new WeakHandler(this), "StoryHorizontalListComponent_<init>_mHandler");
    }
}
