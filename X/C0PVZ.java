package X;

import com.bytedance.android.livesdk.message.model.MusicPanel;
import java.util.List;

/* renamed from: X.0PVZ, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class C0PVZ {
    public final String LIZ;

    public final String toString() {
        return String.valueOf(this.LIZ);
    }

    public final MusicPanel LIZIZ() {
        if (this instanceof C0PW9) {
            return ((C0PW9) this).LIZIZ;
        }
        return null;
    }

    public final C0PV8 LIZJ() {
        if (this instanceof C0PWA) {
            return ((C0PWA) this).LIZJ;
        }
        return null;
    }

    public final List<C652880PcR> LIZ() {
        if (this instanceof C0PWA) {
            return ((C0PWA) this).LIZLLL.LIZJ;
        }
        if (this instanceof C0PWB) {
            return ((C0PWB) this).LIZJ.LIZJ;
        }
        return null;
    }

    public C0PVZ(String str) {
        this.LIZ = str;
    }
}
