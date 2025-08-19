package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService;
import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.search_impl.NearbyC2SearchBarService;
import com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.0c4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002150c4o implements INearbyC2SearchBarService {
    public static final C1002150c4o LIZIZ = new C1002150c4o();
    public final /* synthetic */ INearbyC2SearchBarService LIZ;

    @Override // com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService
    public final EventBus LIZIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return this.LIZ.LIZIZ(pageType);
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService
    public final void LIZJ(String scene, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ.LIZJ(scene, map);
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService
    public final int LIZLLL(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return this.LIZ.LIZLLL(pageType);
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService
    public final Float LJ(NearbyOpenSubPageStruct subPageStruct, NearbyHalfType type) {
        Intrinsics.checkNotNullParameter(subPageStruct, "subPageStruct");
        Intrinsics.checkNotNullParameter(type, "type");
        return this.LIZ.LJ(subPageStruct, type);
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService
    public final Object LJFF(String str, NearbyPageType nearbyPageType, Continuation continuation) {
        return this.LIZ.LJFF(str, nearbyPageType, continuation);
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService
    public final float LJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJI(context);
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService
    public final boolean LJII() {
        return this.LIZ.LJII();
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService
    public final View LJIIIIZZ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return this.LIZ.LJIIIIZZ(parent);
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService
    public final View LJIIIZ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        return this.LIZ.LJIIIZ(lifecycleOwner);
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService
    public final C1189550gx4 LJIIJ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return this.LIZ.LJIIJ(pageType);
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.INearbyC2SearchBarService
    public final void LJIIJJI(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ.LJIIJJI(pageType);
    }

    public C1002150c4o() {
        INearbyC2SearchBarService iNearbyC2SearchBarServiceLJIIL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INearbyC2SearchBarService.class, false);
        if (serviceFromMap != null) {
            iNearbyC2SearchBarServiceLJIIL = (INearbyC2SearchBarService) serviceFromMap;
        } else {
            iNearbyC2SearchBarServiceLJIIL = NearbyC2SearchBarService.LJIIL();
        }
        this.LIZ = iNearbyC2SearchBarServiceLJIIL;
    }
}
