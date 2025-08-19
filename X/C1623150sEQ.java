package X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sEQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1623150sEQ<T> {
    public final ArrayList<T> LIZ;
    public final ArrayList<InterfaceC1623380sEn<T>> LIZIZ;

    public final String LIZ() {
        StringBuilder sb = new StringBuilder("[");
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            sb.append(String.valueOf(it.next()));
            sb.append(", ");
        }
        sb.append("]");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public C1623150sEQ(ArrayList<T> dataList, ArrayList<InterfaceC1623380sEn<T>> listObserver) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(listObserver, "listObserver");
        this.LIZ = dataList;
        this.LIZIZ = listObserver;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        if (r4.remove(r6) != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(T r6, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ListActionEnum r7) {
        /*
            r5 = this;
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.ArrayList<T> r4 = r5.LIZ
            int[] r1 = X.C1623190sEU.LIZ
            int r0 = r7.ordinal()
            r3 = r1[r0]
            r1 = 0
            r2 = 1
            if (r3 == r2) goto L3f
            r0 = 2
            if (r3 == r0) goto L38
            r0 = 3
            if (r3 != r0) goto L47
            boolean r0 = r4.remove(r6)
            if (r0 == 0) goto L47
            r4.add(r6)
        L22:
            java.util.ArrayList<X.0sEn<T>> r0 = r5.LIZIZ
            java.util.Iterator r1 = r0.iterator()
        L28:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L46
            java.lang.Object r0 = r1.next()
            X.0sEn r0 = (X.InterfaceC1623380sEn) r0
            r0.LIZJ(r6, r7)
            goto L28
        L38:
            boolean r0 = r4.remove(r6)
            if (r0 == 0) goto L47
            goto L22
        L3f:
            r4.remove(r6)
            r4.add(r6)
            goto L22
        L46:
            return r2
        L47:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1623150sEQ.LIZIZ(java.lang.Object, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ListActionEnum):boolean");
    }
}
