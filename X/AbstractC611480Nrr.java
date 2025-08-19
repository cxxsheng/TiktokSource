package X;

import android.graphics.Rect;
import com.bytedance.android.ec.window.base.utils.playable.WindowPlayAbleType;
import com.bytedance.android.window.shop.holder.presenter.ECWindowHolderBasePresenter;

/* renamed from: X.0Nrr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC611480Nrr extends ECWindowHolderBasePresenter implements InterfaceC611420Nrl {
    @Override // X.InterfaceC611420Nrl
    public Rect LJJLIIIIJ() {
        return null;
    }

    public abstract long V();

    @Override // X.InterfaceC611420Nrl
    public void LJJIFFI() {
        C611440Nrn.LIZ(this);
    }

    @Override // X.InterfaceC611420Nrl
    public void LJJIJIIJIL() {
        C611440Nrn.LIZLLL(this);
    }

    @Override // X.InterfaceC611420Nrl
    public void LJJIJIL() {
        C611440Nrn.LIZIZ(this);
    }

    @Override // X.InterfaceC611420Nrl
    public void LJJLIIIJ() {
        C611440Nrn.LIZJ(this);
    }

    @Override // X.InterfaceC611420Nrl
    public WindowPlayAbleType LJLJJLL() {
        return WindowPlayAbleType.OTHER;
    }

    @Override // X.InterfaceC611420Nrl
    public void LIZLLL() {
        LJJJLL();
        LJJLIIIJ();
    }

    @Override // X.InterfaceC611420Nrl
    public void pausePlay() {
        LJJIJ();
        LJJIFFI();
    }

    @Override // X.InterfaceC611420Nrl
    public boolean resumePlay() {
        boolean zLLF = LLF();
        LJJIJIL();
        return zLLF;
    }

    @Override // X.InterfaceC611420Nrl
    public void stopPlay() {
        LJJLIIIJILLIZJL();
        LJJIJIIJIL();
    }
}
