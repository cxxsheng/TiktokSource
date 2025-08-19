package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.abscontainer.arch.core.starter.PageInfo;
import com.bytedance.android.shopping.abscontainer.arch.core.starter.QueryFetcher;
import com.bytedance.android.shopping.abscontainer.arch.platform.container.PlatformPanelContainer;
import java.lang.reflect.InvocationTargetException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Drj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C356600Drj {
    public final C350180DhN LIZ;
    public final Context LIZIZ;
    public C356580Drh<?, ?> LIZJ;
    public final C356920DsF LIZLLL;
    public final QueryFetcher LJ;
    public boolean LJFF;

    public final void LIZ() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        DialogFragment dialogFragment;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        this.LIZLLL.LIZ.LIZ = Long.valueOf(System.currentTimeMillis());
        C356870DsA.LIZ.put(this.LIZ.LIZ.getSessionID(), this);
        this.LIZLLL.LIZ.LIZIZ = Long.valueOf(System.currentTimeMillis());
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(this, 143);
        ALambdaS480S0200000_7 aLambdaS480S0200000_7 = new ALambdaS480S0200000_7((Function0) aLambdaS838S0100000_7, (Function0<Unit>) this, (C356600Drj) 18);
        ALambdaS480S0200000_7 aLambdaS480S0200000_72 = new ALambdaS480S0200000_7((Function0) aLambdaS838S0100000_7, (Function0<Unit>) this, (C356600Drj) 17);
        this.LIZLLL.LIZ.LIZIZ = Long.valueOf(System.currentTimeMillis());
        this.LJ.LIZ(aLambdaS480S0200000_7, aLambdaS480S0200000_72);
        this.LIZLLL.LIZ.LIZLLL = Long.valueOf(System.currentTimeMillis());
        if (AbstractActivityC356590Dri.class.isAssignableFrom(this.LIZ.LIZJ)) {
            Context context = this.LIZIZ;
            C350180DhN c350180DhN = this.LIZ;
            Class<?> containerClass = c350180DhN.LIZJ;
            Object pageInfo = c350180DhN.LIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(containerClass, "containerClass");
            Intrinsics.checkNotNullParameter(pageInfo, "pageInfo");
            Intent intent = new Intent(context, containerClass);
            intent.putExtra("pageInfo", (Parcelable) pageInfo);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            return;
        }
        if (!PlatformPanelContainer.class.isAssignableFrom(this.LIZ.LIZJ)) {
            return;
        }
        C356930DsG c356930DsG = PlatformPanelContainer.Companion;
        Context context2 = this.LIZIZ;
        C350180DhN c350180DhN2 = this.LIZ;
        Class<?> containerClass2 = c350180DhN2.LIZJ;
        PageInfo pageInfo2 = c350180DhN2.LIZ;
        c356930DsG.getClass();
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(containerClass2, "containerClass");
        Intrinsics.checkNotNullParameter(pageInfo2, "pageInfo");
        Object objNewInstance = containerClass2.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        if (!(objNewInstance instanceof DialogFragment) || (dialogFragment = (DialogFragment) objNewInstance) == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("pageInfo", pageInfo2);
        dialogFragment.setArguments(bundle);
        if (!(context2 instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context2) == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null) {
            return;
        }
        dialogFragment.show(supportFragmentManager, containerClass2.getName());
    }

    public C356600Drj(C350180DhN starterConfig, Context context) {
        Intrinsics.checkNotNullParameter(starterConfig, "starterConfig");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = starterConfig;
        this.LIZIZ = context;
        C356920DsF c356920DsF = new C356920DsF();
        this.LIZLLL = c356920DsF;
        this.LJ = new QueryFetcher(starterConfig.LIZIZ, c356920DsF);
    }
}
