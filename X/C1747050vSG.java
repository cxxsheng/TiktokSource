package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGroupAIDoubleFuncSetting;
import com.ss.android.ugc.aweme.im.widget.span.CenterImageSpan;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vSG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747050vSG {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL(Message lastMessage) {
        Intrinsics.checkNotNullParameter(lastMessage, "lastMessage");
        if ((IMGroupAIDoubleFuncSetting.LIZ() & 64) == 64 && !lastMessage.isSelf() && C20456814uR.LIZIZ(lastMessage) && C1709040uSx.LJII(lastMessage)) {
            return true;
        }
        return false;
    }

    public static CharSequence LIZJ(String displayName, int i) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) displayName).append((CharSequence) "￼");
        int length = spannableStringBuilder.length() - 1;
        spannableStringBuilder.append((CharSequence) Constants.COLON_SEPARATOR);
        Context contextLJ = C1740710vI2.LJ();
        if (contextLJ == null) {
            contextLJ = C1740710vI2.LIZJ();
        }
        spannableStringBuilder.setSpan(LIZ(contextLJ, i, 12, false, false), length, length + 1, 33);
        return spannableStringBuilder;
    }

    public static CenterImageSpan LIZ(Context context, int i, int i2, boolean z, boolean z2) {
        int i3;
        Intrinsics.checkNotNullParameter(context, "context");
        if (z2) {
            i3 = R.drawable.im_group_ai_double_tag_bold;
        } else {
            i3 = R.drawable.im_group_ai_double_tag;
        }
        Drawable drawable = ContextCompat.getDrawable(context, i3);
        if (drawable == null) {
            return null;
        }
        DrawableCompat.wrap(drawable);
        DrawableCompat.setTint(drawable, i);
        int iLJI = ZoomUtils.LJI(context, i2);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        CenterImageSpan centerImageSpan = new CenterImageSpan(drawable);
        centerImageSpan.LIZ(iLJI, iLJI);
        int i4 = 2;
        int iLJI2 = ZoomUtils.LJI(context, 2);
        if (z) {
            i4 = 6;
        }
        int iLJI3 = ZoomUtils.LJI(context, i4);
        centerImageSpan.c = iLJI2;
        centerImageSpan.d = iLJI3;
        WeakReference<Drawable> weakReference = centerImageSpan.e;
        if (weakReference != null) {
            weakReference.clear();
        }
        return centerImageSpan;
    }
}
