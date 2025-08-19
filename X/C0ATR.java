package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ATR, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ATR extends WeakReference<IRoom> implements Comparable<C0ATR> {
    public final long a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0ATR(IRoom referent) {
        super(referent);
        Intrinsics.checkNotNullParameter(referent, "referent");
        this.a = 0L;
        this.a = System.currentTimeMillis();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int compareTo(X.C0ATR r5) {
        /*
            r4 = this;
            X.0ATR r5 = (X.C0ATR) r5
            java.lang.String r0 = "other"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r2 = r4.get()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r2 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r2
            java.lang.Object r1 = r5.get()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r1 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r1
            if (r2 == 0) goto L2d
            com.bytedance.android.livesdkapi.depend.model.live.RoomGameData r0 = r2.getRoomGameData()
            if (r0 == 0) goto L25
            if (r1 == 0) goto L23
            com.bytedance.android.livesdkapi.depend.model.live.RoomGameData r0 = r1.getRoomGameData()
            if (r0 != 0) goto L25
        L23:
            r0 = 1
            return r0
        L25:
            if (r2 == 0) goto L2d
            com.bytedance.android.livesdkapi.depend.model.live.RoomGameData r0 = r2.getRoomGameData()
            if (r0 != 0) goto L37
        L2d:
            if (r1 == 0) goto L37
            com.bytedance.android.livesdkapi.depend.model.live.RoomGameData r0 = r1.getRoomGameData()
            if (r0 == 0) goto L37
            r0 = -1
            return r0
        L37:
            long r2 = r4.a
            long r0 = r5.a
            int r0 = kotlin.jvm.internal.Intrinsics.compare(r2, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ATR.compareTo(java.lang.Object):int");
    }
}
