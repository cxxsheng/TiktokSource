package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basic.experiment.NearbyLabelJumpSetting;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0btq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C995350btq {
    public static boolean LJ;
    public boolean LIZ;
    public boolean LIZIZ = true;
    public final ArrayList<String> LIZJ = new ArrayList<>();
    public final Keva LIZLLL = Keva.getRepo("nearby_back_recommend_bubble");

    public final void LIZ(String str) {
        if (!this.LIZ || str == null || str.length() == 0 || this.LIZJ.contains(str)) {
            return;
        }
        this.LIZJ.add(0, str);
        if (this.LIZJ.size() > ((C391901Xm) NearbyLabelJumpSetting.LIZIZ.getValue()).LIZLLL()) {
            Activity mainActivity = ActivityStack.getMainActivity();
            if (mainActivity != null && (mainActivity instanceof FragmentActivity)) {
                FragmentActivity fragmentActivity = (FragmentActivity) mainActivity;
                if (!fragmentActivity.isFinishing()) {
                    C976340bPB c976340bPB = (C976340bPB) ViewModelProviders.of(fragmentActivity).get(C976340bPB.class);
                    String string = fragmentActivity.getString(R.string.__res_0x7f116168);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str2 = String.format(string, Arrays.copyOf(new Object[]{C1001400c3b.LIZIZ}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    c976340bPB.a.postValue(new C962230b2Q(str2, new ALambdaS854S0100000_23(this, 288), AFLambdaS321S0000000_23.get$arr$(357)));
                }
            }
            this.LIZJ.clear();
        }
    }
}
