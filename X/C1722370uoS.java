package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.CloseFriendBubbleColorExp;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.utils.IMVHBackgroundManager$changeColor$1;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0uoS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722370uoS {
    public static final /* synthetic */ int LJ = 0;
    public final SessionInfo LIZ;
    public Pair<Integer, Integer> LIZIZ;
    public final List<C1722340uoP> LIZJ;
    public boolean LIZLLL;

    public C1722370uoS(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.LIZ = sessionInfo;
        this.LIZJ = new ArrayList();
        boolean zLJLZ = ConversationExtKt.LJLZ(C1723450uqC.LIZ().LJII(sessionInfo.getConversationId()));
        this.LIZIZ = LIZ(zLJLZ);
        this.LIZLLL = zLJLZ;
        C1722350uoQ.LIZ(zLJLZ, sessionInfo);
    }

    @Subscribe
    public final void onChangeColor(C0CV5 color) {
        Intrinsics.checkNotNullParameter(color, "color");
        if (!this.LIZ.isSameConversation(color.LIZ) || IMChatThemeEntranceSettings.LIZ()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new IMVHBackgroundManager$changeColor$1(this, null), 2, null);
    }

    public static Pair LIZ(boolean z) {
        C1722390uoU c1722390uoULIZIZ;
        String strLIZJ;
        C1722390uoU c1722390uoULIZIZ2;
        String strLIZIZ = null;
        if (z) {
            C1722380uoT c1722380uoT = CloseFriendBubbleColorExp.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            if (!C1865790yXm.LJIILJJIL() ? (c1722390uoULIZIZ = CloseFriendBubbleColorExp.LIZ().LIZIZ()) != null : (c1722390uoULIZIZ = CloseFriendBubbleColorExp.LIZ().LIZ()) != null) {
                strLIZJ = c1722390uoULIZIZ.LIZJ();
            } else {
                strLIZJ = null;
            }
            sb.append(strLIZJ);
            Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb)));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('#');
            boolean zLJIILJJIL = C1865790yXm.LJIILJJIL();
            C1722380uoT c1722380uoTLIZ = CloseFriendBubbleColorExp.LIZ();
            if (!zLJIILJJIL ? (c1722390uoULIZIZ2 = c1722380uoTLIZ.LIZIZ()) != null : (c1722390uoULIZIZ2 = c1722380uoTLIZ.LIZ()) != null) {
                strLIZIZ = c1722390uoULIZIZ2.LIZIZ();
            }
            sb2.append(strLIZIZ);
            Pair pair = new Pair(numValueOf, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb2))));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getColorPair ");
            sb3.append(pair);
            IMLog.i(StringBuilderCache.release(sb3));
            return pair;
        }
        IMLog.i("getColorPair no change");
        return null;
    }
}
