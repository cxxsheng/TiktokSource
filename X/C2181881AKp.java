package X;

import android.content.Intent;
import java.util.ArrayList;

/* renamed from: X.1AKp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2181881AKp implements C1ALJ {
    public InterfaceC2181891AKq LIZ;
    public C2181851AKm LIZIZ;

    @Override // X.C1ALJ
    public final void LIZJ() {
        C2181851AKm c2181851AKm = this.LIZIZ;
        if (c2181851AKm != null) {
            c2181851AKm.notifyDataSetChanged();
        }
    }

    @Override // X.C1ALJ
    public final void LIZIZ(boolean z) {
        C2181851AKm c2181851AKm = this.LIZIZ;
        if (c2181851AKm != null) {
            c2181851AKm.h = z;
            c2181851AKm.notifyDataSetChanged();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    @Override // X.C1ALJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(boolean r5) {
        /*
            r4 = this;
            X.1AKm r0 = r4.LIZIZ
            if (r0 == 0) goto L3f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.List<X.1AKN> r0 = r0.a
            java.lang.String r1 = "items"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            boolean r0 = X.C676810QZw.LIZ(r0)
            if (r0 != 0) goto L3f
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            X.1AKm r0 = r4.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.List<X.1AKN> r0 = r0.a
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r2 = r0.iterator()
        L29:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L40
            java.lang.Object r1 = r2.next()
            X.1AKN r1 = (X.C1AKN) r1
            com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment r0 = r1.LIZIZ
            boolean r0 = r0.j
            if (r0 != 0) goto L29
            r3.add(r1)
            goto L29
        L3f:
            r3 = 0
        L40:
            boolean r0 = X.C676810QZw.LIZ(r3)
            if (r0 != 0) goto L5d
            if (r3 == 0) goto L5d
            java.util.Iterator r1 = r3.iterator()
        L4c:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L5d
            java.lang.Object r0 = r1.next()
            X.1AKN r0 = (X.C1AKN) r0
            com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment r0 = r0.LIZIZ
            r0.q = r5
            goto L4c
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2181881AKp.LIZ(boolean):void");
    }

    @Override // X.C1ALJ
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (i != 1001) {
            return;
        }
        if (i2 == -1 && intent != null) {
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_choose_media_data");
            InterfaceC2181891AKq interfaceC2181891AKq = this.LIZ;
            if (interfaceC2181891AKq != null) {
                interfaceC2181891AKq.LIZJ(parcelableArrayListExtra);
                return;
            }
            return;
        }
        InterfaceC2181891AKq interfaceC2181891AKq2 = this.LIZ;
        if (interfaceC2181891AKq2 != null) {
            interfaceC2181891AKq2.LIZJ(null);
        }
    }
}
