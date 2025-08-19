package X;

import android.view.LayoutInflater;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.NitaSchdulerType;
import com.ss.android.ugc.aweme.feed.widget.enterguidearea.LivePreviewGuideWidgetV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a3d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C924540a3d {
    public static void LIZ() {
        int i = C924510a3a.A;
        LayoutInflater layoutInflater = LivePreviewGuideWidgetV2.r;
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "<get-layoutInflater>(...)");
        C933600aIF.LIZ(i, layoutInflater, NitaSchdulerType.AT_ONCE, "LiveGuideEnterBaseView");
        Nita.INSTANCE.preCreateView("LiveGuideEnterBaseView", 1, null);
    }
}
