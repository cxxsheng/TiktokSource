package X;

import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0vbJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1752660vbJ {
    void LIZ();

    void LIZIZ(int i);

    boolean LIZJ(MotionEvent motionEvent, View view);

    void LIZLLL(long j);

    boolean LJ();

    void LJFF(float f, PanelApi panelApi);

    Float getBottomSheetViewHeight();

    void hide(String str);

    void setInTargetAreaFunc(Function1<? super MotionEvent, Boolean> function1);

    void setNotifyScrollCloseStartListener(Function0<Unit> function0);

    void setOnAnimatorUpdateListener(Function2<? super Float, ? super Float, Unit> function2);

    void setOnBackPressedListener(Function0<Unit> function0);

    void setOnBottomSheetStateListener(InterfaceC2348481Gpf interfaceC2348481Gpf);
}
