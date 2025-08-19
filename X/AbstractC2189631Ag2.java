package X;

import android.os.Looper;
import android.os.Message;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.dsp.common.arch.page.Page;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ag2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2189631Ag2 extends MDBaseFragment {
    public boolean n;
    public final HandlerC1757680vjP o;

    public AbstractC2189631Ag2() {
        this(0);
    }

    public abstract boolean GV();

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/dsp/common/arch/MDDelayInitTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MDDelayInitTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        QmiHandler.removeCallbacksAndMessages2(this.o, null);
        super.onDestroyView();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC2189631Ag2(int i) {
        this(Page.Null);
        Page.Companion.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2189631Ag2(Page page) {
        super(page);
        Intrinsics.checkNotNullParameter(page, "page");
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0vjP
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (msg.what == 1 && this.r.GV()) {
                        this.r.n = true;
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "MDDelayInitTabFragment_<init>");
        this.o = (HandlerC1757680vjP) transmitHandler;
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (getUserVisibleHint() && !this.n) {
            if (QmiHandler.hasMessages2(this.o, 1)) {
                QmiHandler.removeMessages2(this.o, 1);
            }
            sendEmptyMessage(1);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z && !this.n && isAdded()) {
            if (QmiHandler.hasMessages2(this.o, 1)) {
                QmiHandler.removeMessages2(this.o, 1);
            }
            if (GV()) {
                this.n = true;
            }
        }
    }
}
