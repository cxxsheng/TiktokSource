package com.bytedance.android.livehostapi.foundation.depend;

import X.C442650HHg;
import X.InterfaceC2270621DnN;
import android.content.Context;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.foundation.depend.NewPluginType;
import java.io.File;
import java.io.FilenameFilter;

/* loaded from: classes46.dex */
public enum NewPluginType implements IPluginType {
    LiveResource("live_engine", true, ""),
    Camera("camera", true, "com.ss.android.ugc.live.liveshortvideo_so"),
    IESVideoClipLibPlugin("iesvideocliplib_plugin", true, "com.ss.android.ugc.aweme.iesvideoclip") { // from class: com.bytedance.android.livehostapi.foundation.depend.NewPluginType.1
        @Override // com.bytedance.android.livehostapi.foundation.depend.NewPluginType, com.bytedance.android.livehostapi.foundation.depend.IPluginType
        public boolean isInstalled() {
            if (C442650HHg.LIZIZ()) {
                return true;
            }
            return ((IHostPlugin) ServiceManager.getService(IHostPlugin.class)).checkPluginInstalled(getPackageName());
        }
    };

    public final boolean mNeedPreload;
    public final String mPackageName;
    public String[] mPluginSoFiles;
    public final FilenameFilter mSoFileFilter;
    public final String mType;
    public final IPluginType strategy;

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public boolean checkLoaded() {
        return this.strategy.checkLoaded();
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public String getPackageName() {
        return this.strategy.getPackageName();
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public String[] getPluginSoFiles() {
        return this.strategy.getPluginSoFiles();
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public String getType() {
        return this.strategy.getType();
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public boolean isInstalled() {
        return this.strategy.isInstalled();
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public boolean isNeedPreload() {
        return this.strategy.isNeedPreload();
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public boolean load() {
        return this.strategy.load();
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public void preload() {
        this.strategy.preload();
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public void load(Context context, boolean z) {
        this.strategy.load(context, z);
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public void checkInstall(Context context, InterfaceC2270621DnN interfaceC2270621DnN) {
        this.strategy.checkInstall(context, interfaceC2270621DnN);
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public void checkInstall(Context context, String str, InterfaceC2270621DnN interfaceC2270621DnN) {
        this.strategy.checkInstall(context, str, interfaceC2270621DnN);
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public void checkInstall(Context context, String str, InterfaceC2270621DnN interfaceC2270621DnN, boolean z) {
        this.strategy.checkInstall(context, str, interfaceC2270621DnN, z);
    }

    NewPluginType(String str, boolean z, String str2) {
        this.mSoFileFilter = new FilenameFilter() { // from class: X.1Dnb
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str3) {
                NewPluginType newPluginType = NewPluginType.LiveResource;
                if (str3.startsWith("lib") && str3.endsWith(".so")) {
                    return true;
                }
                return false;
            }
        };
        this.mType = str;
        this.mNeedPreload = z;
        this.mPackageName = str2;
        this.strategy = ((IPluginTypeFactoryService) ServiceManager.getService(IPluginTypeFactoryService.class)).create(this, str, z, str2);
    }
}
