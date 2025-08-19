package X;

import com.bytedance.android.ec.window.base.utils.playable.WindowPlayAbleType;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0Nrs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC611490Nrs<SOURCE> implements InterfaceC611420Nrl {
    public final Function0<Boolean> a;
    public InterfaceC613340Nur b;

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
        return WindowPlayAbleType.VIDEO;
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

    public AbstractC611490Nrs(Function0<Boolean> function0) {
        this.a = function0;
    }
}
