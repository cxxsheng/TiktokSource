package X;

import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.share.constant.ShareAppMsgError;
import com.minigame.merge.option.share.ShareInfoModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;

/* renamed from: X.0wzK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1805990wzK implements InterfaceC1806100wzV {
    public final /* synthetic */ C1805830wz4 LIZ;

    public C1805990wzK(C1805830wz4 c1805830wz4) {
        this.LIZ = c1805830wz4;
    }

    @Override // X.InterfaceC1806100wzV
    public final void LIZ(ShareAppMsgError shareAppMsgError) {
        this.LIZ.LIZJ(shareAppMsgError);
    }

    @Override // X.InterfaceC1806100wzV
    public final void onInternalError(String str) {
        this.LIZ.LIZLLL(str);
    }

    @Override // X.InterfaceC1806100wzV
    public final void LIZIZ(final ShareInfoModel shareInfoModel, C1806160wzb c1806160wzb) {
        C1805830wz4 c1805830wz4 = this.LIZ;
        c1805830wz4.LJIL = c1806160wzb;
        c1805830wz4.LIZJ = true;
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0wzR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.b.LIZ.LJIIIIZZ(shareInfoModel);
            }
        });
    }
}
