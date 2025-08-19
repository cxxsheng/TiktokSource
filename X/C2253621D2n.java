package X;

import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.recommend.list.model.FamiliarRecommendUserListResponse;
import com.ss.ugc.aweme.FriendRecommendLabelUserStruct;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D2n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253621D2n implements C1D3E {
    public C1D36 LIZ;
    public C1D35 LIZIZ;
    public final HashSet<String> LIZJ = new HashSet<>();

    @Override // X.C1D3E
    public final void LIZ(FamiliarRecommendUserListResponse response) {
        ArrayList arrayList;
        int size;
        Intrinsics.checkNotNullParameter(response, "response");
        List<FriendRecommendLabelUserStruct> listLJJLIIIJLLLLLLLZ = response.LJJLIIIJLLLLLLLZ();
        int iIntValue = 0;
        if (listLJJLIIIJLLLLLLLZ != null && !listLJJLIIIJLLLLLLLZ.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            List<FriendRecommendLabelUserStruct> listLJJLIIIJLLLLLLLZ2 = response.LJJLIIIJLLLLLLLZ();
            if (listLJJLIIIJLLLLLLLZ2 != null && !listLJJLIIIJLLLLLLLZ2.isEmpty()) {
                arrayList = new ArrayList();
                for (FriendRecommendLabelUserStruct friendRecommendLabelUserStruct : listLJJLIIIJLLLLLLLZ2) {
                    RelationLabelUser relationLabelUser = friendRecommendLabelUserStruct.user;
                    if (relationLabelUser != null) {
                        this.LIZJ.add(String.valueOf(relationLabelUser.getUid()));
                        arrayList.add(friendRecommendLabelUserStruct);
                    }
                }
            } else {
                arrayList = new ArrayList();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(new C19447710w4(1000, (FriendRecommendLabelUserStruct) it.next(), 4));
            }
            C1D35 c1d35 = this.LIZIZ;
            if (c1d35 != null) {
                Integer numLJJLIIIJLJLI = response.LJJLIIIJLJLI();
                if (numLJJLIIIJLJLI != null) {
                    size = numLJJLIIIJLJLI.intValue();
                } else {
                    size = arrayList2.size();
                }
                c1d35.onLoadLikeUserResult(arrayList2, size);
                return;
            }
            return;
        }
        C1D35 c1d352 = this.LIZIZ;
        if (c1d352 != null) {
            Integer numLJJLIIIJLJLI2 = response.LJJLIIIJLJLI();
            if (numLJJLIIIJLJLI2 != null) {
                iIntValue = numLJJLIIIJLJLI2.intValue();
            }
            c1d352.onLoadLikeUserEmpty(iIntValue);
        }
    }
}
