package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Fnw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405210Fnw {
    public static final Map<String, Boolean> LIZ = new LinkedHashMap();
    public static final Map<String, Boolean> LIZIZ = new LinkedHashMap();

    public static String LIZ(Aweme aweme) {
        SimplePromotion promotion;
        String anchorContent;
        boolean z;
        String strOptString = null;
        if (aweme != null) {
            promotion = aweme.getPromotion();
        } else {
            promotion = null;
        }
        if (!(promotion instanceof SimplePromotion)) {
            promotion = null;
        }
        if (promotion != null) {
            anchorContent = promotion.getAnchorContent();
        } else {
            anchorContent = null;
        }
        boolean z2 = false;
        if (anchorContent != null) {
            if (anchorContent.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                z2 = true;
            }
        }
        if (z2) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(anchorContent).optJSONObject("post_info");
                if (jSONObjectOptJSONObject == null) {
                    return null;
                }
                strOptString = jSONObjectOptJSONObject.optString("order_id");
                return strOptString;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.uim.ord10.ord11", "gordidfaw", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return strOptString;
    }

    public static boolean LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        SimplePromotion promotion = aweme.getPromotion();
        if (promotion != null) {
            String anchorContent = promotion.getAnchorContent();
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            if (anchorInfo != null) {
                Integer type = anchorInfo.getType();
                int type2 = AnchorBusinessType.ORDER_SHOW_ANCHOR.getTYPE();
                if (type != null && type.intValue() == type2 && anchorContent != null && anchorContent.length() > 0) {
                    try {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(anchorContent).optJSONObject("post_info");
                        if (jSONObjectOptJSONObject != null) {
                            if (Intrinsics.areEqual(jSONObjectOptJSONObject.optString("show_comment_popup"), ProfileManager.VERSION)) {
                                Map<String, Boolean> map = LIZ;
                                String aid = aweme.getAid();
                                if (aid == null) {
                                    aid = "";
                                }
                                if (!Intrinsics.areEqual(((LinkedHashMap) map).get(aid), Boolean.TRUE)) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.uim.ord10.ord11", "chisawordcar", "java/lang/Exception", ProfileManager.VERSION);
                        return false;
                    }
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
