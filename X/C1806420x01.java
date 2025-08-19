package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import com.tt.option.share.ShareInfoModel;

/* renamed from: X.0x01, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1806420x01 implements InterfaceC1806470x06 {
    public final /* synthetic */ BdpAppContext LIZ;
    public final /* synthetic */ long LIZIZ;
    public final /* synthetic */ ShareInfoModel LIZJ;
    public final /* synthetic */ C1806510x0A LIZLLL;
    public final /* synthetic */ String LJ;
    public final /* synthetic */ String LJFF;
    public final /* synthetic */ String LJI;
    public final /* synthetic */ C1806530x0C LJII;

    public final void LIZ(int i, String str, String str2) {
        String str3;
        C1806530x0C c1806530x0C = this.LJII;
        BdpAppContext bdpAppContext = this.LIZ;
        c1806530x0C.getClass();
        boolean z = false;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("ShareInfoConverter", "unregisterAutoCancelClipLegal");
        }
        BdpHandler bdpHandler = c1806530x0C.LJ;
        String str4 = null;
        if (bdpHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(bdpHandler, null);
        }
        if (c1806530x0C.LJFF != null) {
            ((ForeBackgroundService) bdpAppContext.getService(ForeBackgroundService.class)).unregisterForeBackgroundListener(c1806530x0C.LJFF);
        }
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.LIZIZ);
        if (str != null) {
            BdpLogger.i("ShareInfoConverter", "executeClipTask success resultVideoPath:", str);
            this.LIZJ.getExtra().replaceVideoPath(str);
            this.LIZJ.getExtra().onClipSuccess();
            z = true;
        } else {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        AppBrandMonitor.reportError(this.LIZ, null, null, "othersClipFail", String.valueOf(i), str2);
                        str4 = "others";
                    } else {
                        str4 = "too_late";
                    }
                } else {
                    str4 = "too_short";
                }
            } else {
                str4 = "not_match";
            }
            BdpLogger.e("ShareInfoConverter", "executeClipTask fail failType:", Integer.valueOf(i), "failTypeString:", str4, "failReason:", str2);
        }
        C1806510x0A c1806510x0A = this.LIZLLL;
        if (z) {
            str3 = "success";
        } else {
            str3 = "fail";
        }
        c1806510x0A.LIZIZ = str3;
        InnerEventHelper.mpPublishProcess(this.LIZ, this.LJ, this.LJFF, this.LIZJ.getExtra().getAliasId(), this.LJI, iCurrentTimeMillis, this.LIZLLL.LIZIZ, str4, this.LIZJ.getExtra().hasDefaultBgm());
        this.LJII.LJII(this.LIZJ, this.LIZLLL);
    }

    public C1806420x01(C1806530x0C c1806530x0C, BdpAppContext bdpAppContext, long j, ShareInfoModel shareInfoModel, C1806510x0A c1806510x0A, String str, String str2, String str3) {
        this.LJII = c1806530x0C;
        this.LIZ = bdpAppContext;
        this.LIZIZ = j;
        this.LIZJ = shareInfoModel;
        this.LIZLLL = c1806510x0A;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
    }
}
