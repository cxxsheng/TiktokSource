package X;

import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.controller.plugin.performanceevent.DspPerformanceLoggerService;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.SongListPlaylist;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistWrapper;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.1Al2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2192731Al2 extends AbstractC2194381Anh implements IMusicQueueListener {
    public InterfaceC2191971Ajo c;

    public C2192731Al2() {
        this(0);
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
    }

    @Override // X.AbstractC2194381Anh
    public void LJIJI() {
        C2194441Ann c2194441AnnLJII;
        super.LJIJI();
        IMusicPlayerServiceProvider iMusicPlayerServiceProvider = (IMusicPlayerServiceProvider) C2199881AwZ.LIZ(Reflection.getOrCreateKotlinClass(IMusicPlayerServiceProvider.class));
        if (iMusicPlayerServiceProvider != null && (c2194441AnnLJII = iMusicPlayerServiceProvider.LJII()) != null) {
            ServiceCenter serviceCenter = ServiceCenter.LIZ;
            String str = this.a;
            this.c = c2194441AnnLJII;
            serviceCenter.LIZIZ(str, InterfaceC2191971Ajo.class, c2194441AnnLJII);
        }
        ServiceCenter.LIZ.LIZIZ(this.a, InterfaceC2193031AlW.class, new DspPerformanceLoggerService());
        addMusicQueueListener(this);
        LJJIJIIJI(true);
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlayModeChanged(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
    }

    public /* synthetic */ C2192731Al2(int i) {
        this("sub");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2192731Al2(String nameSpace) {
        super(nameSpace);
        Intrinsics.checkNotNullParameter(nameSpace, "nameSpace");
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlaylistChanged(InterfaceC2195061Aon interfaceC2195061Aon) {
        DspPlaylist dspPlaylist;
        InterfaceC2194801AoN interfaceC2194801AoNLJIILLIIL;
        if ((interfaceC2195061Aon instanceof DspPlaylist) && (dspPlaylist = (DspPlaylist) interfaceC2195061Aon) != null && (interfaceC2194801AoNLJIILLIIL = LJIILLIIL()) != null) {
            interfaceC2194801AoNLJIILLIIL.LJJIZ(dspPlaylist.LJIIIZ());
        }
        if (interfaceC2195061Aon instanceof SongListPlaylist) {
            List<MusicPlaylistWrapper> list = MusicPlaylistDetailDataSource.LIZ;
            MusicPlaylistDetailDataSource.LIZ(((SongListPlaylist) interfaceC2195061Aon).LJIILIIL);
        } else {
            List<MusicPlaylistWrapper> list2 = MusicPlaylistDetailDataSource.LIZ;
            MusicPlaylistDetailDataSource.LIZIZ();
        }
    }
}
