package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.02Sf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C633002Sf {
    public static final String LIZ(int i) {
        if (i < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(i);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(i);
    }

    public static final String LIZIZ(int i) {
        if (i < 60) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append(" s");
            return StringBuilderCache.release(sb);
        }
        if (i < 3600) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(LIZ(i / 60));
            sb2.append(':');
            sb2.append(LIZ(i % 60));
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(LIZ(i / 3600));
        sb3.append(':');
        sb3.append(LIZIZ(i % 3600));
        return StringBuilderCache.release(sb3);
    }

    public static final String LIZJ(int i) {
        if (i < 60) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append((char) 31186);
            return StringBuilderCache.release(sb);
        }
        if (i < 3600) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(LIZ(i / 60));
            sb2.append((char) 20998);
            sb2.append(LIZ(i % 60));
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(LIZ(i / 3600));
        sb3.append("小时");
        sb3.append(LIZJ(i % 3600));
        return StringBuilderCache.release(sb3);
    }

    public static final HashMap<String, String> LIZLLL(Music music) {
        Intrinsics.checkNotNullParameter(music, "<this>");
        HashMap<String, String> map = new HashMap<>();
        try {
            String extra = music.getExtra();
            if (extra != null) {
                JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(extra), "detail_buried");
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                for (Map.Entry<String, Object> entry : JsonExtKt.toMap(jSONObject).entrySet()) {
                    map.put(entry.getKey(), entry.getValue().toString());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.ut.mus111", "gmudetlex", "java/lang/Exception", ProfileManager.VERSION);
        }
        return map;
    }
}
