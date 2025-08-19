package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05il, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1472005il {
    public static final String LIZIZ(String str, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String str2 = "";
        if (str == null) {
            return "";
        }
        Uri uri = Uri.parse(str);
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"url", "fallback_url"});
        Intrinsics.checkNotNull(uri);
        Uri.Builder builderBuildUpon = LIZLLL(uri, listListOf).buildUpon();
        Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
        String queryParameter = uri.getQueryParameter("url");
        if (queryParameter == null) {
            queryParameter = "";
        }
        builderBuildUpon.appendQueryParameter("url", LIZJ(queryParameter, params));
        String queryParameter2 = uri.getQueryParameter("fallback_url");
        if (!TextUtils.isEmpty(queryParameter2)) {
            Uri uri2 = Uri.parse(queryParameter2);
            Intrinsics.checkNotNull(uri2);
            Uri.Builder builderBuildUpon2 = LIZLLL(uri2, CollectionsKt__CollectionsJVMKt.listOf("url")).buildUpon();
            Intrinsics.checkNotNullExpressionValue(builderBuildUpon2, "buildUpon(...)");
            String queryParameter3 = uri2.getQueryParameter("url");
            if (queryParameter3 != null) {
                str2 = queryParameter3;
            }
            builderBuildUpon2.appendQueryParameter("url", LIZJ(str2, params));
            builderBuildUpon.appendQueryParameter("fallback_url", builderBuildUpon2.toString());
        }
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final Uri LIZLLL(Uri uri, List<String> list) {
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames == null) {
            return uri;
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        ArrayList arrayList = new ArrayList();
        for (Object obj : queryParameterNames) {
            if (!list.contains(obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
        }
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public static final String LIZJ(String str, Map<String, String> map) {
        Long lValueOf;
        String ownerUserIdString;
        Room currentRoom;
        Room currentRoom2;
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        Pair[] pairArr = new Pair[3];
        InterfaceC1591810rPs roomDataContext = ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(null, 0L);
        if (roomDataContext != null && (currentRoom2 = roomDataContext.getCurrentRoom()) != null) {
            lValueOf = Long.valueOf(currentRoom2.getId());
        } else {
            lValueOf = null;
        }
        pairArr[0] = TuplesKt.to("room_id", String.valueOf(lValueOf));
        InterfaceC1591810rPs roomDataContext2 = ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(null, 0L);
        String str2 = "";
        if (roomDataContext2 == null || (currentRoom = roomDataContext2.getCurrentRoom()) == null || (ownerUserIdString = currentRoom.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        pairArr[1] = TuplesKt.to("anchor_id", ownerUserIdString);
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        if (currentUserIdStr != null) {
            str2 = currentUserIdStr;
        }
        pairArr[2] = TuplesKt.to("user_id", str2);
        for (Map.Entry entry : MapsKt__MapsKt.mapOf(pairArr).entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        for (Map.Entry<String, String> entry2 : map.entrySet()) {
            builderBuildUpon.appendQueryParameter(entry2.getKey(), entry2.getValue());
        }
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static String LIZ(int i, String str, Map params) {
        List<String> urlList;
        if ((i & 2) != 0) {
            params = MapsKt__MapsKt.emptyMap();
        }
        if ((i & 4) != 0) {
            urlList = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"url", "fallback_url"});
        } else {
            urlList = null;
        }
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        if (str == null) {
            return "";
        }
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNull(uri);
        Uri.Builder builderBuildUpon = LIZLLL(uri, urlList).buildUpon();
        Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
        for (String str2 : urlList) {
            String queryParameter = uri.getQueryParameter(str2);
            if (queryParameter == null) {
                queryParameter = "";
            }
            builderBuildUpon.appendQueryParameter(str2, LIZJ(queryParameter, params));
        }
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
