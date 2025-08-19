package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1AaF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2186041AaF {
    public final Effect LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public C2186041AaF() {
        this(null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2186041AaF)) {
            return false;
        }
        C2186041AaF c2186041AaF = (C2186041AaF) obj;
        return Intrinsics.areEqual(this.LIZ, c2186041AaF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2186041AaF.LIZIZ) && this.LIZJ == c2186041AaF.LIZJ;
    }

    public final int hashCode() {
        Effect effect = this.LIZ;
        int iHashCode = (effect == null ? 0 : effect.hashCode()) * 31;
        String str = this.LIZIZ;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileNaviMultiRoleAction(effect=");
        sb.append(this.LIZ);
        sb.append(", musicPath=");
        sb.append(this.LIZIZ);
        sb.append(", effectStatus=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        String sdkExtra;
        Effect effect = this.LIZ;
        if (effect != null && (sdkExtra = effect.getSdkExtra()) != null) {
            try {
                String string = JSONObjectProtectorUtils.getString(new JSONObject(sdkExtra), "clonex");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.log1.mo.api.lok.pro44", "gclo1x", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return "";
    }

    public final String LIZIZ() {
        try {
            String string = JSONObjectProtectorUtils.getString(new JSONObject(LIZ()), "emotionDisplayName");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.log1.mo.api.lok.pro44", "gemo4dis1na", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public final String LIZJ() {
        try {
            String string = JSONObjectProtectorUtils.getString(new JSONObject(LIZ()), "music_id");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.log1.mo.api.lok.pro44", "gmuid", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public /* synthetic */ C2186041AaF(Effect effect, int i) {
        this(null, 0, (i & 1) != 0 ? null : effect);
    }

    public C2186041AaF(String str, int i, Effect effect) {
        this.LIZ = effect;
        this.LIZIZ = str;
        this.LIZJ = i;
    }
}
