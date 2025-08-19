package X;

import com.bytedance.android.livesdkapi.depend.message.MidiSkinDressInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PjR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC657220PjR implements InterfaceC657240PjT {
    public InterfaceC661600PqV LIZJ;
    public InterfaceC661320Pq3 LIZLLL;
    public InterfaceC656350Pi2 LJ;
    public C657210PjQ LJFF;
    public MidiSkinDressInfo LJI;
    public long LJII;
    public C657230PjS LJIIIZ;
    public final float LIZ = C1621630sBy.LIZJ(72.0f);
    public final float LIZIZ = C1621630sBy.LJJI();
    public final int LJIIIIZZ = C668970Q5s.LJJIJIIJI();

    public void LJFF() {
    }

    public void LJ() {
        this.LJ = null;
        this.LIZLLL = null;
    }

    public void LJI(long j) {
        this.LJII = j;
    }

    public void LJII(MidiSkinDressInfo midiSkinDressInfo) {
        this.LJI = midiSkinDressInfo;
    }

    public void LIZLLL(InterfaceC656350Pi2 model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LJ = model;
    }

    public final boolean LIZJ(C656340Pi1 scoreInfo) {
        Intrinsics.checkNotNullParameter(scoreInfo, "scoreInfo");
        float f = scoreInfo.LIZ;
        if (f > 0.0f) {
            float f2 = scoreInfo.LIZIZ;
            if (f2 > 0.0f && Math.abs(f - f2) <= this.LJIIIIZZ) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void LIZIZ(C656340Pi1 scoreInfo, Long l, boolean z) {
        Intrinsics.checkNotNullParameter(scoreInfo, "scoreInfo");
        if (l != null) {
            this.LJII = l.longValue();
        }
    }
}
