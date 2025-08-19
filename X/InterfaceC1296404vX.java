package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.functions.Function0;

/* renamed from: X.04vX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public interface InterfaceC1296404vX {
    void Vp(IRoom iRoom, Function0 function0, Bundle bundle);

    View backToMainView();

    boolean fragmentIsVisible();

    IRoom getCurRoom();

    boolean onBackPressed();

    void onHideFragment();

    void onHideInteractionFragment();

    Fragment self();

    void setDataCenter(DataCenter dataCenter);

    void setMicRoomNotLoyalUser(boolean z);
}
