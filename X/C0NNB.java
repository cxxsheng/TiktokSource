package X;

import android.graphics.Rect;
import com.bytedance.android.ec.store.utils.playable.PlayAbleType;

/* renamed from: X.0NNB, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0NNB implements C0NN9 {
    @Override // X.C0NN9
    public final Rect LJJLIIIIJ() {
        return null;
    }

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
        return PlayAbleType.OTHER;
    }

    @Override // X.C0NN9
    public final void LIZLLL() {
        LJJJLL();
        LJJLIIIJ();
    }

    @Override // X.C0NN9
    public final void pausePlay() {
        LJJIJ();
        LJJIFFI();
    }

    @Override // X.C0NN9
    public final void stopPlay() {
        LJJLIIIJILLIZJL();
        LJJIJIIJIL();
    }
}
