package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.NinePatchDrawable;
import android.util.LruCache;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;

/* renamed from: X.0MN9, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MN9 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(View view, boolean z, boolean z2, Message message) {
        NinePatchDrawable ninePatchDrawableLIZJ;
        boolean z3;
        GradientDrawable gradientDrawable;
        boolean zIsSelf;
        String strLJII = ChatBubbleHelper.LJII(message);
        boolean z4 = false;
        Drawable drawableMutate = null;
        if (strLJII != null) {
            LruCache<String, NinePatchDrawable> lruCache = C1748160vU3.LIZ;
            if (message != null) {
                zIsSelf = message.isSelf();
            } else {
                zIsSelf = false;
            }
            ninePatchDrawableLIZJ = C1748160vU3.LIZJ(strLJII, zIsSelf);
        } else {
            ninePatchDrawableLIZJ = null;
        }
        if ((IMExtensionsKt.isNonNullOrEmpty(ChatBubbleHelper.LJFF(message)) && ninePatchDrawableLIZJ != null) || view == null) {
            return;
        }
        int iLJIIIZ = ABIMExperienceOptPart1.LJIIIZ();
        if (ABIMExperienceOptPart1.LJFF() && !z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (ABIMExperienceOptPart1.LJIILJJIL() && !z) {
            z4 = true;
        }
        if (!z3 && !z4) {
            return;
        }
        Drawable background = view.getBackground();
        if (background != null) {
            drawableMutate = background.mutate();
        }
        if (!(drawableMutate instanceof GradientDrawable) || (gradientDrawable = (GradientDrawable) drawableMutate) == null) {
            gradientDrawable = new GradientDrawable();
        }
        if (z3) {
            gradientDrawable.setCornerRadius(ABIMExperienceOptPart1.LJIIL());
        }
        if (z4) {
            gradientDrawable.setColor(iLJIIIZ);
        }
        view.setBackground(gradientDrawable);
    }
}
