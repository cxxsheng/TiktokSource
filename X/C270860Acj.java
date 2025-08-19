package X;

import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Acj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C270860Acj {
    public String LIZ;
    public String LIZIZ;
    public Map<String, String> LIZJ;
    public final C261220A5l LIZLLL;
    public int LJ;
    public final List<MusicPanel> LJFF;
    public final List<Object> LJI;
    public boolean LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public boolean LJIIL;
    public ArrayList<C270860Acj> LJIILIIL;
    public C270860Acj LJIILJJIL;

    public C270860Acj() {
        this(0, 0, 65535);
    }

    public final boolean LIZ() {
        if (this.LJIILIIL == null || !(!r0.isEmpty())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C270860Acj(int i, int i2, int i3) {
        String name;
        C261220A5l titleFont;
        ArrayList musicList;
        ArrayList businessDataList;
        boolean z;
        if ((i3 & 1) != 0) {
            name = "";
        } else {
            name = null;
        }
        String description = (i3 & 2) == 0 ? null : "";
        if ((i3 & 16) != 0) {
            titleFont = new Object() { // from class: X.0A5l
            };
        } else {
            titleFont = null;
        }
        if ((i3 & 128) != 0) {
            musicList = new ArrayList();
        } else {
            musicList = null;
        }
        if ((i3 & 256) != 0) {
            businessDataList = new ArrayList();
        } else {
            businessDataList = null;
        }
        i = (i3 & 1024) != 0 ? FirstLevelTab.Unknown.getValue() : i;
        if ((i3 & 2048) != 0) {
            z = true;
        } else {
            z = false;
        }
        i2 = (i3 & 16384) != 0 ? 0 : i2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(titleFont, "titleFont");
        Intrinsics.checkNotNullParameter(musicList, "musicList");
        Intrinsics.checkNotNullParameter(businessDataList, "businessDataList");
        this.LIZ = name;
        this.LIZIZ = description;
        this.LIZJ = null;
        this.LIZLLL = titleFont;
        this.LJ = 0;
        this.LJFF = musicList;
        this.LJI = businessDataList;
        this.LJII = false;
        this.LJIIIIZZ = i;
        this.LJIIIZ = z;
        this.LJIIJ = 0;
        this.LJIIJJI = i2;
        this.LJIIL = false;
    }
}
