package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.android.rifle.container.RifleContainerView;
import com.bytedance.ies.android.rifle.loader.IRifleContainerPopUpHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.bullet.service.schema.ISchemaInterceptor;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.sdk.SchemaInterceptor;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0q0R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1537600q0R implements IRifleContainerPopUpHandler {
    public final /* synthetic */ RifleContainerView LIZ;
    public final /* synthetic */ RifleLoaderBuilder LIZIZ;
    public final /* synthetic */ Context LIZJ;
    public final /* synthetic */ String LIZLLL;

    @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerPopUpHandler
    public final View getRifleView() {
        return this.LIZ;
    }

    @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerHandler
    public final String getContainerId() {
        return this.LIZ.getSessionId();
    }

    @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerHandler
    public final void reload() {
        this.LIZ.reLoadUri();
    }

    @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerPopUpHandler
    public final boolean dismiss() {
        boolean zClose = BulletSdk.INSTANCE.close(this.LIZ.getSessionId(), "Rifle");
        this.LIZ.setTag(R.id.v9x, null);
        return zClose;
    }

    @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerPopUpHandler
    public final Fragment getFragment() {
        Object tag = this.LIZ.getTag(R.id.v9x);
        if (!(tag instanceof Fragment)) {
            tag = null;
        }
        return (Fragment) tag;
    }

    @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerPopUpHandler
    public final boolean show(AbstractC1080320e6t abstractC1080320e6t) {
        List<? extends ISchemaInterceptor> listListOf;
        Uri loadUri = Uri.parse(this.LIZIZ.LJJJ);
        BulletSdk bulletSdk = BulletSdk.INSTANCE;
        Context context = this.LIZJ;
        Intrinsics.checkExpressionValueIsNotNull(loadUri, "loadUri");
        final RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
        Bundle bundle = this.LIZIZ.LIZ;
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("popup_rifle_container_view_hash", this.LIZLLL);
        routerOpenConfig.setBundle(bundle);
        this.LIZIZ.getClass();
        List<String> listLIZ = C1537620q0T.LIZ(this.LIZIZ.LJIIIZ);
        if (listLIZ == null) {
            listLIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        routerOpenConfig.setPackageNames(listLIZ);
        if (this.LIZIZ.LJJIJIL) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(new SchemaInterceptor() { // from class: X.0pis
                @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
                public final boolean convert(ISchemaMutableData iSchemaMutableData) {
                    InterfaceC1526680pip webKitUrlHook;
                    String host;
                    if (Intrinsics.areEqual(iSchemaMutableData.getScheme(), "http") || Intrinsics.areEqual(iSchemaMutableData.getScheme(), "https") || ((host = iSchemaMutableData.getHost()) != null && StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "webview", false, 2, (Object) null))) {
                        Uri originUrl = iSchemaMutableData.getOriginUrl();
                        InterfaceC1526670pio interfaceC1526670pioLIZIZ = C1515510pQo.LIZIZ();
                        if (interfaceC1526670pioLIZIZ != null && (webKitUrlHook = interfaceC1526670pioLIZIZ.getWebKitUrlHook(this.LIZJ)) != null) {
                            String string = originUrl.toString();
                            Intrinsics.checkExpressionValueIsNotNull(string, "uri.toString()");
                            Uri uriLIZ = webKitUrlHook.LIZ(routerOpenConfig.getBundle(), string);
                            if (uriLIZ != null) {
                                iSchemaMutableData.LIZIZ(uriLIZ);
                            }
                        }
                    }
                    return true;
                }
            });
        } else {
            listListOf = null;
        }
        routerOpenConfig.setInterceptors(listListOf);
        IBulletUILifecycleListener c543870LEo = abstractC1080320e6t;
        if (abstractC1080320e6t == null) {
            c543870LEo = new C543870LEo();
        }
        routerOpenConfig.setUiLifecycleListener(c543870LEo);
        return bulletSdk.open(context, loadUri, routerOpenConfig, "Rifle");
    }

    @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerHandler
    public void onEvent(final String str, final Object obj) {
        this.LIZ.onEvent(new IEvent(str, obj) { // from class: X.0q0S
            public final String LIZ;
            public final Object LIZIZ;
            public final /* synthetic */ Object LIZJ;

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return this.LIZ;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() {
                return this.LIZIZ;
            }

            {
                this.LIZJ = obj;
                this.LIZ = str;
                this.LIZIZ = obj;
            }
        });
    }

    public C1537600q0R(RifleContainerView rifleContainerView, RifleLoaderBuilder rifleLoaderBuilder, Context context, String str) {
        this.LIZ = rifleContainerView;
        this.LIZIZ = rifleLoaderBuilder;
        this.LIZJ = context;
        this.LIZLLL = str;
    }
}
