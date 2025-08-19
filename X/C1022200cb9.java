package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cb9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022200cb9 extends AbstractC1022410cbU {
    public final C1920010zxE LJJ;
    public final C1920010zxE LJJI;
    public final String LJJIFFI;

    public /* synthetic */ C1022200cb9(String str, C1920010zxE c1920010zxE, C1920010zxE c1920010zxE2, String str2) {
        this(str, c1920010zxE, c1920010zxE2, str2, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1022200cb9(String tabId, C1920010zxE topImgUrl, C1920010zxE underImgUrl, String content, int i) {
        super(tabId, i, null, null, 2097144);
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(topImgUrl, "topImgUrl");
        Intrinsics.checkNotNullParameter(underImgUrl, "underImgUrl");
        Intrinsics.checkNotNullParameter(content, "content");
        this.LJJ = topImgUrl;
        this.LJJI = underImgUrl;
        this.LJJIFFI = content;
    }
}
