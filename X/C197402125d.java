package X;

import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.GameOrientation;
import com.bytedance.gamecp.cloudgame_impl.float_view.CloudGameLynxDialog;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFloatViewHelper;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.125d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197402125d implements C129V {
    public GameOrientation b;
    public InterfaceC197421125w c;
    public boolean d;
    public final String a = "CloudGameOrientationProvider";
    public GameOrientation e = GameOrientation.UNKNOWN;
    public final List<WeakReference<Function1<GameOrientation, Unit>>> f = new ArrayList();

    @Override // X.C129V
    public final void onRemove() {
        this.c = null;
    }

    @Override // X.C129V
    public final void LIZ(InterfaceC197421125w runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        this.c = runtime;
    }

    public final void LIZLLL(Boolean bool, Function1<? super GameOrientation, Unit> function1) {
        GameOrientation gameOrientation;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveScreenRotation :");
        sb.append(bool);
        C197347123a.LIZLLL(str, StringBuilderCache.release(sb));
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                gameOrientation = GameOrientation.LANDSCAPE;
            } else {
                gameOrientation = GameOrientation.PORTRAIT;
            }
            String str2 = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onReceiveScreenRotation then change:");
            sb2.append(gameOrientation);
            sb2.append("  <= cur:");
            sb2.append(this.b);
            sb2.append("  curAty:");
            sb2.append(this.e);
            C197347123a.LIZLLL(str2, StringBuilderCache.release(sb2));
            LIZIZ(gameOrientation, true, function1);
        }
    }

    public final void LIZIZ(GameOrientation gameOrientation, boolean z, Function1<? super GameOrientation, Unit> function1) {
        Activity activity;
        Activity activity2;
        InterfaceC197421125w interfaceC197421125w;
        AnonymousClass1258 anonymousClass1258LJJIJL;
        CloudGameFloatViewHelper cloudGameFloatViewHelper;
        Intrinsics.checkNotNullParameter(gameOrientation, "gameOrientation");
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkOrInitOrientation aty: ");
        sb.append(this.e);
        sb.append(" => will set: ");
        sb.append(gameOrientation);
        C197347123a.LIZLLL(str, StringBuilderCache.release(sb));
        if (gameOrientation == GameOrientation.UNKNOWN) {
            if (function1 != null) {
                function1.invoke(gameOrientation);
                return;
            }
            return;
        }
        this.b = gameOrientation;
        GameOrientation gameOrientation2 = this.e;
        if (gameOrientation2 == gameOrientation) {
            if (function1 != null) {
                function1.invoke(gameOrientation2);
                return;
            }
            return;
        }
        this.d = z;
        if (z && (interfaceC197421125w = this.c) != null && (anonymousClass1258LJJIJL = interfaceC197421125w.LJJIJL()) != null && (cloudGameFloatViewHelper = anonymousClass1258LJJIJL.LIZJ) != null) {
            CloudGameLynxDialog cloudGameLynxDialog = cloudGameFloatViewHelper.v;
            if (cloudGameLynxDialog != null) {
                cloudGameLynxDialog.dismissAllowingStateLoss();
            }
            cloudGameFloatViewHelper.a.LJIILJJIL.LJIIJ();
            cloudGameFloatViewHelper.f7537t.onNext(Boolean.FALSE);
        }
        ((ArrayList) this.f).add(new WeakReference(function1));
        int i = C0X51.LIZ[gameOrientation.ordinal()];
        Context context = null;
        if (i != 1) {
            if (i == 2) {
                InterfaceC197421125w interfaceC197421125w2 = this.c;
                if (interfaceC197421125w2 != null) {
                    context = interfaceC197421125w2.context();
                }
                if ((context instanceof Activity) && (activity2 = (Activity) context) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity2, 6);
                    return;
                }
                return;
            }
            return;
        }
        InterfaceC197421125w interfaceC197421125w3 = this.c;
        if (interfaceC197421125w3 != null) {
            context = interfaceC197421125w3.context();
        }
        if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(activity, 1);
    }
}
