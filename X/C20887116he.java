package X;

import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.16he, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20887116he {
    public static final C1757930vjo LJII = new C1757930vjo();
    public static final ReadOnlyProperty<Object, Boolean> LJIIIIZZ;
    public final InterfaceC20901816k1 LIZ;
    public final int LIZIZ = C1621630sBy.LJIL();
    public final boolean LIZJ = PadConfigUtils.LIZ();
    public int LIZLLL;
    public long LJ;
    public boolean LJFF;
    public long LJI;

    static {
        C0Q60 c0q60 = new C0Q60("revlink_audience_report_illegal_pk_layout", Boolean.TRUE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)), false);
        LJIIIIZZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, C1757930vjo.LIZ[0]);
    }

    public C20887116he(InterfaceC20901816k1 interfaceC20901816k1) {
        this.LIZ = interfaceC20901816k1;
    }

    public final void LIZ(String str, JSONObject jSONObject) {
        C20877916gA c20877916gAG1;
        int i = 0;
        if (str != null && str.length() != 0 && jSONObject != null) {
            int iOptInt = jSONObject.optInt(MicroConstants.Key.VERSION);
            if (iOptInt != 2 && iOptInt != 6) {
                return;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("grids");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                this.LIZLLL = 0;
                this.LJ = 0L;
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sei grids empty, cnt=");
            sb.append(this.LIZLLL);
            C21223317um.LIZLLL("ttlive_revlink_sei", StringBuilderCache.release(sb));
            if (!this.LJFF && C20867316eS.LIZ(this.LJ) > ImSdkSlowDbOpCostLimitSettings.DEFAULT && this.LIZLLL > 3) {
                InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
                if (interfaceC20901816k1 != null && (c20877916gAG1 = interfaceC20901816k1.G1()) != null) {
                    if (iOptInt == 2) {
                        i = 1;
                    } else if (iOptInt == 6) {
                        i = 7;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    C20881316gi.LIZLLL(jSONObject2, "sei_string", str);
                    C20877916gA.LJIIZILJ(c20877916gAG1, "sei_grids_empty", jSONObject2, i, 0, null, 56);
                    C20899316jc c20899316jcLJIILIIL = c20877916gAG1.LJIILIIL();
                    if (c20899316jcLJIILIIL != null) {
                        C20899316jc.LJI(c20899316jcLJIILIIL, "sei_grids_empty", 0, null, i, 0, null, null, null, 246);
                    }
                }
                this.LJFF = true;
            }
            if (this.LIZLLL == 0) {
                this.LJ = System.currentTimeMillis();
            }
            this.LIZLLL++;
        }
    }
}
