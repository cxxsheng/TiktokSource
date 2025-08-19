package X;

import com.aweme.im.platform.host.model.memories.IMMemoriesThemeVideoServerInfo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;

/* renamed from: X.0m7V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1388220m7V {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(List list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                IMMemoriesThemeVideoServerInfo iMMemoriesThemeVideoServerInfo = (IMMemoriesThemeVideoServerInfo) it.next();
                MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo = new MemoriesThemeVideoServerInfo();
                memoriesThemeVideoServerInfo.setId(iMMemoriesThemeVideoServerInfo.getId());
                memoriesThemeVideoServerInfo.setTitle(iMMemoriesThemeVideoServerInfo.getTitle());
                memoriesThemeVideoServerInfo.setSubTitle(iMMemoriesThemeVideoServerInfo.getSubTitle());
                memoriesThemeVideoServerInfo.setAssetIDs(iMMemoriesThemeVideoServerInfo.getAssetIDs());
                memoriesThemeVideoServerInfo.setTagID(iMMemoriesThemeVideoServerInfo.getTagID());
                memoriesThemeVideoServerInfo.setMusicID(iMMemoriesThemeVideoServerInfo.getMusicID());
                arrayList.add(memoriesThemeVideoServerInfo);
            }
            return arrayList;
        }
        return null;
    }
}
