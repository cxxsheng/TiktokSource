package X;

import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.applinksdk.model.BizLineType;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12VK, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12VK {
    public static final /* synthetic */ int LJJI = 0;
    public boolean LIZ;
    public long LIZIZ;
    public long LIZJ;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public C12VM LJIIJJI;
    public C12WZ LJIIL;
    public Intent LJIILIIL;
    public Integer LJIILL;
    public Integer LJIILLIIL;
    public boolean LJIL;
    public boolean LJJ;
    public boolean LIZLLL = true;
    public String LJ = "";
    public String LJFF = "";
    public String LJI = "";
    public String LJII = "";
    public int LJIILJJIL = 1;
    public BizLineType LJIIZILJ = BizLineType.DEFAULT;
    public String LJIJ = "";
    public String LJIJI = "";
    public final int LJIJJ = 335544320;
    public boolean LJIJJLI = true;

    public final String toString() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZ());
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toJson().toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("cid", Long.valueOf(this.LIZIZ));
            jSONObject.putOpt("group_id", Long.valueOf(this.LIZJ));
            jSONObject.putOpt("is_ad", Boolean.valueOf(this.LIZLLL));
            jSONObject.putOpt("log_extra", this.LJ);
            jSONObject.putOpt("open_url", this.LJFF);
            jSONObject.putOpt(Constants.PACKAGE_NAME, this.LJI);
            jSONObject.putOpt("raw_back_url", this.LJII);
            jSONObject.putOpt("is_from_landing_page", Boolean.valueOf(this.LJIIIIZZ));
            jSONObject.putOpt("is_auto_jump", Boolean.valueOf(this.LJIIIZ));
            jSONObject.putOpt("is_blocked", Boolean.valueOf(this.LJIIJ));
            jSONObject.putOpt("in_auto_allow_list", Boolean.valueOf(this.LIZ));
            jSONObject.putOpt("app_link_type", Integer.valueOf(this.LJIILJJIL));
            jSONObject.putOpt("business_type", this.LJIILLIIL);
            jSONObject.putOpt("biz_line_type", Integer.valueOf(this.LJIIZILJ.getCode()));
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.app65.mo.AppLinkModel", "tj", "java/lang/Exception", ProfileManager.VERSION);
            C12W7.LIZIZ("AdAppData toJson", e);
            return jSONObject;
        }
    }
}
