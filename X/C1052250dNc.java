package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.model.CommentProtectionSettingItem;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;

@SettingsKey("comment_protection_mode_config")
/* renamed from: X.0dNc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052250dNc {

    @Group
    public static final CommentProtectionSettingItem[] LIZ;
    public static final CommentProtectionSettingItem[] LIZIZ;

    static {
        CommentProtectionSettingItem[] commentProtectionSettingItemArr = {new CommentProtectionSettingItem(0, LiveAudienceAvatarConfig.DEFAULT, "常规保护", ""), new CommentProtectionSettingItem(1, "upgrade", "升级保护", "平台会智能识别可能会让你感到不适的内容，并加强过滤。这可能会导致该作品下的评论减少"), new CommentProtectionSettingItem(2, "high_level", "高级保护", "平台会智能识别更多你可能不喜欢的评论内容，并加强过滤。这可能会导致该作品下的评论大幅减少")};
        LIZ = commentProtectionSettingItemArr;
        try {
            CommentProtectionSettingItem[] commentProtectionSettingItemArr2 = (CommentProtectionSettingItem[]) SettingsManager.getInstance().getValueSafely("comment_protection_mode_config", CommentProtectionSettingItem[].class, commentProtectionSettingItemArr);
            if (commentProtectionSettingItemArr2 != null) {
                commentProtectionSettingItemArr = commentProtectionSettingItemArr2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.CommentProtectionModeSettings", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            commentProtectionSettingItemArr = LIZ;
        }
        LIZIZ = commentProtectionSettingItemArr;
    }
}
