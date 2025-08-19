package X;

import com.ss.android.ugc.aweme.story.api.model.AwemeWithComment;
import com.ss.android.ugc.aweme.story.api.model.IdWithScoreStruct;
import com.ss.android.ugc.aweme.story.api.model.LifeStory;
import com.ss.android.ugc.aweme.story.api.model.UserStory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IteratorsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Ev, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20529815Ev {
    @JvmStatic
    public static void LIZ(UserStory userStory) {
        int size;
        boolean z;
        String stroyId;
        long createTime;
        if (userStory != null) {
            ArrayList arrayList = new ArrayList();
            List<AwemeWithComment> awemeList = userStory.getAwemeList();
            if (awemeList != null) {
                size = awemeList.size();
            } else {
                size = 0;
            }
            List<IdWithScoreStruct> allStoryList = userStory.getAllStoryList();
            if (allStoryList != null) {
                Iterator itWithIndex = CollectionsKt__IteratorsKt.withIndex(allStoryList.iterator());
                while (itWithIndex.hasNext()) {
                    IndexedValue indexedValue = (IndexedValue) itWithIndex.next();
                    int index = indexedValue.getIndex();
                    IdWithScoreStruct idWithScoreStruct = (IdWithScoreStruct) indexedValue.getValue();
                    if (userStory.getReadFlag() == 0 && index >= userStory.getCurPos()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    long j = index;
                    if (j >= userStory.getCurPos() && j < userStory.getCurPos() + size) {
                        AwemeWithComment awemeWithComment = userStory.getAwemeList().get(index - ((int) userStory.getCurPos()));
                        awemeWithComment.setRead(z);
                        Intrinsics.checkNotNull(awemeWithComment);
                        arrayList.add(awemeWithComment);
                        userStory.setLastPos(j);
                    } else {
                        AwemeWithComment awemeWithComment2 = new AwemeWithComment();
                        awemeWithComment2.setLifeStory(new LifeStory());
                        awemeWithComment2.getLifeStory().setAwemeType(10001);
                        LifeStory lifeStory = awemeWithComment2.getLifeStory();
                        if (idWithScoreStruct != null) {
                            stroyId = idWithScoreStruct.getStroyId();
                        } else {
                            stroyId = null;
                        }
                        lifeStory.setStoryId(stroyId);
                        LifeStory lifeStory2 = awemeWithComment2.getLifeStory();
                        if (idWithScoreStruct != null) {
                            createTime = idWithScoreStruct.getCreateTime();
                        } else {
                            createTime = 0;
                        }
                        lifeStory2.setCreateTime(createTime);
                        awemeWithComment2.setRead(z);
                        arrayList.add(awemeWithComment2);
                    }
                }
            }
            userStory.setAwemeList(arrayList);
            userStory.setTotalCount(arrayList.size());
        }
    }
}
