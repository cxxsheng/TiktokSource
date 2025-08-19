package X;

import android.view.View;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.model.TextExtraStruct;

/* renamed from: X.19Sf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21583819Sf implements InterfaceC1220540hl3 {
    public final /* synthetic */ MensaContext LIZ;
    public final /* synthetic */ C19SJ LIZIZ;

    public C21583819Sf(MensaContext mensaContext, C19SJ c19sj) {
        this.LIZ = mensaContext;
        this.LIZIZ = c19sj;
    }

    @Override // X.InterfaceC1220540hl3
    public final void onClick(View view, TextExtraStruct textExtraStruct) {
        this.LIZ.getMParams().LJJIZ = textExtraStruct;
        this.LIZIZ.LIZ(C19S1.LIZIZ, this.LIZ);
    }
}
