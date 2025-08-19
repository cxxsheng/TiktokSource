package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ssr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739500Ssr {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LJII(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return LJIIIIZZ(effect.getTags());
    }

    @JvmStatic
    public static final boolean LJIIJJI(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return LJIIL(effect.getTags());
    }

    @JvmStatic
    public static final boolean LJIILJJIL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return LJIILL(effect.getTags());
    }

    @JvmStatic
    public static final boolean LIZLLL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        List<String> tags = effect.getTags();
        if (tags == null) {
            tags = CollectionsKt__CollectionsKt.emptyList();
        }
        return tags.contains("UploadImageSticker");
    }

    @JvmStatic
    public static final boolean LJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        List<String> tags = effect.getTags();
        if (tags != null) {
            return tags.contains("donation");
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJFF(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        List<String> tags = effect.getTags();
        if (tags != null) {
            return tags.contains("quickflash");
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJI(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (!LJIIJJI(effect) && !LJII(effect) && !LJIILJJIL(effect)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIIIIZZ(List<String> list) {
        if (list == null) {
            return false;
        }
        if (!list.contains("hashtag") && !list.contains("hashtag2")) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIIIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        List<String> tags = effect.getTags();
        if (tags != null) {
            return tags.contains("LyricsSticker");
        }
        return false;
    }

    public static boolean LJIIJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        List<String> tags = effect.getTags();
        if (tags != null) {
            return tags.contains("MagnifierSticker");
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJIIL(List<String> list) {
        if (list == null) {
            return false;
        }
        if (!list.contains("mention") && !list.contains("mention2")) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIILL(List<String> list) {
        if (list == null) {
            return false;
        }
        if (!list.contains("poisticker") && !list.contains("poi2")) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIILLIIL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        List<String> tags = effect.getTags();
        if (tags == null) {
            tags = CollectionsKt__CollectionsKt.emptyList();
        }
        return tags.contains("searchsticker");
    }

    @JvmStatic
    public static final boolean LJIIZILJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        List<String> tags = effect.getTags();
        if (tags != null) {
            return tags.contains("weather");
        }
        return false;
    }

    @JvmStatic
    public static final int LIZIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        List<String> tags = effect.getTags();
        if (tags == null) {
            return 1;
        }
        if (tags.contains("weather")) {
            return 2;
        }
        if (tags.contains("time")) {
            return 3;
        }
        if (tags.contains("date")) {
            return 4;
        }
        if (!LIZLLL(effect)) {
            return 1;
        }
        return 5;
    }

    @JvmStatic
    public static final boolean LJIILIIL(Effect effect) {
        List<String> tags;
        if (effect != null) {
            tags = effect.getTags();
        } else {
            tags = null;
        }
        if (tags == null || tags.isEmpty()) {
            return false;
        }
        if (!tags.contains("weather")) {
            if (tags == null) {
                return false;
            }
            if (!tags.contains("time") && (tags == null || !tags.contains("date"))) {
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        List<String> tags = effect.getTags();
        if (tags == null) {
            return false;
        }
        if (!tags.contains("mention2") && !tags.contains("hashtag2") && !tags.contains("poi2")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002c  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZJ(com.ss.android.ugc.effectmanager.effect.model.Effect r2) {
        /*
            java.lang.String r0 = "effect"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.List r2 = r2.getTags()
            java.lang.String r1 = "time"
            if (r2 == 0) goto L14
            boolean r0 = r2.contains(r1)
            if (r0 == 0) goto L14
        L13:
            return r1
        L14:
            java.lang.String r1 = "date"
            if (r2 == 0) goto L2c
            boolean r0 = r2.contains(r1)
            if (r0 != 0) goto L13
            if (r2 == 0) goto L2c
            r1 = r2
        L21:
            java.lang.String r0 = "UploadImageSticker"
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L31
            java.lang.String r1 = "custom"
            return r1
        L2c:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            goto L21
        L31:
            boolean r0 = LJIIIIZZ(r2)
            if (r0 == 0) goto L3a
            java.lang.String r1 = "hashtag"
            return r1
        L3a:
            boolean r0 = LJIILL(r2)
            if (r0 == 0) goto L43
            java.lang.String r1 = "poi"
            return r1
        L43:
            if (r2 == 0) goto L50
            java.lang.String r0 = "LyricsSticker"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L50
            java.lang.String r1 = "lyric"
            return r1
        L50:
            boolean r0 = LJIIL(r2)
            if (r0 == 0) goto L59
            java.lang.String r1 = "at"
            return r1
        L59:
            if (r2 == 0) goto L80
            java.lang.String r0 = "MagnifierSticker"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L66
            java.lang.String r1 = "zoom_in"
            return r1
        L66:
            if (r2 == 0) goto L80
            java.lang.String r0 = "weather"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L73
            java.lang.String r1 = "temp"
            return r1
        L73:
            if (r2 == 0) goto L80
            java.lang.String r0 = "quickflash"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L80
            java.lang.String r1 = "flash_mob"
            return r1
        L80:
            java.lang.String r1 = "normal"
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C739500Ssr.LIZJ(com.ss.android.ugc.effectmanager.effect.model.Effect):java.lang.String");
    }

    @JvmStatic
    public static final String LIZ(String str, String str2) {
        try {
            if (StringExtKt.isNotNullOrEmpty(str2)) {
                Object objLIZ = C23659098s.LIZ(Boolean.valueOf(Intrinsics.areEqual(str2, CukaieManifest.LIZ().getResources().getString(R.string.__res_0x7f1138db))), CukaieManifest.LIZ().getResources().getString(R.string.__res_0x7f1138dc));
                new StringBuilder();
                String strC = O.C(CukaieManifest.LIZ().getResources().getString(R.string.__res_0x7f1138da), str2);
                if (objLIZ == null) {
                    objLIZ = strC;
                }
                return (String) objLIZ;
            }
            if (!TextUtils.isEmpty(str)) {
                String string = JSONObjectProtectorUtils.getString(new JSONObject(str), "author_name");
                Object objLIZ2 = C23659098s.LIZ(Boolean.valueOf(Intrinsics.areEqual(string, CukaieManifest.LIZ().getResources().getString(R.string.__res_0x7f1138db))), CukaieManifest.LIZ().getResources().getString(R.string.__res_0x7f1138dc));
                new StringBuilder();
                String strC2 = O.C(CukaieManifest.LIZ().getResources().getString(R.string.__res_0x7f1138da), string);
                if (objLIZ2 == null) {
                    objLIZ2 = strC2;
                }
                return (String) objLIZ2;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inf2.ut.inf130", "gstiaut2na", "java/lang/Exception", ProfileManager.VERSION);
            C737430SpW.LIZ(O.C("Author name parse failed. extras: ", str));
            return null;
        }
    }
}
