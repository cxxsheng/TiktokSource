package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livehostapi.foundation.depend.IToolsPluginInstallCallback;
import com.bytedance.android.livehostapi.foundation.depend.NewPluginType;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* renamed from: X.1I62, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I62 implements InterfaceC315720CJb<LinkCheckResult>, InterfaceC315710CJa<LinkCheckResult> {
    public final C1I65 LIZ;
    public final InterfaceC315720CJb<LinkCheckResult> LIZIZ;
    public InterfaceC315710CJa<LinkCheckResult> LIZJ;

    @Override // X.InterfaceC315710CJa
    public final void LIZ(BaseCheckException exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = this.LIZJ;
        if (interfaceC315710CJa == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
            interfaceC315710CJa = null;
        }
        interfaceC315710CJa.LIZ(exception);
    }

    @Override // X.InterfaceC315720CJb
    public final void LIZIZ(InterfaceC315710CJa<LinkCheckResult> consumer) throws JSONException {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        this.LIZJ = consumer;
        InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb = this.LIZIZ;
        if (interfaceC315720CJb != null) {
            interfaceC315720CJb.LIZIZ(this);
        } else {
            onResult(null);
        }
    }

    @Override // X.InterfaceC315710CJa
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final void onResult(final LinkCheckResult linkCheckResult) throws JSONException {
        String str = C0CF8.LIZ;
        HashMap map = new HashMap();
        map.put("pluginName", "live_resource");
        C936910aNa.LJIIIZ(0, C0CF8.LIZ, 0L, map);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ReadOnlyProperty readOnlyProperty = C668970Q5s.LJJLIIIJJIZ;
        KProperty<?>[] kPropertyArr = C668970Q5s.LIZ;
        InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = null;
        if (!((Boolean) readOnlyProperty.getValue(null, kPropertyArr[62])).booleanValue()) {
            if (this.LIZ.LIZLLL) {
                ToastUtil.centerToast(R.string.__res_0x7f11979f);
            }
            InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa2 = this.LIZJ;
            if (interfaceC315710CJa2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consumer");
            } else {
                interfaceC315710CJa = interfaceC315710CJa2;
            }
            C1I65 c1i65 = this.LIZ;
            interfaceC315710CJa.LIZ(new BaseCheckException(c1i65.LIZJ, c1i65.LIZIZ, BaseCheckException.CheckType.InteractPlugin, "check interact plugin installed be cancel."));
            return;
        }
        NewPluginType newPluginType = NewPluginType.LiveResource;
        if (!newPluginType.isInstalled() && LiveFlavorUtils.isDylite) {
            if (this.LIZ.LIZLLL) {
                ToastUtil.centerToast("功能加载中，请稍等");
            }
            newPluginType.checkInstall(this.LIZ.LIZ, "interact", new InterfaceC2270621DnN() { // from class: X.1I63
                @Override // X.InterfaceC2270621DnN
                public final void onCancel(String str2) {
                    if (this.LIZ.LIZLLL) {
                        ToastUtil.centerToast("直播功能加载失败");
                    }
                    InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa3 = this.LIZJ;
                    if (interfaceC315710CJa3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consumer");
                        interfaceC315710CJa3 = null;
                    }
                    C1I65 c1i652 = this.LIZ;
                    interfaceC315710CJa3.LIZ(new BaseCheckException(c1i652.LIZJ, c1i652.LIZIZ, BaseCheckException.CheckType.InteractPlugin, "check interact plugin installed be cancel."));
                }

                @Override // X.InterfaceC2270621DnN
                public final void onSuccess(String str2) throws JSONException {
                    C0CF8.LJJ(C0Q6W.LIZLLL(), System.currentTimeMillis() - jCurrentTimeMillis);
                    if (this.LIZ.LIZLLL) {
                        ToastUtil.centerToast("直播功能加载成功");
                    }
                    InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa3 = this.LIZJ;
                    if (interfaceC315710CJa3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consumer");
                        interfaceC315710CJa3 = null;
                    }
                    interfaceC315710CJa3.onResult(linkCheckResult);
                }
            });
            return;
        }
        C0CF8.LJJ(C0Q6W.LIZLLL(), System.currentTimeMillis() - jCurrentTimeMillis);
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (((iHostBusiness != null && iHostBusiness.isDouyinPreInstall()) || LiveFlavorUtils.isDylite || LiveFlavorUtils.LIZIZ || LiveFlavorUtils.LIZJ) && ((Boolean) C668970Q5s.z1.getValue(null, kPropertyArr[362])).booleanValue()) {
            if (((Boolean) C668970Q5s.A1.getValue(null, kPropertyArr[363])).booleanValue() && ((IMiddlewareHostApp) ServiceManager.LJIIJ(IMiddlewareHostApp.class)).isToolsPluginReady()) {
                ALogger.i("interact_plugin_check", "tools plugin is ready");
                InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa3 = this.LIZJ;
                if (interfaceC315710CJa3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consumer");
                } else {
                    interfaceC315710CJa = interfaceC315710CJa3;
                }
                interfaceC315710CJa.onResult(linkCheckResult);
                return;
            }
            ALogger.w("interact_plugin_check", "tools plugin is not ready try install");
            if (this.LIZ.LIZLLL) {
                ToastUtil.centerToast("功能加载中，请稍等");
            }
            ((IMiddlewareHostApp) ServiceManager.LJIIJ(IMiddlewareHostApp.class)).installToolsPlugin(this.LIZ.LIZ, new IToolsPluginInstallCallback() { // from class: X.1I64
                @Override // com.bytedance.android.livehostapi.foundation.depend.IToolsPluginInstallCallback
                public final void onSuccess() {
                    ALogger.i("interact_plugin_check", "tools plugin install success");
                    if (this.LIZ.LIZ.LIZLLL) {
                        ToastUtil.centerToast("直播功能加载成功");
                    }
                    InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa4 = this.LIZ.LIZJ;
                    if (interfaceC315710CJa4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consumer");
                        interfaceC315710CJa4 = null;
                    }
                    interfaceC315710CJa4.onResult(linkCheckResult);
                }

                @Override // com.bytedance.android.livehostapi.foundation.depend.IToolsPluginInstallCallback
                public final void onFailure(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    ALogger.e("interact_plugin_check", "tools plugin install failed");
                    if (this.LIZ.LIZ.LIZLLL) {
                        ToastUtil.centerToast("直播功能加载失败");
                    }
                    InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa4 = this.LIZ.LIZJ;
                    if (interfaceC315710CJa4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("consumer");
                        interfaceC315710CJa4 = null;
                    }
                    C1I65 c1i652 = this.LIZ.LIZ;
                    interfaceC315710CJa4.LIZ(new BaseCheckException(c1i652.LIZJ, c1i652.LIZIZ, BaseCheckException.CheckType.InteractPlugin, "tools plugin install failed"));
                }
            });
            return;
        }
        InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa4 = this.LIZJ;
        if (interfaceC315710CJa4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
        } else {
            interfaceC315710CJa = interfaceC315710CJa4;
        }
        interfaceC315710CJa.onResult(linkCheckResult);
    }

    public C1I62(C1I65 createConfig, InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb) {
        Intrinsics.checkNotNullParameter(createConfig, "createConfig");
        this.LIZ = createConfig;
        this.LIZIZ = interfaceC315720CJb;
    }
}
