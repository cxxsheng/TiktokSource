package X;

import com.bytedance.android.shopping.collect.repo.model.CollectParams;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dse, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C357170Dse {
    public final String LIZ;
    public final CollectParams LIZIZ;

    public final Map<String, Object> LIZ() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("guest_uid", this.LIZIZ.getGuestUid()), TuplesKt.to("query_scene", this.LIZ), TuplesKt.to("ecom_scene_id", this.LIZIZ.getEcomSceneId()), TuplesKt.to("previous_page", this.LIZIZ.getPreviousPage()), TuplesKt.to("is_from_personal", Boolean.valueOf(this.LIZIZ.isFromPersonal())), TuplesKt.to("collect_experiment_value", Integer.valueOf(this.LIZIZ.getCollectExperimentValue())));
    }

    public C357170Dse(String queryScene, CollectParams collectParams) {
        Intrinsics.checkNotNullParameter(queryScene, "queryScene");
        Intrinsics.checkNotNullParameter(collectParams, "collectParams");
        this.LIZ = queryScene;
        this.LIZIZ = collectParams;
    }
}
