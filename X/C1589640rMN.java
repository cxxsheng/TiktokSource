package X;

import com.bytedance.android.livesdk.interactivity.publicscreen.strategy.updater.DynamicSpeedMessageUpdaterV2;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0rMN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1589640rMN implements InterfaceC1588880rL9 {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public C1588480rKV LJIIJ;
    public C1588480rKV LJIIJJI;
    public C1588990rLK LJIIL;
    public int LJIILIIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public InterfaceC1588860rL7<AbstractC1587520rIx<?>> LJIJ;
    public InterfaceC1588860rL7<AbstractC1586930rI0> LJIJI;
    public DynamicSpeedMessageUpdaterV2 LJIJJ;
    public AbstractC1590110rN8 LJIJJLI;
    public long LJIILJJIL = 500;
    public final float LJIIZILJ = C1592520rR1.LJIIIIZZ();

    @Override // X.InterfaceC1588880rL9
    public final C1588990rLK LLJI() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC1588880rL9
    public final C1588480rKV LLJIJIL() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC1588880rL9
    public final float LLJILJIL() {
        return this.LJIIZILJ;
    }

    @Override // X.InterfaceC1588880rL9
    public final boolean LLJILJILJ() {
        return this.LJIILLIIL;
    }

    @Override // X.InterfaceC1588880rL9
    public final boolean LLJILLL() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC1588880rL9
    public final C1588480rKV LLJJ() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC1588880rL9
    public final C1588480rKV LLJJI() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC1588880rL9
    public final InterfaceC1588860rL7<AbstractC1586930rI0> LLJJIII() {
        return this.LJIJI;
    }

    @Override // X.InterfaceC1588880rL9
    public final InterfaceC1588860rL7<AbstractC1587520rIx<?>> LLJJIJI() {
        return this.LJIJ;
    }

    public final String toString() {
        String name;
        String name2;
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextMessageConfig{textMessageRenderTextProcessor=");
        InterfaceC1588860rL7<AbstractC1587520rIx<?>> interfaceC1588860rL7 = this.LJIJ;
        String string2 = "null";
        if (interfaceC1588860rL7 == null) {
            name = "null";
        } else {
            name = interfaceC1588860rL7.getName();
        }
        sb.append(name);
        sb.append(", pluginMessageRenderTextProcessor=");
        InterfaceC1588860rL7<AbstractC1586930rI0> interfaceC1588860rL72 = this.LJIJI;
        if (interfaceC1588860rL72 == null) {
            name2 = "null";
        } else {
            name2 = interfaceC1588860rL72.getName();
        }
        sb.append(name2);
        sb.append(", showLuckyBoxMsg=");
        sb.append(this.LIZ);
        sb.append(", showInteractLegalMsg=");
        sb.append(this.LIZIZ);
        sb.append(", showShareGuideMsg=");
        sb.append(this.LIZJ);
        sb.append(", showOfficialChannelTopMsg=");
        sb.append(this.LIZLLL);
        sb.append(", enableInteractionMsgRoomFilter=");
        sb.append(this.LJ);
        sb.append(", enableIntroMsgFilter=");
        sb.append(this.LJFF);
        sb.append(", enableInteractionMsgFoldStrategy=");
        sb.append(this.LJI);
        sb.append(", enterMsgFoldStrategy=");
        sb.append(this.LJII);
        sb.append(", enableFloatingList=");
        sb.append(this.LJIIIIZZ);
        sb.append(", enableLandScapeShowStyle=");
        sb.append(this.LJIIIZ);
        sb.append(", scrollSpeedMsPerInch=");
        sb.append(this.LJIILIIL);
        sb.append(", enableMediaBadge=");
        sb.append(this.LJIILL);
        sb.append(", portraitShowStyle=");
        C1588480rKV c1588480rKV = this.LJIIJ;
        if (c1588480rKV == null) {
            string = "null";
        } else {
            string = c1588480rKV.toString();
        }
        sb.append(string);
        sb.append(", landscapeShowStyle=");
        C1588480rKV c1588480rKV2 = this.LJIIJJI;
        if (c1588480rKV2 != null) {
            string2 = c1588480rKV2.toString();
        }
        sb.append(string2);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
