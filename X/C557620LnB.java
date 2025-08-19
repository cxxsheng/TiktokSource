package X;

import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LnB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C557620LnB {
    public static final Map<String, Boolean> LJIIJJI = new LinkedHashMap();
    public Long LIZ;
    public Long LIZIZ;
    public Long LIZLLL;
    public Long LJ;
    public boolean LJFF;
    public Long LJIIIIZZ;
    public Long LJIIIZ;
    public Long LJIIJ;
    public Long LIZJ = 0L;
    public int LJI = 2;
    public boolean LJII = true;

    public final void LIZ(final int i, final String conversationId, final String str) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        ImTask.callInBackground("LoadMobReporter_report", new Callable() { // from class: X.0LnA
            @Override // java.util.concurrent.Callable
            public final Object call() {
                boolean z;
                Long l;
                Long l2;
                Long l3;
                C557620LnB c557620LnB = this.a;
                Map<String, Boolean> map = C557620LnB.LJIIJJI;
                if (((LinkedHashMap) map).get(conversationId) == null) {
                    z = true;
                } else {
                    z = false;
                }
                c557620LnB.LJII = z;
                if (this.a.LJII) {
                    map.put(conversationId, Boolean.FALSE);
                }
                InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                C557620LnB c557620LnB2 = this.a;
                int i2 = i;
                String str2 = str;
                C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                c1849320y7D.LJIL(c557620LnB2.LJFF ? 1 : 0, "url_preload");
                c1849320y7D.LJIL(i2, "result");
                c1849320y7D.LJIL(1 ^ (c557620LnB2.LJII ? 1 : 0), "first_enter");
                c1849320y7D.LJIL(c557620LnB2.LJI, "img_preload");
                if (!c557620LnB2.LJFF && c557620LnB2.LIZLLL != null && (l3 = c557620LnB2.LJ) != null) {
                    Intrinsics.checkNotNull(l3);
                    long jLongValue = l3.longValue();
                    Long l4 = c557620LnB2.LIZLLL;
                    Intrinsics.checkNotNull(l4);
                    c1849320y7D.LJIJJLI(jLongValue - l4.longValue(), "url_fetch_duration");
                } else {
                    c1849320y7D.LJIL(0, "url_fetch_duration");
                }
                if (c557620LnB2.LIZ != null && (l2 = c557620LnB2.LIZIZ) != null) {
                    Intrinsics.checkNotNull(l2);
                    long jLongValue2 = l2.longValue();
                    Long l5 = c557620LnB2.LIZ;
                    Intrinsics.checkNotNull(l5);
                    c1849320y7D.LJIJJLI(jLongValue2 - l5.longValue(), "img_duration");
                }
                if (c557620LnB2.LJIIIIZZ != null && (l = c557620LnB2.LJIIIZ) != null) {
                    Intrinsics.checkNotNull(l);
                    long jLongValue3 = l.longValue();
                    Long l6 = c557620LnB2.LJIIIIZZ;
                    Intrinsics.checkNotNull(l6);
                    c1849320y7D.LJIJJLI(jLongValue3 - l6.longValue(), "img_parse_duration");
                }
                Long l7 = c557620LnB2.LIZIZ;
                if (l7 != null && c557620LnB2.LJIIJ != null) {
                    Intrinsics.checkNotNull(l7);
                    long jLongValue4 = l7.longValue();
                    Long l8 = c557620LnB2.LJIIJ;
                    Intrinsics.checkNotNull(l8);
                    c1849320y7D.LJIJJLI(jLongValue4 - l8.longValue(), "img_set_duration");
                }
                if (i2 == 0) {
                    Long l9 = c557620LnB2.LIZIZ;
                    if (l9 != null && c557620LnB2.LIZJ != null) {
                        Intrinsics.checkNotNull(l9);
                        long jLongValue5 = l9.longValue();
                        Long l10 = c557620LnB2.LIZJ;
                        Intrinsics.checkNotNull(l10);
                        c1849320y7D.LJIJJLI(jLongValue5 - l10.longValue(), "duration");
                    }
                } else if (str2 != null) {
                    c1849320y7D.LJJIFFI("error_code", str2);
                }
                C1866710yZG.LJFF("im_chat_wallpaper_load", c1849320y7D.builder());
                return Unit.INSTANCE;
            }
        });
    }
}
