package X;

import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ClS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2243951ClS {
    public static final /* synthetic */ int LIZ = 0;

    public static C2244061Cld LIZ(final int i, final String groupId, final String discoverFrom) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(discoverFrom, "discoverFrom");
        C2244061Cld c2244061Cld = new C2244061Cld(discoverFrom);
        c2244061Cld.LIZLLL = new AbstractC2243991ClW(i, groupId, discoverFrom) { // from class: X.1ClU
            @Override // X.InterfaceC2244081Clf
            public final String getName() {
                return "SugMentionStrategy";
            }

            {
                Intrinsics.checkNotNullParameter(groupId, "groupId");
                Intrinsics.checkNotNullParameter(discoverFrom, "discoverFrom");
            }

            @Override // X.InterfaceC2244081Clf
            public final void LIZJ(String keyword, SummonFriendList summonFriendList, boolean z) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                LIZLLL(keyword, summonFriendList);
            }
        };
        return c2244061Cld;
    }
}
