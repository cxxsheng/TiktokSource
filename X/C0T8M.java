package X;

import com.ss.android.ugc.aweme.shortvideo.xbiz.XBizEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T8M, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T8M extends XBizEvent {
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0T8M(String str, String shootWay, String title, String text) {
        super(str);
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZJ = shootWay;
        this.LIZLLL = title;
        this.LJ = text;
    }
}
