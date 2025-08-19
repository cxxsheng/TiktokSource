package X;

import bytekn.foundation.io.file.FileManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1FcY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314871FcY {
    public static final /* synthetic */ int LJI = 0;
    public final String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public int LJ = -1;
    public boolean LJFF;

    public final String LIZ() {
        String str = this.LIZLLL;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            FileManager fileManager = FileManager.LIZ;
            String str2 = this.LIZ;
            fileManager.getClass();
            String strLJ = FileManager.LJ(str2);
            if (strLJ != null) {
                this.LIZLLL = C2314831FcU.LIZIZ(strLJ);
            }
        }
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        String str = this.LIZIZ;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            FileManager fileManager = FileManager.LIZ;
            String str2 = this.LIZ;
            fileManager.getClass();
            String strLJ = FileManager.LJ(str2);
            if (strLJ != null) {
                this.LIZIZ = C2314831FcU.LIZLLL(strLJ);
            }
        }
        return this.LIZIZ;
    }

    public final int LIZJ() throws NumberFormatException {
        int iLJ;
        String strLJ;
        if (this.LJ == -1) {
            FileManager fileManager = FileManager.LIZ;
            String str = this.LIZ;
            fileManager.getClass();
            if (FileManager.LIZLLL(str) && (strLJ = FileManager.LJ(this.LIZ)) != null) {
                iLJ = C2314831FcU.LJ(strLJ);
            } else {
                iLJ = 0;
            }
            this.LJ = iLJ;
        }
        return this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalModelInfo{name=");
        sb.append((Object) LIZIZ());
        sb.append("',version=");
        sb.append((Object) LIZLLL());
        sb.append("',size=");
        sb.append(LIZJ());
        sb.append("'}");
        return StringBuilderCache.release(sb);
    }

    public final String LIZLLL() {
        int iLastIndexOf$default;
        String strReplace$default;
        String str = this.LIZJ;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            FileManager fileManager = FileManager.LIZ;
            String str2 = this.LIZ;
            fileManager.getClass();
            String strLJ = FileManager.LJ(str2);
            if (strLJ != null) {
                StringsKt__StringsKt.lastIndexOf$default((CharSequence) strLJ, "/", 0, false, 6, (Object) null);
                int iLastIndexOf$default2 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) strLJ, "_v", 0, false, 6, (Object) null);
                if (StringsKt__StringsKt.contains$default((CharSequence) strLJ, (CharSequence) "size", false, 2, (Object) null)) {
                    iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) strLJ, "_size", 0, false, 6, (Object) null);
                } else {
                    iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) strLJ, "_model", 0, false, 6, (Object) null);
                }
                if (iLastIndexOf$default2 > 0) {
                    String strSubstring = strLJ.substring(iLastIndexOf$default2 + 2, iLastIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(strSubstring, '_', '.', false, 4, (Object) null);
                } else {
                    strReplace$default = "1.0";
                }
                this.LIZJ = strReplace$default;
            }
        }
        return this.LIZJ;
    }

    public C2314871FcY(String str) {
        this.LIZ = str;
    }
}
