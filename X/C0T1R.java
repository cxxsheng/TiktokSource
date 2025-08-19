package X;

/* renamed from: X.0T1R, reason: invalid class name */
/* loaded from: classes10.dex */
public class C0T1R {
    public int index;
    public String stickerPath;
    public int viewHash;

    public C0T1R(C0T1R c0t1r) {
        this(c0t1r.stickerPath, c0t1r.index, c0t1r.viewHash);
    }

    public C0T1R(String str, int i) {
        this(str, i, 0);
    }

    public C0T1R(String str, int i, int i2) {
        this.stickerPath = str;
        this.index = i;
        this.viewHash = i2;
    }
}
