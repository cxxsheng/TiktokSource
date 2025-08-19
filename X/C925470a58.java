package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.widget.bottomsearch.LiveSearchBarWordApi;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a58, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925470a58 {
    public static final /* synthetic */ C925470a58 LIZ = new C925470a58();
    public static final LiveSearchBarWordApi LIZIZ = (LiveSearchBarWordApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://tsearch.snssdk.com").create(LiveSearchBarWordApi.class);

    public static Observable LIZ(long j, String categoryName, long j2, String penetrateParams, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(penetrateParams, "penetrateParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start request search suggest word; businessId=");
        sb.append(j);
        sb.append(", categoryName=");
        sb.append(categoryName);
        sb.append(", roomId=");
        sb.append(j2);
        C1EWF.LIZIZ(4, "PreviewBottomUniversalSearchWidget", StringBuilderCache.release(sb));
        return LIZIZ.livePreviewSearchWord(j, categoryName, j2, penetrateParams, jsonObject);
    }
}
