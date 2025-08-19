package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08sW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2296908sW {
    public final Aweme LIZ;
    public final ArrayList<CoCreatorStruct> LIZIZ;
    public final List<CoCreatorStruct> LIZJ;
    public final int LIZLLL;

    public static CoCreatorStruct LIZ(User user) {
        CoCreatorStruct coCreatorStruct = new CoCreatorStruct();
        coCreatorStruct.uid = user.getUid();
        coCreatorStruct.secUid = user.getSecUid();
        coCreatorStruct.nickname = user.getNickname();
        coCreatorStruct.avatarThumb = user.getAvatarThumb();
        coCreatorStruct.followStatus = user.getFollowStatus();
        return coCreatorStruct;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2296908sW(String fromUser, Aweme aweme) {
        int i;
        List<CoCreatorStruct> list;
        List<CoCreatorStruct> list2;
        List<CoCreatorStruct> list3;
        Intrinsics.checkNotNullParameter(fromUser, "fromUser");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
        ArrayList<CoCreatorStruct> arrayList = new ArrayList<>();
        this.LIZIZ = arrayList;
        this.LIZJ = arrayList;
        CooperationInfoStruct cooperationInfoStruct = aweme.cooperationInfo;
        if (cooperationInfoStruct != null) {
            i = (int) cooperationInfoStruct.acceptedNums;
        } else {
            i = 0;
        }
        this.LIZLLL = i;
        if (fromUser.length() == 0) {
            fromUser = aweme.getAuthorUid();
            Intrinsics.checkNotNullExpressionValue(fromUser, "getAuthorUid(...)");
        }
        if (Intrinsics.areEqual(fromUser, aweme.getAuthorUid())) {
            User author = aweme.getAuthor();
            if (author != null) {
                arrayList.add(LIZ(author));
            }
            CooperationInfoStruct cooperationInfoStruct2 = aweme.cooperationInfo;
            if (cooperationInfoStruct2 != null && (list3 = cooperationInfoStruct2.coCreators) != null) {
                arrayList.addAll(list3);
                return;
            }
            return;
        }
        CooperationInfoStruct cooperationInfoStruct3 = aweme.cooperationInfo;
        if (cooperationInfoStruct3 != null && (list2 = cooperationInfoStruct3.coCreators) != null) {
            Iterator<T> it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((CoCreatorStruct) next).uid, fromUser)) {
                    if (next != null) {
                        this.LIZIZ.add(next);
                    }
                }
            }
        }
        User author2 = this.LIZ.getAuthor();
        if (author2 != null) {
            this.LIZIZ.add(LIZ(author2));
        }
        CooperationInfoStruct cooperationInfoStruct4 = this.LIZ.cooperationInfo;
        if (cooperationInfoStruct4 == null || (list = cooperationInfoStruct4.coCreators) == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(((CoCreatorStruct) obj).uid, fromUser)) {
                arrayList2.add(obj);
            }
        }
        this.LIZIZ.addAll(arrayList2);
    }
}
