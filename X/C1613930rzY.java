package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.core.TabAnimDelegate;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0rzY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1613930rzY implements InterfaceC1614010rzg {
    public final /* synthetic */ TabAnimDelegate LIZ;
    public final /* synthetic */ InterfaceC1613920rzX LIZIZ;
    public final /* synthetic */ InterfaceC1614010rzg LIZJ;
    public final /* synthetic */ InterfaceC1613920rzX LIZLLL;

    @Override // X.InterfaceC1614010rzg
    public final void LIZ() {
        InterfaceC1613350ryc interfaceC1613350rycLIZJ;
        String str = this.LIZ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onExitStart：");
        InterfaceC1613920rzX interfaceC1613920rzX = this.LIZIZ;
        if (interfaceC1613920rzX != null) {
            interfaceC1613350rycLIZJ = C1613840rzP.LIZJ(interfaceC1613920rzX);
        } else {
            interfaceC1613350rycLIZJ = null;
        }
        sb.append(interfaceC1613350rycLIZJ);
        ALogger.d(str, StringBuilderCache.release(sb));
        this.LIZJ.LIZ();
    }

    @Override // X.InterfaceC1614010rzg
    public final void LIZIZ() {
        InterfaceC1613350ryc interfaceC1613350rycLIZJ;
        String str = this.LIZ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onExitEnd：");
        InterfaceC1613920rzX interfaceC1613920rzX = this.LIZIZ;
        if (interfaceC1613920rzX != null) {
            interfaceC1613350rycLIZJ = C1613840rzP.LIZJ(interfaceC1613920rzX);
        } else {
            interfaceC1613350rycLIZJ = null;
        }
        sb.append(interfaceC1613350rycLIZJ);
        ALogger.d(str, StringBuilderCache.release(sb));
        this.LIZJ.LIZIZ();
    }

    @Override // X.InterfaceC1614010rzg
    public final void onEnterEnd() {
        InterfaceC1613350ryc interfaceC1613350rycLIZJ;
        String str = this.LIZ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnterEnd：");
        InterfaceC1613920rzX interfaceC1613920rzX = this.LIZLLL;
        if (interfaceC1613920rzX != null) {
            interfaceC1613350rycLIZJ = C1613840rzP.LIZJ(interfaceC1613920rzX);
        } else {
            interfaceC1613350rycLIZJ = null;
        }
        sb.append(interfaceC1613350rycLIZJ);
        ALogger.d(str, StringBuilderCache.release(sb));
        this.LIZJ.onEnterEnd();
    }

    @Override // X.InterfaceC1614010rzg
    public final void onEnterStart() {
        InterfaceC1613350ryc interfaceC1613350rycLIZJ;
        String str = this.LIZ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnterStart：");
        InterfaceC1613920rzX interfaceC1613920rzX = this.LIZLLL;
        if (interfaceC1613920rzX != null) {
            interfaceC1613350rycLIZJ = C1613840rzP.LIZJ(interfaceC1613920rzX);
        } else {
            interfaceC1613350rycLIZJ = null;
        }
        sb.append(interfaceC1613350rycLIZJ);
        ALogger.d(str, StringBuilderCache.release(sb));
        this.LIZJ.onEnterStart();
    }

    public C1613930rzY(TabAnimDelegate tabAnimDelegate, InterfaceC1613920rzX interfaceC1613920rzX, C1613890rzU c1613890rzU, InterfaceC1613920rzX interfaceC1613920rzX2) {
        this.LIZ = tabAnimDelegate;
        this.LIZIZ = interfaceC1613920rzX;
        this.LIZJ = c1613890rzU;
        this.LIZLLL = interfaceC1613920rzX2;
    }
}
