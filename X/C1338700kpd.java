package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailActivityDataProxy;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kpd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1338700kpd extends AbstractC1336480km3 {
    public final void LJ(String str) {
        Bundle bundle = this.LIZ;
        MusicDetailActivityDataProxy.Companion.getClass();
        bundle.putString(MusicDetailActivityDataProxy.intentKeys[6], str);
    }

    public final void LJIIZILJ(String str) {
        Bundle bundle = this.LIZ;
        MusicDetailActivityDataProxy.Companion.getClass();
        bundle.putString(MusicDetailActivityDataProxy.intentKeys[7], str);
    }

    public /* synthetic */ C1338700kpd(String str) {
        this(str, new Bundle());
    }

    public final void LIZ(String str) {
        if (str != null) {
            Bundle bundle = this.LIZ;
            MusicDetailActivityDataProxy.Companion.getClass();
            bundle.putString(MusicDetailActivityDataProxy.intentKeys[2], str);
        }
    }

    public final void LIZIZ(int i) {
        Bundle bundle = this.LIZ;
        MusicDetailActivityDataProxy.Companion.getClass();
        bundle.putInt(MusicDetailActivityDataProxy.intentKeys[31], i);
    }

    public final void LIZJ(Music music) {
        if (music != null) {
            Bundle bundle = this.LIZ;
            MusicDetailActivityDataProxy.Companion.getClass();
            bundle.putSerializable(MusicDetailActivityDataProxy.intentKeys[12], music);
        }
    }

    public final void LIZLLL(String str) {
        if (str != null) {
            Bundle bundle = this.LIZ;
            MusicDetailActivityDataProxy.Companion.getClass();
            bundle.putString(MusicDetailActivityDataProxy.intentKeys[43], str);
        }
    }

    public final void LJFF(Long l) {
        if (l != null) {
            Bundle bundle = this.LIZ;
            MusicDetailActivityDataProxy.Companion.getClass();
            bundle.putLong(MusicDetailActivityDataProxy.intentKeys[9], l.longValue());
        }
    }

    public final void LJI(String str) {
        if (str != null) {
            Bundle bundle = this.LIZ;
            MusicDetailActivityDataProxy.Companion.getClass();
            bundle.putString(MusicDetailActivityDataProxy.intentKeys[15], str);
        }
    }

    public final void LJII(String str) {
        if (str != null) {
            Bundle bundle = this.LIZ;
            MusicDetailActivityDataProxy.Companion.getClass();
            bundle.putString(MusicDetailActivityDataProxy.intentKeys[34], str);
        }
    }

    public final void LJIIIIZZ(boolean z) {
        Bundle bundle = this.LIZ;
        MusicDetailActivityDataProxy.Companion.getClass();
        bundle.putBoolean(MusicDetailActivityDataProxy.intentKeys[23], z);
    }

    public final void LJIIIZ(MusicModel musicModel) {
        Bundle bundle = this.LIZ;
        MusicDetailActivityDataProxy.Companion.getClass();
        bundle.putSerializable(MusicDetailActivityDataProxy.intentKeys[10], musicModel);
    }

    public final void LJIIJ(String str) {
        if (str != null) {
            Bundle bundle = this.LIZ;
            MusicDetailActivityDataProxy.Companion.getClass();
            bundle.putString(MusicDetailActivityDataProxy.intentKeys[5], str);
        }
    }

    public final void LJIIJJI(String str) {
        if (str != null) {
            Bundle bundle = this.LIZ;
            MusicDetailActivityDataProxy.Companion.getClass();
            bundle.putString(MusicDetailActivityDataProxy.intentKeys[13], str);
        }
    }

    public final void LJIIL(String str) {
        if (str != null) {
            Bundle bundle = this.LIZ;
            MusicDetailActivityDataProxy.Companion.getClass();
            bundle.putString(MusicDetailActivityDataProxy.intentKeys[0], str);
        }
    }

    public final void LJIILIIL(String str) {
        if (str != null) {
            Bundle bundle = this.LIZ;
            MusicDetailActivityDataProxy.Companion.getClass();
            bundle.putString(MusicDetailActivityDataProxy.intentKeys[8], str);
        }
    }

    public final void LJIILJJIL(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Bundle bundle = this.LIZ;
        MusicDetailActivityDataProxy.Companion.getClass();
        bundle.putString(MusicDetailActivityDataProxy.intentKeys[22], value);
    }

    public final void LJIILL(String str) {
        if (str != null) {
            Bundle bundle = this.LIZ;
            MusicDetailActivityDataProxy.Companion.getClass();
            bundle.putString(MusicDetailActivityDataProxy.intentKeys[3], str);
        }
    }

    public final void LJIILLIIL(String str) {
        if (str != null) {
            Bundle bundle = this.LIZ;
            MusicDetailActivityDataProxy.Companion.getClass();
            bundle.putString(MusicDetailActivityDataProxy.intentKeys[16], str);
        }
    }

    public final void LJIJ(String str) {
        if (str != null) {
            Bundle bundle = this.LIZ;
            MusicDetailActivityDataProxy.Companion.getClass();
            bundle.putString(MusicDetailActivityDataProxy.intentKeys[35], str);
        }
    }

    public final void LJIJI(boolean z) {
        Bundle bundle = this.LIZ;
        MusicDetailActivityDataProxy.Companion.getClass();
        bundle.putBoolean(MusicDetailActivityDataProxy.intentKeys[11], z);
    }

    public final void LJIJJ(List list) {
        Serializable serializable;
        if (list != null) {
            Bundle bundle = this.LIZ;
            MusicDetailActivityDataProxy.Companion.getClass();
            String str = MusicDetailActivityDataProxy.intentKeys[30];
            if (list instanceof Serializable) {
                serializable = (Serializable) list;
            } else {
                serializable = null;
            }
            bundle.putSerializable(str, serializable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1338700kpd(String fromWhereDoc, Bundle bundle) {
        super(bundle, fromWhereDoc);
        Intrinsics.checkNotNullParameter(fromWhereDoc, "fromWhereDoc");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }
}
