package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QyK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C691930QyK implements ByteXGenericLifecycleObserver {
    public final ShortVideoContext a;
    public final IMediaController b;
    public final InterfaceC693800R3f c;
    public volatile boolean d;
    public final C0KYC e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public C691930QyK(ShortVideoContext shortVideoContext, IMediaController mediaController, C691790Qy6 onPhotoListener) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(mediaController, "mediaController");
        Intrinsics.checkNotNullParameter(onPhotoListener, "onPhotoListener");
        this.a = shortVideoContext;
        this.b = mediaController;
        this.c = onPhotoListener;
        this.e = new C0KYC(shortVideoContext.F);
    }
}
