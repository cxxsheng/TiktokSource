package X;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.locallife.aweme.groupon.basic.utils.log.GrouponLog;
import com.bytedance.locallife.aweme.groupon.basic.utils.log.GrouponTag;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.exception.NitaRuntimeException;
import com.bytedance.nita.exception.NitaViewNotFindException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS64S0010000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c7c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003890c7c {
    public static final Map<NearbyPageType, Boolean> LIZ = new LinkedHashMap();

    public static void LIZIZ(Context context, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Map<NearbyPageType, Boolean> map = LIZ;
        Object obj = ((LinkedHashMap) map).get(pageType);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(obj, bool)) {
            return;
        }
        map.put(pageType, bool);
        Nita nita = Nita.INSTANCE;
        nita.addNitaView(new AbsGlobalNitaView() { // from class: X.0c7d
            @Override // com.bytedance.nita.api.INitaView
            public final int theme() {
                return R.style.__res_0x7f1200b0;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final String viewTag() {
                return "groupon_container_view_groupon_tag";
            }

            @Override // com.bytedance.nita.api.INitaView
            public final NitaSchdulerType schdulerType() {
                return NitaSchdulerType.AT_ONCE;
            }

            @Override // com.bytedance.nita.api.INitaView
            public final int[] layoutResIds() {
                return new int[]{R.layout.__res_0x7f0d26b8, R.layout.__res_0x7f0d2689, R.layout.__res_0x7f0d2687, R.layout.__res_0x7f0d269a, R.layout.__res_0x7f0d2672, R.layout.__res_0x7f0d26e4};
            }
        });
        nita.preCreateView("groupon_container_view_groupon_tag", 1, context);
    }

    public static View LIZ(int i, ViewGroup parent) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Nita nita = Nita.INSTANCE;
        Context context = parent.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        nita.getClass();
        if (Nita.LJIIJJI(i, context, "groupon_container_view_groupon_tag")) {
            try {
                AbsGlobalNitaView absGlobalNitaView = (AbsGlobalNitaView) nita.getNitaView("groupon_container_view_groupon_tag");
                GrouponTag moduleTag = GrouponTag.GROUPON_NITA;
                Lazy lazy = GrouponLog.LIZ;
                Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
                moduleTag.getTag();
                Context context2 = parent.getContext();
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = absGlobalNitaView.getReuseViewWithActvity(i, (Activity) context2, false);
                ToolsExtKt.runInUIThread(new ALambdaS64S0010000_23(true, 1));
            } catch (NitaRuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.im.pre1.nit.NitaPreloadManager", "gprev", "com/bytedance/nita/exception/NitaRuntimeException", ProfileManager.VERSION);
                GrouponTag moduleTag2 = GrouponTag.GROUPON_NITA;
                Lazy lazy2 = GrouponLog.LIZ;
                Intrinsics.checkNotNullParameter(moduleTag2, "moduleTag");
                moduleTag2.getTag();
                ToolsExtKt.runInUIThread(new ALambdaS64S0010000_23(false, 1));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i, parent, false);
            } catch (NitaViewNotFindException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.lo.aw.groupon.con.im.pre1.nit.NitaPreloadManager", "gprev", "com/bytedance/nita/exception/NitaViewNotFindException", ProfileManager.VERSION);
                GrouponTag moduleTag3 = GrouponTag.GROUPON_NITA;
                Lazy lazy3 = GrouponLog.LIZ;
                Intrinsics.checkNotNullParameter(moduleTag3, "moduleTag");
                moduleTag3.getTag();
                ToolsExtKt.runInUIThread(new ALambdaS64S0010000_23(false, 1));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i, parent, false);
            }
            if (!Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), parent.getContext())) {
                Field field = C2305501F6b.LIZ;
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Context context3 = parent.getContext();
                Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type android.app.Activity");
                C2305501F6b.LIZLLL((Activity) context3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        GrouponTag moduleTag4 = GrouponTag.GROUPON_NITA;
        Lazy lazy4 = GrouponLog.LIZ;
        Intrinsics.checkNotNullParameter(moduleTag4, "moduleTag");
        moduleTag4.getTag();
        ToolsExtKt.runInUIThread(new ALambdaS64S0010000_23(false, 1));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
    }
}
