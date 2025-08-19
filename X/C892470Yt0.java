package X;

import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yt0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C892470Yt0 {
    public static final /* synthetic */ int LIZ = 0;

    public static SearchDynamicPatch LIZ(DynamicPatch dynamicPatch) {
        Intrinsics.checkNotNullParameter(dynamicPatch, "dynamicPatch");
        SearchDynamicPatch searchDynamicPatch = new SearchDynamicPatch();
        searchDynamicPatch.setLayout(dynamicPatch.getLayout());
        searchDynamicPatch.setLayout(dynamicPatch.getLayout());
        searchDynamicPatch.setLoadMoreInfo(dynamicPatch.getLoadMoreInfo());
        searchDynamicPatch.setRawData(dynamicPatch.getRawData());
        searchDynamicPatch.setSchema(dynamicPatch.getSchema());
        searchDynamicPatch.setBulletSchema(dynamicPatch.getBulletSchema());
        searchDynamicPatch.setHeight(dynamicPatch.getHeight());
        searchDynamicPatch.setWidth(dynamicPatch.getWidth());
        searchDynamicPatch.setOriginType(dynamicPatch.getOriginType());
        searchDynamicPatch.setHasVideo(dynamicPatch.getHasVideo());
        searchDynamicPatch.setData(dynamicPatch.getData());
        return searchDynamicPatch;
    }
}
