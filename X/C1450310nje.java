package X;

import Y.ACListenerS206S0000000_30;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.broadcast.bgbroadcast.game.projection.GameLiveErrorInterceptor;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.livesdk.floatwindow.PermissionUtil;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nje, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final /* synthetic */ class C1450310nje implements InterfaceC1450320njf {
    public final /* synthetic */ ServiceConnectionC1450290njc LIZ;

    public /* synthetic */ C1450310nje(ServiceConnectionC1450290njc serviceConnectionC1450290njc) {
        this.LIZ = serviceConnectionC1450290njc;
    }

    public final void LIZ(int i) {
        ServiceConnectionC1450290njc serviceConnectionC1450290njc = this.LIZ;
        serviceConnectionC1450290njc.getClass();
        ALogger.d("BgBroadcastFragment", "room close onLiveFinished");
        serviceConnectionC1450290njc.a.OV(false);
        final C1450730nkK c1450730nkK = serviceConnectionC1450290njc.a;
        GameLiveErrorInterceptor gameLiveErrorInterceptor = c1450730nkK.v;
        if ((gameLiveErrorInterceptor != null && gameLiveErrorInterceptor.LIZJ()) || i != 8 || PermissionUtil.hasOverlayPermission(c1450730nkK.getContext())) {
            return;
        }
        c1450730nkK.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0nj7
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public void onResume() throws JSONException {
                String idStr;
                String idStr2;
                Room room = c1450730nkK.N;
                if (room != null && (idStr2 = room.getIdStr()) != null) {
                    JSONObject jSONObject = new JSONObject();
                    BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr2);
                    C936910aNa.LJIIIIZZ("ttlive_anchor_screenshot_track", 202, jSONObject);
                }
                Room room2 = c1450730nkK.N;
                if (room2 != null && (idStr = room2.getIdStr()) != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    BaseMonitor.LJIILJJIL(jSONObject2, "room_id", idStr);
                    LiveTracingMonitor.LJIIIIZZ("ttlive_anchor_gamelive_track", C1448580ngr.LIZ, 202, 0L, jSONObject2);
                }
                LiveDialog.Builder builder = new LiveDialog.Builder(c1450730nkK.getActivity(), 0);
                builder.LJI(R.string.__res_0x7f11ac33);
                builder.LIZ.LIZLLL = C1621630sBy.LJJIII(R.string.__res_0x7f11ac30);
                builder.LIZIZ(0, R.string.__res_0x7f11ac32, new ACListenerS206S0000000_30(6));
                builder.LJIIIIZZ(false);
                c1450730nkK.getLifecycle().removeObserver(this);
            }
        });
    }
}
