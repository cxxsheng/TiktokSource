package X;

import android.content.Context;
import com.bytedance.android.ec.hybrid.card.cache.view.CreateKitViewCacheParams;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.mall.homepage.tools.MallBehaviorUtil;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NAN, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NAN extends C0NAW<String> {
    public final C0NAP LIZLLL;
    public final List<C0NAV> LJ;
    public final boolean LJFF;

    @Override // X.C0NAF
    public final /* bridge */ /* synthetic */ Object LIZIZ(Map map) {
        return null;
    }

    public C0NAN(C0NAP taskContext, List<C0NAV> cardList, boolean z) {
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        this.LIZLLL = taskContext;
        this.LJ = cardList;
        this.LJFF = z;
    }

    public final CreateKitViewCacheParams LIZLLL(int i, Context context, String str) {
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NB9 c0nb9 = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start create lynx view cache, itemType=");
        sb.append(i);
        ECMallLogUtil.LIZLLL(c0nb9, StringBuilderCache.release(sb));
        Lazy lazy2 = MallBehaviorUtil.LIZ;
        List listLIZ = MallBehaviorUtil.LIZ(new C588900MwX(this.LIZLLL.LIZIZ, str));
        C0NAP c0nap = this.LIZLLL;
        return new CreateKitViewCacheParams(context, str, null, listLIZ, false, null, i, false, c0nap.LIZIZ, c0nap.LJIIJ, 176, null);
    }
}
