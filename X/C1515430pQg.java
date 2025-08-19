package X;

import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.sdk.openadsdk.playable.PlayablePlugin;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pQg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1515430pQg implements IBridgeMethodProvider {
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"adInfo", "appInfo", "subscribe_app_ad", "download_app_ad", "close", "openAdLandPageLinks", "reportAd"});
    public final PlayablePlugin LIZ;

    public C1515430pQg(PlayablePlugin playablePlugin) {
        Intrinsics.checkNotNullParameter(playablePlugin, "playablePlugin");
        this.LIZ = playablePlugin;
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
    public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ArrayList arrayList = new ArrayList();
        for (String str : this.LIZ.getJsbFunctions()) {
            Intrinsics.checkNotNullExpressionValue(str, "next(...)");
            String str2 = str;
            if (!LIZIZ.contains(str2)) {
                arrayList.add(new C1515440pQh(str2, this));
            }
        }
        return arrayList;
    }
}
