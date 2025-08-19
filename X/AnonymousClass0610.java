package X;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.live.revlink.impl.control.LinkRevControlWidget;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;

/* renamed from: X.0610, reason: invalid class name */
/* loaded from: classes34.dex */
public interface AnonymousClass0610 {
    void LLL(IRoom iRoom);

    void LLLF(C20993716yq c20993716yq);

    LinkRevControlWidget getWidget();

    void notifySeiForMonitor(String str);

    void onRoomRootViewTouchEvent(View view, MotionEvent motionEvent);

    void onSei(String str);
}
