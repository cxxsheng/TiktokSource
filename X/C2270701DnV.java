package X;

import android.content.Context;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostPlugin;
import com.bytedance.android.livehostapi.foundation.depend.IPluginType;
import java.io.File;
import java.io.FilenameFilter;

/* renamed from: X.1DnV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2270701DnV implements IPluginType {
    public final String a;
    public final String b;
    public final boolean c;
    public String[] d;
    public final C21699919pS e = new FilenameFilter() { // from class: X.19pS
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            if (str.startsWith("lib") && str.endsWith(".so")) {
                return true;
            }
            return false;
        }
    };

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public final void load(Context context, boolean z) {
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public String getPackageName() {
        return this.b;
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public final String getType() {
        return this.a;
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public final boolean isNeedPreload() {
        return this.c;
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public final boolean checkLoaded() {
        return ((IHostPlugin) ServiceManager.getService(IHostPlugin.class)).checkPluginLoaded(this.b);
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public final boolean load() {
        return ((IHostPlugin) ServiceManager.getService(IHostPlugin.class)).load(this.b);
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public final void preload() {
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
    public final String[] getPluginSoFiles() {
        System.currentTimeMillis();
        String packageName = getPackageName();
        if (this.d == null) {
            String nativeLibraryDir = ((IHostPlugin) ServiceManager.getService(IHostPlugin.class)).getNativeLibraryDir(packageName);
            if (nativeLibraryDir == null) {
                return null;
            }
            File file = new File(nativeLibraryDir);
            if (file.isDirectory()) {
                this.d = file.list(this.e);
            }
        }
        return this.d;
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public final void checkInstall(Context context, InterfaceC2270621DnN interfaceC2270621DnN) {
        checkInstall(context, "", interfaceC2270621DnN);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.19pS] */
    public C2270701DnV(String str, boolean z, String str2) {
        this.a = str;
        this.c = z;
        this.b = str2;
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.IPluginType
    public final void checkInstall(Context context, String str, InterfaceC2270621DnN interfaceC2270621DnN) {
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
    public final void checkInstall(Context context, String str, InterfaceC2270621DnN interfaceC2270621DnN, boolean z) {
        if (isInstalled()) {
            if (interfaceC2270621DnN != null) {
                interfaceC2270621DnN.onSuccess(getPackageName());
                return;
            }
            return;
        }
        ((IHostPlugin) ServiceManager.getService(IHostPlugin.class)).check(context, this, str, interfaceC2270621DnN, z);
    }
}
