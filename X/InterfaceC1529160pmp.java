package X;

import android.app.Application;
import com.bytedance.android.anniex.base.depend.ApplicationDepend;
import com.bytedance.android.anniex.base.depend.DeviceDepend;
import com.bytedance.android.anniex.base.service.AnnieXServiceProvider;

/* renamed from: X.0pmp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1529160pmp {
    ApplicationDepend createApplicationDepend();

    DeviceDepend createDeviceDepend();

    AnnieXServiceProvider createServiceProvider(String str);

    void initRelax(Application application);
}
