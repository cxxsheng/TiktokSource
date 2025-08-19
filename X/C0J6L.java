package X;

import com.bytedance.bdp.appbase.service.protocol.preference.ResultCallback;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0J6L, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J6L {
    public final JSONObject LIZ;
    public final ResultCallback LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0J6L) {
            return CheckNpe.checkEqual(((C0J6L) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreferenceServiceImpl$OpenSettingSession:%s,%s", LIZ());
    }

    public C0J6L(JSONObject settingData, ResultCallback callback) {
        Intrinsics.checkNotNullParameter(settingData, "settingData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = settingData;
        this.LIZIZ = callback;
    }
}
