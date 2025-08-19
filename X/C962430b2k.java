package X;

import com.bytedance.ies.ugc.aweme.commercialize.splash.api.SplashAdApi;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b2k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962430b2k {
    public final String LIZ;
    public List<String> LIZIZ;
    public SplashAdApi LIZJ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SplashAdInitParams:%s", this.LIZ);
    }

    public C962430b2k(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C962430b2k)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C962430b2k) obj).LIZ}, new Object[]{this.LIZ});
    }
}
