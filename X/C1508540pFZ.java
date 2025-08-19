package X;

import android.net.Uri;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pFZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1508540pFZ {
    public static final Map<String, WeakReference<IHybridComponent>> LIZ = new LinkedHashMap();

    public static IHybridComponent LIZIZ(String url) {
        IHybridComponent iHybridComponent;
        Intrinsics.checkNotNullParameter(url, "url");
        Reference reference = (Reference) ((LinkedHashMap) LIZ).get(url);
        if (reference != null && (iHybridComponent = (IHybridComponent) reference.get()) != null) {
            return iHybridComponent;
        }
        return null;
    }

    public static void LIZLLL(String url) {
        IHybridComponent iHybridComponent;
        Intrinsics.checkNotNullParameter(url, "url");
        Map<String, WeakReference<IHybridComponent>> map = LIZ;
        Reference reference = (Reference) ((LinkedHashMap) map).get(url);
        if (reference != null && (iHybridComponent = (IHybridComponent) reference.get()) != null) {
            iHybridComponent.release();
        }
        map.remove(url);
    }

    public static String LIZ(String str) {
        String host;
        String str2 = "";
        if (str == null) {
            return "";
        }
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("card_cache_key");
        String path = null;
        if (queryParameter != null && LoaderUtils.INSTANCE.isNotNullOrEmpty(queryParameter)) {
            return queryParameter;
        }
        String queryParameter2 = uri.getQueryParameter("url");
        if (queryParameter2 != null) {
            str2 = queryParameter2;
        }
        Uri uri2 = Uri.parse(str2);
        StringBuilder sb = StringBuilderCache.get();
        if (uri2 != null) {
            host = uri2.getHost();
        } else {
            host = null;
        }
        sb.append(host);
        if (uri2 != null) {
            path = uri2.getPath();
        }
        sb.append(path);
        sb.append("?&room_id=");
        sb.append(uri.getQueryParameter("room_id"));
        return StringBuilderCache.release(sb);
    }

    public static void LIZJ(String url, IHybridComponent component) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(component, "component");
        LIZ.put(url, new WeakReference<>(component));
    }
}
