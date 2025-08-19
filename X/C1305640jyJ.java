package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.teen.host.utils.TeenPluginManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jyJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1305640jyJ {
    public final FragmentActivity LIZ;
    public final int LIZIZ;
    public Fragment LIZJ;

    public C1305640jyJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = R.id.qd__res_0x7f0a6d04;
    }

    public final void LIZIZ(Bundle arguments, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        FragmentManager supportFragmentManager = this.LIZ.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("TAG_FRAGMENT_MAIN");
        if (fragmentFindFragmentByTag == null) {
            fragmentFindFragmentByTag = LIZ(z, z2, false);
        }
        if (fragmentFindFragmentByTag.getFragmentManager() == null || !fragmentFindFragmentByTag.isStateSaved()) {
            fragmentFindFragmentByTag.setArguments(arguments);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showTeenMainFragment ");
        sb.append(fragmentFindFragmentByTag);
        C405450FoK.LIZ(4, "MainFragmentSwitchHelper", StringBuilderCache.release(sb));
        this.LIZJ = fragmentFindFragmentByTag;
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.replace(this.LIZIZ, fragmentFindFragmentByTag, "TAG_FRAGMENT_MAIN");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        if (!z) {
            String str = TeenPluginManager.LIZ;
            TeenPluginManager.LJFF = System.currentTimeMillis();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.Boolean] */
    public static Fragment LIZ(boolean z, boolean z2, boolean z3) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String str;
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getTeenMainFragment usePlugin = ");
        sb.append(z);
        C405450FoK.LIZ(4, "MainFragmentSwitchHelper", StringBuilderCache.release(sb));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue() && !z3) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (z) {
                str2 = "plugin";
            } else {
                str2 = "fallback";
            }
            eventMapBuilderNewBuilder.appendParam("enter_mode", str2);
            eventMapBuilderNewBuilder.appendParam("is_after_force_update", Boolean.valueOf(z2));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_plugin_enter_state", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.host.utils.MainFragmentSwitchHelper", "com.ss.android.ugc.aweme.teen.host.utils.MainFragmentSwitchHelper", "mobPluginEnterState", "(ZZ)V", "0");
        }
        if (z) {
            str = "com.ss.android.ugc.aweme.teen.homepage.ui.TeenMainFragment";
        } else {
            str = "com.ss.android.ugc.aweme.teen.fallback.TeenMainFallbackFragment";
        }
        Constructor constructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).getConstructor(new Class[0]);
        Intrinsics.checkNotNullExpressionValue(constructor, "getConstructor(...)");
        Object objNewInstance = constructor.newInstance(new Object[0]);
        Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        return (Fragment) objNewInstance;
    }
}
