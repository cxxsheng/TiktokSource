package com.bytedance.android.gamecp.business.download;

import X.C0PLD;
import X.C11SZ;
import X.C19540711Qk;
import X.C19545211Sd;
import X.C826890WPc;
import X.InterfaceC19541111Qo;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes35.dex */
public final class InstallTipsManager implements ByteXGenericLifecycleObserver {
    public Context a;
    public final String b = "InstallTipsManager";
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(40));

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Lifecycle LIZ() {
        FragmentActivity fragmentActivityLIZIZ;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Lifecycle lifecycle2;
        LifecycleOwner lifecycleOwner2;
        Object obj = this.a;
        if (((obj instanceof LifecycleOwner) && (lifecycleOwner2 = (LifecycleOwner) obj) != null && (lifecycle2 = lifecycleOwner2.getLifecycle()) != null) || ((fragmentActivityLIZIZ = C0PLD.LIZIZ(this.a)) != null && (lifecycle2 = fragmentActivityLIZIZ.getLifecycle()) != null)) {
            return lifecycle2;
        }
        Activity topActivity = HostProxy.getHostService().getHostAppService().getTopActivity();
        this.a = topActivity;
        if ((topActivity instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) topActivity) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            return lifecycle;
        }
        FragmentActivity fragmentActivityLIZIZ2 = C0PLD.LIZIZ(this.a);
        if (fragmentActivityLIZIZ2 == null) {
            return null;
        }
        return fragmentActivityLIZIZ2.getLifecycle();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() throws JSONException {
        final long jLongValue;
        String string = C826890WPc.LIZIZ().getString("gamecp.install_fail_tips", "");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        Intrinsics.checkNotNull(string);
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{"_"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 3) {
            return;
        }
        final String str = (String) listSplit$default.get(0);
        final String str2 = (String) listSplit$default.get(1);
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull((String) listSplit$default.get(2));
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        if (System.currentTimeMillis() - jLongValue < 1000) {
            return;
        }
        Lifecycle lifecycleLIZ = LIZ();
        if (lifecycleLIZ != null) {
            lifecycleLIZ.removeObserver(this);
        }
        if (HostProxy.getHostService().getLiveService().LIZJ() == null) {
            return;
        }
        C11SZ c11sz = C11SZ.LIZ;
        final int iLJ = c11sz.getValue().LJ() * 60 * 1000;
        final boolean zLIZIZ = c11sz.getValue().LIZIZ();
        final boolean zLIZ = c11sz.getValue().LIZ();
        C19540711Qk.LIZ.LJI(this.a, str2, new InterfaceC19541111Qo<C19545211Sd>() { // from class: X.11SX
            @Override // X.InterfaceC19541111Qo
            public final void onResult(C19545211Sd c19545211Sd) {
                InterfaceC19606011gV interfaceC19606011gV;
                if (c19545211Sd != null) {
                    if (zLIZIZ && System.currentTimeMillis() - jLongValue > iLJ) {
                        InterfaceC19606011gV interfaceC19606011gV2 = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
                        if (interfaceC19606011gV2 != null) {
                            interfaceC19606011gV2.showInstallIntroCard(str, str2, false);
                            return;
                        }
                        return;
                    }
                    if (!zLIZ || System.currentTimeMillis() - jLongValue > iLJ || (interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class)) == null) {
                        return;
                    }
                    interfaceC19606011gV.showInstallIntroCard(str, str2, true);
                }
            }
        });
    }
}
