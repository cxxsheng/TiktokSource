package X;

import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.comment.services.router.ICommentRouteParamsAppender;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03AD, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03AD {
    public static final HashMap<String, List<ICommentRouteParamsAppender>> LIZ = new HashMap<>();

    public static final void LIZ(SmartRoute smartRoute, String bizType, C03AE context) {
        Intrinsics.checkNotNullParameter(smartRoute, "<this>");
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        Intrinsics.checkNotNullParameter(context, "context");
        List allContext = CollectionsKt__CollectionsJVMKt.listOf(context);
        Intrinsics.checkNotNullParameter(allContext, "allContext");
        C03AF c03af = new C03AF(allContext);
        HashMap<String, List<ICommentRouteParamsAppender>> map = LIZ;
        List<ICommentRouteParamsAppender> list = map.get(bizType);
        List<ICommentRouteParamsAppender> list2 = list;
        if (list == null) {
            ServiceManager.get();
            Set setCom_ss_android_ugc_aweme_comment_services_router_ICommentRouteParamsAppender = MonsterSingleTon.com_ss_android_ugc_aweme_comment_services_router_ICommentRouteParamsAppender(true);
            Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_comment_services_router_ICommentRouteParamsAppender, "getServices(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : setCom_ss_android_ugc_aweme_comment_services_router_ICommentRouteParamsAppender) {
                if (((ICommentRouteParamsAppender) obj).match(bizType)) {
                    arrayList.add(obj);
                }
            }
            map.put(bizType, arrayList);
            list2 = arrayList;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ((ICommentRouteParamsAppender) it.next()).LIZ(smartRoute, c03af);
        }
    }
}
