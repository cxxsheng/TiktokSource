package X;

import com.bytedance.ilasdk.jni.ScanFinishDelegate;
import com.bytedance.ilasdk.jni.StringIntMap;
import com.bytedance.ilasdk.jni.StringVector;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yb1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1867800yb1 extends ScanFinishDelegate {
    public abstract void LIZ(int i, StringVector stringVector, StringIntMap stringIntMap);

    @Override // com.bytedance.ilasdk.jni.ScanFinishDelegate
    public final void Finish(int i, StringVector result, StringIntMap failed) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(failed, "failed");
        LIZ(i, result, failed);
    }
}
