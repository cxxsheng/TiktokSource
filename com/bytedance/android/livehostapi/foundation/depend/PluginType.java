package com.bytedance.android.livehostapi.foundation.depend;

import X.C442650HHg;
import X.InterfaceC2270621DnN;
import android.content.Context;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.foundation.depend.PluginType;
import com.bytedance.common.utility.StringUtils;
import java.io.File;
import java.io.FilenameFilter;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'LivePcdnDouyin' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes46.dex */
public class PluginType implements IPluginType {
    public static final /* synthetic */ PluginType[] $VALUES;
    public static final PluginType AsrSo;
    public static final PluginType BaseSo;
    public static final PluginType Camera;
    public static final PluginType IESVideoClipLibPlugin;
    public static final PluginType LITE_PLAYER_CONTAINER;
    public static final PluginType Live;
    public static final PluginType LiveBMFSo;
    public static final PluginType LivePcdnDouyin;
    public static final PluginType LiveProjectScreenDouyin;
    public static final PluginType LiveProjectScreenHotsoon;
    public static final PluginType LiveSDK;
    public static final PluginType MiniGameEngine;
    public static final PluginType Player;
    public static final PluginType PullSo;
    public static final PluginType SaaSLiveResource;
    public static final PluginType Search;
    public static final PluginType XGPlayer;
    public final boolean mNeedPreload;
    public final String mPackageName;
    public String[] mPluginSoFiles;
    public final FilenameFilter mSoFileFilter;
    public final String mType;

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public void load(Context context, boolean z) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public String getPackageName() {
        return this.mPackageName;
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public String getType() {
        return this.mType;
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public boolean isNeedPreload() {
        return this.mNeedPreload;
    }

    public static PluginType[] values() {
        return (PluginType[]) $VALUES.clone();
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public boolean checkLoaded() {
        return ((IHostPlugin) ServiceManager.getService(IHostPlugin.class)).checkPluginLoaded(this.mPackageName);
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public boolean load() {
        return ((IHostPlugin) ServiceManager.getService(IHostPlugin.class)).load(this.mPackageName);
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public void preload() {
        ((IHostPlugin) ServiceManager.getService(IHostPlugin.class)).preload(getPackageName());
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public boolean isInstalled() {
        IHostPlugin iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class);
        if (iHostPlugin == null) {
            return false;
        }
        boolean zIsFull = iHostPlugin.isFull();
        boolean zCheckPluginInstalled = iHostPlugin.checkPluginInstalled(getPackageName());
        if (!zIsFull && !zCheckPluginInstalled) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public String[] getPluginSoFiles() {
        System.currentTimeMillis();
        String packageName = getPackageName();
        if (this.mPluginSoFiles == null) {
            String nativeLibraryDir = ((IHostPlugin) ServiceManager.getService(IHostPlugin.class)).getNativeLibraryDir(packageName);
            if (nativeLibraryDir == null) {
                return null;
            }
            File file = new File(nativeLibraryDir);
            if (file.isDirectory()) {
                this.mPluginSoFiles = file.list(this.mSoFileFilter);
            }
        }
        return this.mPluginSoFiles;
    }

    static {
        PluginType pluginType = new PluginType("BaseSo", 0, "base_so", true, "com.ss.android.live.baseso");
        BaseSo = pluginType;
        PluginType pluginType2 = new PluginType("Camera", 1, "camera", 1 == true ? 1 : 0, "com.ss.android.ugc.live.liveshortvideo_so") { // from class: com.bytedance.android.livehostapi.foundation.depend.PluginType.1
            @Override // com.bytedance.android.livehostapi.foundation.depend.PluginType, com.bytedance.android.livehostapi.foundation.depend.IPluginType
            public String getPackageName() {
                IHostPlugin iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class);
                if (iHostPlugin == null) {
                    return super.getPackageName();
                }
                String cameraPluginPackage = iHostPlugin.getCameraPluginPackage();
                if (StringUtils.isEmpty(cameraPluginPackage)) {
                    return super.getPackageName();
                }
                return cameraPluginPackage;
            }
        };
        Camera = pluginType2;
        PluginType pluginType3 = new PluginType("LiveSDK", 2, "live_sdk", true, "com.ss.android.ies.live.sdk");
        LiveSDK = pluginType3;
        PluginType pluginType4 = new PluginType("Player", 3, "player", false, "com.ss.android.ugc.live.player");
        Player = pluginType4;
        PluginType pluginType5 = new PluginType("XGPlayer", 4, "player", false, "com.ss.ttm");
        XGPlayer = pluginType5;
        PluginType pluginType6 = new PluginType("LITE_PLAYER_CONTAINER", 5, "player", false, "com.bytedance.article.lite.plugin.ttplayer");
        LITE_PLAYER_CONTAINER = pluginType6;
        PluginType pluginType7 = new PluginType("Live", 6, "liveplugin", false, "com.bytedance.android.liveplugin");
        Live = pluginType7;
        PluginType pluginType8 = new PluginType("MiniGameEngine", 7, "minigamelite", true, "com.ss.android.ugc.aweme.minigamelite") { // from class: com.bytedance.android.livehostapi.foundation.depend.PluginType.2
            @Override // com.bytedance.android.livehostapi.foundation.depend.PluginType, com.bytedance.android.livehostapi.foundation.depend.IPluginType
            public boolean isInstalled() {
                return ((IHostPlugin) ServiceManager.getService(IHostPlugin.class)).checkPluginInstalled(getPackageName());
            }
        };
        MiniGameEngine = pluginType8;
        boolean z = false;
        PluginType pluginType9 = new PluginType("LiveProjectScreenDouyin", 8, "liveprojectcreenplugin", false, "com.ss.android.ugc.aweme.projectscreen_plugin");
        LiveProjectScreenDouyin = pluginType9;
        PluginType pluginType10 = new PluginType("LiveProjectScreenHotsoon", 9, "liveprojectcreenplugin", false, "com.ss.android.ugc.live.liveprojectscreenplugin");
        LiveProjectScreenHotsoon = pluginType10;
        PluginType pluginType11 = new PluginType("PullSo", 10, "pull_so", false, "com.ss.android.live.pullstreamso");
        PullSo = pluginType11;
        PluginType pluginType12 = new PluginType("LiveBMFSo", 11, "bmf_so", false, "com.ss.android.ugc.aweme.pgo");
        LiveBMFSo = pluginType12;
        PluginType pluginType13 = new PluginType("LivePcdnDouyin", 12, "livepcdn", z, "com.ss.android.ugc.aweme.pcdn") { // from class: com.bytedance.android.livehostapi.foundation.depend.PluginType.3
            @Override // com.bytedance.android.livehostapi.foundation.depend.PluginType, com.bytedance.android.livehostapi.foundation.depend.IPluginType
            public boolean isInstalled() {
                IHostPlugin iHostPlugin;
                if (C442650HHg.LIZIZ()) {
                    return true;
                }
                if (!LiveFlavorUtils.isDouyin || (iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class)) == null) {
                    return false;
                }
                return iHostPlugin.checkPluginInstalled(getPackageName());
            }
        };
        LivePcdnDouyin = pluginType13;
        PluginType pluginType14 = new PluginType("AsrSo", 13, "asr_so", z, "com.ss.android.ugc.aweme.asrso") { // from class: com.bytedance.android.livehostapi.foundation.depend.PluginType.4
            @Override // com.bytedance.android.livehostapi.foundation.depend.PluginType, com.bytedance.android.livehostapi.foundation.depend.IPluginType
            public boolean isInstalled() {
                IHostPlugin iHostPlugin;
                if (C442650HHg.LIZIZ()) {
                    return true;
                }
                if (!LiveFlavorUtils.isDouyin || LiveFlavorUtils.isHuoshan || (iHostPlugin = (IHostPlugin) ServiceManager.getService(IHostPlugin.class)) == null) {
                    return false;
                }
                return iHostPlugin.checkPluginInstalled(getPackageName());
            }
        };
        AsrSo = pluginType14;
        PluginType pluginType15 = new PluginType("Search", 14, "search_plugin", false, "com.ss.android.ugc.aweme.search_lite_plugin");
        Search = pluginType15;
        PluginType pluginType16 = new PluginType("IESVideoClipLibPlugin", 15, "iesvideocliplib_plugin", true, "com.ss.android.ugc.aweme.iesvideoclip") { // from class: com.bytedance.android.livehostapi.foundation.depend.PluginType.5
            @Override // com.bytedance.android.livehostapi.foundation.depend.PluginType, com.bytedance.android.livehostapi.foundation.depend.IPluginType
            public boolean isInstalled() {
                if (C442650HHg.LIZIZ()) {
                    return true;
                }
                return ((IHostPlugin) ServiceManager.getService(IHostPlugin.class)).checkPluginInstalled(getPackageName());
            }
        };
        IESVideoClipLibPlugin = pluginType16;
        PluginType pluginType17 = new PluginType("SaaSLiveResource", 16, "live_engine", true, "com.ss.android.open.live.resource");
        SaaSLiveResource = pluginType17;
        $VALUES = new PluginType[]{pluginType, pluginType2, pluginType3, pluginType4, pluginType5, pluginType6, pluginType7, pluginType8, pluginType9, pluginType10, pluginType11, pluginType12, pluginType13, pluginType14, pluginType15, pluginType16, pluginType17};
    }

    public static PluginType valueOf(String str) {
        return (PluginType) Enum.valueOf(PluginType.class, str);
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public void checkInstall(Context context, InterfaceC2270621DnN interfaceC2270621DnN) {
        checkInstall(context, "", interfaceC2270621DnN);
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public void checkInstall(Context context, String str, InterfaceC2270621DnN interfaceC2270621DnN) {
        if (isInstalled()) {
            if (interfaceC2270621DnN != null) {
                interfaceC2270621DnN.onSuccess(getPackageName());
                return;
            }
            return;
        }
        ((IHostPlugin) ServiceManager.getService(IHostPlugin.class)).check(context, this, str, interfaceC2270621DnN);
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public void checkInstall(Context context, String str, InterfaceC2270621DnN interfaceC2270621DnN, boolean z) {
        if (isInstalled()) {
            if (interfaceC2270621DnN != null) {
                interfaceC2270621DnN.onSuccess(getPackageName());
                return;
            }
            return;
        }
        ((IHostPlugin) ServiceManager.getService(IHostPlugin.class)).check(context, this, str, interfaceC2270621DnN, z);
    }

    public PluginType(String str, int i, String str2, boolean z, String str3) {
        this.mSoFileFilter = new FilenameFilter() { // from class: X.1Dna
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str4) {
                PluginType pluginType = PluginType.BaseSo;
                if (str4.startsWith("lib") && str4.endsWith(".so")) {
                    return true;
                }
                return false;
            }
        };
        this.mType = str2;
        this.mNeedPreload = z;
        this.mPackageName = str3;
    }
}
