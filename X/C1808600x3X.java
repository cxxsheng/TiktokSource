package X;

import O.O;
import com.GlobalProxyLancet;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0x3X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1808600x3X {
    public static final /* synthetic */ int LJIILIIL = 0;
    public final String LIZ;
    public final int LIZIZ;
    public int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;

    public final String toString() {
        return O.C("AncModel(announcementId=", this.LIZ, ", type=", Integer.valueOf(this.LIZIZ), ", frequency=", Integer.valueOf(this.LIZJ), ", title=", this.LIZLLL, ", body=", this.LJ, ", btnText=", this.LJFF, ", redirectBtnText=", this.LJI, ", redirectUrl=", this.LJII, ", expireTime=", this.LJIIIIZZ, ", protocolText=", this.LJIIIZ, ", protocolLink=", this.LJIIJ, ", btnType=", Integer.valueOf(this.LJIIJJI), ", showKind=", Integer.valueOf(this.LJIIL), ')');
    }

    public final String LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("announcement_id", this.LIZ);
        jSONObject.put("type", this.LIZIZ);
        jSONObject.put("frequency", this.LIZJ);
        jSONObject.put(MiPushMessage.KEY_TITLE, this.LIZLLL);
        jSONObject.put("body", this.LJ);
        jSONObject.put("btn_text", this.LJFF);
        jSONObject.put("redirect_btn_text", this.LJI);
        jSONObject.put("redirect_url", this.LJII);
        jSONObject.put("expire_time", this.LJIIIIZZ);
        jSONObject.put("protocol_text", this.LJIIIZ);
        jSONObject.put("protocol_link", this.LJIIJ);
        jSONObject.put("btn_interact_type", this.LJIIJJI);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jsonObj.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final int hashCode() {
        return (((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode();
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1808600x3X.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.minigame.merge.miniapp.game.announcement.bean.AncModel");
        C1808600x3X c1808600x3X = (C1808600x3X) obj;
        if (Intrinsics.areEqual(this.LIZ, c1808600x3X.LIZ) && this.LIZIZ == c1808600x3X.LIZIZ && this.LIZJ == c1808600x3X.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1808600x3X.LIZLLL) && Intrinsics.areEqual(this.LJ, c1808600x3X.LJ) && Intrinsics.areEqual(this.LJFF, c1808600x3X.LJFF) && Intrinsics.areEqual(this.LJI, c1808600x3X.LJI) && Intrinsics.areEqual(this.LJII, c1808600x3X.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1808600x3X.LJIIIIZZ)) {
            return true;
        }
        return false;
    }

    public C1808600x3X(String announcementId, String title, String body, int i, int i2, int i3, String btnText, String redirectBtnText, int i4, String redirectUrl, String expireTime, String protocolText, String protocolLink) {
        Intrinsics.checkNotNullParameter(announcementId, "announcementId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(btnText, "btnText");
        Intrinsics.checkNotNullParameter(redirectBtnText, "redirectBtnText");
        Intrinsics.checkNotNullParameter(redirectUrl, "redirectUrl");
        Intrinsics.checkNotNullParameter(expireTime, "expireTime");
        Intrinsics.checkNotNullParameter(protocolText, "protocolText");
        Intrinsics.checkNotNullParameter(protocolLink, "protocolLink");
        this.LIZ = announcementId;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = title;
        this.LJ = body;
        this.LJFF = btnText;
        this.LJI = redirectBtnText;
        this.LJII = redirectUrl;
        this.LJIIIIZZ = expireTime;
        this.LJIIIZ = protocolText;
        this.LJIIJ = protocolLink;
        this.LJIIJJI = i3;
        this.LJIIL = i4;
    }
}
