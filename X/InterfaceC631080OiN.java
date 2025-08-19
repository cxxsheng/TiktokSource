package X;

import android.os.Bundle;
import java.util.ArrayList;

/* renamed from: X.0OiN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public interface InterfaceC631080OiN {
    void onAudioCaptureChanged(ArrayList<Bundle> arrayList);

    void onFpsInfo(float f);

    void onInfo(float f);

    void onNetworkLow();

    void onNetworkStatus(int i);

    void onReconnect();

    void onReconnected();

    void onStreamEnd(int i, C0QJA c0qja);

    void onStreamEndWithReason(int i, C0QJA c0qja, int i2, String str, int i3);

    void onStreamStart();

    void onVideoCaptureChanged(ArrayList<Bundle> arrayList);

    void reportBroadcastSilent(boolean z);
}
