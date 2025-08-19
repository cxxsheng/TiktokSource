package X;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.0HRm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445310HRm extends AbstractC445230HRe implements C0HRP {
    public C0HSF LIZIZ;
    public File LIZJ;
    public final ConcurrentLinkedQueue<C0HS1> LIZLLL = new ConcurrentLinkedQueue<>();
    public final C0HS1 LJ = new C0HS1("error_data", "error_ids");

    @Override // X.AbstractC445230HRe
    public final String LJFF() {
        return "monitor_log";
    }

    @Override // X.C0HRP
    public final List<String> LIZIZ() {
        ArrayList arrayList = new ArrayList();
        File file = this.LIZJ;
        if (file != null) {
            arrayList.add(file.getAbsolutePath());
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x018f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013e A[Catch: IOException -> 0x0142, TRY_LEAVE, TryCatch #4 {IOException -> 0x0142, blocks: (B:53:0x0139, B:55:0x013e), top: B:97:0x0139 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a4 A[Catch: IOException -> 0x01a8, TRY_LEAVE, TryCatch #0 {IOException -> 0x01a8, blocks: (B:77:0x019f, B:79:0x01a4), top: B:93:0x019f }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x019f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0139 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // X.AbstractC445230HRe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(X.C445400HRv r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C445310HRm.LJI(X.0HRv):boolean");
    }
}
