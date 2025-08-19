package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.prefetchv2.PrefetchResult;
import com.bytedance.ies.bullet.prefetchv2.PrefetchV2;
import com.bytedance.ies.bullet.service.base.IPrefetchV2Service;
import com.bytedance.ies.bullet.service.base.PrefetchV2Data;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pi6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1526230pi6 extends BaseBulletService implements IPrefetchV2Service {
    @Override // com.bytedance.ies.bullet.service.base.IPrefetchV2Service
    public final void log(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        HybridLogger.INSTANCE.i("XPrefetch", message, null, null);
    }

    @Override // com.bytedance.ies.bullet.service.base.IPrefetchV2Service
    public final void prefetch(Uri schemaUri, String bid, BulletContext bulletContext) {
        String str;
        Map<String, String> queryItems;
        Intrinsics.checkNotNullParameter(schemaUri, "schemaUri");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(bulletContext, "bulletContext");
        ISchemaData schemaData = bulletContext.getSchemaData();
        if (schemaData != null && (queryItems = schemaData.getQueryItems()) != null) {
            str = queryItems.get("enable_prefetch");
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            PrefetchV2.INSTANCE.prefetchBySchemaUriInternal$anniex_release(schemaUri, null, bulletContext.getUriIdentifier(), bulletContext.getSchemaData(), bid, bulletContext.getSessionId());
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.IPrefetchV2Service
    public final Collection<PrefetchV2Data> getCacheBySchemeV2(Uri scheme, String str, boolean z, BulletContext bulletContext) {
        String str2;
        Map<String, String> queryItems;
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(bulletContext, "bulletContext");
        ISchemaData schemaData = bulletContext.getSchemaData();
        if (schemaData != null && (queryItems = schemaData.getQueryItems()) != null) {
            str2 = queryItems.get("enable_prefetch");
        } else {
            str2 = null;
        }
        if (!Intrinsics.areEqual(str2, ProfileManager.VERSION)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        PrefetchV2 prefetchV2 = PrefetchV2.INSTANCE;
        ISchemaData iSchemaData = bulletContext.getSchemaModelUnion().LIZ;
        String bid = bulletContext.getBid();
        if (bid == null) {
            bid = "default_bid";
        }
        List<PrefetchResult> cacheBySchemaUri = prefetchV2.getCacheBySchemaUri(scheme, str, z, iSchemaData, bid);
        ArrayList arrayList = new ArrayList();
        if (cacheBySchemaUri != null && !cacheBySchemaUri.isEmpty()) {
            for (PrefetchResult prefetchResult : cacheBySchemaUri) {
                arrayList.add(new PrefetchV2Data(prefetchResult.LJI, prefetchResult.getBody()));
            }
            return arrayList;
        }
        return arrayList;
    }
}
