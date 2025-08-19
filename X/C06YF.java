package X;

import com.bytedance.android.live.room.api.visibilitycontrol.LiveVisibilityControl;
import com.bytedance.ies.sdk.widgets.NextLiveData;

/* renamed from: X.06YF, reason: invalid class name */
/* loaded from: classes34.dex */
public interface C06YF {
    void Aa(LiveVisibilityControl.KEY key, boolean z, long j);

    NextLiveData<Integer> Pa(LiveVisibilityControl.KEY key);

    void addControlItem(C06YP c06yp);

    void removeControlItem(LiveVisibilityControl.KEY key);
}
