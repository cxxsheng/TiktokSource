package X;

import android.content.Context;
import android.view.View;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dmq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067890dmq {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(View view, C1067900dmr c1067900dmr, Context context) {
        int paddingLeft;
        int paddingTop;
        int paddingRight;
        int paddingBottom;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (c1067900dmr == null) {
            return;
        }
        int i = c1067900dmr.LIZ;
        if (i >= 0) {
            paddingLeft = (int) UIUtils.dip2Px(context, i);
        } else {
            paddingLeft = view.getPaddingLeft();
        }
        int i2 = c1067900dmr.LIZIZ;
        if (i2 >= 0) {
            paddingTop = (int) UIUtils.dip2Px(context, i2);
        } else {
            paddingTop = view.getPaddingTop();
        }
        int i3 = c1067900dmr.LIZJ;
        if (i3 >= 0) {
            paddingRight = (int) UIUtils.dip2Px(context, i3);
        } else {
            paddingRight = view.getPaddingRight();
        }
        int i4 = c1067900dmr.LIZLLL;
        if (i4 >= 0) {
            paddingBottom = (int) UIUtils.dip2Px(context, i4);
        } else {
            paddingBottom = view.getPaddingBottom();
        }
        view.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }
}
