package X;

import bytedance.io.BdFile;
import java.io.File;
import java.io.FileOutputStream;

/* renamed from: X.0iyY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267350iyY extends FileOutputStream {
    public static final C1267290iyS a = C1267320iyV.LIZ;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1267350iyY(BdFile bdFile) {
        this(C1267290iyS.LIZ(bdFile), 0);
        a.getClass();
    }

    public C1267350iyY(String str) {
        BdFile bdFile;
        if (str != null) {
            bdFile = new BdFile(str);
        } else {
            bdFile = null;
        }
        this(bdFile, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1267350iyY(BdFile bdFile, int i) {
        super((File) C1267290iyS.LIZ(bdFile), false);
        a.getClass();
    }
}
