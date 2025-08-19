package X;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.IInterface;
import com.bytedance.mira.plugin.Plugin;
import java.util.List;

/* renamed from: X.0Hqi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public interface InterfaceC457890Hqi extends IInterface {
    List LJIILLIIL(int i, String str, String str2);

    ResolveInfo LJJJI(int i, String str, Intent intent);

    List LJJJIL(int i, String str);

    List<Plugin> LJJJJJ();

    String LJJJJJL(String str);

    boolean LJJJLZIJ(String str);

    List LJJLIIIIJ(int i, String str, Intent intent);

    int LJJLIIIJLLLLLLLZ(String str);

    ProviderInfo LJJLJLI(ComponentName componentName, int i);

    int LJLJI(int i, String str, boolean z);

    ServiceInfo LJLJL(ComponentName componentName, int i);

    ResolveInfo LJLJLLL(int i, String str, Intent intent);

    List LJLLILLLL(int i, String str, Intent intent);

    PackageInfo LJLLJ(String str, int i);

    ActivityInfo LJZ(ComponentName componentName, int i);

    ProviderInfo LJZL(int i, String str);

    boolean LLIIJLIL(Plugin plugin);

    Plugin LLIIL(String str);

    ActivityInfo LLILIL(ComponentName componentName, int i);

    boolean LLILLJJLI(String str);

    int LLILZIL(int i, String str);

    boolean checkPluginInstalled(String str);

    ApplicationInfo getApplicationInfo(String str, int i);

    List<String> getInstalledPackageNames();

    int getPluginStatus(String str);
}
