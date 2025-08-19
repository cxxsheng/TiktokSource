package X;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HU5, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1HU5 implements InterfaceC1900607Pt {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;

    @Override // X.InterfaceC1900607Pt
    public C1900507Ps afterDraw(Context context, ViewGroup root) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(root, "root");
        return null;
    }

    public final boolean LIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C435320GvP.LIZ()) {
            return false;
        }
        Object systemService = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Point point = new Point();
        ((WindowManager) systemService).getDefaultDisplay().getSize(point);
        int i2 = point.y;
        if (i > i2) {
            return true;
        }
        int i3 = this.LIZIZ;
        if (i3 == 0) {
            this.LIZIZ = i2;
        } else if (i3 != i2) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1900607Pt
    public C1900507Ps onBeforeMeasure(Context context, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        int size = View.MeasureSpec.getSize(i);
        if (LIZ(size, context)) {
            ALogger.e("ReplayKeyboardStrategy", "on adapter vivo returen");
            return null;
        }
        int i2 = this.LIZJ;
        if (i2 == 0) {
            this.LIZJ = size;
            this.LIZ = size;
            ALogger.e("ReplayKeyboardStrategy", "on last height == 0 return");
            return null;
        }
        int i3 = this.LIZ;
        if (size > i3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on height bigger than last screent height return height : ");
            sb.append(size);
            sb.append(" \t lastscreenheight ");
            sb.append(this.LIZ);
            ALogger.e("ReplayKeyboardStrategy", StringBuilderCache.release(sb));
            this.LIZJ = size;
            this.LIZ = size;
            return null;
        }
        if (i2 == size) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("on last height equals height return height: ");
            sb2.append(this.LIZJ);
            ALogger.e("ReplayKeyboardStrategy", StringBuilderCache.release(sb2));
            return null;
        }
        int i4 = i3 - size;
        this.LIZJ = size;
        if (i4 > C1621630sBy.LIZIZ(80.0f)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("软键盘显示 diff ");
            sb3.append(i4);
            ALogger.e("ReplayKeyboardStrategy", StringBuilderCache.release(sb3));
            z = true;
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("软键盘隐藏 diff ");
            sb4.append(i4);
            ALogger.e("ReplayKeyboardStrategy", StringBuilderCache.release(sb4));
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
        ALogger.e("ReplayKeyboardStrategy", StringBuilderCache.release(sb5));
        return new C1900507Ps(z, iAbs);
    }

    @Override // X.InterfaceC1900607Pt
    public C1900507Ps afterLayout(Context context, ViewGroup root, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(root, "root");
        return null;
    }
}
