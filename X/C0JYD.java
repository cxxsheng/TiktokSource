package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.services.video.IVegaCacheManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.VegaCacheManagerImpl;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JYD, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0JYD implements IVegaCacheManager {
    public static final C0JYD LIZIZ = new C0JYD();
    public final /* synthetic */ VegaCacheManagerImpl LIZ = new VegaCacheManagerImpl();

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    public final String changeSourceInfo(String str, String str2, CommerceModel commerceModel) {
        return this.LIZ.changeSourceInfo(str, str2, commerceModel);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    public final void fillShareIdIfNeed(String str, String str2, LinkedHashMap<String, String> fieldmap, CommerceModel commerceModel) {
        Intrinsics.checkNotNullParameter(fieldmap, "fieldmap");
        this.LIZ.fillShareIdIfNeed(str, str2, fieldmap, commerceModel);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    public final void getShareIdFromSourceInfo(String str, String sourceInfo, String produceName) {
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        Intrinsics.checkNotNullParameter(produceName, "produceName");
        this.LIZ.getShareIdFromSourceInfo(str, sourceInfo, produceName);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    @Deprecated(message = "不再维护,使用getVegaAnchorCacheInfo获取锚点信息")
    public final Pair<String, String> getSourceInfoAnchorClientKeyInfo(String str, String str2) {
        return this.LIZ.getSourceInfoAnchorClientKeyInfo(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    public final Pair<Integer, IVegaCacheManager.VegaAnchorInfo> getVegaAnchorCacheInfo(String str, String sourceInfo) {
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        return this.LIZ.getVegaAnchorCacheInfo(str, sourceInfo);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    public final Pair<Integer, List<String>> getVegaHashTagCacheInfo(String str, String sourceInfo) {
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        return this.LIZ.getVegaHashTagCacheInfo(str, sourceInfo);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    public final IVegaCacheManager.VegaAnchorInfo observeVegaAnchorLoad(String str, LifecycleOwner owner, String sourceInfo, IVegaCacheManager.LazyNotifier lazyNotifier) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        Intrinsics.checkNotNullParameter(lazyNotifier, "lazyNotifier");
        return this.LIZ.observeVegaAnchorLoad(str, owner, sourceInfo, lazyNotifier);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    public final List<String> observeVegaHashTagLoad(String str, LifecycleOwner owner, String sourceInfo, IVegaCacheManager.LazyVegaHashTagNotifier lazyVegaHashTahNotifier) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(sourceInfo, "sourceInfo");
        Intrinsics.checkNotNullParameter(lazyVegaHashTahNotifier, "lazyVegaHashTahNotifier");
        return this.LIZ.observeVegaHashTagLoad(str, owner, sourceInfo, lazyVegaHashTahNotifier);
    }

    @Override // com.ss.android.ugc.aweme.services.video.IVegaCacheManager
    public final boolean supportHandleClientKey(String str) {
        return this.LIZ.supportHandleClientKey(str);
    }
}
