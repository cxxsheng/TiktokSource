package X;

import com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend;
import com.bytedance.ies.android.rifle.initializer.depend.global.IResourceLoadStrategy;
import com.bytedance.ies.android.rifle.resourceloaderx.GeckoXResourceLoadStrategy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q8P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1542540q8P implements IResourceLoadDepend {
    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
    public final String getGeckoLocalInfo() {
        return "live_gecko";
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
    public final IResourceLoadStrategy getResourceLoadStrategy() {
        return new GeckoXResourceLoadStrategy();
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
    public final String getGeckoAccessKey() {
        String strLIZ = C1532150pre.LJ.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getGeckoAccessKey(...)");
        return strLIZ;
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
    public final String getGeckoHost() {
        C1532150pre.LJ.getClass();
        String str = C1532120prb.LIZ;
        return "gecko.zijieapi.com";
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
    public final String getOfflineRootDir() {
        String strLJFF = C1532150pre.LJ.LJFF();
        Intrinsics.checkNotNullExpressionValue(strLJFF, "offlineRootDirWithoutAccessKey(...)");
        return strLJFF;
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
    public final List<String> getOfflineHostPrefix() {
        C1532150pre.LJ.getClass();
        List listLIZJ = C1532150pre.LIZJ();
        Intrinsics.checkNotNullExpressionValue(listLIZJ, "offlineHostPrefix(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
        Iterator it = listLIZJ.iterator();
        while (it.hasNext()) {
            arrayList.add(((Pattern) it.next()).toString());
        }
        return arrayList;
    }
}
