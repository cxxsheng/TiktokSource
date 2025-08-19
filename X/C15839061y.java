package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.061y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15839061y implements Observer<KVData> {
    public final MutableLiveData<VideoViewParams> a;

    /* JADX WARN: Multi-variable type inference failed */
    public C15839061y(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        MutableLiveData<VideoViewParams> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        if (dataCenter.get("live_render_view_params", (String) null) != null) {
            mutableLiveData.setValue(dataCenter.get("live_render_view_params", (String) null));
        }
        dataCenter.observe("live_render_view_params", this);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Object data;
        KVData kVData = (KVData) obj;
        if (kVData != null && (data = kVData.getData(null)) != null && Intrinsics.areEqual(kVData.getKey(), "live_render_view_params")) {
            LiveData liveData = this.a;
            if (!Intrinsics.areEqual(liveData.getValue(), data)) {
                liveData.setValue(data);
            }
        }
    }
}
