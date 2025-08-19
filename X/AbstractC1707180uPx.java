package X;

import android.content.Context;
import com.ss.android.ugc.aweme.im.business.readedpage.hades.interactors.LikeClickInteractor;
import com.ss.android.ugc.aweme.im.business.readedpage.hades.view.HadesItemView;
import com.ss.android.ugc.aweme.im.business.readedpage.lazy.DmLikeExprViewWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uPx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1707180uPx {
    public final LikeClickInteractor LIZ;
    public final InterfaceC1449805fB LIZIZ;

    public abstract HadesItemView LIZ(String str);

    public abstract void LIZIZ();

    public abstract void LIZJ(DmLikeExprViewWrapper dmLikeExprViewWrapper);

    public abstract void LIZLLL();

    public abstract void LJ(C0UVH c0uvh, boolean z);

    public AbstractC1707180uPx(Context context, LikeClickInteractor likeClickInteractor, InterfaceC1449805fB likeAndReadJumpInteractor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(likeClickInteractor, "likeClickInteractor");
        Intrinsics.checkNotNullParameter(likeAndReadJumpInteractor, "likeAndReadJumpInteractor");
        this.LIZ = likeClickInteractor;
        this.LIZIZ = likeAndReadJumpInteractor;
    }
}
