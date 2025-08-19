package X;

import android.content.Context;
import android.text.TextUtils;
import com.byted.mgl.merge.service.api.starkcontainer.BdpStarkMergeService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.GameInfo;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.gamemanager.StarkGameManager;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Imm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C480930Imm implements BdpStarkMergeService {
    @Override // com.byted.mgl.merge.service.api.starkcontainer.BdpStarkMergeService
    public final void initProcess(Object... objArr) {
        BdpLogger.i("BdpStarkServiceImpl", "BdpStarkServiceImpl:initProcess");
    }

    @Override // com.byted.mgl.merge.service.api.starkcontainer.BdpStarkMergeService
    public final void cleanScStorage(int i) {
        BdpLogger.i("BdpStarkServiceImpl", "BdpStarkServiceImpl:cleanScStorage");
        StarkGameManager.LIZ.getClass();
        Context context = C473470Iak.LIZ();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        File file = new File(C480980Imr.LJFF(context));
        File file2 = new File(C480980Imr.LJ(context));
        File file3 = new File(C480980Imr.LJI(context));
        File file4 = new File(C480980Imr.LIZLLL(context));
        C480980Imr.LIZJ(file);
        C480980Imr.LIZJ(file2);
        C480980Imr.LIZJ(file3);
        C480980Imr.LIZJ(file4);
        StarkGameManager.LIZIZ.getClass();
        C480950Imo.LIZJ();
        Iterator it = C480950Imo.LIZ().iterator();
        while (it.hasNext()) {
            C473450Iai.LIZ.LIZIZ(((GameInfo) it.next()).getAppid());
        }
        StarkGameManager.LIZIZ.getClass();
        C480950Imo.LIZ().clear();
        C480950Imo.LIZIZ();
        C473210IaK.LIZ.edit().clear().apply();
    }

    @Override // com.byted.mgl.merge.service.api.starkcontainer.BdpStarkMergeService
    public final void handleAction(String str, Object... objArr) {
        BdpLogger.i("BdpStarkServiceImpl", "handleAction", str);
    }

    @Override // com.byted.mgl.merge.service.api.starkcontainer.BdpStarkMergeService
    public final void triggerScGameManage(String str, String str2) {
        long j;
        BdpLogger.i("BdpStarkServiceImpl", "BdpStarkServiceImpl:triggerScGameManage");
        Context context = C473470Iak.LIZ();
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObjectLIZLLL = C485420Iu1.LIZLLL(GameSettings.BDP_SC_CONFIG);
        if (jSONObjectLIZLLL == null) {
            jSONObjectLIZLLL = new JSONObject();
        }
        if (jSONObjectLIZLLL.optInt("trigger_game_manage_switch", 1) == 0) {
            BdpLogger.i("BdpStarkServiceImpl", "setting config not should trigger sc game manage");
            return;
        }
        if (TextUtils.equals(str, "sdk_launch")) {
            j = PageSessionHandleDelay.DEFAULT;
        } else {
            j = 100;
        }
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.delayedMillis(j);
        builder.onIO();
        builder.runnable(new Runnable() { // from class: X.0Imn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    StarkGameManager.LIZ.LJIIJ(System.currentTimeMillis() / 1000);
                    if (!C481000Imt.LIZJ()) {
                        StarkGameManager.LIZJ();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.com.bd.BdpStarkServiceImpl$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("BdpStarkServiceImpl", e);
                }
            }
        });
        BdpPool.execute(builder.build());
    }
}
