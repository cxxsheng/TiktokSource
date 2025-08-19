package X;

import com.bytedance.android.ec.model.response.ECCurrentPromotion;
import com.bytedance.android.ec.model.response.ECPopProductInfo;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.data.remote.ExplainCardRemoteDataSource;
import com.ss.android.ugc.aweme.kiwi.model.QDataSource;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OV9, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OV9 implements QDataSource {
    public final ExplainCardRemoteDataSource LIZ = new ExplainCardRemoteDataSource();

    public final Observable<ECCurrentPromotion> LIZIZ(InterfaceC624370OUe roomInfo, boolean z, boolean z2, boolean z3, ECPopProductInfo eCPopProductInfo, Map<String, String> map, String str) {
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        return this.LIZ.LIZJ(roomInfo, z, z2, z3, eCPopProductInfo, map, str);
    }
}
