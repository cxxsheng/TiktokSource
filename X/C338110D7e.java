package X;

import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.android.ec.sdk.helper.ECLocalServiceKt;
import com.bytedance.android.livesdk.livecommerce.utils.ECLiveEntranceInfoHelperKt$putStringIf$1;
import com.bytedance.android.livesdk.livecommerce.utils.EnumEntranceInfoScene;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS183S1100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D7e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338110D7e {
    public static final void LIZJ(EnumEntranceInfoScene tag, String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(tag, "tag");
        ECLocalServiceKt.runLocal(new ALambdaS183S1100000_7(tag, str, 12));
    }

    public static final void LIZ(IEntranceInfo iEntranceInfo, JSONObject jSONObject, Function2<? super String, ? super String, Boolean> condition) {
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(iEntranceInfo, "<this>");
        Intrinsics.checkNotNullParameter(condition, "condition");
        if (jSONObject != null && (map = StringExtensionsKt.toMap(jSONObject)) != null) {
            iEntranceInfo.putIf(MapsKt__MapsKt.toMap(map), new ECLiveEntranceInfoHelperKt$putStringIf$1(condition));
        }
    }

    public static final void LIZIZ(IEntranceInfo iEntranceInfo, Pair<String, String>[] entranceInfo, Function2<? super String, ? super String, Boolean> condition) {
        Intrinsics.checkNotNullParameter(iEntranceInfo, "<this>");
        Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
        Intrinsics.checkNotNullParameter(condition, "condition");
        Map map = MapsKt__MapsKt.toMap(entranceInfo);
        if (map != null) {
            iEntranceInfo.putIf(MapsKt__MapsKt.toMap(map), new ECLiveEntranceInfoHelperKt$putStringIf$1(condition));
        }
    }
}
