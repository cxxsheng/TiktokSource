package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.loader.IRifleContainerFragmentHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qKw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1550310qKw extends BaseUriLoadDelegate implements InterfaceC21378918em {
    public final FragmentActivity a;
    public final int b;
    public final IRifleContainerHandler c;
    public IKitViewService d;

    @Override // X.InterfaceC21378918em
    public final View getRootView() {
        return this.a.findViewById(this.b);
    }

    @Override // X.InterfaceC21378918em
    public final C1550740qLd LJIJJ() {
        InterfaceC895170YxM contextProviderFactory;
        ContextProviderFactory contextProviderFactory2;
        C1545770qDc c1545770qDc;
        IKitViewService iKitViewService = this.d;
        if (iKitViewService != null) {
            contextProviderFactory = iKitViewService.getContextProviderFactory();
        } else {
            contextProviderFactory = null;
        }
        if (!(contextProviderFactory instanceof ContextProviderFactory) || (contextProviderFactory2 = (ContextProviderFactory) contextProviderFactory) == null || (c1545770qDc = (C1545770qDc) contextProviderFactory2.provideInstance(C1545770qDc.class)) == null) {
            return null;
        }
        return new C1550740qLd(c1545770qDc.LIZ, c1545770qDc.LIZIZ);
    }

    @Override // X.InterfaceC21378918em
    public final void load(String url) {
        IRifleContainerFragmentHandler iRifleContainerFragmentHandler;
        Intrinsics.checkNotNullParameter(url, "url");
        IRifleContainerHandler iRifleContainerHandler = this.c;
        if ((iRifleContainerHandler instanceof IRifleContainerFragmentHandler) && (iRifleContainerFragmentHandler = (IRifleContainerFragmentHandler) iRifleContainerHandler) != null) {
            iRifleContainerFragmentHandler.load();
        }
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        this.d = iKitViewService;
    }

    public C1550310qKw(FragmentActivity activity, String url, Bundle bundle, String str, String str2, String str3, int i) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.a = activity;
        this.b = i;
        try {
            objCreateFailure = (C1554000qQt) GsonUtil.fromJson(str, C1554000qQt.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.lan6.rif10", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        C1554480qRf c1554480qRf = new C1554480qRf((C1554000qQt) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure), str2, str3);
        final FragmentManager supportFragmentManager = this.a.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(url, new ContainerFragmentStrategy() { // from class: X.0qL3
            @Override // com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy
            public final boolean needLoadAfterActivityCreated() {
                return false;
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy, com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
            public final Context getContext() {
                return this.LIZ.a;
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy, com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
            public final Activity getContext() {
                return this.LIZ.a;
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy
            public final void replaceFragment(AbsFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                fragmentTransactionBeginTransaction.replace(this.LIZ.b, fragment, "");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        });
        rifleLoaderBuilderWith.params(bundle);
        rifleLoaderBuilderWith.uriLoadDelegate(this);
        C1550650qLU c1550650qLU = new C1550650qLU(this.a);
        c1550650qLU.LIZIZ = url;
        c1550650qLU.LIZJ = bundle;
        c1550650qLU.LJIIJ = rifleLoaderBuilderWith;
        c1550650qLU.LJ = c1554480qRf;
        c1550650qLU.LIZLLL = "splash";
        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
        this.c = iAdContainerServiceLIZIZ != null ? iAdContainerServiceLIZIZ.LJIJJLI(c1550650qLU) : null;
    }
}
