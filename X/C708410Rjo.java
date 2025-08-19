package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.services.upload.IPhotoPreDownloadMusic;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.choosemedia.music.AlbumPreMusicComponent;
import java.lang.ref.WeakReference;
import java.util.List;

/* renamed from: X.0Rjo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708410Rjo {
    public final C708160RjP LIZ;
    public final WeakReference<Activity> LIZIZ;
    public final InterfaceC708570Rk4 LIZJ;
    public final InterfaceC708530Rk0 LIZLLL;
    public final List<String> LJ;
    public final String LJFF;
    public final String LJI;
    public C0GU1 LJII;
    public String LJIIIIZZ;
    public final MusicModel LJIIIZ;
    public final String LJIIJ;
    public String LJIIJJI;
    public MusicModel LJIIL;
    public boolean LJIILIIL;
    public IPhotoPreDownloadMusic LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public AlbumPreMusicComponent LJIJ;
    public String LJIJI;
    public int LJIJJ;

    public C708410Rjo() {
        throw null;
    }

    public C708410Rjo(C708160RjP c708160RjP, WeakReference weakReference, InterfaceC708570Rk4 interfaceC708570Rk4, InterfaceC708530Rk0 interfaceC708530Rk0, List list, String str, String str2, String str3, MusicModel musicModel, String str4, int i) {
        weakReference = (i & 2) != 0 ? null : weakReference;
        interfaceC708570Rk4 = (i & 4) != 0 ? null : interfaceC708570Rk4;
        interfaceC708530Rk0 = (i & 8) != 0 ? null : interfaceC708530Rk0;
        list = (i & 16) != 0 ? null : list;
        str = (i & 32) != 0 ? null : str;
        str2 = (i & 64) != 0 ? null : str2;
        str3 = (i & 256) != 0 ? null : str3;
        musicModel = (i & 512) != 0 ? null : musicModel;
        str4 = (i & 1024) != 0 ? null : str4;
        this.LIZ = c708160RjP;
        this.LIZIZ = weakReference;
        this.LIZJ = interfaceC708570Rk4;
        this.LIZLLL = interfaceC708530Rk0;
        this.LJ = list;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = null;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = musicModel;
        this.LJIIJ = str4;
        this.LJIILIIL = true;
    }
}
