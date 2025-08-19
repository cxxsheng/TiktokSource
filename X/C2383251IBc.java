package X;

import com.ss.android.ugc.aweme.shortvideo.xbiz.XBizEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IBc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2383251IBc extends XBizEvent.FileEvent {
    public final String LIZJ;
    public final String LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2383251IBc(String creationId, String original, String dest) {
        super(creationId);
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(original, "original");
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.LIZJ = original;
        this.LIZLLL = dest;
    }
}
