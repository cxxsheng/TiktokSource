package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f8P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1119700f8P {
    public final CharSequence LIZ;
    public final CharSequence LIZIZ;
    public final CharSequence LIZJ;
    public final CharSequence LIZLLL;
    public final String LJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1119700f8P() {
        String str = null;
        this(str, str, str, 31);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1119700f8P(CharSequence charSequence, CharSequence charSequence2, String str, int i) {
        CharSequence charSequence3;
        String str2 = charSequence2;
        String str3 = (i & 1) != 0 ? "" : charSequence;
        str2 = (i & 2) != 0 ? "" : str2;
        if ((i & 4) != 0) {
            charSequence3 = "";
        } else {
            charSequence3 = null;
        }
        this(str3, str2, charSequence3, (i & 8) != 0 ? "" : null, (i & 16) == 0 ? str : "");
    }

    public C1119700f8P(CharSequence title, CharSequence subTitle, CharSequence description, CharSequence userTip, String videoUri) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(userTip, "userTip");
        Intrinsics.checkNotNullParameter(videoUri, "videoUri");
        this.LIZ = title;
        this.LIZIZ = subTitle;
        this.LIZJ = description;
        this.LIZLLL = userTip;
        this.LJ = videoUri;
    }
}
