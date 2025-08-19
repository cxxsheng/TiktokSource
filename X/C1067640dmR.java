package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0dmR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067640dmR {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C1067700dmX c1067700dmX, Context context) {
        Intrinsics.checkNotNullParameter(c1067700dmX, "<this>");
        Object obj = null;
        if (context != null) {
            Activity activityLIZ = C1065340dij.LIZ(context);
            Intrinsics.checkNotNull(activityLIZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            Object obj2 = ((C1065320dih) ViewModelProviders.of((FragmentActivity) activityLIZ).get(C1065320dih.class)).a;
            if (obj2 instanceof C1067650dmS) {
                obj = obj2;
            }
            C1067650dmS c1067650dmS = (C1067650dmS) obj;
            if (c1067650dmS != null) {
                c1067700dmX.LIZ(c1067650dmS.LIZ);
            }
        }
        c1067700dmX.LJI();
    }

    public static void LIZIZ(C0O4A c0o4a, Context context, Integer num) {
        JSONObject jSONObjectLJ;
        JSONObject jSONObjectPut;
        Intrinsics.checkNotNullParameter(c0o4a, "<this>");
        Object obj = null;
        if (context != null) {
            Activity activityLIZ = C1065340dij.LIZ(context);
            Intrinsics.checkNotNull(activityLIZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            Object obj2 = ((C1065320dih) ViewModelProviders.of((FragmentActivity) activityLIZ).get(C1065320dih.class)).a;
            if (obj2 instanceof C1067650dmS) {
                obj = obj2;
            }
            C1067650dmS c1067650dmS = (C1067650dmS) obj;
            if (c1067650dmS != null) {
                HashMap<String, String> baseParams = c1067650dmS.LIZ;
                Intrinsics.checkNotNullParameter(baseParams, "baseParams");
                c0o4a.LIZIZ.putAll(baseParams);
                if (num != null) {
                    int iIntValue = num.intValue();
                    String str = c1067650dmS.LIZIZ;
                    if (str != null && (jSONObjectLJ = C1027390cjW.LJ(str)) != null && (jSONObjectPut = jSONObjectLJ.put("is_pioneer_test_video", String.valueOf(iIntValue))) != null) {
                        c0o4a.LIZIZ("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut));
                    }
                }
            }
        }
        c0o4a.LJI();
    }
}
