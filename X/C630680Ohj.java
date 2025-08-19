package X;

import com.ss.avframework.mixer.VideoMixer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ohj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C630680Ohj implements C170O {
    public final VideoMixer.VideoMixerDescription a;

    @Override // X.C170O, X.InterfaceC406280Fpf
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public VideoMixer.VideoMixerDescription LIZ() {
        return this.a;
    }

    @Override // X.C170O
    public int LJIIJ() {
        return LIZ().zOrder;
    }

    @Override // X.C170O
    public float getBottom() {
        return LIZ().bottom;
    }

    @Override // X.C170O
    public long getFlags() {
        return LIZ().flags;
    }

    @Override // X.C170O
    public float getLeft() {
        return LIZ().left;
    }

    @Override // X.C170O
    public float getRight() {
        return LIZ().right;
    }

    @Override // X.C170O
    public float getTop() {
        return LIZ().top;
    }

    @Override // X.C170O
    public int getMode() {
        return LIZ().getMode();
    }

    @Override // X.C170O
    public boolean getVisible() {
        return LIZ().isVisible();
    }

    @Override // X.C170O
    public void LJJJI(float f) {
        LIZ().left = f;
    }

    @Override // X.C170O
    public void LJJJJZ(float f) {
        LIZ().bottom = f;
    }

    @Override // X.C170O
    public void LJJL(int i) {
        LIZ().zOrder = i;
    }

    @Override // X.C170O
    public void LLF(long j) {
        LIZ().flags = j;
    }

    @Override // X.C170O
    public void LLILZIL(float f) {
        LIZ().right = f;
    }

    @Override // X.C170O
    public void LLLIL(float f) {
        LIZ().top = f;
    }

    @Override // X.C170O
    public void setMode(int i) {
        LIZ().setMode(i);
    }

    @Override // X.C170O
    public void setVisible(boolean z) {
        LIZ().setVisibility(z);
    }

    public C630680Ohj(VideoMixer.VideoMixerDescription real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }
}
