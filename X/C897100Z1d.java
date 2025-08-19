package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dsp.ILunaExtService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrack;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z1d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C897100Z1d {
    public static List LIZIZ(C898510Z6o c898510Z6o) {
        Integer type;
        Object data;
        SearchDynamicPatch searchDynamicPatch;
        NetTrack netTrack;
        ILunaExtService iLunaExtService;
        Track track;
        if (c898510Z6o == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (FeedStructModel feedStructModel : c898510Z6o.getFlatList()) {
            BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
            if (businessDataItem != null && (type = businessDataItem.getType()) != null && type.intValue() == 999) {
                BusinessDataItem businessDataItem2 = feedStructModel.getBusinessDataItem();
                if (businessDataItem2 != null) {
                    data = businessDataItem2.getData();
                } else {
                    data = null;
                }
                if ((data instanceof DynamicCardData) && (searchDynamicPatch = (SearchDynamicPatch) data) != null && (netTrack = searchDynamicPatch.musicInfo) != null && (iLunaExtService = (ILunaExtService) ServiceManagerExt.getOrNull(ILunaExtService.class)) != null && (track = iLunaExtService.getTrack(netTrack, null)) != null) {
                    arrayList.add(track);
                }
            }
        }
        return arrayList;
    }

    public static String LIZ(Context context, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("search_");
        sb.append(scene);
        sb.append('_');
        sb.append(context.hashCode());
        return StringBuilderCache.release(sb);
    }
}
