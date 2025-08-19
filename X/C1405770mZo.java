package X;

import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.closefriends.feed.entity.CloseGroupStruct;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryIdStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.ugc.aweme.CFGroupStruct;
import com.ss.ugc.aweme.CFIdStruct;
import com.ss.ugc.aweme.CFStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0mZo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1405770mZo {
    @JvmStatic
    public static Aweme LIZ(Aweme aweme) {
        CFGroupStruct cFGroupStruct;
        CFGroupStruct cFGroupStruct2;
        ArrayList arrayList;
        if (C1404810mYG.LIZ.LJFF(aweme)) {
            return aweme;
        }
        StoryGroupStruct closeGroupStruct = null;
        if ((!C21629519e6.LJIJI(aweme) || (aweme != null && aweme.getStoryGroup() == null)) && aweme != null && aweme.getAwemeType() == 122) {
            Aweme awemeM838clone = aweme.m838clone();
            AwemeService.LJIJI().LJIILJJIL(awemeM838clone, awemeM838clone.getAid());
            AwemeService.LJIJI().LLIIIZ(awemeM838clone);
            if (aweme.getAwemeType() == 122) {
                MomentService.INSTANCE.LJJJI().LIZIZ();
                aweme.setActionAbility(CollectionsKt__CollectionsKt.emptyList());
                if (aweme.cfGroup == null) {
                    CFGroupStruct cFGroupStruct3 = new CFGroupStruct();
                    cFGroupStruct3.cfList = CollectionsKt__CollectionsKt.mutableListOf(new CFStruct(awemeM838clone));
                    cFGroupStruct3.offset = 0;
                    cFGroupStruct3.total = 1;
                    cFGroupStruct3.cfIdList = CollectionsKt__CollectionsKt.mutableListOf(new CFIdStruct(aweme.getAid(), 0, 1));
                    aweme.cfGroup = cFGroupStruct3;
                }
            }
            if (aweme.getAwemeType() == 122 && (cFGroupStruct = aweme.cfGroup) != null && Integer.valueOf(cFGroupStruct.offset) != null && (cFGroupStruct2 = aweme.cfGroup) != null && Integer.valueOf(cFGroupStruct2.total) != null) {
                CFGroupStruct cFGroupStruct4 = aweme.cfGroup;
                if (cFGroupStruct4 != null) {
                    int i = cFGroupStruct4.offset;
                    int i2 = cFGroupStruct4.total;
                    List<CFStruct> list = cFGroupStruct4.cfList;
                    if (list != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            Aweme aweme2 = ((CFStruct) it.next()).cf;
                            if (aweme2 != null) {
                                MomentService.INSTANCE.LJJJI().LIZIZ();
                                aweme2.setActionAbility(CollectionsKt__CollectionsKt.emptyList());
                            } else {
                                aweme2 = null;
                            }
                            arrayList.add(new StoryStruct(aweme2, false));
                        }
                    } else {
                        arrayList = new ArrayList();
                    }
                    closeGroupStruct = new CloseGroupStruct(arrayList, i, i2);
                    closeGroupStruct.setMinCursor(cFGroupStruct4.minCursor);
                    closeGroupStruct.setMaxCursor(cFGroupStruct4.maxCursor);
                    closeGroupStruct.setHeadCursor(cFGroupStruct4.headCursor);
                    closeGroupStruct.setTailCursor(cFGroupStruct4.tailCursor);
                    closeGroupStruct.setFolderId(cFGroupStruct4.folderId);
                    ArrayList arrayList2 = new ArrayList();
                    List<CFIdStruct> list2 = cFGroupStruct4.cfIdList;
                    if (list2 != null) {
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                        for (CFIdStruct cFIdStruct : list2) {
                            StoryIdStruct storyIdStruct = new StoryIdStruct();
                            storyIdStruct.setOffset(cFIdStruct.offset);
                            storyIdStruct.setStoryId(cFIdStruct.id);
                            arrayList3.add(storyIdStruct);
                        }
                        arrayList2.addAll(arrayList3);
                    }
                    closeGroupStruct.setStoryIdList(arrayList2);
                }
                aweme.setStoryGroup(closeGroupStruct);
            }
            return aweme;
        }
        return aweme;
    }
}
