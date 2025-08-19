package X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PY6, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PY6 implements C0PPX {
    public final /* synthetic */ C0PY3 LIZ;

    public C0PY6(C0PY3 c0py3) {
        this.LIZ = c0py3;
    }

    @Override // X.C0PPX
    public final void LIZ(C648750PPy lyricsDownloadInfo) {
        ArrayList<Function1<C0PYK, Unit>> arrayList;
        ArrayList<Function1<C0PYK, Unit>> arrayList2;
        Intrinsics.checkNotNullParameter(lyricsDownloadInfo, "lyricsDownloadInfo");
        long j = lyricsDownloadInfo.LIZIZ;
        C0PY8 c0py8 = this.LIZ.LIZIZ.get(Long.valueOf(j));
        if (c0py8 != null && (arrayList = c0py8.LIZ) != null && (!arrayList.isEmpty())) {
            this.LIZ.getClass();
            C0PYB c0pyb = C0PYB.LIZ;
            long j2 = lyricsDownloadInfo.LIZIZ;
            String str = lyricsDownloadInfo.LIZLLL;
            String str2 = lyricsDownloadInfo.LIZ;
            int i = lyricsDownloadInfo.LIZJ;
            c0pyb.getClass();
            C0PYA c0pyaLIZ = C0PYB.LIZ(i, j2, str, str2);
            C0PY3 c0py3 = this.LIZ;
            c0py3.getClass();
            C0PYK c0pykLIZJ = C0PY3.LIZJ(j, c0pyaLIZ);
            C0PY8 c0py82 = c0py3.LIZIZ.get(Long.valueOf(j));
            if (c0py82 != null && (arrayList2 = c0py82.LIZ) != null) {
                Iterator<Function1<C0PYK, Unit>> it = arrayList2.iterator();
                while (it.hasNext()) {
                    it.next().invoke(c0pykLIZJ);
                }
            }
        }
        this.LIZ.LIZIZ.remove(Long.valueOf(j));
    }

    @Override // X.C0PPX
    public final void LIZIZ(int i, long j, String errorMsg) {
        ArrayList<Function1<C0PYK, Unit>> arrayList;
        C0PY8 c0py8;
        ArrayList<Function1<C0PYK, Unit>> arrayList2;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        C0PY8 c0py82 = this.LIZ.LIZIZ.get(Long.valueOf(j));
        if (c0py82 != null && (arrayList = c0py82.LIZ) != null && (!arrayList.isEmpty()) && (c0py8 = this.LIZ.LIZIZ.get(Long.valueOf(j))) != null && (arrayList2 = c0py8.LIZ) != null) {
            Iterator<Function1<C0PYK, Unit>> it = arrayList2.iterator();
            while (it.hasNext()) {
                it.next().invoke(new C0PYH(j));
            }
        }
        this.LIZ.LIZIZ.remove(Long.valueOf(j));
    }
}
