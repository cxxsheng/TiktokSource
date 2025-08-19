package X;

import com.ss.android.ugc.aweme.comment.model.CommentGuideInfo;

/* renamed from: X.0dC4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045090dC4 extends AbstractC1045070dC2 {
    public final String LIZIZ;
    public final String LIZJ;
    public final CommentGuideInfo LIZLLL;

    public C1045090dC4() {
        this(null, null, null, null, 15);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1045090dC4(String str, String str2, String str3, CommentGuideInfo commentGuideInfo, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        str3 = (i & 4) != 0 ? null : str3;
        commentGuideInfo = (i & 8) != 0 ? null : commentGuideInfo;
        super(str3);
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = commentGuideInfo;
    }
}
