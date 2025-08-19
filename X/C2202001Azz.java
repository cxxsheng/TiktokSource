package X;

import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Azz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2202001Azz extends AbstractC1313490kAy {
    public final C2184181ATl f;
    public final C1B00 g;
    public BulletContainerView h;
    public final String j;

    @Override // X.AbstractC1313490kAy, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/specact/mesentra/mf/MFBulletFragment";
    }

    @Override // X.AbstractC1313490kAy, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MFBulletFragment";
    }

    public C2202001Azz() {
        this(null);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        BulletContainerView bulletContainerView = this.h;
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
        this.h = null;
    }

    @Override // X.AbstractC1313490kAy
    public final void vV() {
        String strLJ;
        String strLJ2;
        BulletContainerView bulletContainerView = this.h;
        if (bulletContainerView != null) {
            bulletContainerView.dispatchShowLoading();
        }
        BulletContainerView bulletContainerView2 = this.h;
        if (bulletContainerView2 != null) {
            C2184181ATl c2184181ATl = this.f;
            if (c2184181ATl == null || (strLJ2 = c2184181ATl.LJ()) == null) {
                strLJ2 = "";
            }
            IBulletContainer.DefaultImpls.loadUri$default(bulletContainerView2, BulletUriBuilder.oldToNew(strLJ2), null, this.g, 2, null);
        }
        C2184251ATs c2184251ATs = C2184251ATs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadUri ");
        sb.append(this.j);
        c2184251ATs.LIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MFBulletFragment lazyInit: ");
        sb2.append(this.j);
        sb2.append(", uri: ");
        C2184181ATl c2184181ATl2 = this.f;
        if (c2184181ATl2 != null) {
            strLJ = c2184181ATl2.LJ();
        } else {
            strLJ = null;
        }
        sb2.append(strLJ);
        StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1B00] */
    public C2202001Azz(C2184181ATl c2184181ATl) {
        String strLIZ;
        this.f = c2184181ATl;
        this.g = new IBulletLifeCycle.Base() { // from class: X.1B00
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                C2184251ATs c2184251ATs = C2184251ATs.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadUri ");
                sb.append(this.a.j);
                c2184251ATs.LIZIZ(StringBuilderCache.release(sb), true);
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onLoadUriSuccess(uri, iKitViewService);
                BulletContainerView bulletContainerView = this.a.h;
                if (bulletContainerView != null) {
                    bulletContainerView.dispatchHideLoading();
                }
                C2184251ATs c2184251ATs = C2184251ATs.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadUri ");
                sb.append(this.a.j);
                c2184251ATs.LIZIZ(StringBuilderCache.release(sb), true);
            }
        };
        if (c2184181ATl != null) {
            strLIZ = c2184181ATl.LIZ();
        } else {
            strLIZ = null;
        }
        this.j = strLIZ;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (getContext() == null) {
            super.onCreateView(inflater, viewGroup, bundle);
        }
        if (getActivity() == null) {
            super.onCreateView(inflater, viewGroup, bundle);
        }
        C2184251ATs c2184251ATs = C2184251ATs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createBulletView ");
        sb.append(this.j);
        c2184251ATs.LIZ(StringBuilderCache.release(sb));
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        this.h = new BulletContainerView(context, null, 0);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("bindService ");
        sb2.append(this.j);
        c2184251ATs.LIZ(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("bindService ");
        sb3.append(this.j);
        c2184251ATs.LIZIZ(StringBuilderCache.release(sb3), true);
        BulletContainerView bulletContainerView = this.h;
        if (bulletContainerView != null) {
            IBulletService iBulletServiceCreateIBulletServicebyMonsterPlugin = BulletService.createIBulletServicebyMonsterPlugin(false);
            Context context2 = getContext();
            Intrinsics.checkNotNull(context2);
            bulletContainerView.setLoadingView(iBulletServiceCreateIBulletServicebyMonsterPlugin.getBulletLoadingView(context2), new FrameLayout.LayoutParams(-1, -1));
        }
        BulletContainerView bulletContainerView2 = this.h;
        if (bulletContainerView2 != null) {
            Context context3 = getContext();
            Intrinsics.checkNotNull(context3);
            DmtStatusView dmtStatusView = new DmtStatusView(context3);
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext());
            builderCreateDefaultBuilder.setColorMode(0);
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(dmtStatusView.getContext());
            Context context4 = dmtStatusView.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            builder.placeHolderDrawable(ThemeHelperKt.getLightDrawable(context4, R.drawable.__res_0x7f0840bf));
            builder.title(R.string.__res_0x7f11b48d);
            builder.desc(R.string.__res_0x7f11b489);
            builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS42S0100000_4(this, 529));
            builderCreateDefaultBuilder.setErrorViewStatus(builder.build());
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            dmtStatusView.showError();
            dmtStatusView.setForceLightTheme(Boolean.TRUE);
            dmtStatusView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtStatusView.getContext(), R.color.BGReverse));
            bulletContainerView2.setErrorView(dmtStatusView, new FrameLayout.LayoutParams(-1, -1));
        }
        final FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        C1541590q6s c1541590q6s = new C1541590q6s(activity) { // from class: X.0joi
        };
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2);
        c1541590q6s.LJFF(activity2);
        BulletContainerView bulletContainerView3 = this.h;
        if (bulletContainerView3 != null) {
            bulletContainerView3.setActivityWrapper(c1541590q6s);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("createBulletView ");
        sb4.append(this.j);
        c2184251ATs.LIZIZ(StringBuilderCache.release(sb4), true);
        return this.h;
    }
}
