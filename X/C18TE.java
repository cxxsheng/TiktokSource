package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18TE, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18TE {
    public final String LIZ;
    public Integer LIZIZ;
    public Integer LIZJ;
    public String LIZLLL;
    public String LJ;
    public Integer LJFF;
    public Integer LJI;
    public Integer LJII;
    public Integer LJIIIIZZ;
    public Integer LJIIIZ;
    public Integer LJIIJ;
    public Boolean LJIIJJI;
    public final C19818112Zc LJIIL;

    public final void LIZ() {
        Integer numValueOf;
        if (this.LIZ != null) {
            try {
                numValueOf = Integer.valueOf(new JSONObject(this.LIZ).optInt("rit"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.adp8", "sen", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (numValueOf == null) {
                numValueOf = this.LIZIZ;
                if (numValueOf != null) {
                }
            }
            numValueOf.intValue();
            this.LJIIL.LIZJ(numValueOf, "ad_rit");
        } else {
            numValueOf = this.LIZIZ;
            if (numValueOf != null) {
                numValueOf.intValue();
                this.LJIIL.LIZJ(numValueOf, "ad_rit");
            }
        }
        Integer num = this.LIZJ;
        if (num != null) {
            this.LJIIL.LIZJ(Integer.valueOf(num.intValue()), "pricing_type");
        }
        String str = this.LIZLLL;
        if (str != null) {
            this.LJIIL.LIZJ(str, "business_type");
        }
        String str2 = this.LJ;
        if (str2 != null) {
            this.LJIIL.LIZJ(str2, Scene.SCENE_SERVICE);
        }
        Integer num2 = this.LJFF;
        if (num2 != null) {
            this.LJIIL.LIZJ(Integer.valueOf(num2.intValue()), "feed_fetch_count");
        }
        Integer num3 = this.LJI;
        if (num3 != null) {
            this.LJIIL.LIZJ(Integer.valueOf(num3.intValue()), "video_type");
        }
        Integer num4 = this.LJII;
        if (num4 != null) {
            this.LJIIL.LIZJ(Integer.valueOf(num4.intValue()), "strategy_type");
        }
        Integer num5 = this.LJIIIIZZ;
        if (num5 != null) {
            this.LJIIL.LIZJ(Integer.valueOf(num5.intValue()), "pull_type");
        }
        Integer num6 = this.LJIIIZ;
        if (num6 != null) {
            this.LJIIL.LIZJ(Integer.valueOf(num6.intValue()), "original_system_origin");
        }
        Integer num7 = this.LJIIJ;
        if (num7 != null) {
            this.LJIIL.LIZJ(Integer.valueOf(num7.intValue()), "ad_source_type");
        }
        Boolean bool = this.LJIIJJI;
        if (bool != null) {
            this.LJIIL.LIZJ(Boolean.valueOf(bool.booleanValue()), "is_candidate_ad");
        }
        this.LJIIL.LJIIIZ();
    }

    public C18TE(String tag, String label, String str, String str2, String str3) {
        String str4 = str;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        this.LIZ = str2;
        this.LJIIL = C1570220qr3.LIZ(tag, label, str4 == null ? "0" : str4, str2, str3, true);
    }
}
