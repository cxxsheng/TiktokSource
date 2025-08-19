package X;

import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.ScanResult;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0QYx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C676560QYx extends AbstractC1867680yap {
    @Override // X.AbstractC1867680yap
    public void LIZ(int i, int i2, int i3, Asset asset, ScanResult scanResult, boolean z, boolean z2) {
        String source_;
        C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onProgress] cur:");
        sb.append(i);
        sb.append(" total: ");
        sb.append(i2);
        sb.append(" code:");
        sb.append(i3);
        sb.append(" asset:");
        if (asset != null) {
            source_ = asset.getSource_();
        } else {
            source_ = null;
        }
        sb.append(source_);
        sb.append(" hasScan:");
        sb.append(z);
        StringBuilderCache.release(sb);
        c1776240wDL.LIZJ();
    }
}
