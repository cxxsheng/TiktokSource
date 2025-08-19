package X;

import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ahb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2190601Ahb extends C2190611Ahc {
    public final NetMedia LIZIZ;
    public final IPlayable LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2190601Ahb(NetMedia media, IPlayable iPlayable) {
        super(media.getId());
        Intrinsics.checkNotNullParameter(media, "media");
        this.LIZIZ = media;
        this.LIZJ = iPlayable;
    }
}
