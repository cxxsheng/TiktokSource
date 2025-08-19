package X;

import com.bytedance.android.live.openplatform.api.model.shelf.AuditInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.MicroAppLabel;
import com.bytedance.android.live.openplatform.api.model.shelf.OpenPlatformShelfInfoMessage;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductIntroductionInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductJumpSetting;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductLabelInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductPriceInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0oGi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1470810oGi extends AbstractC21246917ya {
    public static final C09TX LJ = new AbstractC21247017yb(0) { // from class: X.09TX
        @Override // X.AbstractC21247017yb
        public final AbstractC21246917ya LIZ() {
            return C1470810oGi.LJFF;
        }
    };
    public static final C1470810oGi LJFF = new C1470810oGi();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C260910A4g.class, AuditInfo.class, MicroAppLabel.class, OpenPlatformShelfInfoMessage.class, ProductInfo.class, ProductIntroductionInfo.class, ProductJumpSetting.class, ProductLabelInfo.class, ProductPriceInfo.class, ShelfCardInfo.class, ShelfInfo.class, ShelfMicroAppInfo.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"open.promotion.api.IsShowSendCouponEntranceResponse.Data", "webcast.data.AuditInfo", "webcast.data.MicroAppLabel", "webcast.im.MicroAppShelfMessage", "webcast.data.ProductInfo", "webcast.data.ProductIntroductionInfo", "webcast.data.JumpSetting", "webcast.data.ProductLabelInfo", "webcast.data.ProductPriceInfo", "webcast.data.ShelfCardInfo", "webcast.data.ShelfInfo", "webcast.data.ShelfMicroAppInfo"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C260910A4g.class, C260910A4g.g), TuplesKt.to(AuditInfo.class, AuditInfo.e), TuplesKt.to(MicroAppLabel.class, MicroAppLabel.h), TuplesKt.to(OpenPlatformShelfInfoMessage.class, OpenPlatformShelfInfoMessage.c), TuplesKt.to(ProductInfo.class, ProductInfo.k), TuplesKt.to(ProductIntroductionInfo.class, ProductIntroductionInfo.f), TuplesKt.to(ProductJumpSetting.class, ProductJumpSetting.f), TuplesKt.to(ProductLabelInfo.class, ProductLabelInfo.j), TuplesKt.to(ProductPriceInfo.class, ProductPriceInfo.f), TuplesKt.to(ShelfCardInfo.class, ShelfCardInfo.L), TuplesKt.to(ShelfInfo.class, ShelfInfo.w), TuplesKt.to(ShelfMicroAppInfo.class, ShelfMicroAppInfo.h));
    }
}
