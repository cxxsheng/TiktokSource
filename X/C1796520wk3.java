package X;

import com.bytedance.bdp.app.live.BdpLiveService;
import com.bytedance.bdp.app.live.MediaStateListener;
import com.bytedance.bdp.app.live.OperateResultListener;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wk3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1796520wk3 implements BdpLiveService {
    public final ArrayList<MediaStateListener> a = new ArrayList<>();

    @Override // com.bytedance.bdp.app.live.BdpLiveService
    public final boolean checkMediaPermission(int i) {
        return true;
    }

    @Override // com.bytedance.bdp.app.live.BdpLiveService
    public final int getMediaState(int i) {
        return 1;
    }

    @Override // com.bytedance.bdp.app.live.BdpLiveService
    public final void registerMediaStateListener(int i, MediaStateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.a.contains(listener)) {
            return;
        }
        this.a.add(listener);
    }

    @Override // com.bytedance.bdp.app.live.BdpLiveService
    public final boolean operateMedia(final int i, final int i2, final OperateResultListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        BdpPool.postLogic(1000L, new Runnable() { // from class: X.0wk2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                OperateResultListener operateResultListener = listener;
                JSONObject jSONObjectPutOpt = new JSONObject().putOpt("errCode", 1000).putOpt("mediaType", Integer.valueOf(i)).putOpt("operateType", Integer.valueOf(i2));
                Intrinsics.checkNotNullExpressionValue(jSONObjectPutOpt, "JSONObject()\n           …PERATE_TYPE, operateType)");
                operateResultListener.onResult(jSONObjectPutOpt);
                ArrayList<MediaStateListener> arrayList = this.a;
                int i3 = i;
                int i4 = i2;
                Iterator<MediaStateListener> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().onStateChanged(i3, i4);
                }
            }
        });
        return false;
    }
}
