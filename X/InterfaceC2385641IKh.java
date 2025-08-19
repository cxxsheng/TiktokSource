package X;

import android.content.Context;
import android.view.MotionEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.1IKh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public interface InterfaceC2385641IKh {
    void LIZ(MotionEvent motionEvent);

    void LIZIZ(int i);

    void LIZJ(MotionEvent motionEvent, boolean z);

    boolean LIZLLL();

    boolean LJ(int i, int i2, int i3, int i4);

    void LJFF(MotionEvent motionEvent);

    void LJI();

    void LJII();

    void LJIIIIZZ(MotionEvent motionEvent);

    void LJIIIZ();

    void LJIIJ(boolean z);

    boolean LJIIJJI(MotionEvent motionEvent);

    void LLLLJI(int i, boolean z);

    void cancel();

    Aweme getCurrentAweme();

    float getCurrentOffset();

    boolean getDrawerIsFullOpened();

    int getDrawerLayoutOpenStatus();

    int getDrawerLayoutWidth();

    boolean getDrawerSupportHorizontalHalfToFull();

    int getDrawerViewDragState();

    int getDrawerViewLeft();

    InterfaceC2385491IJs getMultiScreenListener();

    int getVideoAreaBottom();

    int getVideoAreaRight();

    int getVideoAreaTop();

    Context getViewContext();
}
