package X;

import android.graphics.Rect;
import com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext;
import com.bytedance.android.livesdk.player.game.layout.GameRevLinkLayout;
import com.bytedance.android.livesdkapi.model.PlayerMainApplyConfig;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZOg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903110ZOg implements C17EW {
    public String LIZ = "";
    public LivePlayerLayoutContext LIZIZ;
    public final C903080ZOd LIZJ;

    @Override // X.C17EW
    public final void LIZ() {
        this.LIZJ.LIZ();
        this.LIZIZ = null;
    }

    @Override // X.C17EW
    public final boolean isEnabled() {
        if (this.LIZJ.LIZIZ != null) {
            return true;
        }
        return false;
    }

    public C903110ZOg() {
        C903080ZOd c903080ZOd = new C903080ZOd();
        GameRevLinkLayout gameRevLinkLayout = new GameRevLinkLayout();
        ((ArrayList) c903080ZOd.LIZ).add(new C903100ZOf(gameRevLinkLayout));
        this.LIZJ = c903080ZOd;
    }

    @Override // X.C17EW
    public final C903170ZOm LIZIZ() {
        C0UZL c0uzlLIZIZ;
        C0ZP7 c0zp7;
        C903100ZOf c903100ZOf = this.LIZJ.LIZIZ;
        if (c903100ZOf == null) {
            return null;
        }
        PlayerMainApplyConfig playerMainApplyConfig = c903100ZOf.LIZIZ;
        if (playerMainApplyConfig == null) {
            InterfaceC903120ZOh interfaceC903120ZOh = c903100ZOf.LIZJ;
            if (interfaceC903120ZOh == null || (c0uzlLIZIZ = interfaceC903120ZOh.LIZIZ()) == null || (c0zp7 = c0uzlLIZIZ.LIZIZ.get(0)) == null) {
                return null;
            }
            Rect rect = c0zp7.LJFF;
            playerMainApplyConfig = new PlayerMainApplyConfig(rect.left, 0, c0zp7.LIZIZ, c0zp7.LIZJ, false, false, rect.top, null, 178);
        }
        return new C903170ZOm(playerMainApplyConfig.getContainerVideoWidth(), playerMainApplyConfig.getContainerVideoHeight(), playerMainApplyConfig.getContainerLeftMargin(), playerMainApplyConfig.LJI);
    }

    @Override // X.C17EW
    public final void LIZJ(int i) {
        InterfaceC903120ZOh interfaceC903120ZOh;
        C903100ZOf c903100ZOf = this.LIZJ.LIZIZ;
        if (c903100ZOf != null && (interfaceC903120ZOh = c903100ZOf.LIZJ) != null) {
            interfaceC903120ZOh.LIZJ(i);
        }
    }

    @Override // X.C17EW
    public final boolean W2(String str) {
        LivePlayerLayoutContext livePlayerLayoutContext = this.LIZIZ;
        if (livePlayerLayoutContext == null) {
            return false;
        }
        return this.LIZJ.LIZJ(str, livePlayerLayoutContext);
    }

    @Override // X.C17EW
    public final C903170ZOm LIZLLL(String str, Rect multiLayoutData, String str2) {
        Intrinsics.checkNotNullParameter(multiLayoutData, "multiLayoutData");
        LivePlayerLayoutContext livePlayerLayoutContext = this.LIZIZ;
        if (livePlayerLayoutContext == null) {
            return null;
        }
        C903210ZOq c903210ZOq = new C903210ZOq(multiLayoutData.width(), multiLayoutData.height(), multiLayoutData.left, multiLayoutData.top);
        C903080ZOd c903080ZOd = this.LIZJ;
        if (str2 == null) {
            str2 = this.LIZ;
        }
        PlayerMainApplyConfig playerMainApplyConfigLIZIZ = c903080ZOd.LIZIZ(str, livePlayerLayoutContext, c903210ZOq, str2);
        if (playerMainApplyConfigLIZIZ == null) {
            return null;
        }
        return new C903170ZOm(playerMainApplyConfigLIZIZ.getContainerVideoWidth(), playerMainApplyConfigLIZIZ.getContainerVideoHeight(), playerMainApplyConfigLIZIZ.getContainerLeftMargin(), playerMainApplyConfigLIZIZ.LJI);
    }
}
