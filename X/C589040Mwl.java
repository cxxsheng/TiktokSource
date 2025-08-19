package X;

import X.C0NBB;
import X.C589040Mwl;
import Y.AConsumerS101S0100000_14;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mwl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C589040Mwl {
    public static final Map<Integer, List<View>> LIZ = new LinkedHashMap();
    public static final Object LIZIZ = new Object();

    public static void LIZ(final int i, final ViewGroup parent, final int i2) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final boolean z = false;
        Single.just(1).observeOn(Schedulers.computation()).subscribe(new AConsumerS101S0100000_14((Function1) new Function1<Integer, Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.opt.MallXmlViewSupport$loadXmlToCacheByIO$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) throws Throwable {
                int i3 = i2;
                ViewGroup viewGroup = parent;
                int i4 = i;
                boolean z2 = z;
                for (int i5 = 0; i5 < i3; i5++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), i4, viewGroup, z2);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                        synchronized (C589040Mwl.LIZIZ) {
                            Map<Integer, List<View>> map = C589040Mwl.LIZ;
                            List<View> arrayList = (List) ((LinkedHashMap) map).get(Integer.valueOf(i4));
                            if (arrayList == null) {
                                arrayList = new ArrayList<>();
                            }
                            arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            map.put(Integer.valueOf(i4), arrayList);
                            Lazy lazy = ECMallLogUtil.LIZ;
                            ECMallLogUtil.LIZLLL(C0NBB.LIZIZ, "async inflate video or live success");
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, 38), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(125), 38));
    }
}
