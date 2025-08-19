package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NOH, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NOH extends C0NPE {
    public final String j;
    public final String k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final int f1836m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NOH(String title, String webcastInfo, String audienceInfo, int i) {
        super(2506);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(webcastInfo, "webcastInfo");
        Intrinsics.checkNotNullParameter(audienceInfo, "audienceInfo");
        this.j = title;
        this.k = webcastInfo;
        this.l = audienceInfo;
        this.f1836m = i;
    }
}
