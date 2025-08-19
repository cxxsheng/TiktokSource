package X;

import X.InterfaceC289520BGh;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.anya.BaseMVIView;
import com.bytedance.android.anya.MVIState;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS927S0100000_43;

/* renamed from: X.17cB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21108017cB<STATE extends MVIState<?>, ACTION extends InterfaceC289520BGh> {
    public final List<C21107917cA<STATE, ?, ?>> LIZ = new ArrayList();

    public static void LIZ(C21108017cB c21108017cB, BaseMVIView baseMVIView, Function2 function2, Function3 function3, ViewPager viewPager) {
        ALambdaS927S0100000_43 aLambdaS927S0100000_43 = new ALambdaS927S0100000_43(baseMVIView, 14);
        ((ArrayList) c21108017cB.LIZ).add(new C21107917cA(function2, function3, viewPager, aLambdaS927S0100000_43));
    }
}
