package X;

import com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.0qBA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1544250qBA implements IResourceLoadDepend {
    public static final List<String> LIZ = CollectionsKt__CollectionsJVMKt.listOf("placeholder");

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
    public String getGeckoAccessKey() {
        return "placeholder";
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
    public final String getGeckoHost() {
        return "placeholder";
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
    public final String getGeckoLocalInfo() {
        return null;
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
    public String getOfflineRootDir() {
        return "placeholder";
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
    public final List<String> getOfflineHostPrefix() {
        return LIZ;
    }
}
