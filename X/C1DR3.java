package X;

import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.tools.music.MusicServiceImpl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DR3, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DR3 {
    public final /* synthetic */ MusicServiceImpl LIZ;
    public final /* synthetic */ C1DR8 LIZIZ;

    public final C1DR3 LIZ(List list) {
        this.LIZ.LIZIZ.LJIJJLI().LIZIZ(this.LIZIZ);
        this.LIZ.LIZIZ.LJIJJLI().LIZ(list);
        return this;
    }

    public final C1DR3 LIZIZ(final C0SGZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LIZIZ.LJIJJLI().LIZIZ(this.LIZIZ);
        this.LIZ.LIZIZ.LJIJJLI().LIZJ(new C1DRA() { // from class: X.1DR7
            @Override // X.C1DRA
            public final void LIZ(MusicBuzModel musicBuzModel, boolean z) {
                if (musicBuzModel != null) {
                    listener.LIZ(C1DWK.LIZ(musicBuzModel), z);
                }
            }
        });
        return this;
    }

    public C1DR3(MusicServiceImpl musicServiceImpl, C1DR8 c1dr8) {
        this.LIZ = musicServiceImpl;
        this.LIZIZ = c1dr8;
    }
}
