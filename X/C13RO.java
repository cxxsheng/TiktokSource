package X;

import com.ss.android.ugc.playerkit.PlayerKitUtils;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.Map;

/* renamed from: X.13RO, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13RO extends C20049813Qf {
    public String c;
    public String d;

    public C13RO(InterfaceC20049613Qd interfaceC20049613Qd) {
        super(interfaceC20049613Qd);
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJLIIIJILLIZJL(boolean z) {
        C13XJ player;
        InterfaceC20049613Qd interfaceC20049613Qd = this.b;
        if (interfaceC20049613Qd == null || (player = interfaceC20049613Qd.getPlayer()) == null) {
            return;
        }
        player.setCacheFilePathListener(null);
    }

    @Override // X.C20049813Qf, X.InterfaceC20067413Wz
    public final void LJJ(Map<String, Object> map) {
        C13XJ player = this.b.getPlayer();
        if (player == null) {
            return;
        }
        if (map.get("sub_tag") instanceof String) {
            this.c = (String) map.get("sub_tag");
        }
        ((Boolean) map.get("prepare_only")).booleanValue();
        this.b.getSourceId();
        if (!PlayerKitUtils.LIZLLL() && PlayerSettingCenter.INSTANCE.getEnablePlayCustomCacheDir()) {
            player.setCacheFilePathListener(new C13RN(this));
        }
    }
}
