package X;

import com.bytedance.android.live.liveinteract.api.utils.LiveSeiCreator;
import com.bytedance.android.live.liveinteract.utils.CheckLinkIdUtils;
import com.bytedance.android.livelinksdk.model.Config;

/* renamed from: X.0PBt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645060PBt implements InterfaceC641520OzD {
    public final double LIZ;
    public final double LIZIZ;
    public final double LIZJ;
    public final double LIZLLL;
    public final double LJ;
    public final InterfaceC645080PBv LJFF;
    public Config LJI;
    public final LiveSeiCreator LJII;
    public final CheckLinkIdUtils LJIIIIZZ = new CheckLinkIdUtils();

    @Override // X.InterfaceC641520OzD
    public final boolean LIZ(C641810Ozg c641810Ozg, C641880Ozn c641880Ozn) {
        return false;
    }

    public C645060PBt(C640880OyB c640880OyB, InterfaceC645080PBv interfaceC645080PBv) {
        this.LJFF = interfaceC645080PBv;
        int i = c640880OyB.LIZ;
        int i2 = c640880OyB.LIZIZ;
        double d = (i * 1.0f) / 360.0f;
        double d2 = ((i2 * 1.0f) / 640.0f) * 78.0d;
        double d3 = i;
        double d4 = d2 / d3;
        this.LIZ = d4;
        double d5 = i2;
        this.LIZIZ = d2 / d5;
        this.LIZJ = (1.0d - d4) - ((9.0d * d) / d3);
        this.LIZLLL = (70.0d * d) / d5;
        this.LJ = (d * 6.0d) / d5;
        this.LJII = new LiveSeiCreator();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0194 A[EDGE_INSN: B:44:0x0194->B:46:0x0197 BREAK  A[LOOP:3: B:38:0x0176->B:43:0x0190]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x019a A[Catch: JSONException -> 0x02db, TryCatch #0 {JSONException -> 0x02db, blocks: (B:41:0x0188, B:43:0x0190, B:49:0x01c0, B:50:0x01c5, B:51:0x01da, B:53:0x01e0, B:55:0x01ec, B:61:0x0218, B:62:0x021b, B:66:0x0250, B:70:0x025c, B:60:0x0212, B:71:0x0264, B:48:0x019a), top: B:94:0x0188 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01e0 A[Catch: JSONException -> 0x02db, TryCatch #0 {JSONException -> 0x02db, blocks: (B:41:0x0188, B:43:0x0190, B:49:0x01c0, B:50:0x01c5, B:51:0x01da, B:53:0x01e0, B:55:0x01ec, B:61:0x0218, B:62:0x021b, B:66:0x0250, B:70:0x025c, B:60:0x0212, B:71:0x0264, B:48:0x019a), top: B:94:0x0188 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0286 A[Catch: JSONException -> 0x02de, TRY_ENTER, TryCatch #1 {JSONException -> 0x02de, blocks: (B:24:0x011b, B:25:0x0128, B:27:0x012e, B:28:0x013a, B:31:0x015b, B:33:0x0163, B:35:0x0169, B:38:0x0176, B:40:0x017c, B:72:0x0277, B:76:0x0286, B:78:0x028a, B:82:0x02b3, B:84:0x02b9, B:85:0x02c6, B:79:0x0297, B:81:0x029d), top: B:96:0x011b }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x028a A[Catch: JSONException -> 0x02de, TryCatch #1 {JSONException -> 0x02de, blocks: (B:24:0x011b, B:25:0x0128, B:27:0x012e, B:28:0x013a, B:31:0x015b, B:33:0x0163, B:35:0x0169, B:38:0x0176, B:40:0x017c, B:72:0x0277, B:76:0x0286, B:78:0x028a, B:82:0x02b3, B:84:0x02b9, B:85:0x02c6, B:79:0x0297, B:81:0x029d), top: B:96:0x011b }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02b9 A[Catch: JSONException -> 0x02de, TryCatch #1 {JSONException -> 0x02de, blocks: (B:24:0x011b, B:25:0x0128, B:27:0x012e, B:28:0x013a, B:31:0x015b, B:33:0x0163, B:35:0x0169, B:38:0x0176, B:40:0x017c, B:72:0x0277, B:76:0x0286, B:78:0x028a, B:82:0x02b3, B:84:0x02b9, B:85:0x02c6, B:79:0x0297, B:81:0x029d), top: B:96:0x011b }] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    @Override // X.InterfaceC641520OzD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZIZ(int r17, int r18, java.util.List<X.C641740OzZ> r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 775
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C645060PBt.LIZIZ(int, int, java.util.List):java.lang.String");
    }
}
