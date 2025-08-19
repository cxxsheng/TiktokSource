package X;

import com.bytedance.android.live.browser.jsbridge.IStateObservingService;

/* renamed from: X.0nAY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1428550nAY<T> implements InterfaceC1428410nAK {
    public abstract T LIZIZ();

    public abstract IStateObservingService.StaticState<T> LIZJ();

    @Override // X.InterfaceC1428410nAK
    public final String getKey() {
        return LIZJ().getKeyString();
    }
}
