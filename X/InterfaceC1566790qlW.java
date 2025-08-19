package X;

import com.bytedance.lynx.service.model.LynxServiceConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function6;

/* renamed from: X.0qlW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1566790qlW {
    boolean enabled();

    void fetchSettings(Function6<? super Boolean, ? super String, ? super Integer, ? super String, ? super String, ? super Long, Unit> function6);

    void initLynxSettingsDownloaderAdapter(LynxServiceConfig lynxServiceConfig);
}
