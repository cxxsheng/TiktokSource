package X;

import Y.AObjectS160S0100000_22;
import com.bytedance.android.live.platformplayer.panel.StreamAutoAdapterService;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ZNM, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZNM {
    public final StreamAutoAdapterService LIZ;
    public WeakReference<DataCenter> LIZIZ;
    public WeakReference<LivePlayerView> LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public volatile String LJII;
    public JSONObject LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final AObjectS160S0100000_22 LJIIJ;
    public final AObjectS160S0100000_22 LJIIJJI;

    public C0ZNM() {
        StreamAutoAdapterService adapterService = StreamAutoAdapterService.a;
        Intrinsics.checkNotNullParameter(adapterService, "adapterService");
        this.LIZ = adapterService;
        this.LIZIZ = new WeakReference<>(null);
        this.LIZJ = new WeakReference<>(null);
        this.LIZLLL = "link";
        this.LJ = "banned";
        this.LJFF = "pause";
        this.LJI = "";
        this.LJII = "";
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(398));
        this.LJIIJ = new AObjectS160S0100000_22(this, 25);
        this.LJIIJJI = new AObjectS160S0100000_22(this, 26);
    }

    public final boolean LIZ(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        String str;
        int iOptInt = 0;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("heart_beat")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(MiPushMessage.KEY_CONTENT)) == null) {
            return false;
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("anchor_stream_status");
        if (jSONObjectOptJSONObject3 != null) {
            iOptInt = jSONObjectOptJSONObject3.optInt("status", 0);
        }
        if (Intrinsics.areEqual(this.LJII, this.LIZLLL) && iOptInt == 0) {
            return true;
        }
        if (iOptInt != 1) {
            if (iOptInt != 2) {
                str = "";
            } else {
                str = this.LJ;
            }
        } else {
            str = this.LJFF;
        }
        this.LJII = str;
        return true;
    }
}
