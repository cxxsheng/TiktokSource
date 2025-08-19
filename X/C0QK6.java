package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.live.streampage.BroadcastRoomMediaCorePath;
import com.bytedance.android.live.broadcast.live.task.BroadcastPageCorePathWayManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QK6, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QK6 extends C0QKI implements C0QKE, C0QKA {
    public final Fragment a;
    public final C0QK9 b;
    public final C0QK8 c;
    public final C0QJO d;
    public final C280670AsY e;
    public C1453090no8 f;
    public DataCenter g;
    public C0QK1 h;
    public final C0QKJ i;
    public final BroadcastRoomMediaCorePath j;
    public final BroadcastPageCorePathWayManager k;
    public Function0<Unit> l;

    @Override // X.C0QKA
    public final void LIZ(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.c.LIZ(ctx);
    }

    @Override // X.C0QKE
    public final void LJJLIIIJJIZ(C0PH9 room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.b.LJJLIIIJJIZ(room);
    }

    @Override // X.C0QKA
    public final void onCreate() {
        this.c.onCreate();
    }

    @Override // X.C0QKA
    public final void onDestroy() {
        this.c.onDestroy();
    }

    @Override // X.C0QKA
    public final void onPause() {
        this.c.onPause();
    }

    @Override // X.C0QKA
    public final void onResume() {
        this.c.onResume();
    }

    @Override // X.C0QKA
    public final void onStart() {
        this.c.onStart();
    }

    @Override // X.C0QKA
    public final void onStop() {
        this.c.onStop();
    }

    @Override // X.C0QKA
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.c.onViewCreated(view, bundle);
    }

    @Override // X.InterfaceC1445080nbD
    public final C280670AsY LIZIZ() {
        return this.e;
    }

    @Override // X.InterfaceC1445080nbD
    public final Fragment getFragment() {
        return this.a;
    }

    @Override // X.InterfaceC1445080nbD
    public final C0QJJ getInitData() {
        return this.d;
    }

    @Override // X.InterfaceC1445080nbD
    public final <T extends C0QJJ> T LIZJ() {
        C0QJO c0qjo = this.d;
        Intrinsics.checkNotNull(c0qjo, "null cannot be cast to non-null type T of com.bytedance.android.live.broadcast.live.streampage.BroadcastStreamScene.getCurInitData");
        return c0qjo;
    }

    @Override // X.InterfaceC1445080nbD
    public final Context getContext() {
        return this.a.getContext();
    }

    @Override // X.C0QKI
    public final InterfaceC1453890npQ LIZLLL() {
        C1453090no8 c1453090no8 = this.f;
        if (c1453090no8 != null) {
            return c1453090no8;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public final DataCenter LJFF() {
        DataCenter dataCenter = this.g;
        if (dataCenter == null && (dataCenter = this.i.b) == null) {
            "Required value was null.".toString();
            throw new IllegalArgumentException("Required value was null.");
        }
        return dataCenter;
    }

    @Override // X.InterfaceC1445080nbD
    public final <T extends InterfaceC1445020nb7> T getAbility(Class<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) this.e.getAbility(key);
    }

    @Override // X.InterfaceC1445080nbD
    public final <T extends View> T findViewById(int i) {
        C0QK8 c0qk8 = this.c;
        if (c0qk8.c == null) {
            c0qk8.c = new LinkedHashMap();
        }
        T t2 = (T) ((LinkedHashMap) c0qk8.c).get(Integer.valueOf(i));
        if (t2 == null) {
            View view = c0qk8.b;
            if (view != null && (t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                c0qk8.c.put(Integer.valueOf(i), t2);
            } else {
                t2 = null;
            }
        }
        if (t2 instanceof View) {
            return t2;
        }
        return null;
    }

    public C0QK6(Fragment hostFragment) {
        C0QK9 c0qk9 = new C0QK9();
        C0QK8 c0qk8 = new C0QK8();
        Intrinsics.checkNotNullParameter(hostFragment, "hostFragment");
        this.a = hostFragment;
        this.b = c0qk9;
        this.c = c0qk8;
        this.d = new C0QJO(null);
        this.e = new C280670AsY("BroadcastStreamPage");
        C0QKJ c0qkj = new C0QKJ(this);
        c0qk8.LIZIZ(c0qkj);
        c0qk9.a.add(c0qkj);
        this.i = c0qkj;
        BroadcastRoomMediaCorePath broadcastRoomMediaCorePath = new BroadcastRoomMediaCorePath(this);
        c0qk8.LIZIZ(broadcastRoomMediaCorePath);
        c0qk9.a.add(broadcastRoomMediaCorePath);
        this.j = broadcastRoomMediaCorePath;
        BroadcastPageCorePathWayManager broadcastPageCorePathWayManager = new BroadcastPageCorePathWayManager(this);
        c0qk8.LIZIZ(broadcastPageCorePathWayManager);
        c0qk9.a.add(broadcastPageCorePathWayManager);
        this.k = broadcastPageCorePathWayManager;
    }

    @Override // X.C0QKI
    public final InterfaceC638270Oty LJ(Class c, Object caller) {
        C0QK1 c0qk1;
        Intrinsics.checkNotNullParameter(caller, "caller");
        Intrinsics.checkNotNullParameter(c, "c");
        if (Intrinsics.areEqual(c, InterfaceC672660QJx.class) && (c0qk1 = this.h) != null) {
            return c0qk1;
        }
        return super.LJ(c, caller);
    }
}
