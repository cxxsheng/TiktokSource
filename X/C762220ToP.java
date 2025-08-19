package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ToP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762220ToP {
    public static final List<C762240ToR> LIZ(String sdkExtra) {
        Intrinsics.checkNotNullParameter(sdkExtra, "sdkExtra");
        if (TextUtils.isEmpty(sdkExtra)) {
            return null;
        }
        try {
            return (List) GsonProtectorUtils.fromJson(CukaieManifest.LJ(), JSONObjectProtectorUtils.getString(new JSONObject(sdkExtra), "depend_resource_list"), new TypeToken<List<? extends C762240ToR>>() { // from class: X.0ToQ
            }.getType());
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.tex14.tex37", "gdepres4li", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            C1G59.LJIJ(C418520GMl.LIZIZ, O.C("deserialize effect extra error extra: ", sdkExtra));
            return null;
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.ga.ed.st.tex14.tex37", "gdepres4li", "org/json/JSONException", ProfileManager.VERSION);
            C1G59.LJIJ(C418520GMl.LIZIZ, O.C("deserialize effect extra error extra: ", sdkExtra));
            return null;
        }
    }
}
