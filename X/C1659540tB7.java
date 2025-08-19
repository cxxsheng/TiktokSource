package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryIdStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0tB7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1659540tB7 {
    @JvmStatic
    public static boolean LIZJ(Aweme aweme, Aweme aweme2) {
        StoryGroupStruct storyGroup;
        List<StoryIdStruct> storyIdList;
        if (aweme2 == null || (storyGroup = aweme.getStoryGroup()) == null || (storyIdList = storyGroup.getStoryIdList()) == null) {
            return false;
        }
        int i = 0;
        for (StoryIdStruct storyIdStruct : storyIdList) {
            if (!TextUtils.isEmpty(aweme2.getAid()) && TextUtils.equals(aweme2.getAid(), storyIdStruct.getStoryId())) {
                if (i < 0) {
                    return false;
                }
                return true;
            }
            i++;
        }
        return false;
    }

    @JvmStatic
    public static Aweme LIZ(Aweme aweme, List list) {
        String aid;
        String aid2;
        Aweme story;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((StoryStruct) obj).getStory() != null) {
                arrayList.add(obj);
            }
        }
        StoryStruct storyStruct = (StoryStruct) CollectionsKt___CollectionsKt.lastOrNull((List) arrayList);
        if (storyStruct != null && (story = storyStruct.getStory()) != null) {
            aid = story.getAid();
        } else {
            aid = null;
        }
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        if (!Intrinsics.areEqual(aid, aid2) || arrayList.size() <= 1) {
            return null;
        }
        return ((StoryStruct) arrayList.get(arrayList.size() - 2)).getStory();
    }

    @JvmStatic
    public static void LIZIZ(Aweme aweme, Aweme aweme2, Aweme aweme3) {
        ArrayList arrayList;
        List<StoryStruct> storyList;
        int offset;
        int total;
        boolean hasMore;
        long minCursor;
        long maxCursor;
        long headCursor;
        long tailCursor;
        String folderId;
        boolean needNormal;
        int isStoryTtl;
        int nextPlayingIndex;
        List<StoryIdStruct> storyIdList;
        if (aweme2 != null) {
            if (aweme3 != null) {
                aweme.setImageInfos(aweme3.getImageInfos());
                aweme.setVideo(aweme3.getVideo());
                aweme.setCreateTime(aweme3.getCreateTime());
                aweme.nowPostInfo = aweme3.nowPostInfo;
                aweme.nowPostType = aweme3.nowPostType;
                aweme.images = aweme3.images;
                if (aweme.getAwemeType() == 122) {
                    aweme.setAid(aweme3.getAid());
                }
            }
            StoryGroupStruct storyGroup = aweme.getStoryGroup();
            String hasInsertId = null;
            if (storyGroup != null && (storyIdList = storyGroup.getStoryIdList()) != null) {
                arrayList = new ArrayList();
                for (Object obj : storyIdList) {
                    if (!TextUtils.equals(aweme2.getAid(), ((StoryIdStruct) obj).getStoryId())) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            if (aweme3 == null || (storyList = CollectionsKt__CollectionsJVMKt.listOf(new StoryStruct(aweme3, true))) == null) {
                StoryGroupStruct storyGroup2 = aweme.getStoryGroup();
                if (storyGroup2 != null) {
                    storyList = storyGroup2.getStoryList();
                } else {
                    storyList = null;
                }
            }
            StoryGroupStruct storyGroup3 = aweme.getStoryGroup();
            if (storyGroup3 != null) {
                offset = storyGroup3.getOffset();
            } else {
                offset = 0;
            }
            StoryGroupStruct storyGroup4 = aweme.getStoryGroup();
            if (storyGroup4 != null) {
                total = storyGroup4.getTotal();
            } else {
                total = 0;
            }
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(total - 1, 0);
            StoryGroupStruct storyGroup5 = aweme.getStoryGroup();
            if (storyGroup5 != null) {
                hasMore = storyGroup5.getHasMore();
            } else {
                hasMore = false;
            }
            StoryGroupStruct storyGroup6 = aweme.getStoryGroup();
            if (storyGroup6 != null) {
                minCursor = storyGroup6.getMinCursor();
            } else {
                minCursor = 0;
            }
            StoryGroupStruct storyGroup7 = aweme.getStoryGroup();
            if (storyGroup7 != null) {
                maxCursor = storyGroup7.getMaxCursor();
            } else {
                maxCursor = 0;
            }
            StoryGroupStruct storyGroup8 = aweme.getStoryGroup();
            if (storyGroup8 != null) {
                headCursor = storyGroup8.getHeadCursor();
            } else {
                headCursor = 0;
            }
            StoryGroupStruct storyGroup9 = aweme.getStoryGroup();
            if (storyGroup9 != null) {
                tailCursor = storyGroup9.getTailCursor();
            } else {
                tailCursor = 0;
            }
            StoryGroupStruct storyGroup10 = aweme.getStoryGroup();
            if (storyGroup10 != null) {
                folderId = storyGroup10.getFolderId();
            } else {
                folderId = null;
            }
            StoryGroupStruct storyGroup11 = aweme.getStoryGroup();
            if (storyGroup11 != null) {
                needNormal = storyGroup11.getNeedNormal();
            } else {
                needNormal = false;
            }
            StoryGroupStruct storyGroup12 = aweme.getStoryGroup();
            if (storyGroup12 != null) {
                hasInsertId = storyGroup12.getHasInsertId();
            }
            StoryGroupStruct storyGroup13 = aweme.getStoryGroup();
            if (storyGroup13 != null) {
                isStoryTtl = storyGroup13.getIsStoryTtl();
            } else {
                isStoryTtl = 0;
            }
            StoryGroupStruct storyGroup14 = aweme.getStoryGroup();
            if (storyGroup14 != null) {
                nextPlayingIndex = storyGroup14.getNextPlayingIndex();
            } else {
                nextPlayingIndex = 0;
            }
            aweme.setStoryGroup(new StoryGroupStruct(storyList, offset, iCoerceAtLeast, hasMore, minCursor, maxCursor, headCursor, tailCursor, folderId, needNormal, hasInsertId, isStoryTtl, arrayList, nextPlayingIndex));
        }
    }
}
