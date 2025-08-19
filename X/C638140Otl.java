package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.interact.LiveVideoClientFactory$CC;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.lang.ref.WeakReference;

/* renamed from: X.0Otl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C638140Otl extends LiveWidget implements InterfaceC316240CLb {
    public final InterfaceC639450Ovs a;
    public C631010OiG b;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC316240CLb
    public final /* synthetic */ void release() {
        LiveVideoClientFactory$CC.$default$release(this);
    }

    @Override // X.InterfaceC316240CLb
    public final InterfaceC639450Ovs getLiveStream() {
        return this.a;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
    }

    @Override // X.InterfaceC316240CLb
    public final LiveCore getLiveCore() {
        return this.a.getLiveCore();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        this.b.LIZIZ();
        this.b = null;
        super.onDestroy();
    }

    @Override // X.InterfaceC316240CLb
    public final Client LJLJJL(C641020OyP c641020OyP) {
        return this.a.LJLJJL(c641020OyP);
    }

    public C638140Otl(InterfaceC639450Ovs interfaceC639450Ovs) {
        this.a = interfaceC639450Ovs;
        if (interfaceC639450Ovs != null) {
            C631010OiG c631010OiG = new C631010OiG(new WeakReference(interfaceC639450Ovs));
            this.b = c631010OiG;
            c631010OiG.LJ();
        }
    }

    @Override // X.InterfaceC316240CLb
    public final void LJZL(boolean z, String str) {
        InterfaceC639450Ovs interfaceC639450Ovs = this.a;
        if (!HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs)) {
            Object[] objArr = {Boolean.valueOf(z), str};
            if (!HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(ZLjava/lang/String;)V");
                extraInfo.setHashTokenValue(1903609554);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(9200014, "com/bytedance/android/live/pushstream/ILiveStream", "setAudioMute", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        interfaceC639450Ovs.LJZL(z, str);
    }
}
