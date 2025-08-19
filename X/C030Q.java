package X;

import com.ss.android.ugc.aweme.feed.experiment.FeedIndexFeatureConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.030Q, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C030Q implements InterfaceC21672819l5, InterfaceC803402yD {
    public static final C030Q a = new C030Q();
    public static final Map<String, Integer> b = new LinkedHashMap();
    public static boolean c = true;

    @Override // X.InterfaceC21672819l5
    public final void LIZLLL(long j, String str, JSONObject jSONObject) {
    }

    @Override // X.InterfaceC21672819l5
    public void onSessionBatchEvent(long j, String str, JSONObject jSONObject) {
    }

    @Override // X.InterfaceC803402yD
    public final Object LIZ(String name, C02FP c02fp) {
        Intrinsics.checkNotNullParameter(name, "name");
        Object obj = ((LinkedHashMap) b).get(name);
        if (obj == null) {
            return 0;
        }
        return obj;
    }

    @Override // X.InterfaceC21672819l5
    public final void LJ(long j, String str) {
        if (c) {
            c = false;
            return;
        }
        C030O[] c030oArr = (C030O[]) FeedIndexFeatureConfig.LIZ.getValue();
        if (c030oArr != null) {
            for (C030O c030o : c030oArr) {
                if (!StringsKt__StringsKt.isBlank(c030o.LIZJ()) && c030o.LJ() <= 0) {
                    b.put(c030o.LIZJ(), 0);
                }
            }
        }
    }
}
