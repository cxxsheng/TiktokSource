package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.DanmakuControlStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14SQ, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14SQ {
    public static Boolean LIZ;
    public static int LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static long LJ;
    public static long LJFF;
    public static boolean LJI;
    public static boolean LJII;

    public static void LIZ(Aweme aweme, Long l, Boolean bool) {
        if (aweme != null && l != null) {
            l.longValue();
            if (bool != null) {
                bool.booleanValue();
                if (!LJI) {
                    LJI = true;
                    InterfaceC1095140eUn interfaceC1095140eUn = new InterfaceC1095140eUn() { // from class: X.14SP
                        @Override // X.InterfaceC1095140eUn
                        public final void onStart() {
                            C14SQ.LIZIZ = 0;
                            C14SQ.LIZJ = 0;
                            C14SQ.LIZLLL = 0;
                            C14SQ.LJ = 0L;
                            C14SQ.LJFF = 0L;
                            C14SQ.LJII = true;
                        }

                        @Override // X.InterfaceC1095140eUn
                        public final HashMap<String, Object> LIZ(HashMap<String, Object> map) {
                            boolean zBooleanValue;
                            if (!C14SQ.LJII) {
                                C14SQ.LJII = true;
                            }
                            if (C14SQ.LIZIZ > 0) {
                                HashMap map2 = new HashMap();
                                map2.put("video_count", Integer.valueOf(C14SQ.LIZIZ));
                                map2.put("enable_danmaku_video_count", Integer.valueOf(C14SQ.LIZJ));
                                map2.put("show_danmaku_video_count", Integer.valueOf(C14SQ.LIZLLL));
                                map2.put("danmaku_show_count", Long.valueOf(C14SQ.LJ));
                                map2.put("danmaku_total_count", Long.valueOf(C14SQ.LJFF));
                                Boolean bool2 = C14SQ.LIZ;
                                if (bool2 != null) {
                                    zBooleanValue = bool2.booleanValue();
                                } else {
                                    zBooleanValue = false;
                                }
                                map2.put("danmaku_switch", Boolean.valueOf(zBooleanValue));
                                if (map != null) {
                                    map.putAll(map2);
                                }
                            }
                            C14SQ.LIZIZ = 0;
                            C14SQ.LIZJ = 0;
                            C14SQ.LIZLLL = 0;
                            C14SQ.LJ = 0L;
                            C14SQ.LJFF = 0L;
                            if (map == null) {
                                return new HashMap<>();
                            }
                            return map;
                        }
                    };
                    synchronized (C1095130eUm.class) {
                        List<InterfaceC1095140eUn> list = C1095130eUm.LIZ;
                        if (!((ArrayList) list).contains(interfaceC1095140eUn)) {
                            ((ArrayList) list).add(interfaceC1095140eUn);
                        }
                    }
                }
                if (!LJII) {
                    return;
                }
                Boolean bool2 = LIZ;
                if (bool2 == null) {
                    bool2 = bool;
                }
                LIZ = bool2;
                long j = 0;
                if (!Intrinsics.areEqual(bool2, bool)) {
                    LIZ = bool;
                    LIZIZ = 0;
                    LIZJ = 0;
                    LIZLLL = 0;
                    LJ = 0L;
                    LJFF = 0L;
                }
                LIZIZ++;
                DanmakuControlStruct danmakuControlStruct = aweme.danmakuControl;
                if (danmakuControlStruct != null && danmakuControlStruct.enableDanmaku) {
                    LIZJ++;
                }
                if (l.longValue() > 0) {
                    LIZLLL++;
                    LJ += l.longValue();
                }
                long j2 = LJFF;
                DanmakuControlStruct danmakuControlStruct2 = aweme.danmakuControl;
                if (danmakuControlStruct2 != null) {
                    j = danmakuControlStruct2.danmakuCnt;
                }
                LJFF = j2 + j;
            }
        }
    }
}
