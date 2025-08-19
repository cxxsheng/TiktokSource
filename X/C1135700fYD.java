package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lottie.LottieFileManager;
import com.ss.android.ugc.aweme.lottie.NewAnimationDelegate;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.ALambdaS103S0400000_25;
import kotlin.jvm.internal.ALambdaS962S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fYD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1135700fYD {

    @SerializedName("animate_key")
    public final String LIZ;

    @SerializedName("lottie_url")
    public final String LIZIZ;

    @SerializedName("lottie_md5")
    public final String LIZJ;

    @SerializedName("local_resource")
    public C1135970fYe LIZLLL;

    @SerializedName("need_restart_play")
    public boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1135700fYD)) {
            return false;
        }
        C1135700fYD c1135700fYD = (C1135700fYD) obj;
        return Intrinsics.areEqual(this.LIZ, c1135700fYD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1135700fYD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1135700fYD.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1135700fYD.LIZLLL) && this.LJ == c1135700fYD.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C1135970fYe c1135970fYe = this.LIZLLL;
        return ((iHashCode3 + (c1135970fYe != null ? c1135970fYe.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final C1135970fYe LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LJ;
    }

    public C1135700fYD() {
        this(null, null, null, null, false);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LottieResource(animateKey=");
        sb.append(this.LIZ);
        sb.append(", lottieUrl=");
        sb.append(this.LIZIZ);
        sb.append(", lottieMd5=");
        sb.append(this.LIZJ);
        sb.append(", localResource=");
        sb.append(this.LIZLLL);
        sb.append(", RestartPlay=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(Context context, NewAnimationDelegate lottieView, InterfaceC1130430fPi interfaceC1130430fPi) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lottieView, "lottieView");
        lottieView.LJIIJJI(this.LJ);
        String str = this.LIZIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (StringExtKt.isNotNullOrEmpty(str)) {
            String str3 = this.LIZIZ;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = this.LIZJ;
            if (str4 == null) {
                str4 = "";
            }
            LottieFileManager lottieFileManager = new LottieFileManager("pendant_template_fusion", str3, str4);
            StringBuilder sb = StringBuilderCache.get();
            String str5 = this.LIZJ;
            if (str5 != null) {
                str2 = str5;
            }
            sb.append(str2);
            sb.append('_');
            sb.append("data.json");
            String cacheKey = StringBuilderCache.release(sb);
            ALambdaS103S0400000_25 aLambdaS103S0400000_25 = new ALambdaS103S0400000_25(this, lottieFileManager, interfaceC1130430fPi, lottieView, 1);
            Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
            lottieFileManager.LIZJ(context, lottieView, "data.json", cacheKey, aLambdaS103S0400000_25);
            return;
        }
        C1135970fYe c1135970fYe = this.LIZLLL;
        if (c1135970fYe != null) {
            if (c1135970fYe.LIZ() != null) {
                lottieView.LJIIJ(c1135970fYe.LIZ());
            }
            if (c1135970fYe.LIZIZ() == null) {
                return;
            }
            lottieView.LJIIIIZZ(c1135970fYe.LIZIZ(), new ALambdaS962S0100000_25(interfaceC1130430fPi, 3));
            return;
        }
        interfaceC1130430fPi.invoke(false);
    }

    public C1135700fYD(String str, String str2, String str3, C1135970fYe c1135970fYe, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = c1135970fYe;
        this.LJ = z;
    }
}
