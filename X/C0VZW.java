package X;

import android.text.TextUtils;
import com.ss.android.account.TTAccountInit;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0VZW, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VZW implements InterfaceC449270Hco, C0VTY {
    public static volatile C0VZW c;
    public boolean a;
    public String b;

    public static C0VZW LJJIIZI() {
        if (c == null) {
            synchronized (C0VZW.class) {
                if (c == null) {
                    c = new C0VZW();
                }
            }
        }
        return c;
    }

    @Override // X.InterfaceC449270Hco
    public final String getSecUid() {
        return C810020VjJ.LJIILJJIL(TTAccountInit.getConfig().getApplicationContext()).getSecUserId();
    }

    public C0VZW() {
        this.b = "";
        C810020VjJ.LJIILJJIL(TTAccountInit.getConfig().getApplicationContext()).LJIIJ(this);
        this.b = getSecUid();
        this.a = !TextUtils.isEmpty(r0);
    }

    @Override // X.InterfaceC449270Hco
    public final void LJJJJL(InterfaceC449280Hcp interfaceC449280Hcp) {
        final C0VZX c0vzx = new C0VZX(this, interfaceC449280Hcp);
        AbstractC803990VZa.LIZ.execute(new RunnableC804000VZb(new AbstractC803990VZa<List<C804010VZc>>() { // from class: X.0VZY
            public final /* synthetic */ int LIZJ = 0;
            public final /* synthetic */ Object LIZLLL = null;

            /* JADX WARN: Removed duplicated region for block: B:47:0x006d A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // X.AbstractC803990VZa
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.List<X.C804010VZc> LIZ() throws java.lang.Throwable {
                /*
                    r24 = this;
                    X.0HwC r12 = X.C461300HwD.LIZ
                    r0 = r24
                    int r11 = r0.LIZJ
                    java.lang.Object r3 = r0.LIZLLL
                    boolean r0 = r12.LIZ()
                    r2 = 0
                    if (r0 == 0) goto Ldd
                    java.util.ArrayList r10 = new java.util.ArrayList
                    r10.<init>()
                    r1 = 1
                    java.lang.String[] r9 = new java.lang.String[r1]
                    java.lang.String r0 = java.lang.String.valueOf(r3)
                    r8 = 0
                    r9[r8] = r0
                    r7 = 5
                    r6 = 4
                    r5 = 3
                    r4 = 2
                    if (r11 == 0) goto L63
                    if (r11 == r1) goto L58
                    if (r11 == r4) goto L4d
                    if (r11 == r5) goto L42
                    if (r11 == r6) goto L37
                    if (r11 != r7) goto L6b
                    android.database.sqlite.SQLiteDatabase r3 = r12.LIZIZ     // Catch: java.lang.Exception -> Lbe java.lang.Throwable -> Ld6
                    java.lang.String r0 = "select * from login_info where time in (select max(time) from login_info group by uid)order by time desc"
                    android.database.Cursor r2 = r3.rawQuery(r0, r2)     // Catch: java.lang.Exception -> Lbe java.lang.Throwable -> Ld6
                    goto L6b
                L37:
                    if (r3 == 0) goto L6b
                    android.database.sqlite.SQLiteDatabase r3 = r12.LIZIZ     // Catch: java.lang.Exception -> Lbe java.lang.Throwable -> Ld6
                    java.lang.String r0 = "select * from login_info where uid=?"
                    android.database.Cursor r2 = r3.rawQuery(r0, r9)     // Catch: java.lang.Exception -> Lbe java.lang.Throwable -> Ld6
                    goto L6b
                L42:
                    if (r3 == 0) goto L6b
                    android.database.sqlite.SQLiteDatabase r3 = r12.LIZIZ     // Catch: java.lang.Exception -> Lbe java.lang.Throwable -> Ld6
                    java.lang.String r0 = "select * from login_info where info=?"
                    android.database.Cursor r2 = r3.rawQuery(r0, r9)     // Catch: java.lang.Exception -> Lbe java.lang.Throwable -> Ld6
                    goto L6b
                L4d:
                    if (r3 == 0) goto L6b
                    android.database.sqlite.SQLiteDatabase r3 = r12.LIZIZ     // Catch: java.lang.Exception -> Lbe java.lang.Throwable -> Ld6
                    java.lang.String r0 = "select * from login_info where type=?"
                    android.database.Cursor r2 = r3.rawQuery(r0, r9)     // Catch: java.lang.Exception -> Lbe java.lang.Throwable -> Ld6
                    goto L6b
                L58:
                    if (r3 == 0) goto L6b
                    android.database.sqlite.SQLiteDatabase r3 = r12.LIZIZ     // Catch: java.lang.Exception -> Lbe java.lang.Throwable -> Ld6
                    java.lang.String r0 = "select * from login_info where time=?"
                    android.database.Cursor r2 = r3.rawQuery(r0, r9)     // Catch: java.lang.Exception -> Lbe java.lang.Throwable -> Ld6
                    goto L6b
                L63:
                    android.database.sqlite.SQLiteDatabase r3 = r12.LIZIZ     // Catch: java.lang.Exception -> Lbe java.lang.Throwable -> Ld6
                    java.lang.String r0 = "select * from login_info"
                    android.database.Cursor r2 = r3.rawQuery(r0, r2)     // Catch: java.lang.Exception -> Lbe java.lang.Throwable -> Ld6
                L6b:
                    if (r2 == 0) goto Ld5
                    int r3 = r2.getCount()     // Catch: java.lang.Throwable -> Lba java.lang.Exception -> Lbc
                    if (r3 <= 0) goto Lb6
                    r0 = 0
                L74:
                    if (r0 >= r3) goto Lb6
                    r2.moveToPosition(r0)     // Catch: java.lang.Throwable -> Lba java.lang.Exception -> Lbc
                    long r12 = r2.getLong(r8)     // Catch: java.lang.Throwable -> Lba java.lang.Exception -> Lbc
                    int r14 = r2.getInt(r1)     // Catch: java.lang.Throwable -> Lba java.lang.Exception -> Lbc
                    java.lang.String r15 = r2.getString(r4)     // Catch: java.lang.Throwable -> Lba java.lang.Exception -> Lbc
                    long r16 = r2.getLong(r5)     // Catch: java.lang.Throwable -> Lba java.lang.Exception -> Lbc
                    java.lang.String r19 = r2.getString(r6)     // Catch: java.lang.Throwable -> Lba java.lang.Exception -> Lbc
                    java.lang.String r20 = r2.getString(r7)     // Catch: java.lang.Throwable -> Lba java.lang.Exception -> Lbc
                    r9 = 6
                    java.lang.String r21 = r2.getString(r9)     // Catch: java.lang.Throwable -> Lba java.lang.Exception -> Lbc
                    r9 = 7
                    java.lang.String r22 = r2.getString(r9)     // Catch: java.lang.Throwable -> Lba java.lang.Exception -> Lbc
                    r9 = 8
                    java.lang.String r18 = r2.getString(r9)     // Catch: java.lang.Throwable -> Lba java.lang.Exception -> Lbc
                    r9 = 9
                    java.lang.String r9 = r2.getString(r9)     // Catch: java.lang.Throwable -> Lba java.lang.Exception -> Lbc
                    X.0Hx6 r23 = X.C461840Hx5.LIZ(r9)     // Catch: java.lang.Throwable -> Lba java.lang.Exception -> Lbc
                    X.0VZc r11 = new X.0VZc     // Catch: java.lang.Throwable -> Lba java.lang.Exception -> Lbc
                    r11.<init>(r12, r14, r15, r16, r18, r19, r20, r21, r22, r23)     // Catch: java.lang.Throwable -> Lba java.lang.Exception -> Lbc
                    r10.add(r11)     // Catch: java.lang.Throwable -> Lba java.lang.Exception -> Lbc
                    int r0 = r0 + 1
                    goto L74
                Lb6:
                    r2.close()     // Catch: java.lang.Throwable -> Lba java.lang.Exception -> Lbc
                    return r10
                Lba:
                    r0 = move-exception
                    goto Ld7
                Lbc:
                    r5 = move-exception
                    goto Lbf
                Lbe:
                    r5 = move-exception
                Lbf:
                    java.lang.String r4 = "c.b.sd.ac.sav8.dat1.DBService"
                    java.lang.String r3 = "queryDatas"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r3, r1, r0)     // Catch: java.lang.Throwable -> Ld6
                    X.C0VRW.LIZ(r5)     // Catch: java.lang.Throwable -> Ld6
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r5)     // Catch: java.lang.Throwable -> Ld6
                    if (r2 == 0) goto Ld5
                    r2.close()
                Ld5:
                    return r10
                Ld6:
                    r0 = move-exception
                Ld7:
                    if (r2 == 0) goto Ldc
                    r2.close()
                Ldc:
                    throw r0
                Ldd:
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0VZY.LIZ():java.lang.Object");
            }

            @Override // X.AbstractC803990VZa
            public final void LIZIZ(List<C804010VZc> list) {
                List<C804010VZc> list2 = list;
                if (c0vzx != null) {
                    if (list2 != null && list2.size() != 0) {
                        C0VZX c0vzx2 = (C0VZX) c0vzx;
                        c0vzx2.getClass();
                        ArrayList arrayList = new ArrayList();
                        C810020VjJ c810020VjJLJIILJJIL = C810020VjJ.LJIILJJIL(TTAccountInit.getConfig().getApplicationContext());
                        boolean z = false;
                        for (C804010VZc c804010VZc : list2) {
                            if (!z && !TextUtils.isEmpty(c804010VZc.LJ) && c804010VZc.LJ.equals(c810020VjJLJIILJJIL.getSecUserId())) {
                                z = true;
                            }
                            arrayList.add(new C449260Hcn(c804010VZc.LIZLLL, c804010VZc.LJ, c804010VZc.LJFF, c804010VZc.LJI));
                        }
                        if (!z && c0vzx2.LIZIZ.a) {
                            arrayList.add(new C449260Hcn(c810020VjJLJIILJJIL.getUserId(), c810020VjJLJIILJJIL.getSecUserId(), c810020VjJLJIILJJIL.LJIIJJI(), c810020VjJLJIILJJIL.s.LIZ()));
                        }
                        c0vzx2.LIZ.onSucc(arrayList);
                        return;
                    }
                    C0VZX c0vzx3 = (C0VZX) c0vzx;
                    c0vzx3.getClass();
                    C810020VjJ c810020VjJLJIILJJIL2 = C810020VjJ.LJIILJJIL(TTAccountInit.getConfig().getApplicationContext());
                    ArrayList arrayList2 = new ArrayList();
                    if (c0vzx3.LIZIZ.a) {
                        arrayList2.add(new C449260Hcn(c810020VjJLJIILJJIL2.getUserId(), c810020VjJLJIILJJIL2.getSecUserId(), c810020VjJLJIILJJIL2.LJIIJJI(), c810020VjJLJIILJJIL2.s.LIZ()));
                    }
                    c0vzx3.LIZ.onSucc(arrayList2);
                }
            }
        }));
    }

    @Override // X.C0VTY
    public void onReceiveAccountEvent(C0VMA c0vma) {
        int i = c0vma.LIZ;
        if (i != 1 && i != 2) {
            if (!this.a) {
                String secUid = getSecUid();
                if (!this.a) {
                    C0I1Q.LIZ(new C449240Hcl(secUid));
                    this.b = secUid;
                    this.a = true;
                    return;
                }
                return;
            }
            String secUid2 = getSecUid();
            if (this.b.equals(secUid2)) {
                return;
            }
            this.b = secUid2;
            C0I1Q.LIZ(new C449250Hcm(secUid2));
            return;
        }
        this.a = false;
        this.b = "";
        C0I1Q.LIZ(new Object() { // from class: X.0VZg
        });
    }
}
