package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.0Ku0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C536370Ku0 {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public String LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{chooseStartFrom:");
        sb.append(this.LIZ);
        sb.append(", chooseEndFrom:");
        sb.append(this.LIZIZ);
        sb.append(",\n            |photoFilePath:");
        sb.append(this.LIZJ);
        sb.append(",\n            |photoFileUriPath:");
        sb.append(this.LIZLLL);
        sb.append(",\n            |photoSecureFramePath:");
        sb.append(this.LJ);
        sb.append('}');
        return StringsKt__IndentKt.trimMargin$default(StringBuilderCache.release(sb), null, 1, null);
    }

    public C536370Ku0(int i, int i2, String photoFilePath, String photoFileUriPath) {
        Intrinsics.checkNotNullParameter(photoFilePath, "photoFilePath");
        Intrinsics.checkNotNullParameter(photoFileUriPath, "photoFileUriPath");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = photoFilePath;
        this.LIZLLL = photoFileUriPath;
        this.LJ = "";
    }
}
