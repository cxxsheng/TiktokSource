package Y;

import X.C0PMN;
import X.C0PMO;
import X.C1442730nXQ;
import X.C1635610sYW;
import X.C20867316eS;
import X.C20899316jc;
import X.C20899416jd;
import X.C20926516o0;
import X.InterfaceC20928216oH;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class AObjectS0S1301300_43 implements Function1 {
    public final int $t;
    public int i4;
    public long j5;
    public long j6;
    public long j7;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS0S1301300_43 aObjectS0S1301300_43, Object obj) throws JSONException {
        PkAnchorLauncher pkAnchorLauncher = (PkAnchorLauncher) aObjectS0S1301300_43.l1;
        int i = aObjectS0S1301300_43.i4;
        long j = aObjectS0S1301300_43.j5;
        long j2 = aObjectS0S1301300_43.j6;
        long j3 = aObjectS0S1301300_43.j7;
        String str = aObjectS0S1301300_43.s0;
        JSONObject jSONObject = (JSONObject) aObjectS0S1301300_43.l2;
        InterfaceC20928216oH interfaceC20928216oH = (InterfaceC20928216oH) aObjectS0S1301300_43.l3;
        C20899316jc c20899316jcLJIJI = pkAnchorLauncher.LJIJI();
        if (c20899316jcLJIJI != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("duration=");
            sb.append(j);
            c20899316jcLJIJI.LJ("linkmic/battle/open/", new C20899416jd(0, 0, 0, 0, null, 0, i, null, null, StringBuilderCache.release(sb), null, 3007), C20867316eS.LIZ(j2));
        }
        C20926516o0 c20926516o0LJIJ = pkAnchorLauncher.LJIJ();
        if (c20926516o0LJIJ != null) {
            Intrinsics.checkNotNull(str);
            c20926516o0LJIJ.LJI(j3, str, jSONObject, C20867316eS.LIZ(j2), pkAnchorLauncher.LIZ.invoke().intValue(), null);
        }
        C0PMO c0pmo = new C0PMO();
        c0pmo.LIZ = 1;
        if (interfaceC20928216oH != null) {
            interfaceC20928216oH.LIZ(c0pmo);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS0S1301300_43 aObjectS0S1301300_43, Object obj) throws JSONException {
        PkAnchorLauncher pkAnchorLauncher = (PkAnchorLauncher) aObjectS0S1301300_43.l1;
        int i = aObjectS0S1301300_43.i4;
        long j = aObjectS0S1301300_43.j5;
        long j2 = aObjectS0S1301300_43.j6;
        long j3 = aObjectS0S1301300_43.j7;
        String str = aObjectS0S1301300_43.s0;
        JSONObject jSONObject = (JSONObject) aObjectS0S1301300_43.l2;
        InterfaceC20928216oH interfaceC20928216oH = (InterfaceC20928216oH) aObjectS0S1301300_43.l3;
        Throwable th = (Throwable) obj;
        C20899316jc c20899316jcLJIJI = pkAnchorLauncher.LJIJI();
        if (c20899316jcLJIJI != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("duration=");
            sb.append(j);
            c20899316jcLJIJI.LIZJ("linkmic/battle/open/", new C20899416jd(0, 0, 0, 0, null, 0, i, null, null, StringBuilderCache.release(sb), null, 3007), th, C20867316eS.LIZ(j2));
        }
        C1635610sYW.LIZ(th);
        C20926516o0 c20926516o0LJIJ = pkAnchorLauncher.LJIJ();
        if (c20926516o0LJIJ != null) {
            Intrinsics.checkNotNull(str);
            c20926516o0LJIJ.LJI(j3, str, jSONObject, C20867316eS.LIZ(j2), pkAnchorLauncher.LIZ.invoke().intValue(), th);
        }
        C1442730nXQ.LIZLLL(th);
        if (interfaceC20928216oH != null) {
            interfaceC20928216oH.onFailed(th);
        }
        return Unit.INSTANCE;
    }

    public AObjectS0S1301300_43(PkAnchorLauncher pkAnchorLauncher, int i, long j, long j2, long j3, String str, JSONObject jSONObject, C0PMN c0pmn, int i2) {
        this.$t = i2;
        this.l1 = pkAnchorLauncher;
        this.i4 = i;
        this.j5 = j;
        this.j6 = j2;
        this.j7 = j3;
        this.s0 = str;
        this.l2 = jSONObject;
        this.l3 = c0pmn;
    }
}
