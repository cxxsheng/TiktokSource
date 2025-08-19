package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FCy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307291FCy {
    public int LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIL;
    public String LIZ = "";
    public long LIZIZ = -1;
    public long LIZJ = -1;
    public long LIZLLL = -1;
    public long LJ = -1;
    public long LJFF = -1;
    public String LJIIJ = "";
    public boolean LJIIJJI = true;

    public final void LIZIZ() {
        this.LIZ = "";
        this.LIZIZ = -1L;
        this.LIZLLL = -1L;
        this.LJFF = -1L;
        this.LJ = -1L;
        this.LJI = 0;
        this.LJII = 0;
        this.LJIIIIZZ = false;
        this.LJIIIZ = false;
        this.LJIIJ = "";
        this.LJIIJJI = true;
        this.LJIIL = false;
    }

    public final boolean LIZJ() {
        if (!this.LJIIJJI || this.LJIIJ.length() <= 0 || this.LIZIZ <= 0) {
            return false;
        }
        return true;
    }

    public final Map<String, String> LIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", this.LIZ);
        linkedHashMap.put("query_count", String.valueOf(this.LJI));
        linkedHashMap.put("show_count", String.valueOf(this.LJII));
        linkedHashMap.put("hit_cache", String.valueOf(this.LJIIIIZZ));
        linkedHashMap.put("hit_detect_cache", String.valueOf(this.LJIIIZ));
        linkedHashMap.put("sticker_id", this.LJIIJ);
        linkedHashMap.put("resource_id", this.LJIIJ);
        linkedHashMap.put("need_scan", String.valueOf(this.LJIIL));
        if (Intrinsics.areEqual(this.LIZ, "pic")) {
            linkedHashMap.put("query_material_duration", String.valueOf(this.LIZLLL - this.LIZIZ));
            if (this.LJIIL) {
                linkedHashMap.put("first_show_duration", String.valueOf(this.LJFF - this.LIZIZ));
                linkedHashMap.put("total_first_show_duration", String.valueOf(this.LJFF - this.LIZJ));
            }
            linkedHashMap.put("total_query_duration", String.valueOf(this.LIZLLL - this.LIZJ));
            linkedHashMap.put("total_show_duration", String.valueOf(this.LJ - this.LIZJ));
        }
        linkedHashMap.put("show_duration", String.valueOf(this.LJ - this.LIZIZ));
        return linkedHashMap;
    }
}
