package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.poi.anchor.AnchorType;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0p0V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1499200p0V {
    public static final C1499210p0W LIZ(AnchorPublishStruct anchorPublishStruct, String str) {
        AnchorType anchorType;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(anchorPublishStruct, "<this>");
        C1499190p0U c1499190p0U = AnchorType.Companion;
        int type = anchorPublishStruct.getType();
        c1499190p0U.getClass();
        if (type != 2) {
            if (type != 13006) {
                if (type != 13010) {
                    if (type != 13012) {
                        if (type != 13017) {
                            if (type != 13041) {
                                anchorType = AnchorType.None;
                            } else {
                                anchorType = AnchorType.Vip;
                            }
                        } else {
                            anchorType = AnchorType.GamePromote;
                        }
                    } else {
                        anchorType = AnchorType.Category;
                    }
                } else {
                    anchorType = AnchorType.Goods;
                }
            } else {
                anchorType = AnchorType.LunaStarMusic;
            }
        } else {
            anchorType = AnchorType.Poi;
        }
        if (anchorPublishStruct.LJII() != null) {
            try {
                jSONObject = new JSONObject(anchorPublishStruct.LJII());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.an.MobHelperKt", "toPoiMobInfo", "org/json/JSONException", ProfileManager.VERSION);
            }
        } else {
            jSONObject = null;
        }
        return new C1499210p0W(anchorType, jSONObject, str);
    }
}
