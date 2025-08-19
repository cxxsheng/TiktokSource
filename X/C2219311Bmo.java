package X;

import android.content.Context;
import com.bytedance.android.livehostapi.business.IHostAliYunVerifyProxy;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.ss.android.ugc.aweme.aliyun_verify_api.AliYunVerifyProxy;
import com.ss.android.ugc.aweme.aliyun_verify_api.IAliYunFacade;
import com.ss.android.ugc.aweme.cert.preload.CertPreloadServiceImpl;
import com.ss.android.ugc.aweme.cert_api.preload.CertPreloadService;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Bmo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219311Bmo implements IHostAliYunVerifyProxy {
    public boolean a;
    public boolean b = true;

    @Override // com.bytedance.android.livehostapi.business.IHostAliYunVerifyProxy, X.InterfaceC1416170mqa
    public final boolean isSDKReady() {
        String str;
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        if (iPluginServiceCreateIPluginServicebyMonsterPlugin == null) {
            return false;
        }
        if (AppContextManager.INSTANCE.isDouyinLite()) {
            str = "m.l.aliyun_verify";
        } else {
            str = "com.ss.android.ugc.aweme.aliyun_verify";
        }
        return iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled(str);
    }

    public final boolean LIZIZ(Context context) {
        AliYunVerifyProxy aliYunVerifyProxy = AliYunVerifyProxy.INSTANCE;
        if (aliYunVerifyProxy.getFacade() == null) {
            aliYunVerifyProxy.tryLoadAliYunVerifyPlugin();
        }
        if (!this.a) {
            if (context == null) {
                return false;
            }
            install(context);
            return true;
        }
        return true;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostAliYunVerifyProxy
    public final String getMetaInfos(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!LIZIZ(context)) {
            return "";
        }
        IAliYunFacade facade = AliYunVerifyProxy.INSTANCE.getFacade();
        if (facade != null) {
            return facade.getMetaInfos(context);
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostAliYunVerifyProxy
    public final JSONObject getSession(Context context) {
        IAliYunFacade facade;
        if (!LIZIZ(context) || (facade = AliYunVerifyProxy.INSTANCE.getFacade()) == null) {
            return null;
        }
        return facade.getSession();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostAliYunVerifyProxy
    public final void install(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AliYunVerifyProxy aliYunVerifyProxy = AliYunVerifyProxy.INSTANCE;
        if (aliYunVerifyProxy.getFacade() == null) {
            aliYunVerifyProxy.tryLoadAliYunVerifyPlugin();
        }
        IAliYunFacade facade = aliYunVerifyProxy.getFacade();
        if (facade != null) {
            facade.install(context);
        }
        this.a = true;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostAliYunVerifyProxy, X.InterfaceC1416170mqa
    public final void tryPreload(Context context, boolean z, final InterfaceC2219301Bmn interfaceC2219301Bmn) {
        if (isSDKReady()) {
            this.b = false;
            if (interfaceC2219301Bmn != null) {
                interfaceC2219301Bmn.w(isSDKReady());
                return;
            }
            return;
        }
        CertPreloadService certPreloadServiceLJFF = CertPreloadServiceImpl.LJFF();
        if (this.b && certPreloadServiceLJFF != null && certPreloadServiceLJFF.LIZ()) {
            certPreloadServiceLJFF.LJ(context, z, new InterfaceC2219371Bmu() { // from class: X.1Bmp
                @Override // X.InterfaceC2219371Bmu
                public final void onFinish(boolean z2, boolean z3) {
                    C2219311Bmo c2219311Bmo = this.LIZ;
                    c2219311Bmo.b = false;
                    InterfaceC2219301Bmn interfaceC2219301Bmn2 = interfaceC2219301Bmn;
                    if (interfaceC2219301Bmn2 != null) {
                        interfaceC2219301Bmn2.w(c2219311Bmo.isSDKReady());
                    }
                }
            });
        } else if (interfaceC2219301Bmn != null) {
            interfaceC2219301Bmn.w(isSDKReady());
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostAliYunVerifyProxy
    public final void verify(Context context, String str, boolean z, final InterfaceC1416200mqd callback) {
        IAliYunFacade facade;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (LIZIZ(context) && (facade = AliYunVerifyProxy.INSTANCE.getFacade()) != null) {
            facade.verify(context, str, z, new IAliYunFacade.ProxyZIMCallback() { // from class: X.0mqo
                @Override // com.ss.android.ugc.aweme.aliyun_verify_api.IAliYunFacade.ProxyZIMCallback
                public final boolean response(JSONObject jSONObject) {
                    ((C1416030mqM) callback).LIZ(jSONObject);
                    return true;
                }
            });
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IHostAliYunVerifyProxy
    public final void verify(Context context, String str, boolean z, HashMap<String, String> map, final InterfaceC1416200mqd callback) {
        IAliYunFacade facade;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (LIZIZ(context) && (facade = AliYunVerifyProxy.INSTANCE.getFacade()) != null) {
            facade.verify(context, str, z, map, new IAliYunFacade.ProxyZIMCallback() { // from class: X.0mqp
                @Override // com.ss.android.ugc.aweme.aliyun_verify_api.IAliYunFacade.ProxyZIMCallback
                public final boolean response(JSONObject jSONObject) {
                    ((C1416030mqM) callback).LIZ(jSONObject);
                    return true;
                }
            });
        }
    }
}
