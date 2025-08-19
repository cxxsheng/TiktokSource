package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PO3, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PO3 extends C0CHR {
    public C665210PwK b;

    @Override // X.C0CHV
    public final void detach() {
    }

    @Override // X.C0CHV
    public final void LIZIZ() {
        C307980BvV c307980BvV = C311230C1u.LIZ;
        if (c307980BvV != null) {
            c307980BvV.LJLLLL(C0PO6.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0PO4
                @Override // X.InterfaceC308020BvZ
                public final void LIZ(AbstractC307990BvW store, Object obj) {
                    C665210PwK c665210PwK;
                    Intrinsics.checkNotNullParameter(store, "store");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ShowSeatAnim ");
                    sb.append(obj);
                    C307660Buz.LIZ("SeatAnimHandler", StringBuilderCache.release(sb), false);
                    C0PO3 c0po3 = this.LIZ;
                    if (obj instanceof C665210PwK) {
                        c665210PwK = (C665210PwK) obj;
                    } else {
                        c665210PwK = null;
                    }
                    c0po3.b = c665210PwK;
                    c0po3.LJ();
                }
            });
        }
    }

    @Override // X.C0CHR, X.C0CHV
    public final C315210CHc LIZJ(List<C0CI6> oldMergeDataList) {
        String str;
        String idString;
        C0CI6 c0ci6LIZ;
        String idString2;
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldMergeDataList, 10));
        boolean z = false;
        C0CI6 c0ci6 = null;
        for (C0CI6 c0ci62 : oldMergeDataList) {
            C665210PwK c665210PwK = this.b;
            if (c665210PwK != null) {
                str = c665210PwK.LIZJ;
            } else {
                str = null;
            }
            IBaseUser user = c0ci62.LIZ.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (!Intrinsics.areEqual(str, idString)) {
                c0ci6LIZ = c0ci62;
            } else {
                HashMap map = new HashMap(c0ci62.LIZLLL);
                map.put("EXT_KEY_SEAT_ANIM_ACTION", Boolean.TRUE);
                map.put("EXT_KEY_SEAT_ANIM_ACTION_PAYLOAD", this.b);
                c0ci6LIZ = C0CI6.LIZ(c0ci62, null, null, null, map, 7);
                z = true;
            }
            IBaseUser user2 = c0ci6LIZ.LIZ.getUser();
            if (user2 != null) {
                idString2 = user2.getIdString();
            } else {
                idString2 = null;
            }
            if (Intrinsics.areEqual(idString2, C307660Buz.LIZJ()) && c0ci6LIZ != c0ci62) {
                c0ci6 = c0ci6LIZ;
            }
            arrayList.add(c0ci6LIZ);
        }
        return new C315210CHc(z, arrayList, c0ci6);
    }
}
