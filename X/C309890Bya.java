package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309890Bya extends C0CHT {
    public boolean LIZIZ;
    public Boolean LIZJ;

    @Override // X.C0CHM
    public final void LIZIZ() {
        this.LIZIZ = true;
    }

    @Override // X.C0CHM
    public final void detach() {
        this.LIZIZ = false;
    }

    @Override // X.C0CHT, X.C0CHM
    public final C315210CHc LIZ(List<C0CI6> oldMergeDataList) {
        String idString;
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldMergeDataList, 10));
        C0CI6 c0ci6 = null;
        for (C0CI6 c0ci62 : oldMergeDataList) {
            HashMap map = new HashMap(c0ci62.LIZLLL);
            Boolean bool = this.LIZJ;
            if (bool != null) {
                map.put("EXT_KEY_UPDATE_INTERACT_SONG_SHOW_GOLDEN_MIC", Boolean.valueOf(bool.booleanValue()));
            }
            C0CI6 c0ci6LIZ = C0CI6.LIZ(c0ci62, null, null, null, map, 7);
            IBaseUser user = c0ci6LIZ.LIZ.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, C307660Buz.LIZJ()) && c0ci6LIZ != c0ci62) {
                c0ci6 = c0ci6LIZ;
            }
            arrayList.add(c0ci6LIZ);
        }
        return new C315210CHc(true, arrayList, c0ci6);
    }
}
