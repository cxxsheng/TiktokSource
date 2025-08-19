package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PNr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648160PNr extends C0CHR {
    public C0PN8 b;
    public Boolean c;
    public Boolean d;

    @Override // X.C0CHV
    public final void LIZIZ() {
    }

    @Override // X.C0CHV
    public final void detach() {
        this.b = null;
        this.c = null;
        this.d = null;
        LJ();
    }

    @Override // X.C0CHR, X.C0CHV
    public final C315210CHc LIZJ(List<C0CI6> oldMergeDataList) {
        String idString;
        String idString2;
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldMergeDataList, 10));
        C0CI6 c0ci6 = null;
        for (C0CI6 c0ci62 : oldMergeDataList) {
            HashMap map = new HashMap(c0ci62.LIZLLL);
            IBaseUser user = c0ci62.LIZ.getUser();
            if (user != null && (idString2 = user.getIdString()) != null) {
                InteractiveSongContext.x.getClass();
                C0CID.LIZ(idString2);
            }
            map.put("EXT_KEY_UPDATE_HAMLET_AVATAR_POSITION", this.b);
            map.put("EXT_KEY_UPDATE_HAMLET_AVATAR_RENDING", this.c);
            map.put("EXT_KEY_UPDATE_REQUEST_SONG_OPEN", this.d);
            C0CI6 c0ci6LIZ = C0CI6.LIZ(c0ci62, null, null, null, map, 7);
            IBaseUser user2 = c0ci6LIZ.LIZ.getUser();
            if (user2 != null) {
                idString = user2.getIdString();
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
