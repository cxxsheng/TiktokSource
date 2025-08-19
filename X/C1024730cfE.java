package X;

import androidx.core.util.Consumer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cfE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024730cfE {
    public final String LIZ;
    public final Consumer<Aweme> LIZIZ;
    public final String LIZJ;

    public C1024730cfE(String str, C2250871Cwc awemeConsumer, String targetTabIndex) {
        Intrinsics.checkNotNullParameter(awemeConsumer, "awemeConsumer");
        Intrinsics.checkNotNullParameter(targetTabIndex, "targetTabIndex");
        this.LIZ = str;
        this.LIZIZ = awemeConsumer;
        this.LIZJ = targetTabIndex;
    }
}
