package X;

import android.content.Context;
import com.ss.android.ugc.aweme.lottie.LottieFileManager;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fTV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132780fTV {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1132780fTV) {
            return CheckNpe.checkEqual(((C1132780fTV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LottieData:%s,%s", LIZ());
    }

    public C1132780fTV() {
        this("", "");
    }

    public C1132780fTV(String lottieUrl, String lottieMd5) {
        Intrinsics.checkNotNullParameter(lottieUrl, "lottieUrl");
        Intrinsics.checkNotNullParameter(lottieMd5, "lottieMd5");
        this.LIZ = lottieUrl;
        this.LIZIZ = lottieMd5;
    }

    public final void LIZIZ(Context context, String resTag) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resTag, "resTag");
        new LottieFileManager(resTag, this.LIZ, this.LIZIZ).LJIIJ(context, null);
    }
}
