package X;

import android.content.Context;
import com.byted.mgl.merge.service.api.collect.BdpGameCollectService;
import com.byted.mgl.merge.service.api.collect.BdpGameCollectShowInfo;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp_api.depend.ISettingsDepend;
import com.ss.android.ugc.aweme.minigame.merge.views.collect.OldGameCollectedDialog;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameDependServiceImpl;
import java.lang.ref.WeakReference;

/* renamed from: X.1EoD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2296621EoD implements BdpGameCollectService {
    public WeakReference<OldGameCollectedDialog> a;

    @Override // com.byted.mgl.merge.service.api.collect.BdpGameCollectService
    public final BdpGameCollectShowInfo getBdpCollectShowInfo(Context context, boolean z) {
        boolean zEnableDisplayFavoriteMiniapp;
        BdpGameCollectShowInfo.Builder builder = new BdpGameCollectShowInfo.Builder();
        builder.setCollectText(UIUtils.getString(context, R.string.__res_0x7f112a5a));
        builder.setCollectSuccessText(UIUtils.getString(context, R.string.__res_0x7f112a59));
        builder.setCollectFailText(UIUtils.getString(context, R.string.__res_0x7f112a58));
        builder.setRemoveCollectText(UIUtils.getString(context, R.string.__res_0x7f116242));
        builder.setRemoveSuccessText(UIUtils.getString(context, R.string.__res_0x7f116240));
        builder.setRemoveFailText(UIUtils.getString(context, R.string.__res_0x7f11623f));
        builder.setLoginHintText(UIUtils.getString(context, R.string.bdpapp_m_favorite_miniapp_need_after_login));
        ISettingsDepend settingsDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getSettingsDepend();
        if (settingsDepend == null) {
            return builder.build();
        }
        if (z) {
            zEnableDisplayFavoriteMiniapp = settingsDepend.enableDisplayFavoriteMinigame();
        } else {
            zEnableDisplayFavoriteMiniapp = settingsDepend.enableDisplayFavoriteMiniapp();
        }
        builder.setEntranceVisible(zEnableDisplayFavoriteMiniapp);
        return builder.build();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00db  */
    @Override // com.byted.mgl.merge.service.api.collect.BdpGameCollectService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleCollectResult(boolean r15, boolean r16, final java.lang.String r17, boolean r18, android.app.Activity r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, org.json.JSONObject r24) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2296621EoD.handleCollectResult(boolean, boolean, java.lang.String, boolean, android.app.Activity, java.lang.String, java.lang.String, java.lang.String, java.lang.String, org.json.JSONObject):boolean");
    }
}
