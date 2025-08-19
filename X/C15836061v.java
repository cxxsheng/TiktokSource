package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.061v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15836061v implements InterfaceC15840061z, Observer<KVData> {
    public final MutableLiveData<VideoViewParams> a;

    @Override // X.InterfaceC15840061z
    public final MutableLiveData<VideoViewParams> getParams() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C15836061v(DataCenter dataCenter) {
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
