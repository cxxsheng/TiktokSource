package X;

import com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioTouchApi;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ujB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1719100ujB {
    public final CopyOnWriteArrayList<InterfaceC1719110ujC> LIZ = new CopyOnWriteArrayList<>();
    public AudioTouchApi LIZIZ;

    public final void LIZ() {
        Iterator<InterfaceC1719110ujC> it = this.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            if (it.next().LJII()) {
                AudioTouchApi audioTouchApi = this.LIZIZ;
                if (audioTouchApi != null) {
                    audioTouchApi.setVisibility(0);
                    return;
                }
                return;
            }
        }
        AudioTouchApi audioTouchApi2 = this.LIZIZ;
        if (audioTouchApi2 != null) {
            audioTouchApi2.setVisibility(8);
        }
    }
}
