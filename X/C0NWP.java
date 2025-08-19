package X;

import X.C0NWP;
import X.C0OL7;
import X.C1886380z4z;
import android.content.Context;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.window.base.preload.WindowImagePreloadConfig;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.ec.window.base.utils.taskmanager.ECWindowTaskManager;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider;
import com.bytedance.android.window.shop.repository.dto.WindowHeaderResponseDTO;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.android.window.shop.widget.WindowTypeSeparatedAdapter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* renamed from: X.0NWP, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NWP implements InterfaceC609570Nom {
    public final Set<Integer> LIZ;
    public WindowImagePreloadConfig LIZIZ;

    @Override // X.InterfaceC609570Nom
    public final void LIZJ() {
    }

    @Override // X.InterfaceC609570Nom
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC609570Nom
    public final void LJII() {
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIILIIL() {
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIILJJIL(long j) {
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIILLIIL() {
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIJ() {
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIJJ() {
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIJJLI() {
    }

    public /* synthetic */ C0NWP() {
        this(new LinkedHashSet(), null);
    }

    @Override // X.InterfaceC609570Nom
    public final void LIZIZ(C0NP7 response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC609570Nom
    public final void LJ(ECWindowParam windowParam) {
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
    }

    @Override // X.InterfaceC609570Nom
    public final void LJI(WindowTabInfoProvider response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIIZILJ(ECWindowParam windowParam) {
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
    }

    @Override // X.InterfaceC609570Nom
    public final InterfaceC609570Nom LJIIJJI(boolean z) {
        return new C0NWP(this.LIZ, this.LIZIZ);
    }

    public C0NWP(Set<Integer> cachedList, WindowImagePreloadConfig windowImagePreloadConfig) {
        Intrinsics.checkNotNullParameter(cachedList, "cachedList");
        this.LIZ = cachedList;
        this.LIZIZ = windowImagePreloadConfig;
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIIJ(ECWindowParam windowParam, WindowHeaderResponseDTO response) {
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIJI(Context context, ECWindowParam windowParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIIIZ(Context context, ECWindowParam windowParam) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
        try {
            objCreateFailure = (WindowImagePreloadConfig) GsonHelper.get().fromJson(C597630NPi.LIZ(), WindowImagePreloadConfig.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.wi.sho1.lif.win13", "opaginend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        this.LIZIZ = (WindowImagePreloadConfig) objCreateFailure;
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIILL(ECWindowParam windowParam, JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
    }

    @Override // X.InterfaceC609570Nom
    public final void LJFF(ECWindowParam windowParam, WindowTabInfoProvider response, Map<String, String> map) {
        Integer firstScreenCount;
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
        Intrinsics.checkNotNullParameter(response, "response");
        WindowImagePreloadConfig windowImagePreloadConfig = this.LIZIZ;
        if (windowImagePreloadConfig != null && (firstScreenCount = windowImagePreloadConfig.getFirstScreenCount()) != null) {
            firstScreenCount.intValue();
        }
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIIL(int i, Integer num, WindowTypeSeparatedAdapter adapter) {
        Integer loadMoreCount;
        WindowV2ProductItemVO windowV2ProductItemVOLIZIZ;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        WindowImagePreloadConfig windowImagePreloadConfig = this.LIZIZ;
        if (windowImagePreloadConfig != null && (loadMoreCount = windowImagePreloadConfig.getLoadMoreCount()) != null) {
            int i2 = i + 1;
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(loadMoreCount.intValue() + i2, adapter.getItemCount() - 1);
            if (i2 > iCoerceAtMost) {
                return;
            }
            while (true) {
                if (i2 < adapter.getBasicItemCount()) {
                    C0NPE c0npe = (C0NPE) CollectionsKt___CollectionsKt.getOrNull(adapter.l, i2);
                    String str = null;
                    if (c0npe != null && (windowV2ProductItemVOLIZIZ = c0npe.LIZIZ()) != null) {
                        List<String> list = windowV2ProductItemVOLIZIZ.h;
                        int type = WindowLayoutType.DOUBLECOLUMN.getType();
                        if (num != null && num.intValue() == type) {
                            List<String> list2 = windowV2ProductItemVOLIZIZ.B;
                            if (!list2.isEmpty()) {
                                str = (String) CollectionsKt___CollectionsKt.first((List) list2);
                            }
                            if (C337620D5h.LIZJ(str)) {
                                list = windowV2ProductItemVOLIZIZ.B;
                            }
                        }
                        final String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                        if (str2 != null && !this.LIZ.contains(Integer.valueOf(str2.hashCode()))) {
                            this.LIZ.add(Integer.valueOf(str2.hashCode()));
                            Lazy<ECWindowTaskManager> lazy = ECWindowTaskManager.LIZ;
                            ECWindowTaskManager eCWindowTaskManagerLIZ = C358950DvW.LIZ();
                            final boolean z = false;
                            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.window.shop.lifecycle.WindowProductImagePreloadLifecycle$preloadImageAsync$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    String str3;
                                    String str4 = str2;
                                    C0NWP c0nwp = this;
                                    boolean z2 = z;
                                    c0nwp.getClass();
                                    if (z2) {
                                        str3 = "ec_window_home_product_card_first";
                                    } else {
                                        str3 = "ec_window_home_product_card_more";
                                    }
                                    C0OL7.LIZLLL(new C0OL7(str4, new C1886380z4z("ec_window", str3)));
                                    return Unit.INSTANCE;
                                }
                            };
                            eCWindowTaskManagerLIZ.getClass();
                            ECWindowTaskManager.LIZ(function0);
                        }
                    }
                }
                if (i2 != iCoerceAtMost) {
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // X.InterfaceC609570Nom
    public final void LIZ(ECWindowParam windowParam, long j, JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIIIIZZ(ECWindowParam windowParam, long j, JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
    }
}
