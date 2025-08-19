package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RTr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700680RTr implements C0RVK<Effect> {
    public final Effect LIZ;
    public final int LIZIZ;
    public final RequestSource LIZJ;
    public final List<Effect> LIZLLL;
    public final Bundle LJ;
    public final C0RVP LJFF;
    public final InterfaceC700690RTs LJI;
    public final int LJII;
    public final String LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final C701480RWt LJIIL;

    @Override // X.C0RVK
    public final Effect getSticker() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C700680RTr(Effect sticker, int i, RequestSource requestSource, List<? extends Effect> list, Bundle bundle, C0RVP c0rvp, InterfaceC700690RTs interfaceC700690RTs, int i2, String str, boolean z, boolean z2, boolean z3, C701480RWt c701480RWt) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        this.LIZ = sticker;
        this.LIZIZ = i;
        this.LIZJ = requestSource;
        this.LIZLLL = list;
        this.LJ = bundle;
        this.LJFF = c0rvp;
        this.LJI = interfaceC700690RTs;
        this.LJII = i2;
        this.LJIIIIZZ = str;
        this.LJIIIZ = z;
        this.LJIIJ = z2;
        this.LJIIJJI = z3;
        this.LJIIL = c701480RWt;
    }
}
