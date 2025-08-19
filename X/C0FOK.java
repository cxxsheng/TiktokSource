package X;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0FOK, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FOK {
    public final Function1<Object, Unit> LIZ;
    public Object LIZIZ;
    public MutableObjectIntMap<Object> LIZJ;
    public int LJIIIZ;
    public int LIZLLL = -1;
    public final C0FOL<Object> LJ = new C0FOL<>();
    public final MutableScatterMap<Object, MutableObjectIntMap<Object>> LJFF = new MutableScatterMap<>(6);
    public final MutableScatterSet<Object> LJI = new MutableScatterSet<>(6);
    public final C392820FLp<C0FOM<?>> LJII = new C392820FLp<>(new C0FOM[16]);
    public final C0FON LJIIIIZZ = new InterfaceC394000FQd() { // from class: X.0FON
        @Override // X.InterfaceC394000FQd
        public final void done() {
            C0FOK c0fok = this.LIZ;
            c0fok.LJIIIZ--;
        }

        @Override // X.InterfaceC394000FQd
        public final void start() {
            this.LIZ.LJIIIZ++;
        }
    };
    public final C0FOL<C0FOM<?>> LJIIJ = new C0FOL<>();
    public final HashMap<C0FOM<?>, Object> LJIIJJI = new HashMap<>();

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0FON] */
    public C0FOK(Function1<Object, Unit> function1) {
        this.LIZ = function1;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(kotlin.jvm.functions.Function1<java.lang.Object, java.lang.Boolean> r27) {
        /*
            Method dump skipped, instructions count: 194
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0FOK.LJ(kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0211 A[EDGE_INSN: B:108:0x0211->B:253:0x003f BREAK  A[LOOP:7: B:97:0x01d6->B:109:0x0213], PHI: r28
      0x0211: PHI (r28v32 boolean) = (r28v31 boolean), (r28v33 boolean) binds: [B:98:0x01e4, B:107:0x020f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0307 A[EDGE_INSN: B:157:0x0307->B:303:0x0317 BREAK  A[LOOP:15: B:146:0x02d1->B:158:0x0309], PHI: r28
      0x0307: PHI (r28v22 boolean) = (r28v21 boolean), (r28v23 boolean) binds: [B:147:0x02db, B:156:0x0305] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0322 A[PHI: r28
      0x0322: PHI (r28v17 boolean) = (r28v16 boolean), (r28v18 boolean) binds: [B:129:0x0276, B:163:0x0320] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x039b A[PHI: r28
      0x039b: PHI (r28v12 boolean) = (r28v11 boolean), (r28v13 boolean) binds: [B:180:0x0371, B:188:0x0399] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03fd A[EDGE_INSN: B:210:0x03fd->B:294:0x0223 BREAK  A[LOOP:19: B:200:0x03c5->B:211:0x03ff], PHI: r28
      0x03fd: PHI (r28v5 boolean) = (r28v4 boolean), (r28v6 boolean) binds: [B:201:0x03d3, B:209:0x03fb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0130 A[PHI: r28
      0x0130: PHI (r28v43 boolean) = (r28v42 boolean), (r28v44 boolean) binds: [B:22:0x007c, B:59:0x012e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ac A[PHI: r28
      0x01ac: PHI (r28v38 boolean) = (r28v37 boolean), (r28v39 boolean) binds: [B:76:0x017f, B:85:0x01aa] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(java.util.Set<? extends java.lang.Object> r37) {
        /*
            Method dump skipped, instructions count: 1200
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0FOK.LIZIZ(java.util.Set):boolean");
    }

    public final void LIZLLL(Object obj, Object obj2) {
        this.LJ.LIZJ(obj2, obj);
        if ((obj2 instanceof C0FOM) && !this.LJ.LIZIZ(obj2)) {
            this.LJIIJ.LIZLLL(obj2);
            this.LJIIJJI.remove(obj2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.Object r21, kotlin.jvm.functions.Function0 r22, kotlin.jvm.functions.Function1 r23) {
        /*
            r20 = this;
            r10 = r20
            java.lang.Object r0 = r10.LIZIZ
            r19 = r0
            androidx.collection.MutableObjectIntMap<java.lang.Object> r11 = r10.LIZJ
            int r9 = r10.LIZLLL
            r1 = r21
            r10.LIZIZ = r1
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.collection.MutableObjectIntMap<java.lang.Object>> r0 = r10.LJFF
            java.lang.Object r0 = r0.get(r1)
            androidx.collection.MutableObjectIntMap r0 = (androidx.collection.MutableObjectIntMap) r0
            r10.LIZJ = r0
            int r1 = r10.LIZLLL
            r0 = -1
            if (r1 != r0) goto L27
            X.0FR4 r0 = androidx.compose.runtime.snapshots.SnapshotKt.LJFF()
            int r0 = r0.LIZLLL()
            r10.LIZLLL = r0
        L27:
            X.0FON r0 = r10.LJIIIIZZ
            X.0FLp r3 = X.C388910F6o.LIZIZ()
            r2 = 1
            r3.LIZIZ(r0)     // Catch: java.lang.Throwable -> La5
            r0 = r23
            r1 = r22
            X.C0FQP.LIZIZ(r1, r0)     // Catch: java.lang.Throwable -> La5
            int r0 = r3.c
            int r0 = r0 - r2
            r3.LJIIL(r0)
            java.lang.Object r12 = r10.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12)
            int r8 = r10.LIZLLL
            androidx.collection.MutableObjectIntMap<java.lang.Object> r7 = r10.LIZJ
            if (r7 == 0) goto L9c
            long[] r6 = r7.metadata
            int r0 = r6.length
            int r5 = r0 + (-2)
            if (r5 < 0) goto L9c
            r4 = 0
        L51:
            r2 = r6[r4]
            long r0 = ~r2
            r13 = 7
            long r0 = r0 << r13
            long r0 = r0 & r2
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r14
            int r13 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r13 == 0) goto L97
            int r0 = r4 - r5
            int r0 = ~r0
            int r1 = r0 >>> 31
            r0 = 8
            int r14 = 8 - r1
            r13 = 0
        L6b:
            if (r13 >= r14) goto L95
            r0 = 255(0xff, double:1.26E-321)
            long r17 = r2 & r0
            r15 = 128(0x80, double:6.32E-322)
            int r0 = (r17 > r15 ? 1 : (r17 == r15 ? 0 : -1))
            if (r0 >= 0) goto L92
            int r15 = r4 << 3
            int r15 = r15 + r13
            java.lang.Object[] r0 = r7.keys
            r1 = r0[r15]
            int[] r0 = r7.values
            r0 = r0[r15]
            if (r0 == r8) goto L8a
            r10.LIZLLL(r12, r1)
            r7.removeValueAt(r15)
        L8a:
            r0 = 8
        L8c:
            long r2 = r2 >> r0
            int r13 = r13 + 1
            r0 = 8
            goto L6b
        L92:
            r0 = 8
            goto L8c
        L95:
            if (r14 != r0) goto L9c
        L97:
            if (r4 == r5) goto L9c
            int r4 = r4 + 1
            goto L51
        L9c:
            r0 = r19
            r10.LIZIZ = r0
            r10.LIZJ = r11
            r10.LIZLLL = r9
            return
        La5:
            r1 = move-exception
            int r0 = r3.c
            int r0 = r0 - r2
            r3.LJIIL(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0FOK.LIZ(java.lang.Object, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.Object r21, int r22, java.lang.Object r23, androidx.collection.MutableObjectIntMap<java.lang.Object> r24) {
        /*
            r20 = this;
            r10 = r20
            int r0 = r10.LJIIIZ
            if (r0 <= 0) goto L7
            return
        L7:
            r0 = -1
            r1 = r24
            r2 = r22
            r9 = r21
            int r12 = r1.put(r9, r2, r0)
            boolean r0 = r9 instanceof X.C0FOM
            r8 = 2
            if (r0 == 0) goto L7c
            if (r12 == r2) goto L7c
            r0 = r9
            X.0FOM r0 = (X.C0FOM) r0
            X.0FQb r2 = r0.LJIIJ()
            java.util.HashMap<X.0FOM<?>, java.lang.Object> r1 = r10.LJIIJJI
            java.lang.Object r0 = r2.LJFF
            r1.put(r9, r0)
            androidx.collection.ObjectIntMap<X.0FRD> r0 = r2.LJ
            X.0FOL<X.0FOM<?>> r13 = r10.LJIIJ
            r13.LIZLLL(r9)
            java.lang.Object[] r11 = r0.keys
            long[] r7 = r0.metadata
            int r6 = r7.length
            int r6 = r6 - r8
            if (r6 < 0) goto L7c
            r5 = 0
        L37:
            r3 = r7[r5]
            long r0 = ~r3
            r2 = 7
            long r0 = r0 << r2
            long r0 = r0 & r3
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r14
            int r2 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r2 == 0) goto L77
            int r0 = r5 - r6
            int r0 = ~r0
            int r0 = r0 >>> 31
            r15 = 8
            int r14 = 8 - r0
            r2 = 0
        L51:
            if (r2 >= r14) goto L75
            r0 = 255(0xff, double:1.26E-321)
            long r18 = r3 & r0
            r16 = 128(0x80, double:6.32E-322)
            int r0 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r0 >= 0) goto L71
            int r0 = r5 << 3
            int r0 = r0 + r2
            r1 = r11[r0]
            X.0FRD r1 = (X.C0FRD) r1
            boolean r0 = r1 instanceof X.C0FRC
            if (r0 == 0) goto L6e
            r0 = r1
            X.0FRC r0 = (X.C0FRC) r0
            r0.LJIIZILJ(r8)
        L6e:
            r13.LIZ(r1, r9)
        L71:
            long r3 = r3 >> r15
            int r2 = r2 + 1
            goto L51
        L75:
            if (r14 != r15) goto L7c
        L77:
            if (r5 == r6) goto L7c
            int r5 = r5 + 1
            goto L37
        L7c:
            r0 = -1
            if (r12 != r0) goto L90
            boolean r0 = r9 instanceof X.C0FRC
            if (r0 == 0) goto L89
            r0 = r9
            X.0FRC r0 = (X.C0FRC) r0
            r0.LJIIZILJ(r8)
        L89:
            X.0FOL<java.lang.Object> r0 = r10.LJ
            r1 = r23
            r0.LIZ(r9, r1)
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0FOK.LIZJ(java.lang.Object, int, java.lang.Object, androidx.collection.MutableObjectIntMap):void");
    }
}
