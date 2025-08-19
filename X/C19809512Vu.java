package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12Vu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19809512Vu {
    public final C12W4 LIZ = new C12W4();

    public final C12W4 LIZ() throws JSONException {
        if (TextUtils.isEmpty(this.LIZ.LIZ)) {
            this.LIZ.LIZ = "umeng";
        }
        C12W4 c12w4 = this.LIZ;
        if (c12w4.LJII == null) {
            c12w4.LJII = new JSONObject();
        }
        try {
            C12W4 c12w42 = this.LIZ;
            if (c12w42.LJIIJ) {
                c12w42.LJIIJJI = c12w42.LIZJ;
                c12w42.LJIIL = new JSONObject();
                C12W4 c12w43 = this.LIZ;
                if (c12w43.LIZLLL) {
                    JSONObject jSONObject = c12w43.LJIIL;
                    Intrinsics.checkNotNull(jSONObject);
                    jSONObject.put("ad_extra_data", String.valueOf(this.LIZ.LJII));
                } else {
                    JSONObject jSONObject2 = c12w43.LJII;
                    Intrinsics.checkNotNull(jSONObject2);
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONObject jSONObject3 = this.LIZ.LJIIL;
                        Intrinsics.checkNotNull(jSONObject3);
                        JSONObject jSONObject4 = this.LIZ.LJII;
                        Intrinsics.checkNotNull(jSONObject4);
                        jSONObject3.put(next, jSONObject4.get(next));
                    }
                }
                JSONObject jSONObject5 = this.LIZ.LJIIL;
                Intrinsics.checkNotNull(jSONObject5);
                jSONObject5.put("category", this.LIZ.LIZ);
                JSONObject jSONObject6 = this.LIZ.LJIIL;
                Intrinsics.checkNotNull(jSONObject6);
                jSONObject6.put("tag", this.LIZ.LIZIZ);
                JSONObject jSONObject7 = this.LIZ.LJIIL;
                Intrinsics.checkNotNull(jSONObject7);
                jSONObject7.put("value", this.LIZ.LJ);
                JSONObject jSONObject8 = this.LIZ.LJIIL;
                Intrinsics.checkNotNull(jSONObject8);
                this.LIZ.getClass();
                jSONObject8.put("ext_value", 0L);
                if (!TextUtils.isEmpty(this.LIZ.LJIIIZ)) {
                    JSONObject jSONObject9 = this.LIZ.LJIIL;
                    Intrinsics.checkNotNull(jSONObject9);
                    jSONObject9.put("refer", this.LIZ.LJIIIZ);
                }
                this.LIZ.getClass();
                C12W4 c12w44 = this.LIZ;
                if (c12w44.LIZLLL) {
                    JSONObject jSONObject10 = c12w44.LJIIL;
                    Intrinsics.checkNotNull(jSONObject10);
                    if (!jSONObject10.has("log_extra") && !TextUtils.isEmpty(this.LIZ.LJI)) {
                        JSONObject jSONObject11 = this.LIZ.LJIIL;
                        Intrinsics.checkNotNull(jSONObject11);
                        jSONObject11.put("log_extra", this.LIZ.LJI);
                    }
                    JSONObject jSONObject12 = this.LIZ.LJIIL;
                    Intrinsics.checkNotNull(jSONObject12);
                    jSONObject12.put("is_ad_event", ProfileManager.VERSION);
                }
            } else {
                JSONObject jSONObject13 = new JSONObject();
                C12W4 c12w45 = this.LIZ;
                if (c12w45.LIZLLL) {
                    jSONObject13.put("ad_extra_data", String.valueOf(c12w45.LJII));
                    if (!jSONObject13.has("log_extra") && !TextUtils.isEmpty(this.LIZ.LJI)) {
                        jSONObject13.put("log_extra", this.LIZ.LJI);
                    }
                    jSONObject13.put("is_ad_event", ProfileManager.VERSION);
                } else {
                    jSONObject13.put(MiPushMessage.KEY_EXTRA, c12w45.LJII);
                }
                String str = this.LIZ.LJIIIZ;
                if (str != null && str.length() != 0) {
                    jSONObject13.putOpt("refer", this.LIZ.LJIIIZ);
                }
                this.LIZ.getClass();
                this.LIZ.LJIILIIL = jSONObject13;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.app65.mo.AppLinkEventModel$Builder", "bu", "java/lang/Exception", ProfileManager.VERSION);
            C12W7.LIZIZ("DownloadEventModel build", e);
        }
        return this.LIZ;
    }
}
