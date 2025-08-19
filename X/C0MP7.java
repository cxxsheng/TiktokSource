package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.utils.MediaViewSizeHelper;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0MP7, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MP7 {
    public static void LIZIZ(String size, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(size, "size");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("size", size);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c1849320y7D.LJJIFFI("has_local_picture", str);
        C1866710yZG.LJFF("rd_im_story_normal_pic_url_invalid", c1849320y7D.builder());
    }

    public static Pair LIZ(StoryPictureContent content, Context context, boolean z, boolean z2) {
        int screenWidth;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            return MediaViewSizeHelper.measureV1(context.getResources().getDimension(R.dimen.__res_0x7f070654), context.getResources().getDimension(R.dimen.__res_0x7f070653));
        }
        Pair pairLIZ = C572360MQd.LIZ(MediaViewSizeHelper.LJI(content.getWidth(), content.getHeight(), z2));
        int iIntValue = ((Number) pairLIZ.getFirst()).intValue();
        int iIntValue2 = ((Number) pairLIZ.getSecond()).intValue();
        ChatScreenSizeLogic chatScreenSizeLogic = (ChatScreenSizeLogic) RipsDslKt.getRipsService(context, ChatScreenSizeLogic.class, RipsScene.ChatRoom);
        if (chatScreenSizeLogic != null) {
            screenWidth = chatScreenSizeLogic.LJIJI();
        } else {
            screenWidth = UIUtils.getScreenWidth(context);
        }
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iIntValue, RangesKt___RangesKt.coerceAtMost(C1743720vMt.LIZ(0, context, false), (int) (screenWidth - UExKt.dp(166))));
        return new Pair(Integer.valueOf(iCoerceAtMost), Integer.valueOf((int) (iIntValue2 * (iCoerceAtMost / iIntValue))));
    }
}
