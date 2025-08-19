package X;

import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GHw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2334051GHw {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(int i) {
        Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
        Intrinsics.checkNotNullExpressionValue(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "Resources.getSystem()");
        return (int) TypedValue.applyDimension(1, i, resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getDisplayMetrics());
    }

    public static Rect LIZIZ(View getRectInWindow) {
        Intrinsics.checkNotNullParameter(getRectInWindow, "$this$getRectInWindow");
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(getRectInWindow, iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        int width = getRectInWindow.getWidth() + i;
        int height = getRectInWindow.getHeight() + i2;
        C1574880qyZ c1574880qyZLIZ = C12ZD.LIZLLL.LIZ();
        if (c1574880qyZLIZ != null && c1574880qyZLIZ.LJII()) {
            LokiLogger.LIZ("GetViewRectInWindow", "采用新方案获取ViewRect");
            Rect rect = new Rect();
            getRectInWindow.getLocalVisibleRect(rect);
            int iWidth = rect.width();
            int iHeight = rect.height();
            if (iHeight != getRectInWindow.getHeight() && iWidth != getRectInWindow.getWidth()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getRectInWindow.getClass().getName());
                sb.append(" 显示宽高不等于LP宽高");
                LokiLogger.LJ("GetViewRectInWindow", StringBuilderCache.release(sb));
            }
            width = iWidth + i;
            height = i2 + iHeight;
        }
        return new Rect(i, i2, width, height);
    }

    public static boolean LIZJ(float[] isSamePointCoordinates, float[] newPoint) {
        Intrinsics.checkNotNullParameter(isSamePointCoordinates, "$this$isSamePointCoordinates");
        Intrinsics.checkNotNullParameter(newPoint, "newPoint");
        return Arrays.equals(isSamePointCoordinates, newPoint);
    }

    public static void LJ(View view, Matrix matrix) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            LJ((View) parent, matrix);
            matrix.preTranslate(-r2.getScrollX(), -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r2));
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        Matrix vm = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view);
        Intrinsics.checkNotNullExpressionValue(vm, "vm");
        if (!vm.isIdentity()) {
            matrix.preConcat(vm);
        }
    }

    public static void LIZLLL(View view, View view2, Matrix matrix) {
        matrix.reset();
        while (!Intrinsics.areEqual(view, view2)) {
            Matrix vm = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view);
            Intrinsics.checkNotNullExpressionValue(vm, "vm");
            if (!vm.isIdentity()) {
                matrix.preConcat(vm);
            }
            matrix.postTranslate(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            if (parent instanceof View) {
                view = (View) parent;
                matrix.postTranslate(-view.getScrollX(), -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view));
            } else {
                return;
            }
        }
    }

    public static void LJFF(View v1, View v2, Matrix outMatrix) {
        Intrinsics.checkNotNullParameter(v1, "v1");
        Intrinsics.checkNotNullParameter(v2, "v2");
        Intrinsics.checkNotNullParameter(outMatrix, "outMatrix");
        if (v1 == v2) {
            outMatrix.reset();
            return;
        }
        HashSet hashSet = new HashSet();
        View view = v1;
        while (true) {
            View view2 = null;
            if (view == null) {
                break;
            }
            hashSet.add(view);
            ViewParent parent = view.getParent();
            if (parent instanceof View) {
                view2 = parent;
            }
            view = view2;
        }
        View view3 = v2;
        while (!hashSet.contains(view3)) {
            Object parent2 = view3.getParent();
            if (!(parent2 instanceof View)) {
                parent2 = null;
            }
            view3 = (View) parent2;
            if (view3 == null) {
                Matrix matrix = new Matrix();
                LJ(v1, matrix);
                Matrix matrix2 = new Matrix();
                LJ(v2, matrix2);
                Matrix matrix3 = new Matrix();
                if (matrix2.invert(matrix3)) {
                    outMatrix.setConcat(matrix3, matrix);
                    return;
                }
                return;
            }
        }
        Matrix matrix4 = new Matrix();
        LIZLLL(v1, view3, matrix4);
        Matrix matrix5 = new Matrix();
        LIZLLL(v2, view3, matrix5);
        Matrix matrix6 = new Matrix();
        if (matrix5.invert(matrix6)) {
            outMatrix.setConcat(matrix6, matrix4);
        }
    }
}
