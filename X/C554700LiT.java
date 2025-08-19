package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("thanks_digg_dialog_floater_icons")
/* renamed from: X.0LiT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C554700LiT {
    public static final C554690LiS LIZ;

    static {
        new C554700LiT();
        C554690LiS c554690LiS = new C554690LiS("https://p3.douyinpic.com/aweme-client-static-resource/thanks_digg_dialog_icon.png~tplv-obj.image", "https://p3.douyinpic.com/aweme-client-static-resource/creator_feedback_floater_icon.png~tplv-obj.image");
        C554690LiS c554690LiS2 = (C554690LiS) SettingsManager.getInstance().getValueSafely("thanks_digg_dialog_floater_icons", C554690LiS.class, c554690LiS);
        if (c554690LiS2 != null) {
            c554690LiS = c554690LiS2;
        }
        LIZ = c554690LiS;
    }
}
