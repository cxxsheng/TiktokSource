package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.gift.model.AssetsListResult;
import com.bytedance.android.livesdk.gift.model.IMainAssetsListResultExtensionImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AHo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264370AHo {
    public static final /* synthetic */ C264370AHo LIZ = new C264370AHo();
    public static final C21247817yj LIZIZ;

    public static C21247817yj LIZ() {
        return LIZIZ;
    }

    static {
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMainAssetsListResultExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.AssetsEffectResponse.Data");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{AssetsListResult.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        LIZIZ = new C21247817yj(IMainAssetsListResultExtensionImpl.class, c21247617yh, arrayList, new ArrayList(), aObjectS332S0100000_43LIZIZ);
    }
}
