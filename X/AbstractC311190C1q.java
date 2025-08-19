package X;

import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService;
import com.bytedance.android.live.liveinteract.voicechat.VoiceChatMuteManager;
import com.bytedance.android.livesdk.link.model.bridge.ISilenceResponseBridge;
import com.bytedance.android.livesdk.link.model.bridge.IUnSilenceResponseBridge;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C1q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC311190C1q extends C06GX<C0AZ5> {
    public final boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public long f;
    public final CompositeDisposable g;

    public abstract void LJJJJLI(ISilenceResponseBridge iSilenceResponseBridge);

    public abstract void LJJJJLL(IUnSilenceResponseBridge iUnSilenceResponseBridge);

    @Override // X.C06GX
    public final void detachView() {
        super.detachView();
        this.g.clear();
    }

    public static VoiceChatMuteManager LJJJJL() {
        InterfaceC304590Bq2 interfaceC304590Bq2MuteManager;
        IVoiceChatAdminService.Companion.getClass();
        IVoiceChatAdminService iVoiceChatAdminServiceLIZ = C313810CBs.LIZ();
        if (iVoiceChatAdminServiceLIZ != null) {
            interfaceC304590Bq2MuteManager = iVoiceChatAdminServiceLIZ.muteManager();
        } else {
            interfaceC304590Bq2MuteManager = null;
        }
        if (!(interfaceC304590Bq2MuteManager instanceof VoiceChatMuteManager)) {
            return null;
        }
        return (VoiceChatMuteManager) interfaceC304590Bq2MuteManager;
    }

    public AbstractC311190C1q(boolean z, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = z;
        this.g = new CompositeDisposable();
    }
}
