package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashMap;
import java.util.Map;

@SettingsKey("comment_input_guide")
/* renamed from: X.01lA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C467701lA {

    @Group(isDefault = true, value = "默认配置")
    public static final Map<String, Object> LIZ;
    public static final Map<String, Object> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Map] */
    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        ?? r0 = (Map) SettingsManager.getInstance().getValueSafely("comment_input_guide", Map.class, linkedHashMap);
        if (r0 != 0) {
            linkedHashMap = r0;
        }
        LIZIZ = linkedHashMap;
    }

    public static Object LIZ() {
        String commentInputGuide;
        Map<String, Object> map = LIZIZ;
        User userLIZJ = C10W6.LIZJ();
        if (userLIZJ != null) {
            commentInputGuide = userLIZJ.getCommentInputGuide();
        } else {
            commentInputGuide = null;
        }
        Object obj = map.get(commentInputGuide);
        if (obj == null) {
            return "";
        }
        try {
            return GsonProtectorUtils.fromJson(GsonUtil.getGson(), GsonProtectorUtils.toJson(GsonUtil.getGson(), obj), C1055470dSo.class);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.set1.com212", "con1clatgs", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "CommentInputGuideSetting");
            return "";
        }
    }
}
