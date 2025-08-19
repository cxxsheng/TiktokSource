package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* renamed from: X.0ufu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717070ufu extends AbstractC1722200uoB {
    public List<? extends Map<String, String>> LIZIZ;

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return 29;
    }

    @Override // X.AbstractC1722200uoB
    public final int LJ() {
        return 0;
    }

    @Override // X.AbstractC1722200uoB
    public final int LJFF() {
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1717070ufu(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.AbstractC1722200uoB
    public final boolean LJII(Context context, Fragment fragment) {
        Map map;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        C1719980ukb.LIZIZ(29, this.LIZ.LIZ.getConversationId());
        C1724620us5 c1724620us5 = new C1724620us5();
        c1724620us5.LIZIZ = "click_action_bar";
        C1724530urw.LIZIZ(c1724620us5, this.LIZ.LIZ);
        List<? extends Map<String, String>> list = this.LIZIZ;
        if (list != null && (map = (Map) CollectionsKt___CollectionsKt.randomOrNull(list, Random.Default)) != null && (str = (String) map.get("send_text")) != null) {
            C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
            c1743650vMmLIZIZ.LIZ.LIZIZ = this.LIZ.LIZ.getConversationId();
            c1743650vMmLIZIZ.LJIIJ(TextContent.obtain(str));
            c1743650vMmLIZIZ.LJI(c1724620us5);
            c1743650vMmLIZIZ.LJII();
            return true;
        }
        return false;
    }
}
