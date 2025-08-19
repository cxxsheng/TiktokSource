package X;

import bytedance.io.BdFile;
import java.io.FileInputStream;

/* renamed from: X.0iyU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267310iyU extends FileInputStream {
    public static final C1267290iyS a = C1267320iyV.LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1267310iyU(BdFile bdFile) {
        super(C1267290iyS.LIZ(bdFile));
        a.getClass();
    }

    public C1267310iyU(String str) {
        BdFile bdFile;
        if (str != null) {
            bdFile = new BdFile(str);
        } else {
            bdFile = null;
        }
        this(bdFile);
    }
}
