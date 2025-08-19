package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.MultiCameraLinkedRoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;

/* renamed from: X.07Jj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1884007Jj {
    void LIZ(DataCenter dataCenter, Observer<KVData> observer);

    boolean LIZIZ(DataCenter dataCenter);

    NextLiveData<Boolean> LIZJ();

    void LIZLLL(DataCenter dataCenter, MultiCameraLinkedRoomContext multiCameraLinkedRoomContext);

    MutableLiveData<Boolean> LJFF();

    void LJII(int i, DataCenter dataCenter);
}
