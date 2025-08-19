package X;

import android.text.TextUtils;
import com.bytedance.geckox.statistic.IStatisticMonitor;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.07uD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2052607uD implements IStatisticMonitor {
    public static final C2052607uD LIZ = new C2052607uD();

    @Override // com.bytedance.geckox.statistic.IStatisticMonitor
    public final void LIZ(String str, JSONObject jSONObject) {
        IAppLogDepend iAppLogDepend;
        if (!TextUtils.isEmpty(str) && jSONObject != null && (iAppLogDepend = C1544500qBZ.LIZIZ) != null) {
            Intrinsics.checkNotNull(str);
            iAppLogDepend.onEventV3Json(str, jSONObject);
        }
    }
}
