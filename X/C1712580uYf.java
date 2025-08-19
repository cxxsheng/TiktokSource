package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bd.im.model.group.tag.TagDisplayStyle;
import com.bd.im.model.group.tag.TagImage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;

/* renamed from: X.0uYf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712580uYf {
    public static final String LIZ(TagImage tagImage) {
        if (tagImage == null) {
            return null;
        }
        if (TiktokSkinHelper.isNightMode()) {
            if (!TextUtils.isEmpty(tagImage.getImageUrlDark())) {
                return tagImage.getImageUrlDark();
            }
            return tagImage.getImageUrlLight();
        }
        return tagImage.getImageUrlLight();
    }

    public static final int LIZIZ(TagDisplayStyle tagDisplayStyle) {
        String backgroundColorLight;
        try {
            if (TiktokSkinHelper.isNightMode() && !TextUtils.isEmpty(tagDisplayStyle.getBackgroundColorDark())) {
                backgroundColorLight = tagDisplayStyle.getBackgroundColorDark();
            } else {
                backgroundColorLight = tagDisplayStyle.getBackgroundColorLight();
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(backgroundColorLight);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.tag.GroupMemberTagExtKt", "parseBackgroundColor", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.GROUP_MEMBER_TAG, "parseBackgroundColor", e);
            return 0;
        }
    }

    public static final int LIZJ(TagDisplayStyle tagDisplayStyle) {
        String textColorLight;
        try {
            if (TiktokSkinHelper.isNightMode() && !TextUtils.isEmpty(tagDisplayStyle.getTextColorDark())) {
                textColorLight = tagDisplayStyle.getTextColorDark();
            } else {
                textColorLight = tagDisplayStyle.getTextColorLight();
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColorLight);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.tag.GroupMemberTagExtKt", "parseTextColor", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.GROUP_MEMBER_TAG, "parseTextColor", e);
            return 0;
        }
    }
}
