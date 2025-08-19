package X;

import android.util.Pair;
import com.facebook.imagepipeline.request.ImageRequest;
import com.optimize.statistics.IMonitorHookV2;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONObject;

/* renamed from: X.0DXw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C345050DXw implements IMonitorHookV2 {
    public static final C345050DXw LIZ = new C345050DXw();

    @Override // com.optimize.statistics.IMonitorHookV2
    public final Pair<Boolean, Map<String, Object>> onMonitorCompleted(ImageRequest imageRequest, Object obj, String str, JSONObject jSONObject, boolean z, boolean z2) {
        return new Pair<>(Boolean.FALSE, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("biz_tag", "ky")));
    }
}
