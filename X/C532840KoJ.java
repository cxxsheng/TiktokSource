package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.sticker.presenter.handler.IStickerUploadImageProcessor;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.sticker.types.upload_image.StickerUploadImageProcessorImpl;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KoJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C532840KoJ extends C0RQ2 implements C0ROB, ByteXGenericLifecycleObserver {
    public final IStickerUploadImageProcessor b;
    public Effect c;

    @Override // X.C0RQ2
    public final void LJ() {
        this.c = null;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public C532840KoJ(StickerUploadImageProcessorImpl processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.b = processor;
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return C0RQX.LJJIJ(session.LIZ);
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        this.c = session.LIZ;
    }

    @Override // X.C0ROB
    public final void onMessageReceived(int i, int i2, int i3, String str) {
        if (C0RQX.LJJIJ(this.c) && i == 69 && i2 == 1) {
            this.b.LIZIZ(i2, i3, str);
        }
    }
}
