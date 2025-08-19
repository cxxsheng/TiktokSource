package X;

import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.ScanProgressDelegate;
import com.bytedance.ilasdk.jni.ScanResult;

/* renamed from: X.0yap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1867680yap extends ScanProgressDelegate {
    public abstract void LIZ(int i, int i2, int i3, Asset asset, ScanResult scanResult, boolean z, boolean z2);

    @Override // com.bytedance.ilasdk.jni.ScanProgressDelegate
    public final void Progress(int i, int i2, int i3, Asset asset, ScanResult scanResult, boolean z, boolean z2) {
        LIZ(i, i2, i3, asset, scanResult, z, z2);
    }
}
