package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kIG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1318010kIG {
    public final Aweme LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public C1318010kIG(String videoType, Aweme aweme, String classifier, int i, int i2) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(videoType, "videoType");
        Intrinsics.checkNotNullParameter(classifier, "classifier");
        this.LIZ = aweme;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = videoType;
        this.LJ = classifier;
    }
}
