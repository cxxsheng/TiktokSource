package X;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformAnchorServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappanchor.eventlisteners.OnLiveShelfSaveEventListener;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService;
import com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oDf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1468920oDf extends MiniAppContext {

    /* renamed from: m, reason: collision with root package name */
    public final ViewGroup f3383m;
    public InterfaceC1469380oEP n;
    public final boolean o;

    @Override // com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
    public final boolean LIZLLL() {
        return this.o;
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext
    public void LJIIJ() {
        super.LJIIJ();
        ((AnchorShelfContextService) LIZIZ(AnchorShelfContextService.class)).clearShelfInfoTemp();
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext, com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
    public void LJI() {
        OpenPlatformContext openPlatformContextLIZ;
        InterfaceC1469380oEP interfaceC1469380oEP;
        super.LJI();
        InterfaceC1469380oEP interfaceC1469380oEP2 = this.n;
        if (interfaceC1469380oEP2 != null) {
            openPlatformContextLIZ = interfaceC1469380oEP2.LIZ();
        } else {
            openPlatformContextLIZ = null;
        }
        if (Intrinsics.areEqual(openPlatformContextLIZ, this) && (interfaceC1469380oEP = this.n) != null) {
            interfaceC1469380oEP.LIZIZ(null);
        }
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext, com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext
    public void LJFF() {
        super.LJFF();
        OpenPlatformAnchorServiceImpl.Companion.getClass();
        InterfaceC1469380oEP interfaceC1469380oEP = ((C1469280oEF) OpenPlatformAnchorServiceImpl.diComponent).LIZ().LIZ.LIZIZ.get();
        this.n = interfaceC1469380oEP;
        if (interfaceC1469380oEP != null) {
            interfaceC1469380oEP.LIZIZ(this);
        }
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.context.MiniAppContext
    public void LJIIIZ(InterfaceC1459970nzE instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        super.LJIIIZ(instance);
        ((AnchorShelfContextService) LIZIZ(AnchorShelfContextService.class)).copyShelfInfoTemp(instance.getAppId());
        ((C1468710oDK) LIZIZ(C1468710oDK.class)).LJIIIIZZ("on_mount_page", new AbstractC1468760oDP(this) { // from class: X.0oDj
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "miniAppContext");
            }

            @Override // X.InterfaceC2350361Gsh
            public final Bundle LIZ(Bundle bundle) {
                if (((AnchorShelfContextService) this.LIZ.LIZIZ(AnchorShelfContextService.class)).interceptAddPage()) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a939);
                    return null;
                }
                if (bundle == null) {
                    return null;
                }
                ((AnchorShelfContextService) this.LIZ.LIZIZ(AnchorShelfContextService.class)).onMountPage(bundle);
                return null;
            }
        });
        ((C1468710oDK) LIZIZ(C1468710oDK.class)).LJIIIIZZ("on_unmount_page", new AbstractC1468760oDP(this) { // from class: X.0oDi
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "miniAppContext");
            }

            @Override // X.InterfaceC2350361Gsh
            public final Bundle LIZ(Bundle bundle) {
                if (bundle != null) {
                    String string = bundle.getString("current_page");
                    if (string == null) {
                        string = "";
                    }
                    AnchorShelfContextService.takeCardOffFromShelf$default((AnchorShelfContextService) this.LIZ.LIZIZ(AnchorShelfContextService.class), string, null, 2, null);
                }
                return null;
            }
        });
        ((C1468710oDK) LIZIZ(C1468710oDK.class)).LJIIIIZZ("on_get_page_config", new AbstractC1468760oDP(this) { // from class: X.0oDh
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "miniAppContext");
            }

            @Override // X.InterfaceC2350361Gsh
            public final Bundle LIZ(Bundle bundle) {
                if (bundle != null) {
                    String string = bundle.getString("current_page");
                    if (string == null) {
                        string = "";
                    }
                    C1470260oFp pageConfig = ((AnchorShelfContextService) this.LIZ.LIZIZ(AnchorShelfContextService.class)).getPageConfig(string);
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("page_config", GsonProtectorUtils.toJson(GsonHelper.get(), pageConfig));
                    return bundle2;
                }
                return null;
            }
        });
        ((C1468710oDK) LIZIZ(C1468710oDK.class)).LJIIIIZZ("on_live_shelf_save", new OnLiveShelfSaveEventListener(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1468920oDf(Context context, ViewGroup viewGroup, DataCenter dataCenter) {
        super(context, dataCenter);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f3383m = viewGroup;
        this.o = true;
    }
}
