package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06RZ, reason: invalid class name */
/* loaded from: classes34.dex */
public abstract class C06RZ implements InterfaceC1791606tD<InterfaceC1792606tN>, Observer<KVData>, InterfaceC1792606tN {
    public final C1792506tM a;
    public final DataCenter b;
    public LiveMode c;
    public boolean d;
    public boolean e;
    public IRoom f;

    public C06RZ(C1792506tM env) {
        Intrinsics.checkNotNullParameter(env, "env");
        this.a = env;
        DataCenter dataCenter = env.LIZ;
        this.b = dataCenter;
        this.e = true;
        this.c = (LiveMode) dataCenter.get("data_live_mode", (String) LiveMode.VIDEO);
        Object obj = dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.d = ((Boolean) obj).booleanValue();
        Object obj2 = dataCenter.get("data_is_portrait", (String) Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        this.e = ((Boolean) obj2).booleanValue();
        this.f = (IRoom) dataCenter.get("data_room");
    }
}
