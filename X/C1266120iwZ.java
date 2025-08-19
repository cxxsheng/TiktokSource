package X;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONArray;

/* renamed from: X.0iwZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1266120iwZ extends C1266070iwU {
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;

    @Override // X.C1266070iwU
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pollSecond=");
        sb.append(this.LJII);
        sb.append("\nwaterLineMB=");
        sb.append(this.LJIIIIZZ);
        sb.append("\ncollectSizeMB=");
        sb.append(this.LJIIIZ);
        sb.append("\nneedDumpMemInfo=");
        sb.append(this.LJIIL);
        sb.append("\ndebug=");
        sb.append(this.LJIILIIL);
        sb.append("\nmonitorSize=");
        sb.append(this.LJIIJ);
        sb.append("\nmonitorType=");
        sb.append(this.LJIIJJI);
        sb.append("\n");
        return StringBuilderCache.release(sb);
    }

    public C1266120iwZ(JSONArray jSONArray) {
        super(21, 35, 1);
        if (C1264610iu8.LIZIZ()) {
            this.LJIIJJI = 0;
            this.LJIIIIZZ = 30;
            this.LJIIIZ = 150;
            this.LJII = 1;
            this.LJIIL = false;
            this.LJIIJ = 2;
            this.LJIILIIL = true;
            return;
        }
        int iOptInt = jSONArray.optInt(0);
        this.LJII = iOptInt;
        this.LJIIIIZZ = jSONArray.optInt(1);
        this.LJIIIZ = jSONArray.optInt(2);
        this.LJIIL = jSONArray.optBoolean(3);
        this.LJIIJ = jSONArray.optInt(5);
        this.LJIIJJI = jSONArray.optInt(6);
        this.LJII = Math.max(4, iOptInt);
    }
}
