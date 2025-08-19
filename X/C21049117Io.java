package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Io, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21049117Io {
    public static final void LIZIZ(View view, C17JP layoutData) {
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(layoutData, "layoutData");
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            int i = layoutParams.width;
            int i2 = layoutData.LIZ;
            if (i == i2 && layoutParams.height == layoutData.LIZIZ && layoutParams.leftMargin == layoutData.LIZLLL && layoutParams.rightMargin == layoutData.LJ && layoutParams.topMargin == layoutData.LIZJ && layoutParams.gravity == layoutData.LJFF) {
                return;
            }
            layoutParams.width = i2;
            layoutParams.height = layoutData.LIZIZ;
            layoutParams.leftMargin = layoutData.LIZLLL;
            layoutParams.rightMargin = layoutData.LJ;
            layoutParams.topMargin = layoutData.LIZJ;
            layoutParams.gravity = layoutData.LJFF;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    public static final Integer LIZ(int i, int i2, List windows) {
        Double dValueOf;
        Intrinsics.checkNotNullParameter(windows, "windows");
        ArrayList arrayList = new ArrayList();
        Iterator it = windows.iterator();
        while (it.hasNext()) {
            SeiRegion mSeiRegion = ((InterfaceC21052517Jw) it.next()).getMSeiRegion();
            if (mSeiRegion != null && mSeiRegion.getWidth() != 0.0d && mSeiRegion.getHeight() != 0.0d && (dValueOf = Double.valueOf(mSeiRegion.getY())) != null) {
                arrayList.add(dValueOf);
            }
        }
        Double d = (Double) CollectionsKt___CollectionsKt.firstOrNull(CollectionsKt___CollectionsKt.sorted(arrayList));
        if (d == null) {
            return null;
        }
        return Integer.valueOf((int) ((d.doubleValue() * i2) + i));
    }
}
