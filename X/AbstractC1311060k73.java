package X;

import android.view.View;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k73, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1311060k73 {
    public final AbstractC1309630k4k LIZ;
    public View LIZIZ;
    public DmtTextView LIZJ;

    public abstract void LIZLLL();

    public abstract void LJ();

    public abstract void LJFF(boolean z);

    public abstract void LJI();

    public abstract boolean LJII();

    public boolean LIZ() {
        if (!LJII()) {
            return false;
        }
        LIZJ();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZJ() {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1311060k73.LIZJ():void");
    }

    public AbstractC1311060k73(AbstractC1309630k4k widgetView) {
        Intrinsics.checkNotNullParameter(widgetView, "widgetView");
        this.LIZ = widgetView;
    }

    public static int LIZIZ(int i, Integer num) {
        int iDp2px;
        if (num != null && (iDp2px = UnitUtils.dp2px(num.doubleValue())) > 0) {
            return iDp2px;
        }
        return UnitUtils.dp2px(i);
    }
}
