package X;

import com.ss.android.ugc.aweme.music.uipack.panel.cut.MusicTrimPanelView;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* renamed from: X.1DPQ, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DPQ implements InterfaceC1655306Tk {
    public final /* synthetic */ MusicTrimPanelView LIZ;
    public final /* synthetic */ String LIZIZ;

    @Override // X.InterfaceC1655306Tk
    public final void LIZ() {
        this.LIZ.f11393O.LIZ(this.LIZIZ);
        MusicTrimPanelView musicTrimPanelView = this.LIZ;
        Function3<? super Boolean, ? super Long, ? super Boolean, Unit> function3 = musicTrimPanelView.S;
        if (function3 != null) {
            Boolean bool = Boolean.FALSE;
            function3.invoke(bool, Long.valueOf(musicTrimPanelView.k), bool);
        }
    }

    public C1DPQ(MusicTrimPanelView musicTrimPanelView, String str) {
        this.LIZ = musicTrimPanelView;
        this.LIZIZ = str;
    }
}
