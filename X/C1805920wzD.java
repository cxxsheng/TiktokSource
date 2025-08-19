package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.minigame.merge.option.share.ShareInfoModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.0wzD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1805920wzD implements InterfaceC1806210wzg {
    public final /* synthetic */ BdpAppContext LIZ;
    public final /* synthetic */ long LIZIZ;
    public final /* synthetic */ ShareInfoModel LIZJ;
    public final /* synthetic */ C1806160wzb LIZLLL;
    public final /* synthetic */ String LJ;
    public final /* synthetic */ String LJFF;
    public final /* synthetic */ String LJI;
    public final /* synthetic */ C1805910wzC LJII;

    public final void LIZ(int i, String str, String str2) {
        String str3;
        C1805910wzC c1805910wzC = this.LJII;
        BdpAppContext bdpAppContext = this.LIZ;
        c1805910wzC.getClass();
        boolean z = false;
        AppBrandLogger.d("ShareInfoConverter", "unregisterAutoCancelClipLegal");
        BdpHandler bdpHandler = c1805910wzC.LJ;
        final String str4 = null;
        if (bdpHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(bdpHandler, null);
        }
        if (c1805910wzC.LJFF != null) {
            ((MiniAppStatusService) bdpAppContext.getService(MiniAppStatusService.class)).getForeBackgroundManager().LJFF(c1805910wzC.LJFF);
        }
        final int iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.LIZIZ);
        if (str != null) {
            AppBrandLogger.i("ShareInfoConverter", "executeClipTask success resultVideoPath:", str);
            this.LIZJ.getExtra().updateData("videoPath", str);
            this.LIZJ.getExtra().LIZ = true;
            z = true;
        } else {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        C486640Ivz.LIZIZ(this.LIZ, "othersClipFail", String.valueOf(i), str2);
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
            AppBrandLogger.e("ShareInfoConverter", "executeClipTask fail failType:", Integer.valueOf(i), "failTypeString:", str4, "failReason:", str2);
        }
        C1806160wzb c1806160wzb = this.LIZLLL;
        if (z) {
            str3 = "success";
        } else {
            str3 = "fail";
        }
        c1806160wzb.LIZIZ = str3;
        final BdpAppContext bdpAppContext2 = this.LIZ;
        final String str5 = this.LJ;
        final String str6 = this.LJFF;
        final String strLIZ = this.LIZJ.getExtra().LIZ();
        final String str7 = this.LJI;
        final String str8 = this.LIZLLL.LIZIZ;
        final int iLJI = this.LIZJ.getExtra().LJI();
        int i2 = C482310Ip0.LIZIZ;
        C0J9U.LJFF(new Runnable() { // from class: X.0IpM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_publish_process", bdpAppContext2, null, null);
                c473260IaPLIZ.LIZ.kv("position", str5);
                c473260IaPLIZ.LIZ.kv("content_type", str6);
                c473260IaPLIZ.LIZ.kv("alias_id", strLIZ);
                c473260IaPLIZ.LIZ.kv("filter_id", str7);
                c473260IaPLIZ.LIZ.kv("duration", Integer.valueOf(iCurrentTimeMillis));
                c473260IaPLIZ.LIZ.kv("result_type", str8);
                c473260IaPLIZ.LIZ.kv("fail_type", str4);
                c473260IaPLIZ.LIZ.kv("auto_music", Integer.valueOf(iLJI));
                c473260IaPLIZ.LIZ();
            }
        }, ThreadPools.backGround(), true);
        C1805910wzC c1805910wzC2 = this.LJII;
        ShareInfoModel shareInfoModel = this.LIZJ;
        C1806160wzb c1806160wzb2 = this.LIZLLL;
        C1805760wyx c1805760wyx = c1805910wzC2.LIZJ;
        if (c1805760wyx != null) {
            BdpThreadUtil.runOnUIThread(new RunnableC1805800wz1(c1805760wyx));
        }
        c1805910wzC2.LIZ.LIZIZ(shareInfoModel, c1806160wzb2);
    }

    public C1805920wzD(C1805910wzC c1805910wzC, BdpAppContext bdpAppContext, long j, ShareInfoModel shareInfoModel, C1806160wzb c1806160wzb, String str, String str2, String str3) {
        this.LJII = c1805910wzC;
        this.LIZ = bdpAppContext;
        this.LIZIZ = j;
        this.LIZJ = shareInfoModel;
        this.LIZLLL = c1806160wzb;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
    }
}
