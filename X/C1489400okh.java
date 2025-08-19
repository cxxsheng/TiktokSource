package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.share.callback.IImFetchBulletDataCallback;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0okh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1489400okh implements IImFetchBulletDataCallback {
    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImFetchBulletDataCallback
    public final void onDataNotReady(SharePackage unreadySharePackage, Function1<? super SharePackage, Unit> onDataReady) {
        String string;
        String string2;
        HashMap<String, String> map;
        Intrinsics.checkNotNullParameter(unreadySharePackage, "unreadySharePackage");
        Intrinsics.checkNotNullParameter(onDataReady, "onDataReady");
        String string3 = unreadySharePackage.getExtras().getString("im_extra");
        if (string3 != null) {
            try {
                JSONObject jSONObject = new JSONObject(string3);
                String string4 = JSONObjectProtectorUtils.getString(jSONObject, "life_share_session_id");
                if (string4 == null || (string = JSONObjectProtectorUtils.getString(jSONObject, "life_share_card_type")) == null || (string2 = JSONObjectProtectorUtils.getString(jSONObject, "life_share_id")) == null) {
                    return;
                }
                String string5 = JSONObjectProtectorUtils.getString(jSONObject, "life_track_params");
                if (string5 == null) {
                    string5 = "";
                }
                Object objFromJson = GsonUtil.fromJson(string5, (Class<Object>) HashMap.class);
                if (objFromJson instanceof HashMap) {
                    map = (HashMap) objFromJson;
                } else {
                    map = null;
                }
                PoiServiceImpl.LLJJJJLIIL().LJIIJ(string, string4, string2, map, unreadySharePackage, onDataReady);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sha.lif56", "odnot1rea2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
