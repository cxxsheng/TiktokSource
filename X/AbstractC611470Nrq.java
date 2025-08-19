package X;

import android.graphics.Rect;
import com.bytedance.android.ec.window.base.utils.playable.WindowPlayAbleType;

/* renamed from: X.0Nrq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC611470Nrq implements InterfaceC611420Nrl {
    @Override // X.InterfaceC611420Nrl
    public final Rect LJJLIIIIJ() {
        return null;
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIFFI() {
        C611440Nrn.LIZ(this);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJIIJIL() {
        C611440Nrn.LIZLLL(this);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJIL() {
        C611440Nrn.LIZIZ(this);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJLIIIJ() {
        C611440Nrn.LIZJ(this);
    }

    @Override // X.InterfaceC611420Nrl
    public final WindowPlayAbleType LJLJJLL() {
        return WindowPlayAbleType.OTHER;
    }

    @Override // X.InterfaceC611420Nrl
    public final void LIZLLL() {
        LJJJLL();
        LJJLIIIJ();
    }

    @Override // X.InterfaceC611420Nrl
    public final void pausePlay() {
        LJJIJ();
        LJJIFFI();
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean resumePlay() {
        boolean zLLF = LLF();
        LJJIJIL();
        return zLLF;
    }

    @Override // X.InterfaceC611420Nrl
    public final void stopPlay() {
        LJJLIIIJILLIZJL();
        LJJIJIIJIL();
    }
}
