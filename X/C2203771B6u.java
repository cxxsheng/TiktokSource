package X;

import com.bytedance.dux.banner.BannerData;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.MediumVideoBannerStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B6u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2203771B6u implements BannerData {
    public final Aweme a;
    public final MediumVideoBannerStruct b;
    public C2CardContext c;
    public C0ME3 d;
    public final String e;

    @Override // com.bytedance.dux.banner.BannerData
    public final String getHolderKey() {
        return this.e;
    }

    public C2203771B6u(Aweme aweme, MediumVideoBannerStruct banner) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(banner, "banner");
        this.a = aweme;
        this.b = banner;
        this.e = "_ml_banner";
    }
}
