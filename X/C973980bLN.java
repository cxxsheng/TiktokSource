package X;

import androidx.lifecycle.ViewModel;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0bLN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973980bLN extends ViewModel {
    public static final /* synthetic */ int h = 0;
    public final HashMap<Integer, Long> a = new HashMap<>();
    public final HashMap<Integer, Long> b = new HashMap<>();
    public final HashMap<Integer, Long> c = new HashMap<>();
    public final HashMap<Integer, Long> d = new HashMap<>();
    public final HashMap<Integer, Long> e = new HashMap<>();
    public final HashMap<Integer, Long> f = new HashMap<>();
    public final HashMap<Integer, String> g = new HashMap<>();

    public final void Yk1(Integer num) {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        long jLongValue5;
        long jLongValue6;
        long jLongValue7;
        long jLongValue8;
        long jLongValue9;
        long jLongValue10;
        long jLongValue11;
        long jLongValue12;
        long jLongValue13;
        long jLongValue14;
        if (num != null) {
            num.intValue();
            Long l = this.a.get(num);
            long jLongValue15 = 0;
            if (l != null && l.longValue() > 0) {
                Pair[] pairArr = new Pair[9];
                pairArr[0] = TuplesKt.to("homepage_life_tab_id", num.toString());
                Long l2 = this.f.get(num);
                if (l2 != null) {
                    jLongValue = l2.longValue();
                } else {
                    jLongValue = 0;
                }
                Long l3 = this.a.get(num);
                if (l3 != null) {
                    jLongValue2 = l3.longValue();
                } else {
                    jLongValue2 = 0;
                }
                pairArr[1] = TuplesKt.to("duration", String.valueOf(jLongValue - jLongValue2));
                Long l4 = this.e.get(num);
                if (l4 != null) {
                    jLongValue3 = l4.longValue();
                } else {
                    jLongValue3 = 0;
                }
                Long l5 = this.a.get(num);
                if (l5 != null) {
                    jLongValue4 = l5.longValue();
                } else {
                    jLongValue4 = 0;
                }
                pairArr[2] = TuplesKt.to("update_time", String.valueOf(jLongValue3 - jLongValue4));
                Long l6 = this.b.get(num);
                if (l6 != null) {
                    jLongValue5 = l6.longValue();
                } else {
                    jLongValue5 = 0;
                }
                Long l7 = this.a.get(num);
                if (l7 != null) {
                    jLongValue6 = l7.longValue();
                } else {
                    jLongValue6 = 0;
                }
                pairArr[3] = TuplesKt.to("duration_pre_request_time", String.valueOf(jLongValue5 - jLongValue6));
                Long l8 = this.c.get(num);
                if (l8 != null) {
                    jLongValue7 = l8.longValue();
                } else {
                    jLongValue7 = 0;
                }
                Long l9 = this.b.get(num);
                if (l9 != null) {
                    jLongValue8 = l9.longValue();
                } else {
                    jLongValue8 = 0;
                }
                pairArr[4] = TuplesKt.to("duration_request_time", String.valueOf(jLongValue7 - jLongValue8));
                Long l10 = this.d.get(num);
                if (l10 != null) {
                    jLongValue9 = l10.longValue();
                } else {
                    jLongValue9 = 0;
                }
                pairArr[5] = TuplesKt.to("duration_dito_parse_time", String.valueOf(jLongValue9));
                Long l11 = this.e.get(num);
                if (l11 != null) {
                    jLongValue10 = l11.longValue();
                } else {
                    jLongValue10 = 0;
                }
                Long l12 = this.c.get(num);
                if (l12 != null) {
                    jLongValue11 = l12.longValue();
                } else {
                    jLongValue11 = 0;
                }
                pairArr[6] = TuplesKt.to("duration_pre_render_time", String.valueOf(jLongValue10 - jLongValue11));
                Long l13 = this.f.get(num);
                if (l13 != null) {
                    jLongValue12 = l13.longValue();
                } else {
                    jLongValue12 = 0;
                }
                Long l14 = this.e.get(num);
                if (l14 != null) {
                    jLongValue13 = l14.longValue();
                } else {
                    jLongValue13 = 0;
                }
                pairArr[7] = TuplesKt.to("duration_render_time", String.valueOf(jLongValue12 - jLongValue13));
                Long l15 = this.f.get(num);
                if (l15 != null) {
                    jLongValue14 = l15.longValue();
                } else {
                    jLongValue14 = 0;
                }
                Long l16 = this.a.get(num);
                if (l16 != null) {
                    jLongValue15 = l16.longValue();
                }
                pairArr[8] = TuplesKt.to("duration_total_time", String.valueOf(jLongValue14 - jLongValue15));
                C1002310c54.LIZJ("homepage_life_tab_click_fmp", MapsKt__MapsKt.mapOf(pairArr));
            }
        }
    }
}
