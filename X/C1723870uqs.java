package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.SupportSchemaUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* renamed from: X.0uqs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1723870uqs extends AbstractC1718440ui7 {
    public static final /* synthetic */ int LJIIL = 0;
    public List<? extends Map<String, String>> LJIIJ;
    public String LJIIJJI;

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return 36;
    }

    public final int hashCode() {
        List<? extends Map<String, String>> list = this.LJIIJ;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public final Pair<String, Map<String, String>> LJIILL() {
        boolean z;
        Map map;
        List<? extends Map<String, String>> list;
        List<? extends Map<String, String>> list2 = this.LJIIJ;
        if (list2 != null && !list2.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        List<? extends Map<String, String>> list3 = this.LJIIJ;
        if (list3 != null) {
            map = (Map) CollectionsKt___CollectionsKt.randomOrNull(list3, Random.Default);
        } else {
            map = null;
        }
        String strLJIILLIIL = LJIILLIIL(this.LIZ.LIZ, map);
        if (SupportSchemaUtils.LIZIZ(strLJIILLIIL, new C1726000uuJ(this.LIZ.LIZ, null, 2))) {
            return new Pair<>(strLJIILLIIL, map);
        }
        List<? extends Map<String, String>> list4 = this.LJIIJ;
        if (list4 != null && list4.size() > 1 && (list = this.LJIIJ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Map map2 = (Map) it.next();
                String strLJIILLIIL2 = LJIILLIIL(this.LIZ.LIZ, map2);
                if (SupportSchemaUtils.LIZIZ(strLJIILLIIL2, new C1726000uuJ(this.LIZ.LIZ, null, 2))) {
                    return new Pair<>(strLJIILLIIL2, map2);
                }
            }
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1723870uqs(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1723870uqs) {
            return Intrinsics.areEqual(((C1723870uqs) obj).LJIIJ, this.LJIIJ);
        }
        return false;
    }

    public String LJIILLIIL(SessionInfo sessionInfo, Map map) {
        return C1723700uqb.LIZ(sessionInfo, map);
    }

    @Override // X.AbstractC1722200uoB
    public boolean LJII(Context context, Fragment fragment) {
        String first;
        Intrinsics.checkNotNullParameter(context, "context");
        Pair<String, Map<String, String>> pairLJIILL = LJIILL();
        if (pairLJIILL != null) {
            first = pairLJIILL.getFirst();
        } else {
            first = null;
        }
        if (first == null || first.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openChannel the schema is ");
        sb.append(first);
        IMLog.i(StringBuilderCache.release(sb));
        if (PlatformAbility.LIZIZ.getLocalTest().enableBoe()) {
            SmartRouter.buildRoute(context, first).open();
            return false;
        }
        C16ET c16etLIZ = C1849460y7R.LIZ(first);
        SessionInfo sessionInfo = this.LIZ.LIZ;
        Intrinsics.checkNotNullParameter(c16etLIZ, "<this>");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        c16etLIZ.LIZJ.putExtra("session_info", sessionInfo);
        c16etLIZ.LIZJ.putExtra("action_bar_title", this.LJIIJJI);
        c16etLIZ.LIZJ.putExtra("action_bar", ProfileManager.VERSION);
        c16etLIZ.LIZIZ();
        return false;
    }
}
