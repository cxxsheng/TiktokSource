package X;

import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionCard;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yTZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1863180yTZ {
    public static final /* synthetic */ int LJI = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final List<SubscriptionCard> LIZJ;
    public final long LIZLLL;
    public final boolean LJ;
    public final int LJFF;

    public C1863180yTZ(boolean z, int i, String articleAuthor, List list, long j, String articleTitle) {
        Intrinsics.checkNotNullParameter(articleAuthor, "articleAuthor");
        Intrinsics.checkNotNullParameter(articleTitle, "articleTitle");
        this.LIZ = articleAuthor;
        this.LIZIZ = articleTitle;
        this.LIZJ = list;
        this.LIZLLL = j;
        this.LJ = z;
        this.LJFF = i;
    }
}
