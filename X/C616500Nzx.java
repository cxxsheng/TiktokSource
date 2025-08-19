package X;

import Y.ACListenerS27S0200000_14;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ui.ec.widget.tools.ECToastUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nzx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C616500Nzx {
    public final List<C0O01<? extends Object>> LIZ;

    public C616500Nzx() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public C616500Nzx(List<? extends C0O01<? extends Object>> extraHandlers) {
        Intrinsics.checkNotNullParameter(extraHandlers, "extraHandlers");
        List<C0O01<? extends Object>> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C0O01<C616520Nzz>() { // from class: X.0Nzy
            /* JADX WARN: Type inference failed for: r0v1, types: [X.0Nzz, java.lang.Object] */
            @Override // X.C0O01
            public final C616520Nzz LIZIZ(String str) {
                if (str == null) {
                    return null;
                }
                return C0O0Z.LIZIZ(C616520Nzz.class, str);
            }

            @Override // X.C0O01
            public final void LIZ(View view, C616520Nzz c616520Nzz) {
                String strLIZIZ;
                C616520Nzz c616520Nzz2 = c616520Nzz;
                Intrinsics.checkNotNullParameter(view, "view");
                if (c616520Nzz2 != null && (strLIZIZ = c616520Nzz2.LIZIZ()) != null) {
                    String strLIZ = c616520Nzz2.LIZ();
                    if (strLIZ != null) {
                        PageFinder pageFinderVia = PageFinder.via(view);
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        strLIZIZ = C606020Nj3.LIZJ(null, pageFinderVia, strLIZIZ, strLIZ);
                    }
                    ECRouterService.INSTANCE.openSchema(view.getContext(), strLIZIZ);
                }
            }
        }, new C0O01<C2061307vc>() { // from class: X.0O00
            /* JADX WARN: Type inference failed for: r0v2, types: [X.07vc, java.lang.Object] */
            @Override // X.C0O01
            public final C2061307vc LIZIZ(String str) {
                boolean z = C0O03.LIZ;
                if (str == null) {
                    return null;
                }
                return C0O0Z.LIZIZ(C2061307vc.class, str);
            }

            @Override // X.C0O01
            public final void LIZ(View view, C2061307vc c2061307vc) {
                String strLIZ;
                C2061307vc c2061307vc2 = c2061307vc;
                Intrinsics.checkNotNullParameter(view, "view");
                ECToastUtils eCToastUtils = ECToastUtils.INSTANCE;
                Context context = view.getContext();
                Boolean boolLIZIZ = null;
                if (c2061307vc2 != null) {
                    strLIZ = c2061307vc2.LIZ();
                    boolLIZIZ = c2061307vc2.LIZIZ();
                } else {
                    strLIZ = null;
                }
                eCToastUtils.showToast(context, strLIZ, boolLIZIZ);
            }
        });
        this.LIZ = listMutableListOf;
        listMutableListOf.addAll(extraHandlers);
    }

    public static void LIZIZ(C616450Nzs c616450Nzs, C614920NxP c614920NxP) {
        Map<AbstractC616440Nzr, List<C0O02>> map;
        if (c614920NxP == null || (map = c614920NxP.LIZ) == null || c616450Nzs == null) {
            return;
        }
        Iterator<Map.Entry<AbstractC616440Nzr, List<C0O02>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            View viewLIZ = c616450Nzs.LIZ(it.next().getKey());
            if (viewLIZ != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, null);
            }
        }
    }

    public final void LIZ(C616450Nzs viewProvider, C614920NxP c614920NxP) {
        Map<AbstractC616440Nzr, List<C0O02>> map;
        Intrinsics.checkNotNullParameter(viewProvider, "viewProvider");
        if (c614920NxP != null && (map = c614920NxP.LIZ) != null) {
            for (Map.Entry<AbstractC616440Nzr, List<C0O02>> entry : map.entrySet()) {
                AbstractC616440Nzr key = entry.getKey();
                List<C0O02> value = entry.getValue();
                if (value != null && !value.isEmpty()) {
                    View viewLIZ = viewProvider.LIZ(key);
                    if (viewLIZ == null) {
                        if (!C0O03.LIZ) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("bindClickEvents: cannot find view by uniqueIdDescriptor ");
                            sb.append(key);
                            StringBuilderCache.release(sb);
                        }
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS27S0200000_14(this, value, 23));
                    }
                }
            }
        }
    }
}
