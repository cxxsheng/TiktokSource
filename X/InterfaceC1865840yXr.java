package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.PushType;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0yXr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1865840yXr {
    void A0(C400190Ffq c400190Ffq);

    void B0(FragmentActivity fragmentActivity, InterfaceC1866490yYu interfaceC1866490yYu);

    boolean C0();

    int D0();

    boolean E0(FragmentActivity fragmentActivity);

    boolean F0();

    void G0(C1721390ums c1721390ums);

    void H0(InterfaceC389900FAj interfaceC389900FAj);

    boolean I0(FragmentActivity fragmentActivity);

    String J0(FragmentActivity fragmentActivity);

    void K0(FragmentActivity fragmentActivity, InterfaceC1866490yYu interfaceC1866490yYu);

    void L0();

    int LIZIZ();

    boolean LIZJ();

    void M0(Context context, Map map);

    String N0();

    void O0(Context context, Intent intent);

    Intent P0(Activity activity, Uri uri, PushType pushType);

    void Q0();

    boolean R0();

    int S();

    void S0(C15AE c15ae);

    Aweme T(FragmentActivity fragmentActivity);

    void T0();

    boolean U(Activity activity);

    void U0();

    String[] V();

    boolean V0();

    String W(Context context);

    void W0(FragmentActivity fragmentActivity);

    boolean X(Context context);

    void X0();

    boolean Y();

    boolean Y0(Integer num);

    void Z(String str);

    boolean Z0();

    boolean a0(int i, String str);

    C1865850yXs a1(Fragment fragment);

    boolean b0(Activity activity);

    Integer b1();

    void c0();

    void c1();

    C961160b0h d0();

    void d1(TextView textView, View view, TextView textView2, boolean z);

    void e0(DuxBadgeView duxBadgeView, String str);

    boolean e1(Integer num);

    void f0(C2247941Crt c2247941Crt);

    boolean f1();

    boolean findBusinessIdsFromCacheData(List<String> list);

    void g0(Function0<Unit> function0);

    void g1();

    Intent getMainActivityIntent(Context context);

    String h0();

    void h1();

    String i0();

    boolean isDialogShowing();

    boolean isMainActivity(Activity activity);

    void j0();

    void k0();

    void l0();

    void log(String str);

    boolean m0(Long l);

    void n0();

    C1721260umf o0(InterfaceC1728110uxi interfaceC1728110uxi);

    int p0();

    void q0(AnonymousClass1585 anonymousClass1585);

    void r0(C783650Uhs c783650Uhs, String str, Long l, Function0<Unit> function0);

    void request();

    int s0();

    void t0(Message message, String str, String str2, String str3, String str4);

    void u0();

    Observable v0(int i, String str, int i2, String str2);

    LiveData<Boolean> videoRecordFragmentState();

    C1737770vDI w0();

    void x0();

    void y0(FragmentActivity fragmentActivity);

    void z0(InterfaceC559030LpS interfaceC559030LpS, Context context);
}
