package X;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ggw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426350Ggw<T extends BaseShortVideoContext> extends AbstractC426390Gh0<InterfaceC426400Gh1<T>> {
    public final C426320Ggt<T> LIZJ;
    public final String LIZLLL;

    @Override // X.AbstractC426390Gh0
    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public C426350Ggw(C426320Ggt<T> saveParams) {
        Intrinsics.checkNotNullParameter(saveParams, "saveParams");
        this.LIZJ = saveParams;
        this.LIZLLL = "DraftSaveWorkflow";
    }
}
