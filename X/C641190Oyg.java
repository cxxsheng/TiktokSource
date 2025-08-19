package X;

import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.bytertc.engine.live.MixedStreamVideoType;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0Oyg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C641190Oyg {
    public JSONObject LIZ;
    public final Boolean LIZIZ;
    public final C641810Ozg LIZJ;
    public final C641880Ozn LIZLLL;
    public final C641810Ozg LJ;
    public final C641880Ozn LJFF;
    public ArrayList<C641740OzZ> LJI;
    public String LJII;
    public String LJIIIIZZ;
    public MixedStreamVideoType LJIIIZ;
    public Boolean LJIIJ;
    public int LJIIJJI;

    public C641190Oyg() {
        Boolean bool = Boolean.FALSE;
        this.LIZIZ = bool;
        this.LIZJ = new C641810Ozg(0, 0, 0);
        this.LIZLLL = new C641880Ozn();
        this.LJ = new C641810Ozg(0, 0, 0);
        this.LJFF = new C641880Ozn();
        this.LJI = new ArrayList<>();
        this.LJII = "";
        this.LJIIIIZZ = "";
        this.LJIIIZ = MixedStreamVideoType.MIXED_STREAM_VIDEO_TYPE_3RD;
        this.LJIIJ = bool;
        this.LJIIJJI = LivePhotoEditExperiments.DEFAULT;
    }

    public final void LIZ(List<C641740OzZ> list) {
        ArrayList<C641740OzZ> arrayList = this.LJI;
        if (arrayList == null) {
            this.LJI = new ArrayList<>();
        } else {
            arrayList.clear();
        }
        int i = 0;
        while (true) {
            ArrayList arrayList2 = (ArrayList) list;
            if (i < arrayList2.size()) {
                C641740OzZ c641740OzZ = (C641740OzZ) arrayList2.get(i);
                C641740OzZ c641740OzZ2 = new C641740OzZ();
                c641740OzZ2.LIZIZ = c641740OzZ.LIZIZ;
                c641740OzZ2.LIZIZ(c641740OzZ.LJIILIIL, c641740OzZ.LJIILJJIL, c641740OzZ.LJIILL);
                this.LJI.add(c641740OzZ2);
                i++;
            } else {
                return;
            }
        }
    }
}
