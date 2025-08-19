package X;

import com.bytedance.android.live.liveinteract.playmode.IncompatibleTag;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;

/* renamed from: X.0Bua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC307410Bua implements InterfaceC307520Bul {
    @Override // X.InterfaceC307520Bul
    public final boolean beforeOpen() {
        return true;
    }

    @Override // X.InterfaceC307520Bul
    public final ArrayList<Integer> getOverlayWhiteList() {
        return null;
    }

    @Override // X.InterfaceC307520Bul
    public final Pair<Boolean, String> isSupportSceneChange(int i) {
        return new Pair<>(Boolean.TRUE, "");
    }

    @Override // X.InterfaceC307520Bul
    public final Pair<Boolean, String> isSupportUiLayoutChang(int i) {
        return new Pair<>(Boolean.TRUE, "");
    }

    @Override // X.InterfaceC307520Bul
    public C307460Buf isCanOpen(HashMap<String, Object> map) {
        return new C307460Buf(IncompatibleTag.PLAY_MODE, getPlayModeInfo().LIZ, true, (String) null, 24);
    }
}
