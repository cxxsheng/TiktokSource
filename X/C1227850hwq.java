package X;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hwq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1227850hwq {
    public static final /* synthetic */ int LIZJ = 0;
    public View LIZ;
    public int LIZIZ;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1227850hwq(Fragment fragment) {
        this(fragment.getView());
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public C1227850hwq(View view) {
        this.LIZ = view;
        this.LIZIZ = 3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1227850hwq(Activity activity) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = activity.getWindow();
        if (window != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        this(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        boolean z = activity instanceof FragmentActivity;
    }
}
