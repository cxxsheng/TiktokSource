package X;

import android.net.Uri;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.revenue.platform.api.core.Uris;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sZp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1636420sZp {
    @Deprecated(message = "使用UriQueryView替换，以及在此基础上封装新的工具函数")
    public static final Map<String, String> LIZLLL() {
        IRoom iRoomK6;
        String idStr;
        String idString;
        IBaseUser owner;
        IBaseUser iBaseUserM51;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1636430sZq interfaceC1636430sZq = (InterfaceC1636430sZq) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1636450sZs.class);
        String idString2 = null;
        if (interfaceC1636430sZq != null) {
            iRoomK6 = interfaceC1636430sZq.k6();
        } else {
            iRoomK6 = null;
        }
        InterfaceC1636450sZs interfaceC1636450sZs = (InterfaceC1636450sZs) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1636450sZs.class);
        if (interfaceC1636450sZs != null && (iBaseUserM51 = interfaceC1636450sZs.m51()) != null) {
            idString2 = iBaseUserM51.getIdString();
        }
        Pair[] pairArr = new Pair[3];
        if (iRoomK6 == null || (idStr = iRoomK6.getIdStr()) == null) {
            idStr = "";
        }
        pairArr[0] = TuplesKt.to("room_id", idStr);
        if (iRoomK6 == null || (owner = iRoomK6.getOwner()) == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        pairArr[1] = TuplesKt.to("anchor_id", idString);
        if (idString2 == null) {
            idString2 = "";
        }
        pairArr[2] = TuplesKt.to("user_id", idString2);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public static String LIZ(String str, Map params) {
        List<String> urlList = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"url", "fallback_url"});
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        if (str == null) {
            return "";
        }
        Uri uri = Uris.INSTANCE.parse(str);
        Uri.Builder builderBuildUpon = LJFF(uri, urlList).buildUpon();
        for (String str2 : urlList) {
            String queryParameter = uri.getQueryParameter(str2);
            if (queryParameter == null) {
                queryParameter = "";
            }
            builderBuildUpon.appendQueryParameter(str2, LJ(queryParameter, params));
        }
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Deprecated(message = "使用UriQueryView替换，以及在此基础上封装新的工具函数")
    public static final String LIZIZ(String str, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String str2 = "";
        if (str == null) {
            return "";
        }
        Uris uris = Uris.INSTANCE;
        Uri uri = uris.parse(str);
        Uri.Builder builderBuildUpon = LJFF(uri, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"url", "fallback_url"})).buildUpon();
        String queryParameter = uri.getQueryParameter("url");
        if (queryParameter == null) {
            queryParameter = "";
        }
        builderBuildUpon.appendQueryParameter("url", LJ(queryParameter, params));
        String queryParameter2 = uri.getQueryParameter("fallback_url");
        if (queryParameter2 != null && queryParameter2.length() > 0) {
            Uri uri2 = uris.parse(queryParameter2);
            Uri.Builder builderBuildUpon2 = LJFF(uri2, CollectionsKt__CollectionsJVMKt.listOf("url")).buildUpon();
            String queryParameter3 = uri2.getQueryParameter("url");
            if (queryParameter3 != null) {
                str2 = queryParameter3;
            }
            builderBuildUpon2.appendQueryParameter("url", LJ(str2, params));
            builderBuildUpon.appendQueryParameter("fallback_url", builderBuildUpon2.toString());
        }
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Deprecated(message = "使用UriQueryView替换，以及在此基础上封装新的工具函数")
    public static final String LIZJ(String str, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (str.length() == 0) {
            return "";
        }
        Uri.Builder builderBuildUpon = Uris.INSTANCE.parse(str).buildUpon();
        for (Map.Entry<String, String> entry : params.entrySet()) {
            builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Deprecated(message = "使用UriQueryView替换，以及在此基础上封装新的工具函数")
    public static final String LJ(String str, Map<String, String> map) {
        Uri.Builder builderBuildUpon = Uris.INSTANCE.parse(str).buildUpon();
        for (Map.Entry<String, String> entry : LIZLLL().entrySet()) {
            builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        for (Map.Entry<String, String> entry2 : map.entrySet()) {
            builderBuildUpon.appendQueryParameter(entry2.getKey(), entry2.getValue());
        }
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Deprecated(message = "使用UriQueryView替换，以及在此基础上封装新的工具函数")
    public static final Uri LJFF(Uri uri, List<String> list) {
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Intrinsics.checkNotNull(queryParameterNames);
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
}
