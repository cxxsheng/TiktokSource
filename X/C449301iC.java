package X;

import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01iC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C449301iC {
    public static final Set<String> LIZ() {
        if (Build.VERSION.SDK_INT >= 24) {
            ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
            Intrinsics.checkExpressionValueIsNotNull(keySetViewNewKeySet, "ConcurrentHashMap.newKeySet()");
            return keySetViewNewKeySet;
        }
        Set<String> setSynchronizedSet = Collections.synchronizedSet(new HashSet());
        Intrinsics.checkExpressionValueIsNotNull(setSynchronizedSet, "Collections.synchronizedSet(HashSet<String>())");
        return setSynchronizedSet;
    }

    public static final JSONObject LIZIZ(Pair<String, ? extends Object>... pairArr) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            for (Pair<String, ? extends Object> pair : pairArr) {
                jSONObject.put(pair.getFirst(), pair.getSecond());
            }
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.tok2.TokenGuardTemporarySettingsKt", "jsonObjectOf", "org/json/JSONException", ProfileManager.VERSION);
            return new JSONObject();
        }
    }
}
