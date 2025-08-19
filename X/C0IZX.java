package X;

import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.page.AppbrandViewWindowBase;

/* renamed from: X.0IZX, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C0IZX {
    public abstract BaseRenderView LIZ(BdpAppContext bdpAppContext, PageRouteParams pageRouteParams, AppbrandViewWindowBase.LoadingViewDelegate loadingViewDelegate);

    public abstract BaseRenderView LIZIZ(BdpAppContext bdpAppContext, PageRouteParams pageRouteParams, AppbrandViewWindowBase.LoadingViewDelegate loadingViewDelegate);

    public abstract void LIZJ(SchemaInfo schemaInfo, MiniAppMetaInfo miniAppMetaInfo, MiniAppContext miniAppContext);

    public abstract void LIZLLL(PageRouteParams pageRouteParams, MiniAppFileDao miniAppFileDao, String str, MiniAppContext miniAppContext, PreloadEntryType.PreloadApp preloadApp);
}
