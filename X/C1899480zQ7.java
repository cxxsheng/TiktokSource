package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0zQ7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1899480zQ7 {
    public static final /* synthetic */ int LIZIZ = 0;
    public final Effect LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1899480zQ7) && Intrinsics.areEqual(this.LIZ, ((C1899480zQ7) obj).LIZ);
    }

    public final int hashCode() {
        Effect effect = this.LIZ;
        if (effect == null) {
            return 0;
        }
        return effect.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileNaviPerformance(effect=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1899480zQ7() {
        this(null);
    }

    public C1899480zQ7(Effect effect) {
        this.LIZ = effect;
    }

    public final String LIZ(String str) {
        String sdkExtra;
        Effect effect = this.LIZ;
        if (effect != null && (sdkExtra = effect.getSdkExtra()) != null) {
            try {
                String string = JSONObjectProtectorUtils.getString(new JSONObject(sdkExtra), str);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.log1.mo.api.lok.pro68", "gcon", "java/lang/Exception", ProfileManager.VERSION);
                return "";
            }
        }
        return "";
    }

    public final int LIZIZ(String str) {
        try {
            String string = JSONObjectProtectorUtils.getString(new JSONObject(LIZ(str)), "fps");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return Integer.parseInt(string);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.log1.mo.api.lok.pro68", "gfp", "java/lang/Exception", ProfileManager.VERSION);
            return 30;
        }
    }

    public final int LIZJ(String str) {
        try {
            String string = JSONObjectProtectorUtils.getString(new JSONObject(LIZ(str)), "lod");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return Integer.parseInt(string);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.log1.mo.api.lok.pro68", "glod", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }
}
