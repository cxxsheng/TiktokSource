package X;

import android.app.Activity;
import android.webkit.WebView;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.bridge.IWebJsBridge;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle;
import com.ss.android.ugc.aweme.bullet.business.WalletBusiness;
import com.ss.android.ugc.aweme.zhima.BulletBusinessService;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qIy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1549090qIy implements IBulletBusiness {
    public WeakReference<Activity> LIZ;
    public ISchemaData LIZIZ;
    public BDXContainerModel LIZJ;
    public BDXPageModel LIZLLL;
    public ISchemaModel LJ;
    public AdExtraParamsBundle LJFF;
    public IWebJsBridge LJI;
    public WebView LJII;
    public IMonitorReportService LJIIIIZZ;
    public boolean LJIIIZ = true;
    public final BulletBusinessService LJIIJ = new BulletBusinessService(this);

    @Override // com.ss.android.ugc.aweme.zhima.IBulletBusiness
    public final BDXContainerModel getContainerModel() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.zhima.IBulletBusiness
    public final AdExtraParamsBundle getExtraParams() {
        return this.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.zhima.IBulletBusiness
    public final ISchemaModel getKitModel() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.bullet.IBulletMonitor
    public final IMonitorReportService getMonitor() {
        return this.LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.zhima.IBulletBusiness
    public final boolean getPopupEnable() {
        return this.LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.zhima.IBulletBusiness
    public final ISchemaData getSchemaData() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.zhima.IBulletBusiness
    public final BDXPageModel getUiModel() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.zhima.IBulletBusiness
    public final IWebJsBridge getWebJsBridge() {
        return this.LJI;
    }

    @Override // com.ss.android.ugc.aweme.zhima.IBulletBusiness
    public final WebView getWebView() {
        return this.LJII;
    }

    @Override // com.ss.android.ugc.aweme.zhima.IBulletBusiness
    public final Activity getActivity() {
        WeakReference<Activity> weakReference = this.LIZ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.zhima.IBulletBusiness
    public final void attachExtraParams(AdExtraParamsBundle adExtraParamsBundle) {
        this.LJFF = adExtraParamsBundle;
    }

    @Override // com.ss.android.ugc.aweme.zhima.IBulletBusiness
    public final void attachMonitor(IMonitorReportService iMonitorReportService) {
        this.LJIIIIZZ = iMonitorReportService;
    }

    @Override // com.ss.android.ugc.aweme.zhima.IBulletBusiness
    public final void attachWebJsBridge(IWebJsBridge iWebJsBridge) {
        this.LJI = iWebJsBridge;
    }

    @Override // com.ss.android.ugc.aweme.zhima.IBulletBusiness
    public final void attachWebView(WebView webView) {
        this.LJII = webView;
    }

    @Override // com.ss.android.ugc.aweme.zhima.IBulletBusiness
    public final void setPopupEnable(boolean z) {
        this.LJIIIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.zhima.IBulletBusiness
    public final void attachActivity(Activity activity) {
        this.LIZ = new WeakReference<>(activity);
    }

    @Override // com.ss.android.ugc.aweme.zhima.IBulletBusiness
    public final <T> T get(Class<T> _cls) {
        Intrinsics.checkNotNullParameter(_cls, "_cls");
        return (T) this.LJIIJ.LIZ(_cls);
    }

    @Override // com.ss.android.ugc.aweme.zhima.IZhima
    public final void setResumeFromZhimaVerify(boolean z) {
        WalletBusiness walletBusiness = (WalletBusiness) this.LJIIJ.LIZ(WalletBusiness.class);
        if (walletBusiness != null) {
            walletBusiness.LIZIZ = z;
        }
    }

    @Override // com.ss.android.ugc.aweme.zhima.IBulletBusiness
    public final void attachSchemaModelUnion(SchemaModelUnion schemaModelUnion) {
        BDXContainerModel bDXContainerModel;
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        this.LIZIZ = schemaModelUnion.LIZ;
        ISchemaModel iSchemaModel = schemaModelUnion.LIZIZ;
        BDXPageModel bDXPageModel = null;
        if (iSchemaModel instanceof BDXContainerModel) {
            bDXContainerModel = (BDXContainerModel) iSchemaModel;
        } else {
            bDXContainerModel = null;
        }
        this.LIZJ = bDXContainerModel;
        ISchemaModel iSchemaModel2 = schemaModelUnion.LIZJ;
        if (iSchemaModel2 instanceof BDXPageModel) {
            bDXPageModel = (BDXPageModel) iSchemaModel2;
        }
        this.LIZLLL = bDXPageModel;
        this.LJ = schemaModelUnion.getKitModel();
    }
}
