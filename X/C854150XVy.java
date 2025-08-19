package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.Spannable;
import com.bytedance.common.utility.UIUtils;

/* renamed from: X.0XVy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854150XVy {
    public static void LIZ(Spannable spannable, Bitmap bitmap) {
        if (bitmap != null) {
            if ((!bitmap.isRecycled() || spannable != null) && spannable.length() != 0) {
                Context contextLJI = C1621630sBy.LJI();
                int iDip2Px = (int) UIUtils.dip2Px(C1621630sBy.LJI(), 16.0f);
                BitmapDrawable bitmapDrawable = new BitmapDrawable(contextLJI.getResources(), bitmap);
                bitmapDrawable.setBounds(0, 0, iDip2Px, iDip2Px);
                spannable.setSpan(new C1597000rYF(bitmapDrawable), spannable.length() - 1, spannable.length(), 33);
            }
        }
    }
}
