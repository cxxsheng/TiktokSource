package X;

import android.content.Context;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06lX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1744006lX {
    public final DataCenter LIZ;
    public final ArrayList<InterfaceC1744306la> LIZIZ;
    public InterfaceC1669606Yx LIZJ;
    public final C1744106lY LIZLLL;

    public final long LIZ() {
        return C1724406iN.LIZ(this.LIZ) / 1000;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.06lY] */
    public C1744006lX(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
        this.LIZIZ = new ArrayList<>();
        this.LIZLLL = new InterfaceC1716706h8() { // from class: X.06lY
            public long a = -1;

            @Override // X.InterfaceC1716706h8
            public final void LJIJ() {
            }

            @Override // X.InterfaceC1716706h8
            public final void LLIILZL() {
            }

            @Override // X.InterfaceC1716706h8
            public final void N9(boolean z) {
            }

            @Override // X.InterfaceC1716706h8
            public final void onRenderStart() {
            }

            @Override // X.InterfaceC1716706h8
            public final void LJJIJL() {
                C1744006lX c1744006lX = this.b;
                Iterator<InterfaceC1744306la> it = c1744006lX.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(c1744006lX.LIZ());
                }
            }

            @Override // X.InterfaceC1716706h8
            public final void S() {
                C1744006lX c1744006lX = this.b;
                Iterator<InterfaceC1744306la> it = c1744006lX.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().LJ(c1744006lX.LIZ());
                }
            }

            @Override // X.InterfaceC1716706h8
            public final void onPlayPause() {
                C1744006lX c1744006lX = this.b;
                Iterator<InterfaceC1744306la> it = c1744006lX.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ(c1744006lX.LIZ());
                }
            }

            @Override // X.InterfaceC1716706h8
            public final void onSeekStart() {
                C1744006lX c1744006lX = this.b;
                Iterator<InterfaceC1744306la> it = c1744006lX.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZLLL(c1744006lX.LIZ());
                }
            }

            @Override // X.InterfaceC1716706h8
            public final void LLJJIJI(EpisodeHighLight episodeHighLight) {
                Intrinsics.checkNotNullParameter(episodeHighLight, "episodeHighLight");
            }

            @Override // X.InterfaceC1716706h8
            public final void ye(float f, long j, boolean z) {
                if (z) {
                    return;
                }
                long jLIZ = this.b.LIZ();
                if (this.a != jLIZ) {
                    C1744006lX c1744006lX = this.b;
                    Iterator<InterfaceC1744306la> it = c1744006lX.LIZIZ.iterator();
                    while (it.hasNext()) {
                        it.next().LIZJ(c1744006lX.LIZ());
                    }
                }
                this.a = jLIZ;
            }
        };
    }
}
