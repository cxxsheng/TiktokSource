package X;

import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import org.json.JSONObject;

/* renamed from: X.0qyY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574870qyY {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;

    public final void LIZ(LokiComponentContextHolder lokiComponentContextHolder) {
        C1574750qyM c1574750qyMLJFF;
        int i = this.LJIIJ + 1;
        this.LJIIJ = i;
        if (this.LIZIZ == 0) {
            this.LIZIZ = this.LIZ;
        }
        if (i >= this.LIZIZ && (c1574750qyMLJFF = lokiComponentContextHolder.LJ.LJFF()) != null) {
            c1574750qyMLJFF.LIZIZ(new AbstractC1574710qyI<JSONObject>() { // from class: X.0qyk
                public final JSONObject LIZ = null;

                @Override // X.AbstractC1574710qyI
                public final JSONObject LIZ() {
                    return this.LIZ;
                }
            });
        }
    }
}
