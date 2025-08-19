package X;

import com.bytedance.android.live.browser.jsbridge.IStateObservingService;

/* renamed from: X.0BIm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC290090BIm<T> extends IStateObservingService.ObservableState<T> {
    public final String LIZIZ;

    @Override // com.bytedance.android.live.browser.jsbridge.IStateObservingService.ObservableState, X.InterfaceC1428390nAI
    public final String getKeyString() {
        return this.LIZIZ;
    }

    public AbstractC290090BIm(String str) {
        super(str);
        this.LIZIZ = str;
    }
}
