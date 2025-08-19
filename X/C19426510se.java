package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("social_relation_tag_config")
/* renamed from: X.10se, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19426510se {

    @Group("线上，灰色双关，灰色朋友")
    public static final C19426710sg LIZ = new C19426710sg(null, null);

    @Group(isDefault = true, value = "灰色双关，绿色朋友，紫色密友")
    public static final C19426710sg LIZIZ = new C19426710sg(new C19426410sd("朋友", 10, 3.0f, 0.5f, "#FF13C15A", "#1F19CC6D", 2), new C19426410sd("密友", 10, 3.0f, 0.5f, "#FF9662FF", "#1F9662FF", 2));

    public static C19426710sg LIZ() {
        try {
            C19426710sg c19426710sg = (C19426710sg) ABManager.getInstance().getValueSafely(true, "social_relation_tag_config", 31744, C19426710sg.class, LIZIZ);
            if (c19426710sg == null) {
                return LIZ;
            }
            return c19426710sg;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tag.SocialRelationTagConfigExp", "gva", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
