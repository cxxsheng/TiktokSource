package X;

import android.content.Context;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.11Yf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19561011Yf {
    public static C19561011Yf LIZLLL;
    public static final String LJ = C19561011Yf.class.getSimpleName();
    public int LIZ;
    public InterfaceC1282204tF LIZIZ;
    public final List<C11ZA> LIZJ;

    public static C19561011Yf LIZ() {
        if (LIZLLL == null) {
            synchronized (C19562611Yv.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C19561011Yf();
                }
            }
        }
        return LIZLLL;
    }

    public C19561011Yf() {
        ArrayList arrayList = new ArrayList();
        this.LIZJ = arrayList;
        arrayList.add(new C19564411Zn());
        arrayList.add(new C11ZA() { // from class: X.11Z5
            @Override // X.C11ZA
            public final boolean LIZ(C11XA c11xa, int i, InterfaceC19563411Zd interfaceC19563411Zd, boolean z, Context context, DownloadInfo downloadInfo) {
                if (c11xa == null) {
                    return false;
                }
                return C19564811Zr.LIZIZ(c11xa, downloadInfo, i, interfaceC19563411Zd, true, z, context);
            }
        });
        arrayList.add(new C19564711Zq());
        arrayList.add(new C19564911Zs());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C11XA r12, int r13, X.InterfaceC19563411Zd r14, X.InterfaceC1282204tF r15, boolean r16, android.content.Context r17) {
        /*
            r11 = this;
            r7 = r14
            r5 = r12
            if (r5 == 0) goto L14
            java.util.List<X.11ZA> r0 = r11.LIZJ
            if (r0 == 0) goto L14
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            if (r0 == 0) goto L14
            int r0 = r5.LJJIZ
            if (r0 != 0) goto L1d
        L14:
            r7.LIZ(r5)
            if (r5 != 0) goto L1d
        L19:
            r7.LIZ(r5)
            return
        L1d:
            X.11XE r0 = r5.LIZJ
            boolean r0 = r0.LJIILIIL
            if (r0 == 0) goto L71
            X.11UI r0 = r5.LIZ
            java.lang.String r0 = r0.LJJJJL
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L71
            android.content.Context r0 = X.C11XO.LIZ()
            X.11Ue r1 = X.C19550511Ue.LIZLLL(r0)
            X.11UI r0 = r5.LIZ
            java.lang.String r0 = r0.LJJJJL
            r1.getClass()
            com.ss.android.socialbase.downloader.model.DownloadInfo r10 = X.C19550511Ue.LIZJ(r0)
        L40:
            if (r10 != 0) goto L50
            android.content.Context r0 = X.C11XO.LIZ()
            com.ss.android.socialbase.downloader.downloader.Downloader r1 = com.ss.android.socialbase.downloader.downloader.Downloader.getInstance(r0)
            int r0 = r5.LJFF
            com.ss.android.socialbase.downloader.model.DownloadInfo r10 = r1.getDownloadInfo(r0)
        L50:
            if (r10 == 0) goto L19
            java.lang.String r1 = "application/vnd.android.package-archive"
            java.lang.String r0 = r10.getMimeType()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L19
            boolean r0 = r5.LJJL
            if (r0 != 0) goto L19
            boolean r0 = X.C11X4.LJIILL(r5)
            if (r0 != 0) goto L19
            if (r15 == 0) goto L6c
            r11.LIZIZ = r15
        L6c:
            int r0 = r5.LJJIZ
            if (r0 != 0) goto L85
            return
        L71:
            android.content.Context r0 = X.C11XO.LIZ()
            X.11Ue r1 = X.C19550511Ue.LIZLLL(r0)
            X.11UI r0 = r5.LIZ
            java.lang.String r0 = r0.LJIIJ
            r1.getClass()
            com.ss.android.socialbase.downloader.model.DownloadInfo r10 = X.C19550511Ue.LIZIZ(r0)
            goto L40
        L85:
            int r2 = r5.LJJLIIIIJ
            int r0 = r11.LIZ
            if (r2 >= r0) goto Lcd
            java.lang.String r3 = X.C19561011Yf.LJ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "已展示暂停挽留弹窗的次数未达上限,目前的次数为:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r2 = "handlePauseWithCancel"
            X.C11W1.LJ(r3, r2, r0)
            java.util.List<X.11ZA> r0 = r11.LIZJ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        Laa:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lcd
            java.lang.Object r4 = r1.next()
            X.11ZA r4 = (X.C11ZA) r4
            boolean r0 = r4 instanceof X.C11Z5
            if (r0 != 0) goto Lc2
            boolean r0 = r4 instanceof X.C19564711Zq
            if (r0 != 0) goto Lc2
            boolean r0 = r4 instanceof X.C19561011Yf
            if (r0 == 0) goto Ld1
        Lc2:
            X.11UI r0 = r5.LIZ
            boolean r0 = r0.LJJIJL
            if (r0 == 0) goto Ld1
            java.lang.String r0 = "来自下载管理页面,不展示暂停挽留弹窗"
            X.C11W1.LJ(r3, r2, r0)
        Lcd:
            r7.LIZ(r5)
            return
        Ld1:
            r8 = r16
            r6 = r13
            r9 = r17
            boolean r0 = r4.LIZ(r5, r6, r7, r8, r9, r10)
            if (r0 == 0) goto Laa
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19561011Yf.LIZIZ(X.11XA, int, X.11Zd, X.04tF, boolean, android.content.Context):void");
    }
}
