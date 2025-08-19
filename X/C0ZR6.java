package X;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0ZR6, reason: invalid class name */
/* loaded from: classes16.dex */
public final /* synthetic */ class C0ZR6 {
    public static void LIZ(InterfaceC1670780tTF interfaceC1670780tTF, String str, String str2, ViewGroup.LayoutParams layoutParams) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        C908100Zd7 logger = interfaceC1670780tTF.getLogger();
        if (logger == null) {
            return;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            i = ((FrameLayout.LayoutParams) layoutParams).gravity;
        } else {
            i = 17;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            i2 = marginLayoutParams.leftMargin;
            i4 = marginLayoutParams.rightMargin;
            i5 = marginLayoutParams.topMargin;
            i3 = marginLayoutParams.bottomMargin;
        } else {
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        if (i == 17 && i2 == 0 && i4 == 0 && i5 == 0 && i3 == 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("w:");
        sb.append(layoutParams.width);
        sb.append(",h:");
        sb.append(layoutParams.height);
        sb.append(",g:");
        sb.append(i);
        sb.append(",m:[");
        sb.append(i2);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i5);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i4);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i3);
        sb.append("]");
        logger.LIZ(str, str2, StringBuilderCache.release(sb));
    }
}
