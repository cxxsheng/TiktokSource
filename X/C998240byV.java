package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.hlightlightdialog.NearbyHighlightStyleDialog;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0byV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C998240byV extends ViewModel {
    public final MutableLiveData<HashMap<String, NearbyHighlightStyleDialog>> a;

    public C998240byV() {
        MutableLiveData<HashMap<String, NearbyHighlightStyleDialog>> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        mutableLiveData.setValue(new HashMap<>());
    }

    public final NearbyHighlightStyleDialog Yk1(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        HashMap<String, NearbyHighlightStyleDialog> value = this.a.getValue();
        if (value != null) {
            return value.get(sessionId);
        }
        return null;
    }

    public final void Zk1(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        HashMap<String, NearbyHighlightStyleDialog> value = this.a.getValue();
        if (value != null) {
            NearbyHighlightStyleDialog nearbyHighlightStyleDialogRemove = value.remove(sessionId);
            if (nearbyHighlightStyleDialogRemove != null && nearbyHighlightStyleDialogRemove.isShowing()) {
                nearbyHighlightStyleDialogRemove.dismiss();
            }
            this.a.setValue(value);
        }
    }
}
