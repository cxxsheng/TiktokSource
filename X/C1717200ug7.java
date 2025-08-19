package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.model.Range;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.ComponentInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ug7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717200ug7 {
    public static final float LIZJ;
    public static final float LIZLLL;
    public static final float LJ;
    public static final float LJFF;

    @SerializedName("range")
    public Range LIZ;

    @SerializedName("component_info")
    public byte[] LIZIZ;

    public final Range LIZIZ() {
        return this.LIZ;
    }

    static {
        AhaUtil.Companion.getClass();
        LIZJ = C1865690yXc.LIZ(12.0f);
        LIZLLL = C1865690yXc.LIZ(20.0f);
        LJ = C1865690yXc.LIZ(4.0f);
        LJFF = C1865690yXc.LIZ(4.0f);
    }

    public final ComponentInfo LIZ() {
        byte[] bArr = this.LIZIZ;
        if (bArr != null) {
            try {
                return ComponentInfo.ADAPTER.decode(bArr);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.v.ric7", "gcom2i", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                return null;
            }
        }
        return null;
    }

    public final void LIZLLL(Range range) {
        this.LIZ = range;
    }

    public C1717200ug7(ComponentInfo componentInfo) {
        Intrinsics.checkNotNullParameter(componentInfo, "componentInfo");
        this.LIZIZ = ComponentInfo.ADAPTER.encode(componentInfo);
    }

    public static C838250Wnk LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        float f = LIZJ;
        String strLIZ = C0FEA.LIZ(R.string.__res_0x7f114b14);
        Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
        Integer numValueOf2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGInput));
        float f2 = LIZLLL;
        float f3 = LJ;
        float f4 = LJFF;
        return new C838250Wnk(context, f, strLIZ, numValueOf, numValueOf2, f2, f3, f4, f4);
    }
}
