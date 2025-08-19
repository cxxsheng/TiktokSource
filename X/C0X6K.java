package X;

import android.view.WindowManager;
import com.bytedance.android.replay.business.viewinfo.model.ReplayViewNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

/* renamed from: X.0X6K, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X6K {
    public final List<ReplayViewNode> LIZ;
    public final WindowManager.LayoutParams LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final String toString() {
        String strRelease;
        String strRelease2;
        String strValueOf;
        WindowManager.LayoutParams layoutParams = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJ);
        sb.append(',');
        sb.append(this.LIZJ);
        sb.append(',');
        sb.append(this.LIZLLL);
        sb.append(',');
        sb.append(layoutParams.type);
        sb.append(',');
        sb.append(layoutParams.alpha);
        sb.append(',');
        sb.append(layoutParams.getTitle());
        sb.append(',');
        sb.append(layoutParams.gravity);
        sb.append(',');
        sb.append(layoutParams.flags);
        sb.append(',');
        sb.append(layoutParams.packageName);
        sb.append(',');
        sb.append(layoutParams.screenOrientation);
        sb.append(',');
        sb.append(layoutParams.screenBrightness);
        sb.append(',');
        sb.append(layoutParams.horizontalMargin);
        sb.append(',');
        sb.append(layoutParams.verticalMargin);
        sb.append(',');
        sb.append(layoutParams.horizontalWeight);
        sb.append(',');
        sb.append(layoutParams.verticalWeight);
        sb.append(',');
        sb.append(layoutParams.softInputMode);
        sb.append(',');
        sb.append(layoutParams.dimAmount);
        sb.append(',');
        boolean zLIZIZ = C0XND.LIZIZ(25);
        String strRelease3 = Constants.ACCEPT_TIME_SEPARATOR_SP;
        if (zLIZIZ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(layoutParams.getColorMode());
            sb2.append(',');
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = Constants.ACCEPT_TIME_SEPARATOR_SP;
        }
        sb.append(strRelease);
        if (C0XND.LIZIZ(27)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(layoutParams.layoutInDisplayCutoutMode);
            sb3.append(',');
            strRelease2 = StringBuilderCache.release(sb3);
        } else {
            strRelease2 = Constants.ACCEPT_TIME_SEPARATOR_SP;
        }
        sb.append(strRelease2);
        if (C0XND.LIZIZ(29)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(layoutParams.getFitInsetsTypes());
            sb4.append(',');
            strRelease3 = StringBuilderCache.release(sb4);
        }
        sb.append(strRelease3);
        if (C0XND.LIZIZ(29)) {
            strValueOf = String.valueOf(layoutParams.getFitInsetsSides());
        } else {
            strValueOf = "";
        }
        sb.append(strValueOf);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d1 A[PHI: r0
      0x00d1: PHI (r0v25 android.app.Activity) = (r0v24 android.app.Activity), (r0v27 android.app.Activity) binds: [B:52:0x0105, B:32:0x00cf] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0X6K(android.view.View r9) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0X6K.<init>(android.view.View):void");
    }
}
