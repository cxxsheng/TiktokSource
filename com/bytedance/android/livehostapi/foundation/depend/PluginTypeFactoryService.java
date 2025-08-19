package com.bytedance.android.livehostapi.foundation.depend;

import X.C20303714Pw;
import X.C2270701DnV;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.common.utility.StringUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class PluginTypeFactoryService implements IPluginTypeFactoryService {
    public C20303714Pw factory = new C20303714Pw();

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginTypeFactoryService
    public boolean isRegister(IPluginType iPluginType) {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginTypeFactoryService
    public C2270701DnV create(IPluginType iPluginType, final String str, final boolean z, final String str2) {
        C20303714Pw c20303714Pw = this.factory;
        if (c20303714Pw.LIZ.containsKey(str)) {
            return c20303714Pw.LIZ.get(str);
        }
        if ("live_engine".equals(str)) {
            c20303714Pw.LIZ.put(str, new C2270701DnV(str, z, str2) { // from class: X.1DnX
                @Override // X.C2270701DnV, com.bytedance.android.livehostapi.foundation.depend.IPluginType
                public final String getPackageName() {
                    return "com.ss.android.ies.live.liveresource";
                }

                @Override // X.C2270701DnV, com.bytedance.android.livehostapi.foundation.depend.IPluginType
                public final boolean isInstalled() {
                    if (LiveFlavorUtils.isDylite) {
                        return true;
                    }
                    return super.isInstalled();
                }
            });
        } else if ("camera".equals(str)) {
            c20303714Pw.LIZ.put(str, new C2270701DnV(str, z, str2) { // from class: X.1DnW
                @Override // X.C2270701DnV, com.bytedance.android.livehostapi.foundation.depend.IPluginType
                public final String getPackageName() {
                    IHostPlugin iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class);
                    if (iHostPlugin == null) {
                        String str3 = this.b;
                        Intrinsics.checkNotNullExpressionValue(str3, "getPackageName(...)");
                        return str3;
                    }
                    String cameraPluginPackage = iHostPlugin.getCameraPluginPackage();
                    if (StringUtils.isEmpty(cameraPluginPackage)) {
                        String str4 = this.b;
                        Intrinsics.checkNotNull(str4);
                        return str4;
                    }
                    Intrinsics.checkNotNull(cameraPluginPackage);
                    return cameraPluginPackage;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(str, z, str2);
                    Intrinsics.checkNotNullParameter(str, "type");
                    Intrinsics.checkNotNullParameter(str2, "packageName");
                }
            });
        }
        if (c20303714Pw.LIZ.containsKey(str)) {
            return c20303714Pw.LIZ.get(str);
        }
        return new C2270701DnV(str, z, str2);
    }
}
