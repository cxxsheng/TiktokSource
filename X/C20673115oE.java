package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15oE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20673115oE extends C20673215oF {
    public final String LIZLLL;
    public final String LJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C20673115oE() {
        String str = null;
        this("", "", "", str, str, 24);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20673115oE(String url, String str, String str2) {
        super(url, str);
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZLLL = url;
        this.LJ = str2;
    }

    public /* synthetic */ C20673115oE(String str, String str2, String str3, String str4, String str5, int i) {
        this(str, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
    }
}
