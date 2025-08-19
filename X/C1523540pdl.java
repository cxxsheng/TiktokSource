package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.forest.model.GeckoModel;
import com.bytedance.forest.utils.UriParser;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0pdl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1523540pdl {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZ(String str) {
        if (str == null) {
            return null;
        }
        String path = Uri.parse(str).getPath();
        String strRelease = "";
        if (path == null) {
            path = "";
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) path, new String[]{"/"}, false, 0, 6, (Object) null);
        if (!listSplit$default.isEmpty() && listSplit$default.size() >= 6) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('/');
            sb.append((String) listSplit$default.get(1));
            sb.append('/');
            sb.append((String) listSplit$default.get(2));
            sb.append('/');
            sb.append((String) listSplit$default.get(3));
            sb.append('/');
            sb.append((String) listSplit$default.get(4));
            sb.append('/');
            sb.append((String) listSplit$default.get(5));
            strRelease = StringBuilderCache.release(sb);
        }
        GeckoModel channelBundleByPrefix = UriParser.INSTANCE.parseChannelBundleByPrefix(str, strRelease);
        if (channelBundleByPrefix != null) {
            String channel = channelBundleByPrefix.getChannel();
            String bundle = channelBundleByPrefix.getBundle();
            if (channel != null && (!StringsKt__StringsKt.isBlank(channel)) && bundle != null && (!StringsKt__StringsKt.isBlank(bundle))) {
                return TuplesKt.to(channel, bundle);
            }
        }
        return null;
    }

    public static Object LIZIZ(Context context, String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (context != null) {
            return NativeProviderFactory.providerNativeStorage(context).getStorageItem(key, "x.getStorageItem", str);
        }
        return null;
    }
}
