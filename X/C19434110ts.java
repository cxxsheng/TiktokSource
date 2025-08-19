package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("profile_ulike_invitation_config")
/* renamed from: X.10ts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19434110ts {
    public static final C19434010tr LIZ;

    static {
        C19434010tr c19434010tr = new C19434010tr("邀请你来轻颜创作", "诚邀你加入轻颜社区，分享你的生活日常与宝贵经验，让更多人看到你的优质内容。", "轻颜社区首批创作者招募，诚邀热爱创作的你！", "去看看", 1, 2);
        C19434010tr c19434010tr2 = (C19434010tr) SettingsManager.getInstance().getValueSafely("profile_ulike_invitation_config", C19434010tr.class, c19434010tr);
        if (c19434010tr2 != null) {
            c19434010tr = c19434010tr2;
        }
        LIZ = c19434010tr;
    }
}
