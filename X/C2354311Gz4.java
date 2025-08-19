package X;

import android.content.Context;
import android.util.SparseArray;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Gz4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2354311Gz4 implements InterfaceC1640410sgG {
    public static final SparseArray<InterfaceC1640390sgE> LIZIZ = new SparseArray<>(2);
    public static int LIZJ;
    public static C2354311Gz4 LIZLLL;
    public final Context LIZ;

    public static C2354311Gz4 LIZLLL() {
        if (LIZLLL == null) {
            LIZLLL = new C2354311Gz4(((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).getHostContext());
        }
        return LIZLLL;
    }

    public C2354311Gz4(Context context) {
        this.LIZ = context.getApplicationContext();
    }

    @Override // X.InterfaceC1640410sgG
    public final InterfaceC1640390sgE get(int i) {
        return LIZIZ.get(i);
    }

    @Override // X.InterfaceC1640410sgG
    public final void release(int i) {
        SparseArray<InterfaceC1640390sgE> sparseArray = LIZIZ;
        InterfaceC1640390sgE interfaceC1640390sgE = sparseArray.get(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("manager release() called with [");
        sb.append(interfaceC1640390sgE);
        sb.append("]");
        C21223317um.LIZ("GiftCtlManager", StringBuilderCache.release(sb));
        if (interfaceC1640390sgE == null) {
            return;
        }
        interfaceC1640390sgE.release();
        sparseArray.remove(i);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("release player ");
        sb2.append(i);
        C21223317um.LIZLLL("GiftCtlManager", StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
    @Override // X.InterfaceC1640410sgG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C2354331Gz6 LIZJ(androidx.lifecycle.LifecycleOwner r11) throws java.lang.SecurityException {
        /*
            r10 = this;
            X.1Gz6 r5 = new X.1Gz6
            android.content.Context r0 = r10.LIZ
            r5.<init>(r0)
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r5.LIZIZ = r11
            r0 = 19
            kotlin.jvm.internal.AFLambdaS349S0000000_51 r0 = kotlin.jvm.internal.AFLambdaS349S0000000_51.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS349S0000000_51 r0 = (kotlin.jvm.internal.AFLambdaS349S0000000_51) r0
            android.content.Context r7 = r5.LIZ
            if (r7 != 0) goto L1e
            r0.invoke()
        L1d:
            return r5
        L1e:
            X.1GzU r0 = r5.LIZLLL
            if (r0 == 0) goto L25
            r0.release()
        L25:
            r8 = 0
            r5.LJII = r8
            X.1GaQ r6 = new X.1GaQ
            r6.<init>()
            android.content.Context r0 = r5.LIZ
            r6.LIZ = r0
            r6.LIZIZ = r11
            r9 = 1
            r6.LIZJ = r9
            java.lang.Boolean r0 = X.C2354331Gz6.LJIIL
            if (r0 == 0) goto La0
            boolean r1 = r0.booleanValue()
        L3e:
            if (r1 == 0) goto L54
            kotlin.properties.ReadOnlyProperty r2 = X.C1640800sgt.LJJIIZ
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C1640800sgt.LIZ
            r0 = 29
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r8, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r6.LJIIJJI = r0
        L54:
            int r1 = X.C1640800sgt.LJFF()
            if (r1 != r9) goto L91
            boolean r0 = X.C1649330sue.LJIILJJIL()
            if (r0 != 0) goto L9a
            X.1FRC r0 = new X.1FRC
            r0.<init>()
        L65:
            r5.LJII = r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            X.1GzU r1 = new X.1GzU
            r1.<init>(r6, r0)
            r5.LIZLLL = r1
            X.1GzK r0 = r5.LJIIIZ
            r1.h = r0
            X.1GzB r0 = r5.LJIIJ
            r1.LIZIZ(r0)
            X.1GzU r1 = r5.LIZLLL
            if (r1 == 0) goto L82
            X.1GzE r0 = r5.LJIIJJI
            r1.w = r0
        L82:
            boolean r0 = r1 instanceof X.C2354571GzU
            if (r0 == 0) goto L1d
            if (r1 == 0) goto L1d
            X.1GzF r0 = new X.1GzF
            r0.<init>()
            r1.LJIIZILJ(r0)
            return r5
        L91:
            r0 = 4
            if (r1 != r0) goto L9a
            X.17yL r0 = new X.17yL
            r0.<init>(r7)
            goto L65
        L9a:
            X.17yT r0 = new X.17yT
            r0.<init>(r7)
            goto L65
        La0:
            java.lang.Class<X.1GaQ> r0 = X.C2339031GaQ.class
            java.lang.reflect.Method[] r4 = r0.getDeclaredMethods()
            java.lang.String r0 = "getDeclaredMethods(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            int r3 = r4.length
            r2 = 0
        Lad:
            if (r2 >= r3) goto Lc9
            r0 = r4[r2]
            java.lang.String r1 = r0.getName()
            java.lang.String r0 = "setEnableElementEvent"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lc6
            r1 = 1
        Lbe:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            X.C2354331Gz6.LJIIL = r0
            goto L3e
        Lc6:
            int r2 = r2 + 1
            goto Lad
        Lc9:
            r1 = 0
            goto Lbe
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2354311Gz4.LIZJ(androidx.lifecycle.LifecycleOwner):X.1Gz6");
    }

    @Override // X.InterfaceC1640410sgG
    public final InterfaceC1640390sgE LIZ(int i, FragmentActivity fragmentActivity) {
        int i2 = LIZJ;
        if (i == i2 && get(i2) != null) {
            return get(LIZJ);
        }
        LIZJ = i;
        C2354261Gyz c2354261Gyz = new C2354261Gyz(this.LIZ);
        c2354261Gyz.LIZIZ(fragmentActivity);
        LIZIZ.put(i, c2354261Gyz);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create new player ");
        sb.append(i);
        C21223317um.LIZLLL("GiftCtlManager", StringBuilderCache.release(sb));
        return c2354261Gyz;
    }

    @Override // X.InterfaceC1640410sgG
    public final InterfaceC1640390sgE LIZIZ(int i, LifecycleOwner lifecycleOwner) {
        int i2 = LIZJ;
        if (i == i2 && get(i2) != null) {
            return get(LIZJ);
        }
        if (((C1640420sgH) C1640800sgt.LJIL.getValue(null, C1640800sgt.LIZ[21])).LIZ) {
            return null;
        }
        LIZJ = i;
        C2354261Gyz c2354261Gyz = new C2354261Gyz(this.LIZ);
        c2354261Gyz.LIZIZ(lifecycleOwner);
        LIZIZ.put(i, c2354261Gyz);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create new player ");
        sb.append(i);
        C21223317um.LIZLLL("GiftCtlManager", StringBuilderCache.release(sb));
        return c2354261Gyz;
    }
}
