package Y;

import X.C1776240wDL;
import X.C535420KsT;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.render.util.SlcOsUtils;
import com.bytedance.android.ecom.arch.slice.utils.SlcLogUtil;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplateLoadResult;
import com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcGeckoTemplatePageLoader;
import com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcTemplateLoadContext;
import com.bytedance.ilasdk.jni.PastMemoryResult;
import com.bytedance.ilasdk.jni.PastMemoryResultVector;
import com.bytedance.ilasdk.jni.TagVector;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.tasks.ILAServerAggregateTask$doUpload$1;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS311S0300000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes32.dex */
public class AObjectS464S0200000_37 implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS464S0200000_37(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$0(AObjectS464S0200000_37 aObjectS464S0200000_37, Object obj, Object obj2) {
        SlcTemplateLoadResult slcTemplateLoadResult = (SlcTemplateLoadResult) obj;
        SlcGeckoTemplatePageLoader slcGeckoTemplatePageLoader = (SlcGeckoTemplatePageLoader) aObjectS464S0200000_37.l0;
        SlcTemplateLoadContext slcTemplateLoadContext = (SlcTemplateLoadContext) ((Ref.ObjectRef) aObjectS464S0200000_37.l1).element;
        slcGeckoTemplatePageLoader.getClass();
        if (slcTemplateLoadResult.getRootElement() != null) {
            SlcLogUtil.INSTANCE.d(new ALambdaS921S0100000_37(slcTemplateLoadContext, 30));
            slcGeckoTemplatePageLoader.LIZ.put(slcTemplateLoadContext.LJIILL, SlcTemplateLoadResult.LIZ(slcTemplateLoadResult));
        }
        SlcOsUtils.executeOnUIThread(new ALambdaS311S0300000_37(slcGeckoTemplatePageLoader, slcTemplateLoadContext, slcTemplateLoadResult, 2));
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS464S0200000_37 aObjectS464S0200000_37, Object obj, Object obj2) {
        Integer numValueOf;
        int iIntValue = ((Number) obj).intValue();
        PastMemoryResultVector pastMemoryResultVector = (PastMemoryResultVector) obj2;
        C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onFinish] code:");
        sb.append(iIntValue);
        sb.append(" data size:");
        if (pastMemoryResultVector != null) {
            numValueOf = Integer.valueOf(pastMemoryResultVector.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        c1776240wDL.LIZLLL("ILAServerAggregateTask");
        if (pastMemoryResultVector != null) {
            C535420KsT c535420KsT = (C535420KsT) aObjectS464S0200000_37.l0;
            Set set = (Set) aObjectS464S0200000_37.l1;
            if (!pastMemoryResultVector.isEmpty()) {
                c535420KsT.getClass();
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ILAServerAggregateTask$doUpload$1(pastMemoryResultVector, set, null), 2, null);
            }
            Iterator<PastMemoryResult> it = pastMemoryResultVector.iterator();
            while (it.hasNext()) {
                PastMemoryResult next = it.next();
                C1776240wDL c1776240wDL2 = C1776240wDL.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[onFinish] assetId:");
                sb2.append(next.getAsset_().getAsset_id_());
                sb2.append(" tags:[");
                TagVector tags_ = next.getTags_();
                Intrinsics.checkNotNullExpressionValue(tags_, "getTags_(...)");
                sb2.append(CollectionsKt___CollectionsKt.joinToString$default(tags_, null, null, null, 0, null, AFLambdaS395S0000000_37.get$arr$(73), 31, null));
                sb2.append("] country:");
                sb2.append(next.getCountry_());
                sb2.append(" city:");
                sb2.append(next.getCity_());
                sb2.append(" vida:");
                sb2.append(next.getVida_score_());
                StringBuilderCache.release(sb2);
                c1776240wDL2.LIZLLL("ILAServerAggregateTask");
            }
        }
        return Unit.INSTANCE;
    }
}
