package X;

import android.os.Bundle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.pushstream.LiveStreamCallback$CC;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0OiZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C631200OiZ implements InterfaceC631080OiN {
    public final ArrayList<InterfaceC631080OiN> a = new ArrayList<>();

    @Override // X.InterfaceC631080OiN
    public final /* synthetic */ void onStreamEndWithReason(int i, C0QJA c0qja, int i2, String str, int i3) {
        LiveStreamCallback$CC.$default$onStreamEndWithReason(this, i, c0qja, i2, str, i3);
    }

    @Override // X.InterfaceC631080OiN
    public final void onNetworkLow() {
        NewBroadcastMonitor.LJIIJJI(NewBroadcastMonitor.SERVICE.SERVICE_ON_LIVE_STREAM_NETWORK_LOW, "NewLiveStreamCallbackDispatchImpl");
    }

    @Override // X.InterfaceC631080OiN
    public final void onReconnect() {
        Iterator<InterfaceC631080OiN> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onReconnect();
        }
    }

    @Override // X.InterfaceC631080OiN
    public final void onReconnected() {
        Iterator<InterfaceC631080OiN> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onReconnected();
        }
    }

    @Override // X.InterfaceC631080OiN
    public final void onStreamStart() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStreamStart ");
        sb.append(this.a.size());
        ALogger.i("LiveBroadcastFunctionBridge", StringBuilderCache.release(sb));
        NewBroadcastMonitor.LJIIIZ(NewBroadcastMonitor.SERVICE.SERVICE_PUSH_STREAM_FIRST_STREAM);
        Iterator<InterfaceC631080OiN> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onStreamStart();
        }
    }

    @Override // X.InterfaceC631080OiN
    public final void onAudioCaptureChanged(ArrayList<Bundle> arrayList) {
        Iterator<InterfaceC631080OiN> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onAudioCaptureChanged(arrayList);
        }
    }

    @Override // X.InterfaceC631080OiN
    public final void onFpsInfo(float f) {
        Iterator<InterfaceC631080OiN> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onFpsInfo(f);
        }
    }

    @Override // X.InterfaceC631080OiN
    public final void onInfo(float f) {
        Iterator<InterfaceC631080OiN> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onInfo(f);
        }
    }

    @Override // X.InterfaceC631080OiN
    public final void onNetworkStatus(int i) {
        Iterator<InterfaceC631080OiN> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onNetworkStatus(i);
        }
    }

    @Override // X.InterfaceC631080OiN
    public final void onVideoCaptureChanged(ArrayList<Bundle> arrayList) {
        Iterator<InterfaceC631080OiN> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onVideoCaptureChanged(arrayList);
        }
    }

    @Override // X.InterfaceC631080OiN
    public final void reportBroadcastSilent(boolean z) {
        Iterator<InterfaceC631080OiN> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().reportBroadcastSilent(z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b A[LOOP:0: B:10:0x0015->B:12:0x001b, LOOP_END] */
    @Override // X.InterfaceC631080OiN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStreamEnd(int r9, X.C0QJA r10) {
        /*
            r8 = this;
            r5 = 101(0x65, float:1.42E-43)
            r7 = 1
            r3 = r9
            if (r3 == r7) goto L2d
            r0 = 2
            if (r3 == r0) goto L26
            r0 = 3
            if (r3 == r0) goto L30
            r5 = 0
            java.lang.String r6 = ""
        Lf:
            java.util.ArrayList<X.0OiN> r0 = r8.a
            java.util.Iterator r1 = r0.iterator()
        L15:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L34
            java.lang.Object r2 = r1.next()
            X.0OiN r2 = (X.InterfaceC631080OiN) r2
            r4 = r10
            r2.onStreamEndWithReason(r3, r4, r5, r6, r7)
            goto L15
        L26:
            r5 = 104(0x68, float:1.46E-43)
            java.lang.String r6 = "enter background timeout"
            r7 = 110(0x6e, float:1.54E-43)
            goto Lf
        L2d:
            java.lang.String r6 = "stream push failed"
            goto L32
        L30:
            java.lang.String r6 = "broadcast error"
        L32:
            r7 = 6
            goto Lf
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C631200OiZ.onStreamEnd(int, X.0QJA):void");
    }
}
