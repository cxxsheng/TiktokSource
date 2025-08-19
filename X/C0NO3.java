package X;

import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.shopping.store.slicecard.dto.ShopSliceItemConfig;
import com.bytedance.android.shopping.store.slicecard.dto.SliceConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.reflect.TypeToken;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NO3, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NO3 {
    public static SliceConfig LIZ(Map map) {
        String str;
        if (map == null || (str = (String) map.get("slice_configs")) == null) {
            return null;
        }
        try {
            Object objFromJson = GsonHelper.getDefault().fromJson(str, new TypeToken<Map<String, ? extends ShopSliceItemConfig>>() { // from class: X.0NO4
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            SliceConfig sliceConfig = new SliceConfig();
            sliceConfig.setConfigs((Map) objFromJson);
            return sliceConfig;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.slicecard.dt.SliceConfig$Companion", "tryGetSliceConfigs", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere();
            return null;
        }
    }
}
