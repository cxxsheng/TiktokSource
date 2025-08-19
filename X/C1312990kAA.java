package X;

import android.util.SparseArray;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.longdesc.base.TeenLongDescContext;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.longdesc.listener.TeenExpandDescEventListener;
import com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kAA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1312990kAA {
    public static final /* synthetic */ C1312990kAA LIZ = new C1312990kAA();
    public static final SparseArray<ArrayList<InterfaceC1313010kAC>> LIZIZ;

    static {
        SparseArray<ArrayList<InterfaceC1313010kAC>> sparseArray = new SparseArray<>();
        TeenExpandDescEventListener teenExpandDescEventListener = TeenExpandDescEventListener.LIZIZ;
        sparseArray.put(1, CollectionsKt__CollectionsKt.arrayListOf(teenExpandDescEventListener));
        sparseArray.put(16, CollectionsKt__CollectionsKt.arrayListOf(teenExpandDescEventListener));
        sparseArray.put(256, CollectionsKt__CollectionsKt.arrayListOf(new InterfaceC1313010kAC() { // from class: X.0kA8
            @Override // X.InterfaceC1313010kAC
            public final boolean LIZ(C1313000kAB event, TeenLongDescContext context) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(context, "context");
                Aweme aweme = context.LIZIZ().LIZ;
                TextExtraStruct textExtraStruct = context.LIZIZ().LJIILIIL;
                if (textExtraStruct == null) {
                    return false;
                }
                if (textExtraStruct.getType() == 1) {
                    String hashTagName = textExtraStruct.getHashTagName();
                    String str = "";
                    if (hashTagName == null) {
                        hashTagName = "";
                    }
                    String aid = aweme.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    String authorUid = aweme.getAuthorUid();
                    if (authorUid == null) {
                        authorUid = "";
                    }
                    TeenSearchRequestParam teenSearchRequestParam = new TeenSearchRequestParam("video_title_challenge", "normal_search", hashTagName, aid, authorUid, "");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aweme://teen_mode_only/search?word_id=");
                    sb.append(textExtraStruct.getCid());
                    sb.append("&word=");
                    sb.append(textExtraStruct.getHashTagName());
                    String strRelease = StringBuilderCache.release(sb);
                    HashMap map = new HashMap();
                    String str2 = context.LIZLLL;
                    if (str2 == null) {
                        str2 = "";
                    }
                    map.put("enter_from", str2);
                    String aid2 = aweme.getAid();
                    if (aid2 == null) {
                        aid2 = "";
                    }
                    map.put("group_id", aid2);
                    map.put("author_id", aweme.getAuthorUid());
                    map.put("aweme_type", String.valueOf(aweme.getAwemeType()));
                    String cid = textExtraStruct.getCid();
                    if (cid == null) {
                        cid = "";
                    }
                    map.put("search_id", cid);
                    String hashTagName2 = textExtraStruct.getHashTagName();
                    if (hashTagName2 != null) {
                        str = hashTagName2;
                    }
                    map.put("search_keyword", str);
                    map.put("log_pb", C1972707hK.LIZ.LJFF(aweme.getRequestId()));
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context.LIZJ, strRelease);
                    smartRouteBuildRoute.withParam("mob_map", map);
                    smartRouteBuildRoute.withParam("key_search_request_param", teenSearchRequestParam);
                    smartRouteBuildRoute.withParam("key_search_from_bottom_bar", true);
                    smartRouteBuildRoute.open();
                }
                return true;
            }
        }));
        LIZIZ = sparseArray;
    }

    public static void LIZ(C1313000kAB event, TeenLongDescContext context) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator<InterfaceC1313010kAC> it = LIZIZ.get(event.LIZ).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC1313010kAC next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LIZ(event, context);
        }
    }
}
