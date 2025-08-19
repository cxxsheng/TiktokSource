package X;

import com.bytedance.jedi.arch.ext.list.Payload;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.112b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194774112b extends Payload {
    public final int LIZ;
    public final int LIZIZ;
    public long LIZJ;
    public final boolean LIZLLL;
    public final List<String> LJ;
    public List<String> LJFF;
    public final List<String> LJI;

    /* JADX WARN: Multi-variable type inference failed */
    public C194774112b() {
        this(false, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, 0L, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 1023);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C194774112b(boolean z, int i, int i2, int i3, long j, boolean z2, List familiarUidList, List closeFriendsUidList, List pitayaSkiiUserList) {
        super(z, i);
        Intrinsics.checkNotNullParameter(familiarUidList, "familiarUidList");
        Intrinsics.checkNotNullParameter(closeFriendsUidList, "closeFriendsUidList");
        Intrinsics.checkNotNullParameter(pitayaSkiiUserList, "pitayaSkiiUserList");
        this.LIZ = i2;
        this.LIZIZ = i3;
        this.LIZJ = j;
        this.LIZLLL = z2;
        this.LJ = familiarUidList;
        this.LJFF = closeFriendsUidList;
        this.LJI = pitayaSkiiUserList;
    }

    public /* synthetic */ C194774112b(boolean z, int i, int i2, int i3, String str, long j, boolean z2, List list, List list2, List list3, int i4) {
        this((i4 & 1) != 0 ? true : z, (i4 & 2) != 0 ? 0 : i, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3, (i4 & 32) != 0 ? 0L : j, (i4 & 64) == 0 ? z2 : false, (i4 & 128) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i4 & 256) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2, (i4 & 512) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list3);
    }
}
