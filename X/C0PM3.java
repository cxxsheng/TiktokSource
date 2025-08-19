package X;

import android.os.Bundle;
import com.bytedance.android.live.pushstream.LiveStreamCallback$CC;
import java.util.ArrayList;

/* renamed from: X.0PM3, reason: invalid class name */
/* loaded from: classes8.dex */
public class C0PM3 implements InterfaceC631080OiN {
    @Override // X.InterfaceC631080OiN
    public final void onAudioCaptureChanged(ArrayList<Bundle> arrayList) {
    }

    @Override // X.InterfaceC631080OiN
    public final void onFpsInfo(float f) {
    }

    @Override // X.InterfaceC631080OiN
    public void onInfo(float f) {
    }

    @Override // X.InterfaceC631080OiN
    public final void onNetworkLow() {
    }

    @Override // X.InterfaceC631080OiN
    public /* synthetic */ void onNetworkStatus(int i) {
        LiveStreamCallback$CC.$default$onNetworkStatus(this, i);
    }

    @Override // X.InterfaceC631080OiN
    public void onReconnect() {
    }

    @Override // X.InterfaceC631080OiN
    public void onReconnected() {
    }

    @Override // X.InterfaceC631080OiN
    public final void onStreamEnd(int i, C0QJA c0qja) {
    }

    @Override // X.InterfaceC631080OiN
    public void onStreamEndWithReason(int i, C0QJA c0qja, int i2, String str, int i3) {
    }

    @Override // X.InterfaceC631080OiN
    public void onStreamStart() {
    }

    @Override // X.InterfaceC631080OiN
    public final void onVideoCaptureChanged(ArrayList<Bundle> arrayList) {
    }

    @Override // X.InterfaceC631080OiN
    public /* synthetic */ void reportBroadcastSilent(boolean z) {
        LiveStreamCallback$CC.$default$reportBroadcastSilent(this, z);
    }
}
