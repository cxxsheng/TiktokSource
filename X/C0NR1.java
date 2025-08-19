package X;

import Y.AObjectS152S0100000_14;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.repository.vo.ECTagListDTO;
import com.bytedance.android.ec.store.view.ECTagListView;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NR1, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NR1 extends QFragmentPresenter {
    public final ECStoreViewModel a;
    public final ViewGroup b;
    public boolean c;
    public final List<ECTagListView> d;
    public final Lazy e;
    public int f;

    public final ECShopHybridProductViewModel LLJL() {
        return (ECShopHybridProductViewModel) this.e.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        LLJL().A.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 231), true);
    }

    public final void LLJLIL(int i) {
        ECTagListDTO eCTagListDTOLIZLLL;
        boolean z;
        int i2 = 0;
        int i3 = 0;
        for (Object obj : LLJL().B) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C0NR2 c0nr2 = (C0NR2) obj;
            if (i3 == i) {
                z = true;
            } else {
                z = false;
            }
            c0nr2.LJFF(Boolean.valueOf(z));
            i3 = i4;
        }
        for (ECTagListView eCTagListView : this.d) {
            int i5 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ECTagListView eCTagListView2 = eCTagListView;
            C0NR2 c0nr22 = (C0NR2) CollectionsKt___CollectionsKt.getOrNull(LLJL().B, i2);
            if (c0nr22 != null) {
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("chenlong_hz_筛选");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("更新样式:");
                sb.append(i2);
                sb.append(",isSelect:");
                sb.append(c0nr22.LJ());
                eCLoggerTag.d(StringBuilderCache.release(sb));
                if (Intrinsics.areEqual(c0nr22.LJ(), Boolean.TRUE)) {
                    ECTagListDTO eCTagListDTOLIZIZ = c0nr22.LIZIZ();
                    if (eCTagListDTOLIZIZ != null) {
                        eCTagListView2.LJIIIIZZ(eCTagListDTOLIZIZ);
                    }
                } else if (Intrinsics.areEqual(c0nr22.LJ(), Boolean.FALSE) && (eCTagListDTOLIZLLL = c0nr22.LIZLLL()) != null) {
                    eCTagListView2.LJIIIIZZ(eCTagListDTOLIZLLL);
                }
            }
            i2 = i5;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NR1(ViewGroup root, Fragment fragment, ECStoreViewModel storeViewModel) {
        super(fragment);
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(root, "root");
        this.a = storeViewModel;
        this.b = root;
        this.d = new ArrayList();
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 449));
    }

    public final void LLJJL(String str, String str2, String str3) {
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("store_type", "shop"), TuplesKt.to("author_id", LLJL().f.getStoreAccountParam().getUserId()), TuplesKt.to("shop_id", LLJL().f.getShopId()), TuplesKt.to("follow_status", String.valueOf(LLJL().f.getFollowStatus())), TuplesKt.to("entrance_location", LLJL().f.getEntranceLocation()), TuplesKt.to("store_source_page", LLJL().f.getStoreSourcePage()), TuplesKt.to("store_source_method", LLJL().f.getStoreSourceMethod()), TuplesKt.to("store_group_type", LLJL().f.getStoreGroupType()), TuplesKt.to("tab_name", "products"));
        if (str2 != null) {
            try {
                Map<? extends String, ? extends String> map = (Map) GsonHelper.get().fromJson(str2, new TypeToken<Map<String, String>>() { // from class: X.089Q
                }.getType());
                if (map != null) {
                    mapMutableMapOf.putAll(map);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hyb4.pre.ecs72", "jstr7ma", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (Intrinsics.areEqual(str, "click_discount_filter_button")) {
            mapMutableMapOf.put("click_type", str3);
        }
        LLJL().doEventAction(str, mapMutableMapOf, new Pair[0]);
    }
}
