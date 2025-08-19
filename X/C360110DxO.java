package X;

import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DxO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C360110DxO extends AbstractC360950Dyk {
    public final LinearLayout LIZIZ;

    public final int LJIIL() {
        View childAt;
        Integer numValueOf;
        try {
            LinearLayout linearLayout = this.LIZIZ;
            if (linearLayout != null && (childAt = linearLayout.getChildAt(linearLayout.getChildCount() - 1)) != null && (numValueOf = Integer.valueOf(childAt.getMeasuredHeight())) != null) {
                return numValueOf.intValue();
            }
            return C357840Dtj.LIZIZ(64);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.new7.com7.car37", "gsub3he", "java/lang/Throwable", ProfileManager.VERSION);
            return C357840Dtj.LIZIZ(64);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C360110DxO(C360930Dyi objectContainer, LinearLayout linearLayout) {
        super(objectContainer);
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.LIZIZ = linearLayout;
    }
}
