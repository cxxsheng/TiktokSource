package X;

import java.util.List;
import kotlinx.coroutines.flow.StateFlow;

/* renamed from: X.0xSO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1824010xSO {
    StateFlow<List<AbstractC1814050xCK>> getAvailableDevices();

    StateFlow<AbstractC1814050xCK> getCurrentDevice();

    void switchOutputDevice(AbstractC1814050xCK abstractC1814050xCK);
}
