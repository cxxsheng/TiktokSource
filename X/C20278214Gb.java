package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.pile.MetaDataStorePlanOpt;
import com.ss.android.ugc.aweme.pile.SizeLimitLinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.14Gb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20278214Gb {
    public static final SizeLimitLinkedHashMap<Aweme, JSONObject> LIZ = new SizeLimitLinkedHashMap<>(30);
    public static final SizeLimitLinkedHashMap<Aweme, C20278514Ge> LIZIZ = new SizeLimitLinkedHashMap<>(30);
    public static final SizeLimitLinkedHashMap<Aweme, C20279114Gk> LIZJ = new SizeLimitLinkedHashMap<>(30);
    public static final SizeLimitLinkedHashMap<Aweme, JSONObject> LIZLLL = new SizeLimitLinkedHashMap<>(30);
    public static final SizeLimitLinkedHashMap<String, JSONObject> LJ = new SizeLimitLinkedHashMap<>(30);
    public static final SizeLimitLinkedHashMap<String, C20279114Gk> LJFF = new SizeLimitLinkedHashMap<>(30);
    public static final SizeLimitLinkedHashMap<String, C20278514Ge> LJI = new SizeLimitLinkedHashMap<>(30);
    public static final SizeLimitLinkedHashMap<String, JSONObject> LJII = new SizeLimitLinkedHashMap<>(30);

    public static JSONObject LIZ(Aweme aweme) {
        JSONObject jSONObject;
        String strOptString;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String str = "";
        if (MetaDataStorePlanOpt.LIZ()) {
            SizeLimitLinkedHashMap<String, JSONObject> sizeLimitLinkedHashMap = LJII;
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            jSONObject = sizeLimitLinkedHashMap.get(aid);
        } else {
            jSONObject = LIZLLL.get(aweme);
        }
        JSONObject jSONObject2 = jSONObject;
        if (jSONObject2 != null) {
            return jSONObject2;
        }
        JSONObject jSONObjectLIZIZ = LIZIZ(aweme);
        if (jSONObjectLIZIZ != null && (strOptString = jSONObjectLIZIZ.optString("frame_select_info")) != null) {
            try {
                JSONObject jSONObject3 = new JSONObject(strOptString);
                if (MetaDataStorePlanOpt.LIZ()) {
                    SizeLimitLinkedHashMap<String, JSONObject> sizeLimitLinkedHashMap2 = LJII;
                    String aid2 = aweme.getAid();
                    if (aid2 != null) {
                        str = aid2;
                    }
                    sizeLimitLinkedHashMap2.put(str, jSONObject3);
                    return jSONObject3;
                }
                LIZLLL.put(aweme, jSONObject3);
                return jSONObject3;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pil.met7", "gcolscoi", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static JSONObject LIZIZ(Aweme aweme) {
        JSONObject jSONObject;
        String meta;
        boolean z;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String str = "";
        if (MetaDataStorePlanOpt.LIZ()) {
            SizeLimitLinkedHashMap<String, JSONObject> sizeLimitLinkedHashMap = LJ;
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            jSONObject = sizeLimitLinkedHashMap.get(aid);
        } else {
            jSONObject = LIZ.get(aweme);
        }
        JSONObject jSONObject2 = jSONObject;
        if (jSONObject2 != null) {
            return jSONObject2;
        }
        Video video = aweme.getVideo();
        if (video != null && (meta = video.getMeta()) != null) {
            if (meta.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return null;
            }
            try {
                JSONObject jSONObject3 = new JSONObject(meta);
                if (MetaDataStorePlanOpt.LIZ()) {
                    SizeLimitLinkedHashMap<String, JSONObject> sizeLimitLinkedHashMap2 = LJ;
                    String aid2 = aweme.getAid();
                    if (aid2 != null) {
                        str = aid2;
                    }
                    sizeLimitLinkedHashMap2.put(str, jSONObject3);
                    return jSONObject3;
                }
                LIZ.put(aweme, jSONObject3);
                return jSONObject3;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pil.met7", "gmet1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static C20278514Ge LIZJ(Aweme aweme) {
        C20278514Ge c20278514Ge;
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String str = "";
        if (MetaDataStorePlanOpt.LIZ()) {
            SizeLimitLinkedHashMap<String, C20278514Ge> sizeLimitLinkedHashMap = LJI;
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            c20278514Ge = sizeLimitLinkedHashMap.get(aid);
        } else {
            c20278514Ge = LIZIZ.get(aweme);
        }
        C20278514Ge c20278514Ge2 = c20278514Ge;
        if (c20278514Ge2 != null) {
            return c20278514Ge2;
        }
        JSONObject jSONObjectLIZIZ = LIZIZ(aweme);
        if (jSONObjectLIZIZ != null && (strOptString = jSONObjectLIZIZ.optString("hv_text_ocr_info")) != null) {
            try {
                JSONObject jSONObject = new JSONObject(strOptString);
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("union_text_rect");
                if (jSONObjectOptJSONObject3 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("left_top")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject3.optJSONObject("right_down")) == null) {
                    return null;
                }
                C20278514Ge c20278514Ge3 = new C20278514Ge();
                c20278514Ge3.LIZ = jSONObject.optInt("width");
                c20278514Ge3.LIZIZ = jSONObject.optInt("height");
                c20278514Ge3.LIZJ = jSONObjectOptJSONObject.optInt("x", -1);
                c20278514Ge3.LIZLLL = jSONObjectOptJSONObject.optInt("y", -1);
                c20278514Ge3.LJ = jSONObjectOptJSONObject2.optInt("x", -1);
                c20278514Ge3.LJFF = jSONObjectOptJSONObject2.optInt("y", -1);
                if (MetaDataStorePlanOpt.LIZ()) {
                    SizeLimitLinkedHashMap<String, C20278514Ge> sizeLimitLinkedHashMap2 = LJI;
                    String aid2 = aweme.getAid();
                    if (aid2 != null) {
                        str = aid2;
                    }
                    sizeLimitLinkedHashMap2.put(str, c20278514Ge3);
                    return c20278514Ge3;
                }
                LIZIZ.put(aweme, c20278514Ge3);
                return c20278514Ge3;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pil.met7", "goci", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
