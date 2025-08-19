package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.playerkit.model.MediaError;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12lj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19893212lj {
    public static boolean LIZ;
    public static String LIZIZ;
    public static boolean LIZJ;
    public static String LIZLLL;
    public static boolean LJ;
    public static String LJFF;

    static {
        new C19893212lj();
    }

    @JvmStatic
    public static final JSONObject LIZIZ(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", str);
        return jSONObject;
    }

    @JvmStatic
    public static final void LJI(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        LIZJ(112);
        String strLIZLLL = LIZLLL(label);
        if (strLIZLLL != null) {
            LIZ = true;
            LIZIZ = strLIZLLL;
            C1289380jY5.LJIIL("video_play", "click");
        }
    }

    @JvmStatic
    public static final void LJII(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        LIZJ(112);
        String strLIZLLL = LIZLLL(label);
        if (strLIZLLL != null) {
            LIZJ = true;
            LIZLLL = strLIZLLL;
            C1289380jY5.LJIIL("video_play", "slide");
        }
    }

    @JvmStatic
    public static final JSONObject LIZ(MediaError mediaError) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (StringUtilsKt.isNonNullOrEmpty(mediaError.sourceId)) {
            jSONObject.put("source_id", mediaError.sourceId);
        }
        boolean z = true;
        if (1 != mediaError.codecType) {
            z = false;
        }
        jSONObject.put("h265", z);
        jSONObject.put("error_code", mediaError.errorCode);
        jSONObject.put("error_extra", mediaError.errorExtra);
        if (StringUtilsKt.isNonNullOrEmpty(mediaError.playUrl)) {
            jSONObject.put("play_url", mediaError.playUrl);
        }
        return jSONObject;
    }

    @JvmStatic
    public static final void LIZJ(int i) {
        String str = "unknown";
        if (LIZ) {
            LIZ = false;
            String str2 = LIZIZ;
            if (str2 == null) {
                str2 = "unknown";
            }
            C1289380jY5.LIZIZ(i, "video_play", "click", LIZIZ(str2));
        }
        if (LIZJ) {
            LIZJ = false;
            String str3 = LIZLLL;
            if (str3 != null) {
                str = str3;
            }
            C1289380jY5.LIZIZ(i, "video_play", "slide", LIZIZ(str));
        }
    }

    @JvmStatic
    public static final void LJFF(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        if (LIZ && LIZJ) {
            LIZJ(113);
        }
        boolean z = LIZ;
        if (z || LIZJ) {
            String str = "unknown";
            if (z) {
                LIZ = false;
                String str2 = LIZIZ;
                if (str2 != null) {
                    str = str2;
                }
                C1289380jY5.LJI("video_play", "click", LIZIZ(str));
                return;
            }
            if (!LIZJ) {
                return;
            }
            LIZJ = false;
            String str3 = LIZLLL;
            if (str3 != null) {
                str = str3;
            }
            C1289380jY5.LJI("video_play", "slide", LIZIZ(str));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0060 A[PHI: r1
      0x0060: PHI (r1v7 java.lang.String) = 
      (r1v0 java.lang.String)
      (r1v1 java.lang.String)
      (r1v2 java.lang.String)
      (r1v3 java.lang.String)
      (r1v4 java.lang.String)
      (r1v5 java.lang.String)
      (r1v6 java.lang.String)
      (r1v8 java.lang.String)
     binds: [B:30:0x005d, B:27:0x0054, B:24:0x004b, B:21:0x0042, B:18:0x0039, B:15:0x0030, B:12:0x0027, B:9:0x001e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZLLL(java.lang.String r3) {
        /*
            X.0jY4 r0 = X.C1289380jY5.LIZIZ
            java.lang.Object r0 = r0.LIZ()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2 = 0
            if (r0 != 0) goto L10
            return r2
        L10:
            int r0 = r3.hashCode()
            switch(r0) {
                case -1842036323: goto L57;
                case -1731750228: goto L4e;
                case -1271119582: goto L45;
                case -562830579: goto L3c;
                case 809483594: goto L33;
                case 998835423: goto L2a;
                case 1425879700: goto L21;
                case 1691937916: goto L18;
                default: goto L17;
            }
        L17:
            return r2
        L18:
            java.lang.String r1 = "homepage_hot"
            boolean r0 = r3.equals(r1)
            if (r0 != 0) goto L60
            return r2
        L21:
            java.lang.String r1 = "search_result"
            boolean r0 = r3.equals(r1)
            if (r0 != 0) goto L60
            return r2
        L2a:
            java.lang.String r1 = "general_search"
            boolean r0 = r3.equals(r1)
            if (r0 != 0) goto L60
            return r2
        L33:
            java.lang.String r1 = "others_homepage"
            boolean r0 = r3.equals(r1)
            if (r0 != 0) goto L60
            return r2
        L3c:
            java.lang.String r1 = "personal_homepage"
            boolean r0 = r3.equals(r1)
            if (r0 != 0) goto L60
            return r2
        L45:
            java.lang.String r1 = "homepage_follow"
            boolean r0 = r3.equals(r1)
            if (r0 != 0) goto L60
            return r2
        L4e:
            java.lang.String r1 = "single_song"
            boolean r0 = r3.equals(r1)
            if (r0 != 0) goto L60
            return r2
        L57:
            java.lang.String r1 = "homepage_fresh"
            boolean r0 = r3.equals(r1)
            if (r0 != 0) goto L60
            return r2
        L60:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19893212lj.LIZLLL(java.lang.String):java.lang.String");
    }

    @JvmStatic
    public static final void LJ(int i, String label) throws JSONException {
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(label, "label");
        if (LIZ && LIZJ) {
            LIZJ(113);
        }
        if ((LIZ || LIZJ || LJ) && (strLIZLLL = LIZLLL(label)) != null) {
            if (LIZ && TextUtils.equals(strLIZLLL, LIZIZ)) {
                LIZ = false;
                C1289380jY5.LJFF(i, "video_play", "click", LIZIZ(strLIZLLL));
            } else if (LIZJ && TextUtils.equals(strLIZLLL, LIZLLL)) {
                LIZJ = false;
                C1289380jY5.LJFF(i, "video_play", "slide", LIZIZ(strLIZLLL));
            }
            if (LJ && TextUtils.equals(strLIZLLL, LJFF)) {
                LJ = false;
                C1289380jY5.LJFF(i, "video_play", "loading", LIZIZ(strLIZLLL));
            }
        }
    }
}
