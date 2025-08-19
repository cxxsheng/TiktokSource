package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.resources.IMainAssetModel;
import com.bytedance.android.live.core.resources.ResourceH265Model;
import com.bytedance.android.live.core.resources.ResourceH265SuperModel;
import com.bytedance.android.livesdk.gift.model.CardLockInfo;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.DIYGiftToolbarInfo;
import com.bytedance.android.livesdk.gift.model.PluginInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.0sut, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649480sut {
    public static final boolean LIZJ(DIYGiftCardInfo dIYGiftCardInfo) {
        CardLockInfo lockInfo;
        Intrinsics.checkNotNullParameter(dIYGiftCardInfo, "<this>");
        if (dIYGiftCardInfo.getLockInfo() == null || ((lockInfo = dIYGiftCardInfo.getLockInfo()) != null && lockInfo.getLockStatus() == CardLockInfo.Companion.LockStatus.UNLOCKED.getV())) {
            return true;
        }
        return false;
    }

    public static final String LIZ(DIYGiftToolbarInfo dIYGiftToolbarInfo, String str) {
        Intrinsics.checkNotNullParameter(dIYGiftToolbarInfo, "<this>");
        if (str == null) {
            return null;
        }
        try {
            ArrayList<PluginInfo> arrayListLIZJ = C1651930syq.LIZJ(new JSONArray(str));
            for (DIYGiftCardInfo dIYGiftCardInfo : dIYGiftToolbarInfo.getForceIndexCards()) {
                if (C1651930syq.LJI(arrayListLIZJ, C1651930syq.LJFF(dIYGiftCardInfo))) {
                    return dIYGiftCardInfo.getCardName();
                }
            }
            for (DIYGiftCardInfo dIYGiftCardInfo2 : dIYGiftToolbarInfo.getCards()) {
                if (C1651930syq.LJI(arrayListLIZJ, C1651930syq.LJFF(dIYGiftCardInfo2))) {
                    return dIYGiftCardInfo2.getCardName();
                }
            }
            return null;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.mo.ut.gif35", "fincarna", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public static final boolean LIZIZ(IAssetsModel iAssetsModel, String str) {
        ResourceH265SuperModel h265SuperResourceModel;
        String md5;
        ResourceH265Model h265ResourceModel;
        Intrinsics.checkNotNullParameter(iAssetsModel, "<this>");
        if (!TextUtils.equals(str, iAssetsModel.getMD5())) {
            IMainAssetModel iMainAssetModel = (IMainAssetModel) iAssetsModel.castToOrNull(IMainAssetModel.class);
            String md52 = null;
            if (iMainAssetModel != null && iMainAssetModel.getH265ResourceModel() != null) {
                IMainAssetModel iMainAssetModel2 = (IMainAssetModel) iAssetsModel.castToOrNull(IMainAssetModel.class);
                if (iMainAssetModel2 != null && (h265ResourceModel = iMainAssetModel2.getH265ResourceModel()) != null) {
                    md5 = h265ResourceModel.getMd5();
                } else {
                    md5 = null;
                }
                if (TextUtils.equals(str, md5)) {
                    return true;
                }
            }
            IMainAssetModel iMainAssetModel3 = (IMainAssetModel) iAssetsModel.castToOrNull(IMainAssetModel.class);
            if (iMainAssetModel3 != null && iMainAssetModel3.getH265SuperResourceModel() != null) {
                IMainAssetModel iMainAssetModel4 = (IMainAssetModel) iAssetsModel.castToOrNull(IMainAssetModel.class);
                if (iMainAssetModel4 != null && (h265SuperResourceModel = iMainAssetModel4.getH265SuperResourceModel()) != null) {
                    md52 = h265SuperResourceModel.getMd5();
                }
                if (TextUtils.equals(str, md52)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
