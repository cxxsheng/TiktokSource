package X;

import com.bytedance.android.live.ai.impl.recognition.asr.reporter.Api;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Ztv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C918520Ztv {
    public final List<InterfaceC918770ZuK> LIZ = new ArrayList();

    public final void LIZ(final C918600Zu3 c918600Zu3) {
        ((Api) LiveClient.get().getService(Api.class)).report("https://webcast.amemv.com/webcast/review/client_ai/upload_asr_result", c918600Zu3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C918670ZuA>() { // from class: X.0Ztz
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
                HashMap map = new HashMap();
                map.put("position", ProfileManager.VERSION);
                map.put("status", ProfileManager.VERSION);
                C2359291HGy.LIZLLL().sendLog("livesdk_client_asr_report", map, Room.class);
            }

            @Override // io.reactivex.Observer
            public final void onNext(C918670ZuA c918670ZuA) {
                C918670ZuA c918670ZuA2 = c918670ZuA;
                HashMap map = new HashMap();
                map.put("position", ProfileManager.VERSION);
                map.put("status", "0");
                C2359291HGy.LIZLLL().sendLog("livesdk_client_asr_report", map, Room.class);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("id= ");
                sb.append(c918600Zu3.LIZ());
                sb.append(", asr result report state, code = ");
                sb.append(c918670ZuA2.LIZ());
                sb.append(", msg = ");
                sb.append(c918670ZuA2.LIZJ());
                C918790ZuM.LIZ("ASR-Reporter", StringBuilderCache.release(sb));
                Iterator it = ((ArrayList) this.b.LIZ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC918770ZuK) it.next()).LJ(c918600Zu3, c918670ZuA2.LIZIZ());
                }
            }
        });
    }
}
