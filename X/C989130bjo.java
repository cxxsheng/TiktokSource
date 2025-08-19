package X;

import android.view.View;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bjo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C989130bjo {
    public final AbsCard LIZ;
    public final View LIZIZ;
    public final C2Model LIZJ;

    public C989130bjo(C988500bin headerCard, View headerView) {
        C989300bk5 headerData = C989300bk5.a;
        Intrinsics.checkNotNullParameter(headerCard, "headerCard");
        Intrinsics.checkNotNullParameter(headerView, "headerView");
        Intrinsics.checkNotNullParameter(headerData, "headerData");
        this.LIZ = headerCard;
        this.LIZIZ = headerView;
        this.LIZJ = headerData;
    }
}
