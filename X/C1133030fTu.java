package X;

import android.content.Context;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lottie.AnimationDelegate;
import com.ss.android.ugc.aweme.lottie.LottieFileManager;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fTu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133030fTu {

    @SerializedName("animate_key")
    public final String LIZ;

    @SerializedName("lottie_url")
    public final String LIZIZ;

    @SerializedName("lottie_md5")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1133030fTu)) {
            return false;
        }
        C1133030fTu c1133030fTu = (C1133030fTu) obj;
        return Intrinsics.areEqual(this.LIZ, c1133030fTu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1133030fTu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1133030fTu.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LottieResource(animateKey=");
        sb.append(this.LIZ);
        sb.append(", lottieUrl=");
        sb.append(this.LIZIZ);
        sb.append(", lottieMd5=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C1133030fTu() {
        this(null, null, null);
    }

    public final String LJI() {
        String str = this.LIZJ;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String LJII() {
        String str = this.LIZIZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final boolean LJ() {
        if (LJII().length() > 0 && LJI().length() > 0) {
            return true;
        }
        return false;
    }

    public C1133030fTu(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }

    public final void LIZ(Context context, AnimationDelegate lottieView, InterfaceC1130430fPi interfaceC1130430fPi) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lottieView, "lottieView");
        LottieFileManager lottieFileManager = new LottieFileManager("pendant_template", LJII(), LJI());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJI());
        sb.append('_');
        sb.append("data.json");
        String cacheKey = StringBuilderCache.release(sb);
        ALambdaS909S0100000_25 aLambdaS909S0100000_25 = new ALambdaS909S0100000_25(interfaceC1130430fPi, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO);
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        lottieFileManager.LIZJ(context, lottieView, "data.json", cacheKey, aLambdaS909S0100000_25);
    }

    public final void LJFF(Context context, String tag, LottieAnimationView lottieView, InterfaceC1130430fPi interfaceC1130430fPi) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(lottieView, "lottieView");
        LottieFileManager lottieFileManager = new LottieFileManager(tag, LJII(), LJI());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJI());
        sb.append('_');
        sb.append("data.json");
        lottieFileManager.LIZIZ(context, lottieView, "data.json", StringBuilderCache.release(sb), new ALambdaS909S0100000_25(interfaceC1130430fPi, 146));
    }
}
