package X;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.sticker.bean.TemplateStickerState;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RW1, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RW1 implements C0RVB {
    public final MutableLiveData<Effect> LIZ = new MutableLiveData<>();
    public final MutableLiveData<C0RW4> LIZIZ = new MutableLiveData<>();
    public final MutableLiveData<C0RW5> LIZJ = new MutableLiveData<>();
    public final MutableLiveData<C0RW7> LIZLLL = new MutableLiveData<>();
    public final MutableLiveData<C0RW2> LJ = new MutableLiveData<>();
    public final MutableLiveData<Effect> LJFF = new MutableLiveData<>();
    public final MutableLiveData<Effect> LJI = new MutableLiveData<>();
    public final MutableLiveData<Unit> LJII = new MutableLiveData<>();
    public final MutableLiveData<Pair<Effect, Integer>> LJIIIIZZ;
    public Effect LJIIIZ;
    public Effect LJIIJ;
    public final C0RW8<C319410CXg> LJIIJJI;
    public final MutableLiveData<C700330RSi> LJIIL;
    public final MutableLiveData LJIILIIL;
    public final TemplateStickerState LJIILJJIL;

    @Override // X.C0RVB
    public final MutableLiveData LIZ() {
        return this.LIZJ;
    }

    @Override // X.C0RVB
    public final MutableLiveData LIZIZ() {
        return this.LJFF;
    }

    @Override // X.C0RVB
    public final MutableLiveData LIZLLL() {
        return this.LJIIL;
    }

    @Override // X.C0RVB
    public final MutableLiveData LJFF() {
        return this.LJIILIIL;
    }

    @Override // X.C0RVB
    public final TemplateStickerState LJII() {
        return this.LJIILJJIL;
    }

    @Override // X.C0RVB
    public final Effect LJIIIZ() {
        return this.LJIIJ;
    }

    @Override // X.C0RVB
    public final MutableLiveData LJIIJ() {
        return this.LIZLLL;
    }

    @Override // X.C0RVB
    public final MutableLiveData LJIIJJI() {
        return this.LJ;
    }

    @Override // X.C0RVB
    public final C0RW8 LJIILIIL() {
        return this.LJIIJJI;
    }

    @Override // X.C0RVB
    public final MutableLiveData LJIILL() {
        return this.LJI;
    }

    @Override // X.C0RVB
    public final Effect LJIIZILJ() {
        return this.LJIIIZ;
    }

    @Override // X.C0RVB
    public final MutableLiveData LJIJ() {
        return this.LIZIZ;
    }

    @Override // X.C0RVB
    public final MutableLiveData LJIJJ() {
        return this.LIZ;
    }

    @Override // X.C0RVB
    public final MutableLiveData LJIJJLI() {
        return this.LJII;
    }

    @Override // X.C0RVB
    public final void LIZJ() {
        this.LJII.setValue(Unit.INSTANCE);
    }

    @Override // X.C0RVB
    public final void LJ() {
        this.LJIIIIZZ.setValue(null);
    }

    public C0RW1() {
        MutableLiveData<Pair<Effect, Integer>> mutableLiveData = new MutableLiveData<>();
        this.LJIIIIZZ = mutableLiveData;
        this.LJIIJJI = new C0RW8<>();
        this.LJIIL = new MutableLiveData<>();
        this.LJIILIIL = mutableLiveData;
        this.LJIILJJIL = new TemplateStickerState(new MutableLiveData(), new MutableLiveData());
    }

    @Override // X.C0RVB
    public final void LJI(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.LJIIL.setValue(session);
    }

    @Override // X.C0RVB
    public final void LJIIIIZZ(C0RW2 c0rw2) {
        this.LJ.setValue(c0rw2);
        if (c0rw2 != null && !c0rw2.LJ) {
            this.LJIIJJI.setValue(new C319410CXg(c0rw2.LIZIZ, c0rw2.LJFF));
        }
    }

    @Override // X.C0RVB
    public final void LJIIL(Effect effect) {
        if (effect == null) {
            this.LJFF.setValue(null);
            this.LJI.setValue(null);
            return;
        }
        this.LJFF.setValue(effect);
        if (!TextUtils.isEmpty(effect.getParentId())) {
            Intrinsics.checkNotNull(effect.getParentId());
        } else {
            this.LJI.setValue(effect);
        }
    }

    @Override // X.C0RVB
    public final boolean LJIILLIIL(Effect effect) {
        List<String> children;
        Boolean boolValueOf;
        Effect effect2 = this.LJIIIZ;
        if (effect2 != null && (children = effect2.getChildren()) != null && effect != null && (boolValueOf = Boolean.valueOf(children.contains(effect.getEffectId()))) != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Override // X.C0RVB
    public final void LJIJI(Effect effect) {
        Effect effect2;
        this.LIZ.setValue(effect);
        C0RW5 value = this.LIZJ.getValue();
        if (value != null) {
            effect2 = value.LIZIZ;
        } else {
            effect2 = null;
        }
        this.LIZJ.setValue(new C0RW5(effect2, effect));
        this.LIZIZ.setValue(null);
        this.LJIIJ = this.LJIIIZ;
        this.LJIIIZ = effect;
    }

    @Override // X.C0RVB
    public final void LJIILJJIL(int i, Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.LJIIIIZZ.setValue(TuplesKt.to(effect, Integer.valueOf(i)));
    }

    @Override // X.C0RVB
    public final void LJIL(int i, Effect effect) {
        int i2;
        C0RW4 value = this.LIZIZ.getValue();
        if (value != null) {
            i2 = value.LIZIZ;
        } else {
            i2 = -1;
        }
        if (i2 == i) {
            return;
        }
        this.LIZ.setValue(effect);
        C0RW4 value2 = this.LIZIZ.getValue();
        if (value2 == null) {
            value2 = new C0RW4(0);
        }
        C0RW4 c0rw4 = new C0RW4(i, effect);
        this.LIZIZ.setValue(c0rw4);
        this.LIZLLL.setValue(new C0RW7(value2, c0rw4));
    }
}
