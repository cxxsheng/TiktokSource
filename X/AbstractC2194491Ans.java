package X;

import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController;
import com.ss.android.ugc.aweme.musiclist.PlaybackStatus;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider;
import com.ss.android.ugc.aweme.player.MusicPlayerServiceProvider;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ans, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2194491Ans implements IMusicListPlayerController {
    public C1337660knx a;
    public PlaybackStatus b = PlaybackStatus.STOPPED;
    public InterfaceC2195491ApU c = null;
    public InterfaceC2188361Adz d;

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public void LJIIL() {
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public void LJIIZILJ() {
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public void LJIJI() {
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public void LJIJJLI() {
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public void play() {
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final PlaybackStatus LJIILL() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public void LJJ() {
        String nameSpace = getNameSpace();
        if (nameSpace != null) {
            ServiceCenter.LIZ.getClass();
            InterfaceC2192231AkE interfaceC2192231AkE = (InterfaceC2192231AkE) ServiceCenter.LIZLLL(InterfaceC2192231AkE.class, nameSpace);
            if (interfaceC2192231AkE != null) {
                interfaceC2192231AkE.onHide();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public void LJIJJ(InterfaceC2188361Adz interfaceC2188361Adz) {
        this.d = interfaceC2188361Adz;
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void LJJIIZI(InterfaceC2195491ApU interfaceC2195491ApU) {
        this.c = interfaceC2195491ApU;
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public void LJIIJJI(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public final void LJJIII(PlaybackStatus value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.b = value;
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public void LJIL(PlayMode playMode, boolean z) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
    }

    public final InterfaceC2192231AkE LJJIJ(boolean z, PageContext pageContext) {
        String str;
        String str2;
        HashMap<String, String> map;
        String str3;
        String str4;
        String str5;
        IMusicPlayerServiceProvider iMusicPlayerServiceProviderLJIIZILJ = MusicPlayerServiceProvider.LJIIZILJ();
        HashMap<String, String> map2 = new HashMap<>();
        C1337660knx c1337660knx = this.a;
        if (c1337660knx != null) {
            str = c1337660knx.LIZIZ;
        } else {
            str = null;
        }
        String strLIZ = C746110T8k.LIZ(str);
        String str6 = "";
        if (strLIZ == null) {
            strLIZ = "";
        }
        map2.put("page", strLIZ);
        C1337660knx c1337660knx2 = this.a;
        if (c1337660knx2 == null || (str2 = c1337660knx2.LIZJ) == null) {
            str2 = "";
        }
        map2.put("queue_name", str2);
        C1337660knx c1337660knx3 = this.a;
        if (c1337660knx3 != null && (str5 = c1337660knx3.LIZLLL) != null) {
            str6 = str5;
        }
        map2.put("enter_from", str6);
        C1337660knx c1337660knx4 = this.a;
        if (c1337660knx4 != null && (str4 = c1337660knx4.LJ) != null) {
            map2.put("enter_method", str4);
        }
        C1337660knx c1337660knx5 = this.a;
        if (c1337660knx5 != null && (str3 = c1337660knx5.LJFF) != null) {
            map2.put("previous_page", str3);
        }
        C1337660knx c1337660knx6 = this.a;
        if (c1337660knx6 != null && (map = c1337660knx6.LJI) != null) {
            map2.putAll(map);
        }
        return iMusicPlayerServiceProviderLJIIZILJ.LJI(map2, z, pageContext);
    }

    @Override // com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController
    public void LJJIIZ(Music music, HashMap<String, String> map, Function1<? super C2194581Ao1, Unit> function1) {
        Intrinsics.checkNotNullParameter(music, "music");
    }
}
