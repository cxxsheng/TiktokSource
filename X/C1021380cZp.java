package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon;
import com.ss.android.ugc.aweme.homepage.touch.utils.ABMessageReachBadgeVerifyProcessReuse;
import com.ss.android.ugc.aweme.homepage.touch.utils.BadgeKt$showRedPoint$2;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0cZp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021380cZp {
    public static void LIZ(IHomeTabAbilityCommon iHomeTabAbilityCommon, String str, String str2, Function1 function1, C853280XSp c853280XSp, List list) {
        ABMessageReachBadgeVerifyProcessReuse.LIZ.getClass();
        if (ABMessageReachBadgeVerifyProcessReuse.LIZJ() && C2333311GFa.LIZIZ(iHomeTabAbilityCommon, str, str2, 101)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showRedPointV2, NUMBER(dot) >>> tabId=");
            sb.append(str);
            sb.append(", componentId=");
            sb.append(str2);
            sb.append(", bizId=");
            sb.append(str);
            ALog.d("MsgReachUtils", StringBuilderCache.release(sb));
            iHomeTabAbilityCommon.showRedPointV2(str, null, str, str2, function1, c853280XSp, null, list);
            return;
        }
        iHomeTabAbilityCommon.showRedPointV1(str, null, str, str2, function1, c853280XSp, null, list);
    }

    public static final Object LIZIZ(C1021060cZJ c1021060cZJ, Map map, Function2 function2, String str, Function2 function22, int i, IHomeTabAbilityCommon iHomeTabAbilityCommon, Function1 function1, Function2 function23, Function2 function24, Continuation continuation) {
        return CoroutineScopeKt.coroutineScope(new BadgeKt$showRedPoint$2(c1021060cZJ, map, function24, str, function22, i, iHomeTabAbilityCommon, function1, function2, function23, null), continuation);
    }
}
