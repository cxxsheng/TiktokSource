package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RHk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C697490RHk extends C0RQ2 {
    public final ShortVideoContext b;
    public String c;

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return true;
    }

    @Override // X.C0RQ2
    public final void LJ() {
        this.c = null;
    }

    public final String LJIIIIZZ() {
        return this.c;
    }

    public C697490RHk(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.b = shortVideoContext;
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        String string;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        Bundle bundle = session.LJ;
        if (bundle != null) {
            string = bundle.getString("prop_search_params");
        } else {
            string = null;
        }
        this.c = string;
        this.b.T4 = string;
    }
}
