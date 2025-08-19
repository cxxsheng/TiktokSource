package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.minigame.merge.miniapp.game.more.common.MGUtil;
import com.minigame.merge.miniapp.game.more.common.entity.MGMetaInfoDataEntity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import org.json.JSONObject;

/* renamed from: X.0Iz3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C488540Iz3 {
    public static String LIZ(final BdpAppContext bdpAppContext, final MGMetaInfoDataEntity mGMetaInfoDataEntity, final MGMetaInfoDataEntity mGMetaInfoDataEntity2, final JSONObject jSONObject, final boolean z, final boolean z2) {
        if (mGMetaInfoDataEntity != null && mGMetaInfoDataEntity2 != null && !TextUtils.isEmpty(mGMetaInfoDataEntity2.a)) {
            C0J9U.LJFF(new Runnable() { // from class: X.0Iz0
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:41:0x00fc  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 299
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC488510Iz0.run():void");
                }
            }, ThreadPools.defaults(), true);
            ((MiniAppStatusService) bdpAppContext.getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("realJumpTarget: [");
            sb.append(mGMetaInfoDataEntity.a);
            sb.append(" / ");
            sb.append(mGMetaInfoDataEntity.b);
            sb.append("] => [");
            sb.append(mGMetaInfoDataEntity2.a);
            sb.append(" / ");
            sb.append(mGMetaInfoDataEntity2.b);
            sb.append("](");
            sb.append(mGMetaInfoDataEntity2.g);
            sb.append(")");
            AppBrandLogger.d("_MG_Jump", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("jumping to ");
            sb2.append(mGMetaInfoDataEntity2.a);
            return MGUtil.mkMsg(true, StringBuilderCache.release(sb2));
        }
        return MGUtil.mkMsg(false, "error src or dest appInfo");
    }
}
