package X;

import android.net.Uri;
import android.util.Pair;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.ies.bullet.service.schema.BulletGlobalSchemaConfig;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1489330oka {
    public static final /* synthetic */ int LIZ = 0;

    public static Uri LIZIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        SchemaService.Companion companion = SchemaService.Companion;
        if (!companion.getInstance().containsConfig("teen_bullet_id")) {
            companion.getInstance().bindConfig("teen_bullet_id", new BulletGlobalSchemaConfig("teen_bullet_id"));
        }
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return uri;
    }

    public static void LIZ(List channelNameList) {
        Intrinsics.checkNotNullParameter(channelNameList, "channelNameList");
        String strLJ = C1532060prV.LJ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(channelNameList, 10));
        Iterator it = channelNameList.iterator();
        while (it.hasNext()) {
            arrayList.add(new CheckRequestBodyModel.TargetChannel((String) it.next()));
        }
        Map<String, List<CheckRequestBodyModel.TargetChannel>> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(strLJ, arrayList));
        GeckoClient geckoClientLIZLLL = C1532060prV.LIZLLL();
        if (geckoClientLIZLLL != null) {
            geckoClientLIZLLL.checkUpdateMulti(mapMapOf, new GeckoUpdateListener() { // from class: X.01Vx
                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onDownloadSuccess(UpdatePackage updatePackage) {
                    super.onDownloadSuccess(updatePackage);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map, Throwable th) {
                    super.onCheckServerVersionFail(map, th);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onCheckServerVersionSuccess(Map<String, List<Pair<String, Long>>> map, Map<String, List<UpdatePackage>> map2) {
                    super.onCheckServerVersionSuccess(map, map2);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onDownloadFail(UpdatePackage updatePackage, Throwable th) {
                    super.onDownloadFail(updatePackage, th);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
                    super.onUpdateSuccess(updatePackage, j);
                }
            });
        }
    }
}
