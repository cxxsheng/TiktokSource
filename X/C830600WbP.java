package X;

import android.graphics.RectF;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0WbP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C830600WbP implements InterfaceC830620WbR {
    public final /* synthetic */ InterfaceC830620WbR LIZ;
    public final /* synthetic */ Aweme LIZIZ;
    public final /* synthetic */ C0XAI LIZJ;

    @Override // X.InterfaceC830620WbR
    public final long LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // X.InterfaceC830620WbR
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // X.InterfaceC830620WbR
    public final boolean LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // X.InterfaceC830620WbR
    public final String LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // X.InterfaceC830620WbR
    public final RectF LJ() {
        return this.LIZ.LJ();
    }

    @Override // X.InterfaceC830620WbR
    public final String LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // X.InterfaceC830620WbR
    public final String getDebugInfo() {
        return this.LIZ.getDebugInfo();
    }

    @Override // X.InterfaceC830620WbR
    public final String getSearchSchema() {
        return this.LIZ.getSearchSchema();
    }

    @Override // X.InterfaceC830620WbR
    public final String getText() {
        return this.LIZ.getText();
    }

    @Override // X.InterfaceC830620WbR
    public final boolean isAd() {
        return this.LIZ.isAd();
    }

    @Override // X.InterfaceC830620WbR
    public final boolean isDigg() {
        return this.LIZ.isDigg();
    }

    @Override // X.InterfaceC830620WbR
    public final String getAwemeId() {
        return this.LIZIZ.getAid();
    }

    @Override // X.InterfaceC830620WbR
    public final String getEnterFrom() {
        C0XAI c0xai = this.LIZJ;
        if (c0xai != null) {
            return c0xai.getEventType();
        }
        return null;
    }

    public C830600WbP(InterfaceC830620WbR interfaceC830620WbR, Aweme aweme, C0XAI c0xai) {
        this.LIZIZ = aweme;
        this.LIZJ = c0xai;
        this.LIZ = interfaceC830620WbR;
    }
}
