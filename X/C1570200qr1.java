package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qr1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1570200qr1 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public Integer LIZLLL;
    public List<String> LJ;
    public Integer LJFF;
    public String LJI;
    public Integer LJII;
    public Integer LJIIIIZZ;
    public String LJIIIZ;
    public Long LJIIJ;
    public Long LJIIJJI;
    public Integer LJIIL;
    public final C19818112Zc LJIILIIL;

    public final void LIZIZ() {
        Integer numValueOf;
        List listFilterNotNull;
        List listFilterNotNull2;
        String str = this.LIZJ;
        if (str != null) {
            this.LJIILIIL.LIZLLL(str, "refer");
        }
        String str2 = this.LIZIZ;
        if (str2 != null) {
            this.LJIILIIL.LIZLLL(str2, "session_id");
        }
        if (this.LIZ != null) {
            try {
                numValueOf = Integer.valueOf(new JSONObject(this.LIZ).optInt("rit"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.log.adt10", "sen", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (numValueOf == null) {
                numValueOf = this.LIZLLL;
                if (numValueOf != null) {
                }
            }
            numValueOf.intValue();
            this.LJIILIIL.LIZJ(numValueOf, "ad_rit");
        } else {
            numValueOf = this.LIZLLL;
            if (numValueOf != null) {
                numValueOf.intValue();
                this.LJIILIIL.LIZJ(numValueOf, "ad_rit");
            }
        }
        List<String> list = this.LJ;
        if (list != null && (listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(list)) != null) {
            this.LJIILIIL.LIZJ(CollectionsKt___CollectionsKt.joinToString$default(listFilterNotNull2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), "refers");
        }
        List<String> list2 = this.LJ;
        if (list2 != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list2)) != null) {
            this.LJIILIIL.LIZJ(Integer.valueOf(listFilterNotNull.size()), "refers_cnt");
        }
        Integer num = this.LJFF;
        if (num != null) {
            this.LJIILIIL.LIZJ(Integer.valueOf(num.intValue()), "pricing_type");
        }
        String str3 = this.LJI;
        if (str3 != null) {
            this.LJIILIIL.LIZJ(str3, Scene.SCENE_SERVICE);
        }
        Integer num2 = this.LJII;
        if (num2 != null) {
            this.LJIILIIL.LIZJ(Integer.valueOf(num2.intValue()), "result");
        }
        Integer num3 = this.LJIIIIZZ;
        if (num3 != null) {
            this.LJIILIIL.LIZJ(String.valueOf(num3.intValue()), "err_code");
        }
        String str4 = this.LJIIIZ;
        if (str4 != null) {
            this.LJIILIIL.LIZJ(str4, MiPushCommandMessage.KEY_REASON);
        }
        Long l = this.LJIIJ;
        if (l != null) {
            this.LJIILIIL.LIZJ(Long.valueOf(l.longValue()), "duration");
        }
        Long l2 = this.LJIIJJI;
        if (l2 != null) {
            this.LJIILIIL.LIZJ(Long.valueOf(l2.longValue()), "show_gap");
        }
        Integer num4 = this.LJIIL;
        if (num4 != null) {
            this.LJIILIIL.LIZJ(Integer.valueOf(num4.intValue()), "feed_fetch_count");
        }
        this.LJIILIIL.LJIIIZ();
    }

    public final void LIZ(Object obj, String str) {
        this.LJIILIIL.LIZJ(obj, str);
    }

    public C1570200qr1(String tag, String label, String str, String str2, String str3, String str4, String str5) {
        String str6 = str;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        this.LIZ = str2;
        this.LIZIZ = str4;
        this.LIZJ = str5;
        this.LJIILIIL = C1570220qr3.LIZ(tag, label, str6 == null ? "0" : str6, str2, str3, false);
    }
}
