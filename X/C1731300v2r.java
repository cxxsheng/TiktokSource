package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.ImEffectShareBlockListSetting;
import com.ss.android.ugc.aweme.im.abtest.MangoMayaBlockListSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.IMMangoNewYearGreetingExp;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0v2r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731300v2r {
    public static boolean LIZ(Message message, String str) {
        boolean zContains;
        boolean z;
        boolean z2;
        boolean zContains2 = ArraysKt___ArraysKt.contains((String[]) MangoMayaBlockListSetting.LIZIZ.getValue(), str);
        List<String> listLIZ = ((C1731310v2s) ImEffectShareBlockListSetting.LIZIZ.getValue()).LIZ();
        if (listLIZ != null) {
            zContains = CollectionsKt___CollectionsKt.contains(listLIZ, str);
        } else {
            zContains = false;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if ((platformAbility.getAccount().LJIIL() || platformAbility.getAccount().getCurUser().isBusinessAccount()) && C1731260v2n.LIZ(message)) {
            z = true;
        } else {
            z = false;
        }
        if (!IMMangoNewYearGreetingExp.LIZ() && C1731260v2n.LIZ(message)) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mango/msg, inMangoMayaBlackList = ");
        sb.append(zContains2);
        sb.append(", ");
        sb.append(z);
        sb.append(", ");
        sb.append(z2);
        IMLog.i(StringBuilderCache.release(sb));
        if (!zContains && !zContains2 && !z && !z2) {
            return false;
        }
        return true;
    }
}
