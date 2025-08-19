package com.bytedance.android.live.common.keyboard;

import X.C1582890rBU;
import X.C1752906my;
import X.C1HU9;
import X.C435330GvQ;
import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class BaseKeyboardStrategy implements C1HU9 {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;

    public static int LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Point point = new Point();
        ((WindowManager) systemService).getDefaultDisplay().getSize(point);
        return point.y;
    }

    @Override // X.C1HU9
    public KeyBoardResult afterDraw(Context context, ViewGroup root) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(root, "root");
        return null;
    }

    public final boolean LIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C435330GvQ.LIZ().booleanValue()) {
            return false;
        }
        int iLIZIZ = LIZIZ(context);
        if (i > iLIZIZ) {
            return true;
        }
        int i2 = this.LIZIZ;
        if (i2 == 0) {
            this.LIZIZ = iLIZIZ;
        } else if (i2 != iLIZIZ) {
            return true;
        }
        return false;
    }

    @Override // X.C1HU9
    public KeyBoardResult onBeforeMeasure(Context context, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        int size = View.MeasureSpec.getSize(i);
        if (LIZ(size, context)) {
            C1582890rBU.LIZIZ("on adapter vivo returen");
            return null;
        }
        int i2 = this.LIZJ;
        if (i2 == 0) {
            this.LIZJ = size;
            this.LIZ = size;
            C1582890rBU.LIZIZ("on last height == 0 return");
            return null;
        }
        int i3 = this.LIZ;
        if (size > i3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on height bigger than last screent height return height : ");
            sb.append(size);
            sb.append(" \t lastscreenheight ");
            sb.append(this.LIZ);
            C1582890rBU.LIZIZ(StringBuilderCache.release(sb));
            this.LIZJ = size;
            this.LIZ = size;
            return null;
        }
        if (i2 == size) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("on last height equals height return height: ");
            sb2.append(this.LIZJ);
            C1582890rBU.LIZIZ(StringBuilderCache.release(sb2));
            return null;
        }
        int i4 = i3 - size;
        this.LIZJ = size;
        if (i4 > C1752906my.LIZ(context, 80.0f)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("软键盘显示 diff ");
            sb3.append(i4);
            C1582890rBU.LIZIZ(StringBuilderCache.release(sb3));
            z = true;
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("软键盘隐藏 diff ");
            sb4.append(i4);
            C1582890rBU.LIZIZ(StringBuilderCache.release(sb4));
            z = false;
        }
        int iAbs = Math.abs(i4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("datas : lastheight ");
        sb5.append(this.LIZJ);
        sb5.append(", offset ");
        sb5.append(i4);
        sb5.append(", isvisible ");
        sb5.append(z);
        C1582890rBU.LIZIZ(StringBuilderCache.release(sb5));
        return new KeyBoardResult(z, iAbs);
    }

    @Override // X.C1HU9
    public KeyBoardResult afterLayout(Context context, ViewGroup root, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(root, "root");
        return null;
    }
}
