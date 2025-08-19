package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0CIE, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CIE extends C0CHR {
    public boolean b;
    public boolean c;
    public Boolean d;
    public C0CIO e;

    @Override // X.C0CHV
    public final void LIZIZ() {
        this.c = true;
    }

    @Override // X.C0CHV
    public final void detach() {
        this.c = false;
        this.b = true;
        this.d = null;
        this.e = null;
        LJ();
    }

    public final void LJFF(boolean z) {
        LIZ().LJJLL(C664610PvM.LIZ(LIZ().LJJLIIJ(), false, null, z, 3));
    }

    @Override // X.C0CHR, X.C0CHV
    public final C315210CHc LIZJ(List<C0CI6> oldMergeDataList) {
        String idString;
        List arrayList;
        String str;
        Integer num;
        Integer numValueOf;
        C0CIO c0cio;
        Integer num2;
        String idString2;
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldMergeDataList, 10));
        C0CI6 c0ci6 = null;
        for (C0CI6 c0ci62 : oldMergeDataList) {
            HashMap map = new HashMap(c0ci62.LIZLLL);
            IBaseUser user = c0ci62.LIZ.getUser();
            if (user != null) {
                idString = user.getIdString();
                if (idString != null) {
                    InteractiveSongContext.x.getClass();
                    C0CID.LIZ(idString);
                }
            } else {
                idString = null;
            }
            Boolean bool = this.d;
            if (bool != null) {
                map.put("EXT_KEY_UPDATE_INTERACT_SONG_SHOW_GOLDEN_MIC", Boolean.valueOf(bool.booleanValue()));
            }
            Object obj = map.get("EXT_KEY_UPDATE_INTERACT_SONG_GOLDEN_MIC_INFO_LIST");
            if (TypeIntrinsics.isMutableList(obj)) {
                arrayList = (List) obj;
            } else {
                arrayList = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("micInfo = ");
            sb.append(this.e);
            sb.append(", currentUserId == micInfo?.userId = ");
            C0CIO c0cio2 = this.e;
            if (c0cio2 != null) {
                str = c0cio2.LIZ;
            } else {
                str = null;
            }
            sb.append(Intrinsics.areEqual(idString, str));
            sb.append(" micInfo?.action: ");
            C0CIO c0cio3 = this.e;
            if (c0cio3 != null) {
                num = c0cio3.LIZJ;
            } else {
                num = null;
            }
            sb.append(num);
            sb.append("  update list size: ");
            if (arrayList != null) {
                numValueOf = Integer.valueOf(arrayList.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            ALogger.d("InteractiveSongDataHandler", StringBuilderCache.release(sb));
            C0CIO c0cio4 = this.e;
            if ((c0cio4 != null && Intrinsics.areEqual(idString, c0cio4.LIZ)) || (c0cio = this.e) == null || (num2 = c0cio.LIZJ) == null || num2.intValue() != 0) {
                map.put("EXT_KEY_UPDATE_INTERACT_SONG_GOLDEN_MIC_INFO", this.e);
                if (arrayList == null && LinkPanelUtilKt.LIZLLL() == 28) {
                    arrayList = new ArrayList();
                    map.put("EXT_KEY_UPDATE_INTERACT_SONG_GOLDEN_MIC_INFO_LIST", arrayList);
                }
                C0CIO c0cio5 = this.e;
                if (c0cio5 != null && arrayList != null) {
                    arrayList.add(c0cio5);
                }
            }
            if (this.b) {
                if (arrayList != null) {
                    arrayList.clear();
                }
                map.put("EXT_KEY_UPDATE_INTERACT_SONG_GOLDEN_MIC_INFO_LIST", null);
            }
            C0CI6 c0ci6LIZ = C0CI6.LIZ(c0ci62, null, null, null, map, 7);
            IBaseUser user2 = c0ci6LIZ.LIZ.getUser();
            if (user2 != null) {
                idString2 = user2.getIdString();
            } else {
                idString2 = null;
            }
            if (Intrinsics.areEqual(idString2, C307660Buz.LIZJ()) && c0ci6LIZ != c0ci62) {
                c0ci6 = c0ci6LIZ;
            }
            arrayList2.add(c0ci6LIZ);
        }
        return new C315210CHc(true, arrayList2, c0ci6);
    }
}
