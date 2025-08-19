package X;

import com.bytedance.android.live.liveinteract.voicechat.util.VoiceInteractSceneUtil;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0BTh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C292900BTh implements InterfaceC292990BTq {
    public final /* synthetic */ int LIZ;
    public final /* synthetic */ int LIZIZ;
    public final /* synthetic */ int LIZJ;
    public final /* synthetic */ Function0<Unit> LIZLLL;

    @Override // X.InterfaceC292990BTq
    public final void LIZJ() {
        Function0<Unit> function0 = this.LIZLLL;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // X.InterfaceC292990BTq
    public final void LIZ() {
        if (this.LIZIZ == 9 && this.LIZJ == 61) {
            VoiceInteractSceneUtil.LIZLLL("reject");
        }
    }

    @Override // X.InterfaceC292990BTq
    public final void LIZIZ() {
        if (this.LIZIZ == 9 && this.LIZJ == 61) {
            VoiceInteractSceneUtil.LIZLLL("accept");
        }
    }

    public final void LIZLLL() {
        Function0<Unit> function0;
        int i = this.LIZ;
        if ((i == 5 || i == 9) && this.LIZIZ == 9 && this.LIZJ == 61) {
            HashMap map = new HashMap();
            VoiceInteractSceneUtil.LIZIZ(map);
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_end_show", map, IRoom.class);
        }
        if (this.LIZ == 9 && (function0 = this.LIZLLL) != null) {
            function0.invoke();
        }
    }

    public C292900BTh(int i, int i2, int i3, Function0<Unit> function0) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = function0;
    }
}
