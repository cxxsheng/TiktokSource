package X;

import com.bytedance.android.chunkstreamprediction.network.Logger;

/* renamed from: X.0hFk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1201130hFk implements Logger {
    public Logger LIZ;

    @Override // com.bytedance.android.chunkstreamprediction.network.Logger
    public final void e(String str, String str2) {
        Logger logger = this.LIZ;
        if (logger != null) {
            logger.e(str, str2);
        }
    }

    @Override // com.bytedance.android.chunkstreamprediction.network.Logger
    public final void i(String str, String str2) {
        Logger logger = this.LIZ;
        if (logger != null) {
            logger.i(str, str2);
        }
    }
}
