package X;

import android.text.TextUtils;
import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D94, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D94 {
    public static final /* synthetic */ int LIZIZ = 0;
    public final HashMap<String, String> LIZ = new HashMap<>();

    public final void LIZIZ(String str, String str2) {
        HashMap<String, String> map = this.LIZ;
        if (!TextUtils.isEmpty(str2) && !TextUtils.equals("null", str2)) {
            Intrinsics.checkNotNull(str2);
            map.put(str, str2);
        }
    }

    public final void LIZ(BaseMetricsEvent event, List<String> list) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (list != null) {
            HashMap map = new HashMap();
            Set<String> setKeySet = this.LIZ.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            for (Object obj : setKeySet) {
                if (!list.contains(obj) && (str = this.LIZ.get(obj)) != null) {
                    map.put(obj, str);
                }
            }
            event.appendExtraParams(map);
            return;
        }
        event.appendExtraParams(this.LIZ);
    }

    public final void LIZJ(String str, String str2, String str3) {
        HashMap<String, String> map = this.LIZ;
        if (!TextUtils.isEmpty(str2) && !TextUtils.equals("null", str2)) {
            Intrinsics.checkNotNull(str2);
        } else {
            str2 = str3;
        }
        map.put(str, str2);
    }
}
