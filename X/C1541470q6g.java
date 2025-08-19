package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.container.RifleContainerView;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0q6g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1541470q6g extends RifleContainerView {
    public ViewGroup i;
    public ViewGroup j;
    public BDXContainerModel k;
    public BDXPageModel l;

    /* renamed from: m, reason: collision with root package name */
    public ISchemaModel f3406m;
    public RifleLoaderBuilder n;

    public C1541470q6g() {
        throw null;
    }

    public final BDXContainerModel getContainerModel() {
        return this.k;
    }

    public final ISchemaModel getKitModel() {
        return this.f3406m;
    }

    public final ViewGroup getTitleBarContainer() {
        return this.j;
    }

    public final BDXPageModel getUiModel() {
        return this.l;
    }

    public final InterfaceC1541330q6S getBulletRootContainer() {
        return getRootContainer();
    }

    public final ViewGroup getRootContainerView() {
        ViewGroup viewGroup = this.i;
        if (viewGroup == null) {
            return this;
        }
        return viewGroup;
    }

    public C1541470q6g(Context context) {
        super(context, null, 0);
    }

    @Override // com.bytedance.ies.android.rifle.container.RifleContainerView, com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.con.pre7.RiflePreRenderContainerView", "com_bytedance_ies_android_rifle_container_prerender_RiflePreRenderContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.android.rifle.container.RifleContainerView
    public final void LJJIII(RifleLoaderBuilder rifleLoaderBuilder) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewGroup viewGroupProvideBulletContainer;
        this.n = rifleLoaderBuilder;
        C1543260q9Z rootContainer = getRootContainer();
        if (rootContainer != null) {
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            KProperty[] kPropertyArr = C1543260q9Z.U;
            rootContainer.LIZJ(context, rifleLoaderBuilder, true, null);
        }
        C1543260q9Z rootContainer2 = getRootContainer();
        if (rootContainer2 != null) {
            rootContainer2.f3408O = this;
        }
        C1543260q9Z rootContainer3 = getRootContainer();
        if (rootContainer3 != null) {
            Context context2 = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context2, "context");
            ViewGroup viewGroupProvideRootContainer = rootContainer3.provideRootContainer(context2);
            if (viewGroupProvideRootContainer != null) {
                this.i = viewGroupProvideRootContainer;
                this.j = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupProvideRootContainer, R.id.v91);
            }
        }
        C1543260q9Z rootContainer4 = getRootContainer();
        if (rootContainer4 != null && (viewGroupProvideBulletContainer = rootContainer4.provideBulletContainer()) != null) {
            viewGroupProvideBulletContainer.addView(this);
        }
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            viewGroup.setVisibility(4);
        }
        Context context3 = getContext();
        if (!(context3 instanceof Activity)) {
            context3 = null;
        }
        Activity activity = (Activity) context3;
        if (activity != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView).addView(this.i);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
    }

    @Override // com.bytedance.ies.android.rifle.container.RifleContainerView, com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        super.onKitViewCreate(uri, iKitViewService);
    }

    @Override // com.bytedance.ies.android.rifle.container.RifleContainerView, com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable th) {
        super.onLoadFail(uri, th);
    }

    @Override // com.bytedance.ies.android.rifle.container.RifleContainerView, com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        super.onLoadStart(uri, iBulletContainer);
    }

    @Override // com.bytedance.ies.android.rifle.container.RifleContainerView, com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws Resources.NotFoundException {
        super.onLoadUriSuccess(uri, iKitViewService);
    }

    @Override // com.bytedance.ies.android.rifle.container.RifleContainerView, com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        super.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
        ISchemaModel iSchemaModel = schemaModelUnion.LIZIZ;
        ISchemaModel iSchemaModel2 = null;
        if (!(iSchemaModel instanceof BDXContainerModel)) {
            iSchemaModel = null;
        }
        this.k = (BDXContainerModel) iSchemaModel;
        ISchemaModel iSchemaModel3 = schemaModelUnion.LIZJ;
        if (iSchemaModel3 instanceof BDXPageModel) {
            iSchemaModel2 = iSchemaModel3;
        }
        this.l = (BDXPageModel) iSchemaModel2;
        this.f3406m = schemaModelUnion.getKitModel();
    }
}
