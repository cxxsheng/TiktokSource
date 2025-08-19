package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T1h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C744260T1h {

    @SerializedName("font_file_name")
    public final String LIZ;
    public String LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public C744260T1h() {
        this("", "");
    }

    public C744260T1h(String fileName, String filePath) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.LIZ = fileName;
        this.LIZIZ = filePath;
    }
}
