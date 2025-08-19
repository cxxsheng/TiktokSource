package X;

import com.bytedance.android.ec.store.utils.playable.PlayAbleType;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0Nhp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC605260Nhp<SOURCE> implements C0NN9 {
    public final Function0<Boolean> a;
    public InterfaceC605640NiR b;

    @Override // X.C0NN9
    public final void LJJIFFI() {
        C0NNA.LIZ(this);
    }

    @Override // X.C0NN9
    public final void LJJIJIIJIL() {
        C0NNA.LIZJ(this);
    }

    @Override // X.C0NN9
    public final void LJJLIIIJ() {
        C0NNA.LIZIZ(this);
    }

    @Override // X.C0NN9
    public final PlayAbleType LJLJJLL() {
        return PlayAbleType.VIDEO;
    }

    @Override // X.C0NN9
    public final void LIZLLL() {
        ((C605690NiW) this).LJJJLL();
        LJJLIIIJ();
    }

    @Override // X.C0NN9
    public final void pausePlay() {
        ((C605690NiW) this).LJJIJ();
        LJJIFFI();
    }

    @Override // X.C0NN9
    public final void stopPlay() {
        ((C605690NiW) this).LJJLIIIJILLIZJL();
        LJJIJIIJIL();
    }

    public AbstractC605260Nhp(Function0<Boolean> function0) {
        this.a = function0;
    }
}
