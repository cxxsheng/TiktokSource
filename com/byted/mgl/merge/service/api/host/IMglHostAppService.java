package com.byted.mgl.merge.service.api.host;

import android.app.Activity;
import android.app.Application;
import com.bytedance.bdp.bdpbase.core.TechType;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface IMglHostAppService extends IBdpService {
    Activity getHostActivity();

    Application getHostApplication();

    BdpHostInfo getHostInfo();

    String getMglPluginPkg(TechType techType);

    JSONObject getSpecialConfig();

    boolean isFoldDevice();
}
