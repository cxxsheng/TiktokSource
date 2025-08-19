package X;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0byD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C998060byD extends C991350bnO {
    public int LIZIZ;
    public boolean LIZJ;
    public C991160bn5 LIZLLL;
    public boolean LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public boolean LJIIIIZZ;
    public C998080byF LJIIIZ;
    public C998070byE LJIIJ;
    public final C998090byG LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;

    public final void LIZIZ() {
        if (this.LJIIL) {
            return;
        }
        if (this.LJFF == -1) {
            this.LJ = true;
            return;
        }
        this.LJ = false;
        if (!this.LJIILIIL) {
            LIZJ(0);
        } else if (this.LJIIIIZZ) {
            LIZJ(1);
        } else {
            this.LJII = System.currentTimeMillis();
            LIZJ(2);
        }
    }

    public static long LIZLLL(Object obj) {
        if (obj == null) {
            return 0L;
        }
        return C0G0F.LIZJ(obj.toString());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C998060byD(C1001060c33 etKit) {
        super(etKit);
        Intrinsics.checkNotNullParameter(etKit, "etKit");
        this.LJFF = -1L;
        this.LJI = -1L;
        this.LJII = -1L;
        this.LJIIJJI = new C998090byG();
    }

    public static long LIZ(Long... lArr) {
        for (Long l : lArr) {
            if (l != null) {
                return l.longValue();
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public final void LIZJ(int i) {
        Map mapEmptyMap;
        long j;
        long j2;
        if (!this.LJIIL) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C998090byG c998090byG = this.LJIIJJI;
            c998090byG.getClass();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("lynx_bullet_init_duration", String.valueOf(C998100byH.LIZ(c998090byG.LJIIJ, c998090byG.LJIIIZ)));
            linkedHashMap2.put("lynx_bullet_create_duration", String.valueOf(C998100byH.LIZ(c998090byG.LJIIJ, c998090byG.LJIIJJI)));
            linkedHashMap2.put("lynx_page_open_duration", String.valueOf(C998100byH.LIZ(c998090byG.LJIIJJI, c998090byG.LJIIIZ)));
            linkedHashMap2.put("lynx_template_download_duration", String.valueOf(C998100byH.LIZ(c998090byG.LJII, c998090byG.LJIIIIZZ)));
            linkedHashMap2.put("lynx_template_decode_duration", String.valueOf(C998100byH.LIZ(c998090byG.LJ, c998090byG.LJI)));
            linkedHashMap2.put("lynx_template_load_duration", String.valueOf(C998100byH.LIZ(c998090byG.LJFF, c998090byG.LJI)));
            linkedHashMap2.put("load_app_duration", String.valueOf(C998100byH.LIZ(c998090byG.LIZJ, c998090byG.LIZLLL)));
            long j3 = c998090byG.LIZIZ;
            long j4 = c998090byG.LIZ;
            if (j3 - j4 >= 1000) {
                j3 = j4;
            }
            linkedHashMap2.put("lynx_lepus_render_duration", String.valueOf(C998100byH.LIZ(j3, c998090byG.LJ)));
            linkedHashMap.putAll(linkedHashMap2);
            C998080byF c998080byF = this.LJIIIZ;
            if (c998080byF != null) {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put("server_duration", String.valueOf(c998080byF.LIZLLL));
                linkedHashMap3.put("network_duration", String.valueOf(c998080byF.LIZJ));
                linkedHashMap3.put("server_Latency", c998080byF.LJ);
                linkedHashMap3.put("request_duration", String.valueOf(C998100byH.LIZ(c998080byF.LIZIZ, c998080byF.LIZ)));
                mapEmptyMap = linkedHashMap3;
            } else {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            linkedHashMap.putAll(mapEmptyMap);
            this.LIZIZ = i;
            linkedHashMap.put("tti_type", String.valueOf(i));
            C998080byF c998080byF2 = this.LJIIIZ;
            if (c998080byF2 != null) {
                j = c998080byF2.LIZ;
            } else {
                j = 0;
            }
            linkedHashMap.put("pre_request_duration", String.valueOf(C998100byH.LIZ(j, this.LJIIJJI.LIZJ)));
            if (this.LIZJ) {
                long j5 = this.LJI;
                long j6 = this.LJII;
                if (j6 == -1) {
                    C991160bn5 c991160bn5 = this.LIZLLL;
                    if (c991160bn5 != null) {
                        j6 = c991160bn5.LIZ;
                    } else {
                        j6 = 0;
                    }
                }
                linkedHashMap.put("cache_fmp", String.valueOf(C998100byH.LIZ(j5, j6)));
            }
            linkedHashMap.put("use_cache", String.valueOf(this.LIZJ ? 1 : 0));
            long j7 = this.LJFF;
            C998080byF c998080byF3 = this.LJIIIZ;
            if (c998080byF3 != null) {
                j2 = c998080byF3.LIZIZ;
            } else {
                j2 = 0;
            }
            linkedHashMap.put("render_duration", String.valueOf(C998100byH.LIZ(j7, j2)));
            long j8 = this.LJFF;
            long j9 = this.LJII;
            if (j9 == -1) {
                C991160bn5 c991160bn52 = this.LIZLLL;
                if (c991160bn52 != null) {
                    j9 = c991160bn52.LIZ;
                } else {
                    j9 = 0;
                }
            }
            linkedHashMap.put("self_tti", String.valueOf(C998100byH.LIZ(j8, j9)));
            long j10 = this.LJFF;
            long j11 = this.LJII;
            if (j11 == -1) {
                C998070byE c998070byE = this.LJIIJ;
                if (c998070byE != null) {
                    j11 = c998070byE.LIZJ;
                } else {
                    j11 = 0;
                }
            }
            linkedHashMap.put("tti", String.valueOf(C998100byH.LIZ(j10, j11) + 0));
            this.LIZ.LIZ("recommend_perf_timing_monitor", linkedHashMap);
            this.LJIIL = true;
        }
    }

    public final void LJ(Map<String, Object> map) {
        Object obj;
        Map mapEmptyMap;
        Long l;
        Long l2;
        Long lValueOf;
        Map mapEmptyMap2;
        Object obj2 = null;
        if (map != null) {
            obj = map.get("extra_timing");
        } else {
            obj = null;
        }
        if (!(obj instanceof Map) || (mapEmptyMap = (Map) obj) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        C998090byG c998090byG = this.LJIIJJI;
        Long[] lArr = new Long[3];
        C998070byE c998070byE = this.LJIIJ;
        if (c998070byE != null) {
            l = c998070byE.LIZ;
        } else {
            l = null;
        }
        lArr[0] = l;
        lArr[1] = Long.valueOf(LIZLLL(mapEmptyMap.get("container_init_start")));
        lArr[2] = 0L;
        c998090byG.LJIIJJI = LIZ(lArr);
        C998090byG c998090byG2 = this.LJIIJJI;
        Long[] lArr2 = new Long[3];
        C998070byE c998070byE2 = this.LJIIJ;
        if (c998070byE2 != null) {
            l2 = c998070byE2.LIZIZ;
        } else {
            l2 = null;
        }
        lArr2[0] = l2;
        lArr2[1] = Long.valueOf(LIZLLL(mapEmptyMap.get("container_init_end")));
        lArr2[2] = 0L;
        c998090byG2.LJIIJ = LIZ(lArr2);
        C998090byG c998090byG3 = this.LJIIJJI;
        Long[] lArr3 = new Long[5];
        C998070byE c998070byE3 = this.LJIIJ;
        if (c998070byE3 != null) {
            lValueOf = Long.valueOf(c998070byE3.LIZJ);
        } else {
            lValueOf = null;
        }
        lArr3[0] = lValueOf;
        lArr3[1] = Long.valueOf(LIZLLL(mapEmptyMap.get("open_time")));
        lArr3[2] = Long.valueOf(LIZLLL(mapEmptyMap.get("containerInitTime")));
        lArr3[3] = Long.valueOf(this.LJIIJJI.LJIIJJI);
        lArr3[4] = -1L;
        c998090byG3.LJIIIZ = LIZ(lArr3);
        this.LJIIJJI.LJIIIIZZ = LIZ(Long.valueOf(LIZLLL(mapEmptyMap.get("prepare_template_start"))), 0L);
        this.LJIIJJI.LJII = LIZ(Long.valueOf(LIZLLL(mapEmptyMap.get("prepare_template_end"))), 0L);
        if (map != null) {
            obj2 = map.get("setup_timing");
        }
        if (!(obj2 instanceof Map) || (mapEmptyMap2 = (Map) obj2) == null) {
            mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
        }
        this.LJIIJJI.LJI = LIZ(Long.valueOf(LIZLLL(mapEmptyMap2.get("load_template_start"))), 0L);
        this.LJIIJJI.LJFF = LIZ(Long.valueOf(LIZLLL(mapEmptyMap2.get("load_template_end"))), 0L);
        this.LJIIJJI.LJ = LIZ(Long.valueOf(LIZLLL(mapEmptyMap2.get("decode_end"))), 0L);
        this.LJIIJJI.LIZLLL = LIZ(Long.valueOf(LIZLLL(mapEmptyMap2.get("load_app_start"))), 0L);
        this.LJIIJJI.LIZJ = LIZ(Long.valueOf(LIZLLL(mapEmptyMap2.get("load_app_end"))), 0L);
        this.LJIIJJI.LIZIZ = LIZ(Long.valueOf(LIZLLL(mapEmptyMap2.get("draw_end"))), 0L);
        this.LJIIJJI.LIZ = LIZ(Long.valueOf(LIZLLL(mapEmptyMap2.get("ui_operation_flush_end"))), 0L);
    }
}
