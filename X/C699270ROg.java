package X;

import com.ss.android.medialib.presenter.IStickerRequestCallback;
import java.util.Iterator;

/* renamed from: X.0ROg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C699270ROg implements IStickerRequestCallback {
    public static final C699270ROg LIZ = new C699270ROg();

    @Override // com.ss.android.medialib.presenter.IStickerRequestCallback
    public final void onStickerRequested(long j, boolean z) {
        Iterator<T> it = C0ROP.LIZ.iterator();
        while (it.hasNext()) {
            ((IStickerRequestCallback) it.next()).onStickerRequested(j, z);
        }
    }
}
