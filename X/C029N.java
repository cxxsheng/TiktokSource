package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.setting.Settings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.029N, reason: invalid class name */
/* loaded from: classes.dex */
public final class C029N {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZLLL(String str) {
        Uri uri;
        if (str != null) {
            uri = Uri.parse(str);
        } else {
            uri = null;
        }
        return LIZJ(uri);
    }

    @JvmStatic
    public static final boolean LIZJ(Uri uri) {
        String scheme;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"http", "https"});
        if (uri != null) {
            scheme = uri.getScheme();
        } else {
            scheme = null;
        }
        return CollectionsKt___CollectionsKt.contains(listListOf, scheme);
    }

    @JvmStatic
    public static final String LIZIZ(Uri uri) {
        if (uri != null && LIZJ(uri)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(uri.getScheme());
            sb.append(':');
            sb.append(uri.getEncodedSchemeSpecificPart());
            String str = (String) StringsKt__StringsKt.split$default((CharSequence) StringBuilderCache.release(sb), new char[]{'?'}, false, 0, 6, (Object) null).get(0);
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final Uri LIZ(Uri uri) {
        Uri uri2;
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Lazy<Settings> lazy = Settings.LJJIII;
        if (C19869612hv.LIZ().LJIIZILJ()) {
            try {
                Uri uriBuild = uri.buildUpon().appendQueryParameter("_pia_", ProfileManager.VERSION).build();
                Result.m1866constructorimpl(uriBuild);
                uri2 = uriBuild;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pi.co.ut.url6", "compatV2", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                uri2 = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(uri2)) {
                uri = uri2;
            }
            Intrinsics.checkNotNullExpressionValue(uri, "{\n        runCatching {\n….getOrDefault(this)\n    }");
            return uri;
        }
        return uri;
    }

    @JvmStatic
    public static final String LJ(Uri uri, List<String> list) {
        Pair pair;
        List listSplit$default;
        if (uri == null || !LIZJ(uri)) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(uri.getAuthority());
        stringBuffer.append(uri.getPath());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String queryParameter = uri.getQueryParameter("_pia_vary_");
        if (queryParameter != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) queryParameter, new char[]{','}, false, 0, 6, (Object) null)) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt__StringsKt.trim((CharSequence) it.next()).toString());
            }
            linkedHashSet.addAll(arrayList);
        }
        if (list != null) {
            linkedHashSet.addAll(list);
        }
        List<String> listSorted = CollectionsKt___CollectionsKt.sorted(linkedHashSet);
        ArrayList arrayList2 = new ArrayList();
        for (String str : listSorted) {
            String queryParameter2 = uri.getQueryParameter(str);
            if (queryParameter2 != null && !StringsKt__StringsKt.isBlank(queryParameter2) && (pair = TuplesKt.to(str, queryParameter2)) != null) {
                arrayList2.add(pair);
            }
        }
        if (!arrayList2.isEmpty()) {
            Pair pair2 = (Pair) CollectionsKt___CollectionsKt.first((List) arrayList2);
            stringBuffer.append("?");
            StringBuilder sb = StringBuilderCache.get();
            sb.append((String) pair2.getFirst());
            sb.append('=');
            sb.append((String) pair2.getSecond());
            stringBuffer.append(StringBuilderCache.release(sb));
            List<Pair> listDrop = CollectionsKt___CollectionsKt.drop(arrayList2, 1);
            if (listDrop != null) {
                for (Pair pair3 : listDrop) {
                    String str2 = (String) pair3.getFirst();
                    String str3 = (String) pair3.getSecond();
                    stringBuffer.append("&");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str2);
                    sb2.append('=');
                    sb2.append(str3);
                    stringBuffer.append(StringBuilderCache.release(sb2));
                }
            }
        }
        return stringBuffer.toString();
    }
}
