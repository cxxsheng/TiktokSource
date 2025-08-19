package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.awemepushapi.BannerStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Hn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20536815Hn implements State {
    public final boolean a;
    public final boolean b;
    public final BannerStruct c;
    public final C20537015Hp d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20536815Hn)) {
            return false;
        }
        C20536815Hn c20536815Hn = (C20536815Hn) obj;
        return this.a == c20536815Hn.a && this.b == c20536815Hn.b && Intrinsics.areEqual(this.c, c20536815Hn.c) && Intrinsics.areEqual(this.d, c20536815Hn.d);
    }

    public final int hashCode() {
        int i = (((this.a ? 1231 : 1237) * 31) + (this.b ? 1231 : 1237)) * 31;
        BannerStruct bannerStruct = this.c;
        return ((i + (bannerStruct == null ? 0 : bannerStruct.hashCode())) * 31) + this.d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabPushBannerStateV2(enableAnimate=");
        sb.append(this.a);
        sb.append(", show=");
        sb.append(this.b);
        sb.append(", bannerStruct=");
        sb.append(this.c);
        sb.append(", lottieSignal=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C20536815Hn(boolean z) {
        this(z, false, null, new C20537015Hp(false));
    }

    public C20536815Hn(boolean z, boolean z2, BannerStruct bannerStruct, C20537015Hp lottieSignal) {
        Intrinsics.checkNotNullParameter(lottieSignal, "lottieSignal");
        this.a = z;
        this.b = z2;
        this.c = bannerStruct;
        this.d = lottieSignal;
    }

    public static C20536815Hn LIZ(C20536815Hn c20536815Hn, boolean z, boolean z2, BannerStruct bannerStruct, C20537015Hp lottieSignal, int i) {
        if ((i & 1) != 0) {
            z = c20536815Hn.a;
        }
        if ((i & 2) != 0) {
            z2 = c20536815Hn.b;
        }
        if ((i & 4) != 0) {
            bannerStruct = c20536815Hn.c;
        }
        if ((i & 8) != 0) {
            lottieSignal = c20536815Hn.d;
        }
        c20536815Hn.getClass();
        Intrinsics.checkNotNullParameter(lottieSignal, "lottieSignal");
        return new C20536815Hn(z, z2, bannerStruct, lottieSignal);
    }
}
