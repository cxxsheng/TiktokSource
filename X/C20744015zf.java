package X;

import com.ss.android.ugc.aweme.poi.model.PoiStruct;

/* renamed from: X.15zf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20744015zf {
    public final int LIZ;
    public final PoiStruct LIZIZ;
    public final int LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public String LJI;

    public C20744015zf(int i, PoiStruct poiStruct, int i2) {
        this.LIZ = i;
        this.LIZIZ = poiStruct;
        this.LIZJ = i2;
    }

    public C20744015zf(int i, String str, int i2) {
        this.LIZ = i;
        PoiStruct poiStruct = new PoiStruct();
        poiStruct.poiId = str;
        this.LIZIZ = poiStruct;
        this.LIZJ = i2;
    }
}
