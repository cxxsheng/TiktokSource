package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.socialrelation.relation.friend.SRFriendListSortBy;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ErM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381850ErM extends AbstractC381960ErX implements InterfaceC381970ErY {
    public static final /* synthetic */ int LJ = 0;
    public boolean LIZIZ;
    public final SRFriendListSortBy LIZJ;
    public C381950ErW LIZLLL;

    @Override // X.InterfaceC381970ErY
    public final List<ApiTable> LIZ() {
        return CollectionsKt__CollectionsKt.mutableListOf(ApiTable.Friend, ApiTable.BasicUser);
    }

    @Override // X.AbstractC382070Eri
    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onlyUid:");
        sb.append(false);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C381850ErM(String key) {
        super(key);
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZIZ = true;
        this.LIZJ = SRFriendListSortBy.AFFINITY;
    }
}
