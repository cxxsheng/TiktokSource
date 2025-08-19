package X;

import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.music.control.IMusicControlNode;
import com.bytedance.android.live.ktv.common.music.control.KtvMusicControlManager;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Abj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C270240Abj implements InterfaceC270610AcK {
    public final /* synthetic */ BaseOrderSongViewModel LIZ;
    public final /* synthetic */ C652340PbZ LIZIZ;
    public final /* synthetic */ MusicPanel LIZJ;
    public final /* synthetic */ Context LIZLLL;

    @Override // X.InterfaceC270610AcK
    public final void onSuccess() {
        String str;
        boolean z;
        boolean z2;
        String str2;
        BaseOrderSongViewModel baseOrderSongViewModel = this.LIZ;
        C270770Aca c270770Aca = baseOrderSongViewModel.u;
        String strLJIJJ = null;
        if (c270770Aca != null) {
            str = c270770Aca.LIZ;
        } else {
            str = null;
        }
        baseOrderSongViewModel.z = str;
        MusicPanel musicPanel = this.LIZIZ.LIZ;
        Iterator it = ((ArrayList) baseOrderSongViewModel.v).iterator();
        while (true) {
            z = true;
            if (it.hasNext()) {
                if (((MusicPanel) it.next()).getMusic().LJIILIIL() == musicPanel.getMusic().LJIILIIL()) {
                    z2 = true;
                    break;
                }
            } else {
                z2 = false;
                break;
            }
        }
        Iterator it2 = ((ArrayList) this.LIZ.w).iterator();
        while (true) {
            if (it2.hasNext()) {
                if (((MusicPanel) it2.next()).getMusic().LJIILIIL() == musicPanel.getMusic().LJIILIIL()) {
                    break;
                }
            } else {
                z = z2;
                break;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addSong ;; isSameMusic: ");
        sb.append(z);
        sb.append(", songId: ");
        sb.append(musicPanel.getMusic().LJIILIIL());
        sb.append(", title: ");
        KtvMusic music = musicPanel.getMusic();
        if (music != null) {
            strLJIJJ = music.LJIJJ();
        }
        sb.append(strLJIJJ);
        ALogger.i("BaseOrderSongViewModel", StringBuilderCache.release(sb));
        if (z) {
            C0PRG c0prg = C0PRG.LIZIZ;
            MusicPanel musicPanel2 = this.LIZJ;
            c0prg.getClass();
            C0PRG.LJJIII(musicPanel2, C0PRG.LJIIIIZZ);
            return;
        }
        if (!this.LIZ.hD0()) {
            return;
        }
        ((ArrayList) this.LIZ.v).add(musicPanel);
        this.LIZ.x = new WeakReference<>(this.LIZLLL);
        C652340PbZ c652340PbZ = this.LIZIZ;
        Context context = this.LIZLLL;
        BaseOrderSongViewModel baseOrderSongViewModel2 = this.LIZ;
        C270770Aca c270770Aca2 = baseOrderSongViewModel2.u;
        if (c270770Aca2 == null || (str2 = c270770Aca2.LIZ) == null) {
            str2 = "bottom";
        }
        C652340PbZ.LJ(c652340PbZ, context, str2, baseOrderSongViewModel2.bl1(c652340PbZ.LIZ), false, 20);
        C649390PSk.LJI(this.LIZJ, "permission_go");
        Lazy<KtvMusicControlManager> lazy = KtvMusicControlManager.LIZLLL;
        KtvMusicControlManager ktvMusicControlManagerLIZ = C270280Abn.LIZ();
        C652340PbZ node = this.LIZIZ;
        BaseOrderSongViewModel.KSongNodeProcessCallback kSongNodeProcessCallback = this.LIZ.K;
        ktvMusicControlManagerLIZ.getClass();
        Intrinsics.checkNotNullParameter(node, "node");
        if (kSongNodeProcessCallback != null) {
            ktvMusicControlManagerLIZ.LJI(node, kSongNodeProcessCallback);
        }
        ktvMusicControlManagerLIZ.LIZIZ.LIZIZ(node);
        Function1<? super IMusicControlNode, Unit> function1 = ktvMusicControlManagerLIZ.LIZJ;
        if (function1 != null) {
            function1.invoke(node);
        }
    }

    @Override // X.InterfaceC270610AcK
    public final void onFailed(Exception exc) {
        Long lValueOf;
        String strLJIJJ;
        InterfaceC1616790s4A interfaceC1616790s4A;
        MusicPanel musicPanel;
        KtvMusic music;
        MusicPanel musicPanel2;
        KtvMusic music2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addSong ;; onFailed, songId: ");
        C652340PbZ c652340PbZ = this.LIZIZ;
        if (c652340PbZ != null && (musicPanel2 = c652340PbZ.LIZ) != null && (music2 = musicPanel2.getMusic()) != null) {
            lValueOf = Long.valueOf(music2.LJIILIIL());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", title: ");
        C652340PbZ c652340PbZ2 = this.LIZIZ;
        if (c652340PbZ2 != null && (musicPanel = c652340PbZ2.LIZ) != null && (music = musicPanel.getMusic()) != null) {
            strLJIJJ = music.LJIJJ();
        } else {
            strLJIJJ = null;
        }
        sb.append(strLJIJJ);
        ALogger.i("BaseOrderSongViewModel", StringBuilderCache.release(sb));
        MusicPanel musicPanel3 = this.LIZIZ.LIZ;
        C0PRG.LIZIZ.LIZLLL(musicPanel3, "choose_check_permission_fail", null);
        musicPanel3.setState(1);
        this.LIZ.Jw();
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c650040PUxLIZ.e.LIZ(c650040PUxLIZ, C650040PUx.p[3])) != null) {
            interfaceC1616790s4A.LIZ(new C270330Abs(this.LIZIZ.LIZ));
        }
        this.LIZ.z = null;
    }

    public C270240Abj(BaseOrderSongViewModel baseOrderSongViewModel, C652340PbZ c652340PbZ, MusicPanel musicPanel, Context context) {
        this.LIZ = baseOrderSongViewModel;
        this.LIZIZ = c652340PbZ;
        this.LIZJ = musicPanel;
        this.LIZLLL = context;
    }
}
