package X;

import com.bef.effectsdk.EffectSDKUtils;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdk.gift.model.AssetsListResult;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0skT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643020skT {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LIZ(int i, String supportAsset265, boolean z) {
        Intrinsics.checkNotNullParameter(supportAsset265, "supportAsset265");
        C17HY c17hy = C17HY.LIZ;
        C1643170ski c1643170ski = new C1643170ski();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643170ski.LIZIZ);
        c1635670sYc.LIZ("download_assets_from", Integer.valueOf(i).toString());
        if (z) {
            c1635670sYc.LIZ("effect_sdk_version", EffectSDKUtils.getSdkVersion());
            C1643000skR.LIZIZ();
        }
        c1635670sYc.LIZ("asset_265_supported", supportAsset265);
        c1635670sYc.LIZ("is_living", String.valueOf(false));
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).o1(INetworkService.Biz.Revenue, "/webcast/assets/effects/", TypesJVMKt.getJavaType(Reflection.typeOf(AssetsListResult.class)), Extra.class, c1643170ski.LIZLLL, c1643170ski.LIZ, c1643170ski.LIZIZ, c1643170ski.LIZJ, c1643170ski.LJ, c1643170ski.LJFF, c1643170ski.LJI);
    }
}
