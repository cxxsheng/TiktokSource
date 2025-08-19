package X;

import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ResourceLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0po1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529900po1 {
    public static final List<String> LIZ;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("http");
        arrayList.add("local_file");
        arrayList.add("assets");
        arrayList.add("https");
        arrayList.add("lynxview");
        LIZ = arrayList;
    }

    public static boolean LIZ(String url, ResourceLoaderConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(url, "url");
        if (ResourceLoader.INSTANCE.isDebug()) {
            return false;
        }
        if (!config.getSampleWhiteList().isEmpty()) {
            Iterator<String> it = config.getSampleWhiteList().iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) it.next(), false, 2, (Object) null)) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public static void LIZIZ(ResourceInfo resource, TaskConfig config) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(config, "config");
        String scheme = resource.getSrcUri().getScheme();
        boolean z = true;
        if (!ResourceLoader.INSTANCE.isDebug() && !CollectionsKt___CollectionsKt.contains(LIZ, scheme) && resource.getFrom() == null && config.getChannel().length() <= 0) {
            z = false;
        }
        resource.setStatisic(z);
    }
}
