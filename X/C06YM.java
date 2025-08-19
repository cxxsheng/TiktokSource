package X;

import android.view.View;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;

/* renamed from: X.06YM, reason: invalid class name */
/* loaded from: classes34.dex */
public interface C06YM {
    void LIZ(PlayerViewControl.KEY key, boolean z);

    void LIZIZ(C06YQ c06yq);

    void LIZJ(PlayerViewControl.KEY key, boolean z);

    void LIZLLL(float f, View view, InterfaceC1668106Yi interfaceC1668106Yi, PlayerViewControl.KEY key, PlayerViewControl.Style style, PlayerViewControl.Type type, boolean z, boolean z2, boolean z3);

    void LJ(PlayerViewControl.KEY key);

    void LJFF(Widget widget);

    NextLiveData<Integer> LJI(PlayerViewControl.KEY key);

    void LJII(C1705606fL c1705606fL);

    void changeVisibilityStatus();

    void clearControlWidget();

    boolean getLockStatus();

    boolean getVisibilityStatus();

    WidgetManager getWidgetManager();

    void markVisibilityStatusChangeByUser();

    C06YB provideContext();

    void releaseService();

    void resetHideTask();

    void setVisibilityStatus(boolean z);
}
