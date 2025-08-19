package X;

import Y.ACallableS0S2102000_9;
import bolts.Task;
import com.bytedance.ies.fluent.net.RequestType;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GaE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C422190GaE<Response> implements InterfaceC431330Goy<Aweme, Response> {
    public final int LIZ = 69;
    public final String LIZIZ = "book_detail";
    public final Set<String> LIZJ = new LinkedHashSet();
    public final Set<String> LIZLLL = new LinkedHashSet();
    public final Function1<Aweme, Boolean> LJ = new ALambdaS893S0100000_9(this, (C422190GaE<Object>) 22);

    @Override // X.InterfaceC431330Goy
    public final List LIZ(C431340Goz chain) {
        LogPbBean logPb;
        Aweme awemeLLIIIZ;
        InterfaceC422200GaF interfaceC422200GaF;
        Intrinsics.checkNotNullParameter(chain, "chain");
        RequestType requestType = chain.LIZJ;
        if (RequestType.INIT == requestType || RequestType.REFRESH == requestType) {
            this.LIZJ.clear();
        }
        this.LIZLLL.clear();
        Response response = chain.LIZLLL;
        String imprId = null;
        if (response == null) {
            return chain.LIZ(null);
        }
        if ((response instanceof InterfaceC422200GaF) && (interfaceC422200GaF = (InterfaceC422200GaF) response) != null) {
            logPb = interfaceC422200GaF.getLogPb();
            if (logPb != null) {
                imprId = logPb.getImprId();
            }
        } else {
            logPb = null;
        }
        ArrayList arrayList = new ArrayList();
        Collection collection = chain.LIZIZ;
        int size = 0;
        if (collection != null) {
            int i = 0;
            for (Object obj : collection) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme aweme = (Aweme) obj;
                if (this.LJ.invoke(aweme).booleanValue() && (awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(aweme)) != null) {
                    awemeLLIIIZ.setRequestId(imprId);
                    if (StringUtilsKt.isNonNullOrEmpty(imprId) && StringUtilsKt.isNonNullOrEmpty(awemeLLIIIZ.getAid())) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(awemeLLIIIZ.getAid());
                        sb.append(this.LIZ);
                        RequestIdService.LJ().LIZJ(i, StringBuilderCache.release(sb), imprId);
                    }
                    arrayList.add(awemeLLIIIZ);
                    Lighten.load(C2227308hI.LIZ(C996940bwP.LIZIZ(awemeLLIIIZ).LIZ)).loadBitmap();
                }
                i = i2;
            }
        }
        C1972707hK.LIZ.LJII(logPb, imprId);
        List<Item> list = chain.LIZIZ;
        if (list != 0) {
            size = list.size();
        }
        Set<String> repeatIds = this.LIZLLL;
        String enterFrom = this.LIZIZ;
        Intrinsics.checkNotNullParameter(repeatIds, "repeatIds");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Task.callInBackground(new ACallableS0S2102000_9(size, enterFrom, imprId, repeatIds, 0));
        return chain.LIZ(arrayList);
    }
}
