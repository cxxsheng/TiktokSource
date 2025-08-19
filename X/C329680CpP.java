package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CpP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329680CpP implements InterfaceC329810Cpc {
    public final InterfaceC329730CpU LIZ;
    public final C329710CpS LIZIZ;
    public final /* synthetic */ C329650CpM LIZJ;

    public final C329870Cpi LIZJ() {
        return this.LIZ.LJFF();
    }

    public final void LIZLLL() {
        this.LIZ.pause();
    }

    public final void LJ() {
        if (Intrinsics.areEqual(this, this.LIZJ.LIZJ)) {
            this.LIZ.LJII();
        }
    }

    @Override // X.InterfaceC329810Cpc
    public final void detach() {
        LIZLLL();
        ViewGroup viewGroup = this.LIZJ.LIZLLL;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LIZ.getView());
        }
    }

    public final void LIZIZ(boolean z) {
        if (Intrinsics.areEqual(this, this.LIZJ.LIZJ)) {
            this.LIZ.close(z);
        }
    }

    @Override // X.InterfaceC329810Cpc
    public final void LIZ(boolean z) {
        AVScene aVScene;
        C329710CpS c329710CpS;
        C329840Cpf c329840Cpf;
        ViewGroup viewGroup;
        C329650CpM c329650CpM = this.LIZJ;
        if (c329650CpM.LIZJ == null) {
            ViewGroup viewGroup2 = c329650CpM.LIZLLL;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(viewGroup2);
            }
            ViewGroup view = this.LIZ.getView();
            if (view != null && (viewGroup = this.LIZJ.LIZLLL) != null) {
                viewGroup.addView(view);
            }
            if (z) {
                this.LIZ.resume();
            }
            this.LIZJ.LIZJ = this;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("attach 失败，存在其他小窗：");
        C329680CpP c329680CpP = this.LIZJ.LIZJ;
        if (c329680CpP != null && (c329710CpS = c329680CpP.LIZIZ) != null && (c329840Cpf = c329710CpS.LIZLLL) != null) {
            aVScene = c329840Cpf.LIZLLL;
        } else {
            aVScene = null;
        }
        sb.append(aVScene);
        C0D4C.LIZ(StringBuilderCache.release(sb));
    }

    public C329680CpP(C329650CpM c329650CpM, C329880Cpj floatVideo) {
        Intrinsics.checkNotNullParameter(floatVideo, "floatVideo");
        this.LIZJ = c329650CpM;
        this.LIZ = floatVideo;
        this.LIZIZ = floatVideo.LIZ;
    }
}
