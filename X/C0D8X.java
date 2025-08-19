package X;

import com.bytedance.android.ec.common.api.entranceinfo.IEntranceInfoService;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.android.ec.sdk.ECSdk;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D8X, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D8X {
    public static final /* synthetic */ int LIZ = 0;

    public static IEntranceInfo LIZ(String scene, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        IEntranceInfoService iEntranceInfoService = (IEntranceInfoService) ECSdk.INSTANCE.getService(IEntranceInfoService.class);
        if (iEntranceInfoService != null) {
            return iEntranceInfoService.initEntranceInfo(new EntranceInfoScene("product_flow", scene), str);
        }
        return null;
    }
}
