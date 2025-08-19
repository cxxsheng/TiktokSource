package X;

import com.ss.android.ugc.aweme.livephoto.LivePhotoState;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0QyS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C692010QyS {
    public final CoroutineScope LIZ;
    public final C692300Qyv<LivePhotoState> LIZIZ;
    public final C692300Qyv LIZJ;
    public final C694510R5y<AbstractC692230Qyo> LIZLLL;
    public final C694510R5y LJ;

    public C692010QyS(CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LIZ = scope;
        C692300Qyv<LivePhotoState> c692300Qyv = new C692300Qyv<>(LivePhotoState.START);
        this.LIZIZ = c692300Qyv;
        this.LIZJ = c692300Qyv;
        C694510R5y<AbstractC692230Qyo> c694510R5y = new C694510R5y<>();
        this.LIZLLL = c694510R5y;
        this.LJ = c694510R5y;
    }

    public final void LIZ(AbstractC692230Qyo livePhotoEvent) {
        Intrinsics.checkNotNullParameter(livePhotoEvent, "livePhotoEvent");
        this.LIZLLL.LJI(livePhotoEvent);
        this.LIZIZ.LJFF(livePhotoEvent.LIZ());
    }
}
