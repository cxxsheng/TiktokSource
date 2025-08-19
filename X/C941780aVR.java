package X;

import com.ss.android.ugc.aweme.lvideo.EntWebcastInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aVR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941780aVR extends C941850aVY {
    public final String i;
    public C941760aVP j;
    public EntWebcastInfo k;

    @Override // X.C941850aVY, com.bytedance.dux.banner.BannerData
    public final String getHolderKey() {
        return this.i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C941780aVR(String holderKey, int i, String str, String str2, String str3, String str4) {
        super(i, str, str2, str3, str4);
        Intrinsics.checkNotNullParameter(holderKey, "holderKey");
        this.i = holderKey;
    }
}
