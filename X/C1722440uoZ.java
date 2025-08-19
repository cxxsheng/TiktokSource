package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMSendMessageResponseMobRefactor;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0uoZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722440uoZ extends C1732880v5P {
    public List<? extends Map<String, String>> LJIJI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1722440uoZ(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1732880v5P, X.AbstractC1722200uoB
    public final boolean LJII(Context context, Fragment fragment) {
        String str;
        Map map;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(context, "context");
        List<? extends Map<String, String>> list = this.LJIJI;
        if (list != null && (map = (Map) CollectionsKt___CollectionsKt.randomOrNull(list, Random.Default)) != null) {
            String str2 = (String) map.get("sticker_id");
            String str3 = (String) map.get("music_id");
            String str4 = (String) map.get("camera_facing");
            if (str4 != null) {
                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str4);
            } else {
                intOrNull = null;
            }
            LJIILL(intOrNull, str2, str3);
        }
        InputPanelParams inputPanelParams = this.LIZ;
        if (ABIMSendMessageResponseMobRefactor.LIZ()) {
            str = inputPanelParams.LJIILLIIL;
        } else {
            str = "action_bar";
        }
        inputPanelParams.LJIILLIIL = str;
        inputPanelParams.LJIILL = "im_shoot";
        return super.LJII(context, null);
    }
}
