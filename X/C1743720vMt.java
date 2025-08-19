package X;

import android.content.Context;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.utils.EmojiColumnsHelper;
import com.ss.android.ugc.aweme.im.zoom.IMLargeFontModeOptSwitcher;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vMt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743720vMt {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int dimension = (int) context.getResources().getDimension(R.dimen.__res_0x7f070645);
        int dimension2 = (int) C1740710vI2.LIZJ().getResources().getDimension(R.dimen.__res_0x7f070647);
        EmojiColumnsHelper emojiColumnsHelper = EmojiColumnsHelper.LIZ;
        return Math.min(EmojiColumnsHelper.LJFF(0, 0, context) - (dimension * 2), dimension2);
    }

    public static int LIZ(int i, Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        int dimension = (int) context.getResources().getDimension(R.dimen.__res_0x7f070645);
        int dimension2 = (int) C1740710vI2.LIZJ().getResources().getDimension(R.dimen.__res_0x7f070646);
        List<Integer> list = ZoomUtils.LIZ;
        if (ZoomUtils.LJIIIZ(context) && IMLargeFontModeOptSwitcher.LIZ().getOptimizeAvatar() && !z) {
            return Math.min((UIUtils.getScreenWidth(context) - ((int) (dimension * 1.5d))) + i, dimension2);
        }
        EmojiColumnsHelper emojiColumnsHelper = EmojiColumnsHelper.LIZ;
        return Math.min((EmojiColumnsHelper.LJFF(0, 0, context) - (dimension * 2)) + i, dimension2);
    }
}
