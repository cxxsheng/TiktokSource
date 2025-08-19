package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15rd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20694215rd extends XBaseParamModel {
    public static final /* synthetic */ int LJIILLIIL = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final int LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final String LJIILIIL;
    public final JSONObject LJIILJJIL;
    public final String LJIILL;

    public final JSONObject LIZ() throws JSONException {
        try {
            JSONObject jSONObjectPutOpt = new JSONObject().putOpt("platform", this.LIZ).putOpt("type", this.LIZIZ).putOpt(MiPushMessage.KEY_TITLE, this.LIZJ).putOpt("desc", this.LIZLLL).putOpt("url", this.LJ).putOpt("innerUrl", this.LJFF).putOpt("image", this.LJI).putOpt("imagePath", this.LJII).putOpt("qrcode", Integer.valueOf(this.LJIIIIZZ)).putOpt("shareEntriesForBidList", this.LJIIIZ).putOpt("shareItems", this.LJIIJ).putOpt("hideContacts", Integer.valueOf(this.LJIIJJI)).putOpt("hideShareItems", Integer.valueOf(this.LJIIL)).putOpt("shareChannels", this.LJIILIIL).putOpt("logArgs", this.LJIILJJIL).putOpt("activityScene", this.LJIILL);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPutOpt, "{\n            JSONObject… activityScene)\n        }");
            return jSONObjectPutOpt;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.br.xb.ShareParamsModel", "tj", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public C20694215rd(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, String str9, String str10, int i2, int i3, String str11, JSONObject jSONObject, String str12) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = i;
        this.LJIIIZ = str9;
        this.LJIIJ = str10;
        this.LJIIJJI = i2;
        this.LJIIL = i3;
        this.LJIILIIL = str11;
        this.LJIILJJIL = jSONObject;
        this.LJIILL = str12;
    }
}
