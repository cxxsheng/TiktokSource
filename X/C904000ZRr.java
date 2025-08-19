package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.feedback.condition.trigger.base.TriggerId;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.Pair;
import kotlin.TuplesKt;

/* renamed from: X.0ZRr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C904000ZRr extends C0ZS3<Object> implements Observer<KVData> {
    public final DataCenter c;
    public final TriggerId d = TriggerId.LIVE_END;

    @Override // X.C0ZS4
    public final TriggerId getId() {
        return this.d;
    }

    @Override // X.C0ZS3, X.C0ZS4
    public final void reset() {
        super.reset();
        DataCenter dataCenter = this.c;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    @Override // X.C0ZS3, X.C0ZS4
    public final void startObserve() {
        super.startObserve();
        DataCenter dataCenter = this.c;
        if (dataCenter != null) {
            dataCenter.observe("cmd_on_live_end_fragment_show", this);
        }
    }

    public C904000ZRr(DataCenter dataCenter) {
        this.c = dataCenter;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        String idStr;
        Room room;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -170252752 && key.equals("cmd_on_live_end_fragment_show")) {
            Pair<String, ? extends Object>[] pairArr = new Pair[1];
            DataCenter dataCenter = this.c;
            if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
                idStr = room.getIdStr();
            } else {
                idStr = null;
            }
            pairArr[0] = TuplesKt.to("roomId", idStr);
            LIZJ("on action：关播", pairArr);
            ALogger.d("BaseFeedbackTrigger", "on action：关播");
            LJ(null);
        }
    }
}
