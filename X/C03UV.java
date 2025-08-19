package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorType;
import com.ss.android.ugc.aweme.comment.services.header.ICommentAnchorService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.03UV, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03UV {
    public static final Map<CommentAnchorType, Class<ICommentAnchorService>> LIZ;
    public static final ConcurrentHashMap<CommentAnchorType, ICommentAnchorService> LIZIZ;

    static {
        ServiceManager.get();
        Set<ICommentAnchorService> setCom_ss_android_ugc_aweme_comment_services_header_ICommentAnchorService = MonsterSingleTon.com_ss_android_ugc_aweme_comment_services_header_ICommentAnchorService(false);
        Intrinsics.checkExpressionValueIsNotNull(setCom_ss_android_ugc_aweme_comment_services_header_ICommentAnchorService, "ServiceManager.get().getServices(T::class.java)");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(setCom_ss_android_ugc_aweme_comment_services_header_ICommentAnchorService, 10)), 16));
        for (ICommentAnchorService iCommentAnchorService : setCom_ss_android_ugc_aweme_comment_services_header_ICommentAnchorService) {
            Pair pair = TuplesKt.to(iCommentAnchorService.LIZ(), iCommentAnchorService.getClass());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        LIZ = linkedHashMap;
        LIZIZ = new ConcurrentHashMap<>();
    }
}
