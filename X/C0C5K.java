package X;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.Widget;

/* renamed from: X.0C5K, reason: invalid class name */
/* loaded from: classes52.dex */
public interface C0C5K {
    void LJLJJI(IRoom iRoom);

    void LJLLJ(IRoom iRoom);

    void LLF(int i, Integer num, String str, Boolean bool);

    void a9(C078W c078w);

    Widget getWidget();

    boolean interceptCloseRoom(Runnable runnable, boolean z);

    void onRoomRootViewTouchEvent(View view, MotionEvent motionEvent);

    void onSei(String str, C0C61 c0c61);

    void setSource(String str);

    void wc();
}
