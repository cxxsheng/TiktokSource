package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qGk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1547710qGk extends C1162260gF3 {
    public IBulletRootContainer h;

    @Override // X.C1162260gF3, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/ad/bullet/container/BulletContainerFragment";
    }

    @Override // X.C1162260gF3, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "BulletContainerFragment";
    }

    public final IBulletRootContainer wV() {
        if (this.h == null) {
            BulletLogger.INSTANCE.printLog("fragment init rootContainer failed!!!", LogLevel.I, "");
        }
        return this.h;
    }

    @Override // X.C1162260gF3
    public final void vV() {
        Context context;
        ContextProviderFactory contextProviderFactoryProvideContextProviderFactory;
        BulletContainerView bulletContainerView;
        ContextProviderFactory providerFactory;
        IBulletRootContainer iBulletRootContainer = this.h;
        if (iBulletRootContainer != null) {
            ContextProviderFactory providerFactory2 = getProviderFactory();
            if (providerFactory2 != null) {
                providerFactory2.registerWeakHolder(IBulletRootContainer.class, iBulletRootContainer);
            }
            BulletContainerView bulletContainerView2 = this.g;
            if (bulletContainerView2 != null) {
                bulletContainerView2.addLifeCycleListener(this.h);
            }
            BulletContainerView bulletContainerView3 = this.g;
            if (bulletContainerView3 != null && (context = bulletContainerView3.getContext()) != null && (contextProviderFactoryProvideContextProviderFactory = iBulletRootContainer.provideContextProviderFactory(context)) != null && (bulletContainerView = this.g) != null && (providerFactory = bulletContainerView.getProviderFactory()) != null) {
                providerFactory.merge(contextProviderFactoryProvideContextProviderFactory);
            }
        }
    }

    @Override // X.C1162260gF3, com.bytedance.ies.bullet.core.container.IBulletContainer
    public final void bind(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.e = bid;
    }

    @Override // X.C1162260gF3
    public final View uV(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IBulletRootContainer iBulletRootContainer = this.h;
        if (iBulletRootContainer != null) {
            ViewGroup viewGroupProvideRootContainer = iBulletRootContainer.provideRootContainer(activity);
            this.g = new BulletContainerView(activity, null, 0);
            iBulletRootContainer.provideBulletContainer().addView(this.g);
            IBulletActivityWrapper iBulletActivityWrapper = this.c;
            if (iBulletActivityWrapper != null) {
                iBulletActivityWrapper.LJI(iBulletRootContainer.provideActivityDelegate());
            }
            BulletContainerView bulletContainerView = this.g;
            if (bulletContainerView != null) {
                bulletContainerView.onBulletViewCreate();
            }
            return viewGroupProvideRootContainer;
        }
        return null;
    }

    @Override // X.C1162260gF3, com.bytedance.ies.bullet.core.container.IBulletContainer
    public final <T extends ISchemaModel> SchemaModelUnion getSchemaModelUnionBeforeLoad(Uri uri, Bundle bundle, Class<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        SchemaModelUnion schemaModelUnionBeforeLoad = super.getSchemaModelUnionBeforeLoad(uri, bundle, type);
        if (schemaModelUnionBeforeLoad != null) {
            IBulletRootContainer iBulletRootContainer = this.h;
            if (iBulletRootContainer != null) {
                iBulletRootContainer.setSchemaModelUnion(schemaModelUnionBeforeLoad);
            }
            return schemaModelUnionBeforeLoad;
        }
        return null;
    }
}
