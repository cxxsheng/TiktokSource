package X;

import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* renamed from: X.0VeH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC806900VeH<V> extends AbstractC1103300ehx<V> {
    public AbstractC806900VeH() {
        EventBusWrapper.register(this);
    }

    @Override // X.AbstractC1103300ehx, X.InterfaceC1106010emK
    public final void LJIIIZ() {
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }
}
