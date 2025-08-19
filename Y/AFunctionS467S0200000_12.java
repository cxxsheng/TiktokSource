package Y;

import X.AbstractC1628680sNL;
import X.C0LFF;
import X.C535900KtF;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.openplatform.share.ShareException;
import io.reactivex.functions.Function;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class AFunctionS467S0200000_12 implements Function {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            case 2:
                return apply$2(this, obj);
            default:
                return null;
        }
    }

    public static final Object apply$1(AFunctionS467S0200000_12 aFunctionS467S0200000_12, Object obj) throws Throwable {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof ShareException) && !((AbstractC1628680sNL) aFunctionS467S0200000_12.l0).isDisposed()) {
            throw it;
        }
        return (ShareDataWrapService) aFunctionS467S0200000_12.l1;
    }

    public static final Object apply$2(AFunctionS467S0200000_12 aFunctionS467S0200000_12, Object obj) throws Throwable {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof ShareException) && !((AbstractC1628680sNL) aFunctionS467S0200000_12.l0).isDisposed()) {
            throw it;
        }
        return (ShareDataWrapService) aFunctionS467S0200000_12.l1;
    }

    public static final Object apply$0(AFunctionS467S0200000_12 aFunctionS467S0200000_12, Object obj) throws Throwable {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((it instanceof ShareException) && !((AbstractC1628680sNL) aFunctionS467S0200000_12.l0).isDisposed()) {
            throw it;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get scope error,");
        sb.append(it.getMessage());
        C535900KtF.LIZJ("SHARE_ShareCheck", StringBuilderCache.release(sb), null);
        C0LFF c0lff = (C0LFF) aFunctionS467S0200000_12.l1;
        c0lff.LJJIL = 20006;
        c0lff.LJJIZ = "Network error";
        if (it instanceof ApiException) {
            List<String> listLIZ = c0lff.LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("scope_net_err(");
            sb2.append(((ApiException) it).getErrorCode());
            sb2.append(',');
            sb2.append(it.getMessage());
            sb2.append(')');
            listLIZ.add(StringBuilderCache.release(sb2));
        } else {
            List<String> listLIZ2 = c0lff.LIZ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("scope_net_err(");
            sb3.append(it.getMessage());
            sb3.append(')');
            listLIZ2.add(StringBuilderCache.release(sb3));
        }
        C0LFF c0lff2 = (C0LFF) aFunctionS467S0200000_12.l1;
        Intrinsics.checkNotNull(c0lff2);
        throw new ShareException(7, c0lff2);
    }

    public AFunctionS467S0200000_12(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
