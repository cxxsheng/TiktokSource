package com.bytedance.android.livesdk.dislike.tip;

import X.C1486070ofK;
import X.C1FNT;
import X.C2359291HGy;
import X.C274780Aj3;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;

/* loaded from: classes23.dex */
public final class RoomOptimizeRecommendTipHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(71));

    public static boolean LIZ() {
        if (TextUtils.equals(C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap().get("enter_from_merge"), "homepage_hot")) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZIZ() {
        if (((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin() && LIZ() && ((C1FNT) LIZ.getValue()).LIZJ()) {
            Lazy lazy = LIZ;
            String strLIZJ = ((C1FNT) lazy.getValue()).getConfig().LIZJ();
            if (strLIZJ != null && strLIZJ.length() != 0) {
                ToastUtil.centerToast(strLIZJ);
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f11a954);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("tip_function_type", "optimize recommendation");
            C2359291HGy.LIZLLL().sendLog("livesdk_function_tip_show", linkedHashMap, new C274780Aj3(), Room.class);
            ((C1FNT) lazy.getValue()).LIZIZ();
        }
    }
}
