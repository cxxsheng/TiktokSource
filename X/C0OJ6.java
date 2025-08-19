package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* renamed from: X.0OJ6, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OJ6 implements QModel {
    public final MutableLiveData<C0OJ7> a = new MutableLiveData<>();
    public final MutableLiveData b = new MutableLiveData(null);
    public C0OAU c;
    public InterfaceC624230OTq d;
    public Function3<? super String, ? super String, ? super BtmModel, Unit> e;
    public C622090OLk f;
    public Pair<Boolean, Boolean> g;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 12;
    }

    public final C0OJ7 LJ() {
        return this.a.getValue();
    }

    public C0OJ6() {
        Boolean bool = Boolean.FALSE;
        this.g = new Pair<>(bool, bool);
    }

    public final List<ECRitTag> LIZ() {
        Map<String, List<ECRitTag>> map;
        List<ECRitTag> list;
        C0OJ7 value = this.a.getValue();
        if (value == null || (map = value.LIZ) == null || (list = map.get("live_room_good_list_header")) == null) {
            return new ArrayList();
        }
        return list;
    }

    public final List<ECRitTag> LIZJ() {
        Map<String, List<ECRitTag>> map;
        List<ECRitTag> list;
        C0OJ7 value = this.a.getValue();
        if (value == null || (map = value.LIZ) == null || (list = map.get("live_room_good_list_header_before")) == null) {
            return new ArrayList();
        }
        return list;
    }

    public final boolean LJI() {
        C0OJ7 value = this.a.getValue();
        if (value != null && value.LJ == null && value != null && value.LIZLLL == null && value != null && value.LIZJ != null) {
            return true;
        }
        return false;
    }

    public final String LJII() {
        C0OJ7 value = this.a.getValue();
        if (value != null) {
            if (value.LJ != null) {
                return "shop";
            }
            if (value != null && value.LIZLLL != null) {
                return "window";
            }
            return "";
        }
        return "";
    }

    public final List<C0OJO> LIZIZ() {
        Map<String, C0OJP> map;
        C0OJP c0ojp;
        List<C0OJO> list;
        C0OJ7 value = this.a.getValue();
        if (value == null || (map = value.LIZIZ) == null || (c0ojp = map.get("live_room_good_list_header")) == null || (list = c0ojp.LIZ) == null) {
            return new ArrayList();
        }
        return list;
    }

    public final List<C0OJO> LIZLLL() {
        Map<String, C0OJP> map;
        C0OJP c0ojp;
        List<C0OJO> list;
        C0OJ7 value = this.a.getValue();
        if (value == null || (map = value.LIZIZ) == null || (c0ojp = map.get("live_room_good_list_header_before")) == null || (list = c0ojp.LIZ) == null) {
            return new ArrayList();
        }
        return list;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0OJ9 LJFF() {
        /*
            r11 = this;
            androidx.lifecycle.MutableLiveData<X.0OJ7> r0 = r11.a
            java.lang.Object r5 = r0.getValue()
            X.0OJ7 r5 = (X.C0OJ7) r5
            X.0OJ9 r4 = new X.0OJ9
            r4.<init>()
            java.lang.String r6 = ""
            r3 = 0
            if (r5 == 0) goto L22
            X.0OJ8 r0 = r5.LJ
            if (r0 == 0) goto L1a
            java.lang.String r0 = r0.LIZ
            if (r0 != 0) goto L23
        L1a:
            X.0OJB r0 = r5.LIZLLL
            if (r0 == 0) goto L22
            java.lang.String r0 = r0.LIZ
            if (r0 != 0) goto L23
        L22:
            r0 = r6
        L23:
            r4.LIZ = r0
            if (r5 == 0) goto Lc0
            X.0OJB r0 = r5.LIZLLL
            if (r0 == 0) goto Lc0
            java.lang.String r0 = r0.LIZJ
        L2d:
            r4.LIZIZ = r0
            r10 = 1
            r8 = 0
            if (r5 == 0) goto Lbd
            X.0OJ8 r0 = r5.LJ
            if (r0 == 0) goto L9f
            long r0 = r0.LJFF
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
            long r1 = r7.longValue()
            int r0 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r0 <= 0) goto L9d
            r0 = 1
        L47:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L9f
        L51:
            long r0 = r7.longValue()
        L55:
            float r2 = (float) r0
            r4.LIZJ = r2
            if (r5 == 0) goto L9b
            X.0OJ8 r0 = r5.LJ
            if (r0 == 0) goto L9b
            java.util.List<com.bytedance.android.ec.model.response.ECRitTag> r0 = r0.LIZJ
        L60:
            r4.LIZLLL = r0
            if (r5 == 0) goto L74
            X.0OJ8 r0 = r5.LJ
            if (r0 == 0) goto L6c
            java.lang.String r0 = r0.LIZIZ
            if (r0 != 0) goto L99
        L6c:
            X.0OJB r0 = r5.LIZLLL
            if (r0 == 0) goto L74
            java.lang.String r0 = r0.LIZIZ
            if (r0 != 0) goto L99
        L74:
            r4.LJ = r6
            if (r5 == 0) goto L97
            X.0OJ8 r0 = r5.LJ
            if (r0 == 0) goto L97
            java.util.List<java.lang.Integer> r0 = r0.LJ
        L7e:
            r4.LJFF = r0
            if (r5 == 0) goto L95
            X.0OJ8 r0 = r5.LJ
            if (r0 == 0) goto L95
            X.0OJA r0 = r0.LJII
        L88:
            r4.LJI = r0
            if (r5 == 0) goto L92
            X.0OJ8 r0 = r5.LJ
            if (r0 == 0) goto L92
            java.util.Map<java.lang.String, java.lang.String> r3 = r0.LJIIIZ
        L92:
            r4.LJII = r3
            return r4
        L95:
            r0 = r3
            goto L88
        L97:
            r0 = r3
            goto L7e
        L99:
            r6 = r0
            goto L74
        L9b:
            r0 = r3
            goto L60
        L9d:
            r0 = 0
            goto L47
        L9f:
            X.0OJB r0 = r5.LIZLLL
            if (r0 == 0) goto Lbd
            long r0 = r0.LIZLLL
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
            long r1 = r7.longValue()
            int r0 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r0 > 0) goto Lb2
            r10 = 0
        Lb2:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r10)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lbd
            goto L51
        Lbd:
            r0 = 14
            goto L55
        Lc0:
            r0 = r3
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0OJ6.LJFF():X.0OJ9");
    }
}
