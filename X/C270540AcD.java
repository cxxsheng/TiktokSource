package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.ktvimpl.base.controlnode.AddMusicControlNode;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONException;

/* renamed from: X.0AcD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C270540AcD implements InterfaceC270610AcK {
    public final /* synthetic */ AddMusicControlNode LIZ;
    public final /* synthetic */ MusicPanel LIZIZ;

    @Override // X.InterfaceC270610AcK
    public final void onSuccess() throws JSONException {
        this.LIZ.LJIIJ(this.LIZIZ);
    }

    @Override // X.InterfaceC270610AcK
    public final void onFailed(Exception exc) {
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selectMultiKtvMusicPanel checkPermision fail");
        sb.append(", invoke class :");
        sb.append(C270540AcD.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        this.LIZ.LJI(this.LIZIZ);
        C0PRG.LIZIZ.LIZLLL(this.LIZIZ, "choose_check_permission_fail", null);
    }

    public C270540AcD(AddMusicControlNode addMusicControlNode, MusicPanel musicPanel) {
        this.LIZ = addMusicControlNode;
        this.LIZIZ = musicPanel;
    }
}
