package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.scope.global.IBroadcastInitService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.broadcast.v2.path.ShellPageCorePathWayManager;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0no2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1453030no2 extends C0QKI implements C0QKA, WeakHandler.IHandler {
    public final C04YA a;
    public final C0QKB b;
    public boolean c;
    public boolean d;
    public final C1453160noF e;
    public final C280670AsY f;
    public final Lazy g;
    public final Lazy h;
    public final WeakHandler i;
    public final C1453080no7 j;
    public final ShellPageCorePathWayManager k;
    public final PluginProperty<String> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f3360m;

    public final void LJFF(C0QKA d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.b.LIZIZ(d);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // X.C0QKA
    public final void onCreate() {
        this.b.onCreate();
    }

    @Override // X.C0QKA
    public final void onPause() {
        this.b.onPause();
    }

    @Override // X.C0QKA
    public final void onResume() {
        this.b.onResume();
    }

    @Override // X.C0QKA
    public final void onStart() {
        this.b.onStart();
    }

    @Override // X.C0QKA
    public final void onStop() {
        this.b.onStop();
    }

    @Override // X.C0QKA
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.b.onViewCreated(view, bundle);
    }

    @Override // X.InterfaceC1445080nbD
    public final C280670AsY LIZIZ() {
        return this.f;
    }

    @Override // X.InterfaceC1445080nbD
    public final Fragment getFragment() {
        return this.a;
    }

    @Override // X.InterfaceC1445080nbD
    public final C0QJJ getInitData() {
        return this.e;
    }

    @Override // X.InterfaceC1445080nbD
    public final <T extends C0QJJ> T LIZJ() {
        C1453160noF c1453160noF = this.e;
        Intrinsics.checkNotNull(c1453160noF, "null cannot be cast to non-null type T of com.bytedance.android.livesdk.chatroom.broadcast.v2.scene.BroadcastShellScene.getCurInitData");
        return c1453160noF;
    }

    @Override // X.C0QKI
    public final InterfaceC1453890npQ LIZLLL() {
        return LJII();
    }

    @Override // X.InterfaceC1445080nbD
    public final Context getContext() {
        return this.a.getContext();
    }

    public final InterfaceC1453780npF LJII() {
        return (InterfaceC1453780npF) this.h.getValue();
    }

    @Override // X.C0QKA
    public final void onDestroy() {
        if (this.d) {
            LJII().stop("Shell");
            ((InterfaceC1452270nmo) this.g.getValue()).stop("Shell");
            ALogger.i("LiveBroadcastFunctionBridge", "has Destroy. when all in one mode.");
        } else {
            QmiHandler.removeCallbacksAndMessages2(this.i, null);
            this.b.onDestroy();
            if (!this.e.LIZ) {
                LJII().stop("ShellDirect");
                ((InterfaceC1452270nmo) this.g.getValue()).stop("Shell");
            }
        }
    }

    @Override // X.InterfaceC1445080nbD
    public final <T extends InterfaceC1445020nb7> T getAbility(Class<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) this.f.getAbility(key);
    }

    @Override // X.InterfaceC1445080nbD
    public final <T extends View> T findViewById(int i) {
        C0QKB c0qkb = this.b;
        if (c0qkb.c == null) {
            c0qkb.c = new LinkedHashMap();
        }
        T t2 = (T) ((LinkedHashMap) c0qkb.c).get(Integer.valueOf(i));
        if (t2 == null) {
            View view = c0qkb.b;
            if (view != null && (t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                c0qkb.c.put(Integer.valueOf(i), t2);
            } else {
                t2 = null;
            }
        }
        if (t2 instanceof View) {
            return t2;
        }
        return null;
    }

    @Override // X.C0QKA
    public final void LIZ(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ((InterfaceC1452270nmo) this.g.getValue()).start("Shell");
        this.e.LJIILIIL = System.currentTimeMillis();
        C1479200oUF.LIZ.startRecord("inter_load_total");
        this.b.LIZ(ctx);
        C1453080no7 c1453080no7 = this.j;
        Object value = this.f3360m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        DataCenter dataCenter = (DataCenter) value;
        c1453080no7.getClass();
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        c1453080no7.b = dataCenter;
        InterfaceC1453780npF interfaceC1453780npFLJII = LJII();
        Object value2 = this.f3360m.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        interfaceC1453780npFLJII.setDataCenter((DataCenter) value2);
    }

    public C1453030no2(C04YA hostFragment) {
        C0QKB c0qkb = new C0QKB();
        Intrinsics.checkNotNullParameter(hostFragment, "hostFragment");
        this.a = hostFragment;
        this.b = c0qkb;
        IBroadcastInitService iBroadcastInitService = (IBroadcastInitService) ServiceManager.getService(IBroadcastInitService.class);
        if (iBroadcastInitService != null) {
            iBroadcastInitService.start("ShellScene");
        }
        this.e = new C1453160noF(0);
        this.f = new C280670AsY("BroadcastStreamPage");
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 658));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 660));
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "BroadcastShellScene_<init>_mWeakHandler");
        this.i = weakHandler;
        C1453080no7 c1453080no7 = new C1453080no7(this);
        LJFF(c1453080no7);
        this.j = c1453080no7;
        ShellPageCorePathWayManager shellPageCorePathWayManager = new ShellPageCorePathWayManager(this);
        c0qkb.LIZIZ(shellPageCorePathWayManager);
        this.k = shellPageCorePathWayManager;
        this.l = new PluginProperty<>("live_preview_stream_info", "");
        this.f3360m = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 659));
    }

    public final void LJI(Map<String, String> map) {
        C04YA c04ya;
        FragmentActivity activity;
        FragmentActivity activity2;
        FragmentActivity activity3;
        InterfaceC1449930nj2 interfaceC1449930nj2;
        if (this.e.LIZ && ((interfaceC1449930nj2 = (InterfaceC1449930nj2) LJII().LIZLLL(Reflection.getOrCreateKotlinClass(InterfaceC1449930nj2.class))) == null || interfaceC1449930nj2.getRoom() == null)) {
            ALogger.i("LiveBroadcastFunctionBridge", "onDestroy before finish. when all in one mode.");
            onDestroy();
            this.d = true;
        }
        if (C1559805wv.LIZ.getValue().booleanValue() && this.e.LIZIZ) {
            Intent intent = new Intent();
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    intent.putExtra(entry.getKey(), entry.getValue());
                }
            }
            C04YA c04ya2 = this.a;
            if (c04ya2 != null && (activity3 = c04ya2.getActivity()) != null) {
                activity3.setResult(-1, intent);
            }
        }
        C04YA c04ya3 = this.a;
        if (c04ya3 != null && (activity2 = c04ya3.getActivity()) != null) {
            activity2.finish();
        }
        if (C1559805wv.LIZ.getValue().booleanValue() && this.e.LIZIZ && (c04ya = this.a) != null && (activity = c04ya.getActivity()) != null) {
            activity.overridePendingTransition(0, R.anim.__res_0x7f0104a3);
        }
    }
}
