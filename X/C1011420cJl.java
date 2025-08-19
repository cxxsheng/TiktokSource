package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.poi.dcard.DCard;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cJl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C1011420cJl {
    public View LIZIZ() {
        return null;
    }

    public void LIZJ(DCard.HideReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    public void LIZLLL(DCard.ShowReason reason, Integer num) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    public void LJ(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public void LIZ() {
        ViewParent parent;
        View viewLIZIZ = LIZIZ();
        if (viewLIZIZ != null && (parent = viewLIZIZ.getParent()) != null && (parent instanceof ViewGroup)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, LIZIZ());
        }
    }

    public C1011420cJl(C1011200cJP layerConfig) {
        Intrinsics.checkNotNullParameter(layerConfig, "layerConfig");
    }
}
