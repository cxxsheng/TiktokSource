package X;

import com.ss.android.ugc.aweme.simkit.model.builder.PlayerOptionsBuilder;
import com.ss.android.ugc.aweme.simkit.model.builder.SimDataBuilder;
import com.ss.android.ugc.playerkit.model.MediaType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kxu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1343830kxu extends AbstractC2278851E1o {
    public final InterfaceC1662260tFV LIZLLL;
    public final InterfaceC20076613aD LJ;

    @Override // X.AbstractC2278851E1o
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.AbstractC2278851E1o
    public final void LJII() {
        if (this.LJ == null) {
            this.LIZLLL.stop();
        } else {
            C1322350kPG.LIZIZ("BGMTask", "call play");
            this.LIZLLL.LIZ(this.LJ);
        }
    }

    public C1343830kxu(String str, InterfaceC1662260tFV player) {
        Intrinsics.checkNotNullParameter(player, "player");
        this.LIZLLL = player;
        InterfaceC20076613aD interfaceC20076613aDBuildIPlayRequest = null;
        if (str != null && str.length() > 0) {
            SimDataBuilder simDataBuilder = new SimDataBuilder();
            simDataBuilder.setSourceID(str);
            C20121713hU c20121713hUCreatePlayItem = simDataBuilder.createPlayItem();
            c20121713hUCreatePlayItem.LIZIZ(str);
            PlayerOptionsBuilder playerOptionsBuilderPlayerOptions = c20121713hUCreatePlayItem.LIZ().playerOptions();
            playerOptionsBuilderPlayerOptions.setMediaType(MediaType.AUDIO);
            playerOptionsBuilderPlayerOptions.setLoop(true);
            interfaceC20076613aDBuildIPlayRequest = playerOptionsBuilderPlayerOptions.setUpToBuilder().toBuild().buildIPlayRequest();
        }
        this.LJ = interfaceC20076613aDBuildIPlayRequest;
    }
}
