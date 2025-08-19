package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.DuetContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R9Z, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R9Z implements InterfaceC2384731IGu {
    public final ShortVideoContext a;
    public final Function0<InterfaceC692890Qzs> b;

    @Override // X.InterfaceC2384731IGu
    public final void LIZ(int i) {
    }

    @Override // X.InterfaceC2384731IGu
    public final /* synthetic */ void LIZIZ() {
    }

    @Override // X.InterfaceC2384731IGu
    public final void LIZJ() {
    }

    @Override // X.InterfaceC2384731IGu
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC2384731IGu
    public final void LJ() {
    }

    @Override // X.InterfaceC2384731IGu
    public final void LJFF(float f) {
    }

    @Override // X.InterfaceC2384731IGu
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC2384731IGu
    public final boolean LJII(int i) {
        return false;
    }

    @Override // X.InterfaceC2384731IGu
    public final void onRecordStart() {
    }

    @Override // X.InterfaceC2384731IGu
    public final void shotScreen() {
    }

    @Override // X.InterfaceC2384731IGu
    public final void LJIIIIZZ(int i) {
        String musicPath;
        long jLJJJI;
        ShortVideoContext shortVideoContext = this.a;
        long j = i;
        C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "maxDuration modifyMaxAvailableDuration");
        if (shortVideoContext.LJLLLL()) {
            DuetContext duetContext = shortVideoContext.b.s;
            shortVideoContext.LJJLJ(C695320R9b.LIZ(Boolean.valueOf(C0R9W.LIZ(duetContext)), duetContext.d, duetContext.c));
        } else {
            C695310R9a c695310R9a = new C695310R9a(shortVideoContext);
            c695310R9a.LIZ = j;
            if (shortVideoContext.LJJJ()) {
                musicPath = shortVideoContext.b.j.getMusicPath();
            } else {
                musicPath = null;
            }
            if (!TextUtils.isEmpty(musicPath)) {
                jLJJJI = C2268221DjV.LIZ().LJLJLLL().LJJJI(musicPath);
            } else {
                jLJJJI = -1;
            }
            long jMin = c695310R9a.LIZ;
            if (jMin <= 0) {
                jMin = 15000;
            }
            CameraComponentModel cameraComponentModel = shortVideoContext.b;
            if (!cameraComponentModel.E) {
                long jLJ = jLJJJI - cameraComponentModel.LJ();
                if (jLJ >= 0) {
                    jMin = Math.min(jMin, jLJ);
                }
            }
            shortVideoContext.LJJLJ(jMin);
        }
        this.b.invoke().uv0(new C692560QzL(this.a.b.b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0R9Z(ShortVideoContext shortVideoContext, Function0<? extends InterfaceC692890Qzs> recordControlApi) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        this.a = shortVideoContext;
        this.b = recordControlApi;
    }
}
