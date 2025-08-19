package X;

import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0nTg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1440410nTg {
    public static String LIZ(int i, String title, C1464280o6B c1464280o6B, String str) {
        Long lValueOf;
        String string;
        C1467750oBm c1467750oBmLJIJJLI;
        String str2;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(title, "title");
        if (i != InteractID.OpenGame.getValue() && i != InteractID.SonicMiniGame.getValue() && i != InteractID.EffectGame.getValue() && i != InteractID.Zhufen.getValue()) {
            if (i == InteractID.OpenMicroApp.getValue()) {
                if (c1464280o6B != null && (strLIZIZ = c1464280o6B.LIZIZ()) != null) {
                    return strLIZIZ;
                }
            } else if (i != InteractID.InteractGamePlus.getValue() && i != InteractID.InteractLoki.getValue() && i != InteractID.InteractMiniApp.getValue()) {
                if (i == InteractID.OpenMicroGame.getValue()) {
                    if (c1464280o6B != null && (c1467750oBmLJIJJLI = c1464280o6B.LJIJJLI()) != null && (str2 = c1467750oBmLJIJJLI.LIZ) != null) {
                        return str2;
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i);
                    sb.append('_');
                    sb.append(title);
                    return StringBuilderCache.release(sb);
                }
            } else {
                JSONObject jSONObjectOrNull = ILiveSplitEnterRoomUtils.Utils.INSTANCE.toJSONObjectOrNull(str);
                if (jSONObjectOrNull != null && (string = JSONObjectProtectorUtils.getString(jSONObjectOrNull, Constants.APP_ID)) != null) {
                    return string;
                }
            }
            return "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(i);
        sb2.append('_');
        sb2.append(title);
        sb2.append('_');
        if (c1464280o6B != null) {
            lValueOf = Long.valueOf(c1464280o6B.LJIILL());
        } else {
            lValueOf = null;
        }
        sb2.append(lValueOf);
        return StringBuilderCache.release(sb2);
    }
}
