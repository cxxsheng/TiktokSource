package X;

import com.bytedance.android.livesdk.dynamicstrategy.api.entity.ASTNode__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.ArrayNode__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.AstRuleDetail__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.BinaryNode__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.BoolNode__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.CallNode__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.ConditionNode__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.DefaultResult__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.DoubleNode__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.EventParamInfoList;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.FeatureValue__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.Feature__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.IdentifierNode__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.IncrementStrategies__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.Int64Node__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.MapNode__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.NFA;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.NfaPattern;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.PairNode__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.RoomStrategyInfo__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.RuleDetail__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.StrategyFeatureInfo__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.StrategyInfo__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.StrategyRule__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.StringNode__ProtoDecoder;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.UnaryNode__ProtoDecoder;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0s8i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1619610s8i extends AbstractC21246917ya {
    public static final C2418609Sz LJ = new AbstractC21247017yb(0) { // from class: X.09Sz
        @Override // X.AbstractC21247017yb
        public final AbstractC21246917ya LIZ() {
            return C1619610s8i.LJFF;
        }
    };
    public static final C1619610s8i LJFF = new C1619610s8i();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C1619710s8s.class, C1619840s95.class, C1619390s8M.class, C1619770s8y.class, C1619320s8F.class, C1619330s8G.class, C1619730s8u.class, C1619510s8Y.class, C1619380s8L.class, C1620580sAH.class, C1619290s8C.class, C1619690s8q.class, C1619600s8h.class, C1619270s8A.class, C1619260s89.class, C1619810s92.class, C1619750s8w.class, C1619790s90.class, C1619250s88.class, C1619500s8X.class, C1619310s8E.class, C1619300s8D.class, C1619360s8J.class, NFA.class, NfaPattern.class, C2519909nO.class, EventParamInfoList.class, C2488909iO.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.data.StrategyFeatureInfo", "webcast.data.DefaultResult", "webcast.data.CallNode", "webcast.data.StrategyRule", "webcast.data.Int64Node", "webcast.data.StringNode", "webcast.data.RoomStrategyInfo", "webcast.data.AstRuleDetail", "webcast.data.ArrayNode", "webcast.data.FeatureValue", "webcast.data.PairNode", "webcast.data.RuleDetail", "webcast.data.MapNode", "webcast.data.UnaryNode", "webcast.data.ConditionNode", "webcast.data.Feature", "webcast.data.StrategyInfo", "webcast.data.IncrementStrategies", "webcast.data.BinaryNode", "webcast.data.BoolNode", "webcast.data.IdentifierNode", "webcast.data.Float64Node", "webcast.data.ASTNode", "webcast.data.NFA", "webcast.data.NFAPattern", "webcast.data.EventParamInfo", "webcast.data.EventParamInfoList", "webcast.data.StrategyRespExtra"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        StrategyFeatureInfo__ProtoDecoder.Companion.getClass();
        DefaultResult__ProtoDecoder.Companion.getClass();
        CallNode__ProtoDecoder.Companion.getClass();
        StrategyRule__ProtoDecoder.Companion.getClass();
        Int64Node__ProtoDecoder.Companion.getClass();
        StringNode__ProtoDecoder.Companion.getClass();
        RoomStrategyInfo__ProtoDecoder.Companion.getClass();
        AstRuleDetail__ProtoDecoder.Companion.getClass();
        ArrayNode__ProtoDecoder.Companion.getClass();
        FeatureValue__ProtoDecoder.Companion.getClass();
        PairNode__ProtoDecoder.Companion.getClass();
        RuleDetail__ProtoDecoder.Companion.getClass();
        MapNode__ProtoDecoder.Companion.getClass();
        UnaryNode__ProtoDecoder.Companion.getClass();
        ConditionNode__ProtoDecoder.Companion.getClass();
        Feature__ProtoDecoder.Companion.getClass();
        StrategyInfo__ProtoDecoder.Companion.getClass();
        IncrementStrategies__ProtoDecoder.Companion.getClass();
        BinaryNode__ProtoDecoder.Companion.getClass();
        BoolNode__ProtoDecoder.Companion.getClass();
        IdentifierNode__ProtoDecoder.Companion.getClass();
        DoubleNode__ProtoDecoder.Companion.getClass();
        ASTNode__ProtoDecoder.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C1619710s8s.class, StrategyFeatureInfo__ProtoDecoder.META), TuplesKt.to(C1619840s95.class, DefaultResult__ProtoDecoder.META), TuplesKt.to(C1619390s8M.class, CallNode__ProtoDecoder.META), TuplesKt.to(C1619770s8y.class, StrategyRule__ProtoDecoder.META), TuplesKt.to(C1619320s8F.class, Int64Node__ProtoDecoder.META), TuplesKt.to(C1619330s8G.class, StringNode__ProtoDecoder.META), TuplesKt.to(C1619730s8u.class, RoomStrategyInfo__ProtoDecoder.META), TuplesKt.to(C1619510s8Y.class, AstRuleDetail__ProtoDecoder.META), TuplesKt.to(C1619380s8L.class, ArrayNode__ProtoDecoder.META), TuplesKt.to(C1620580sAH.class, FeatureValue__ProtoDecoder.META), TuplesKt.to(C1619290s8C.class, PairNode__ProtoDecoder.META), TuplesKt.to(C1619690s8q.class, RuleDetail__ProtoDecoder.META), TuplesKt.to(C1619600s8h.class, MapNode__ProtoDecoder.META), TuplesKt.to(C1619270s8A.class, UnaryNode__ProtoDecoder.META), TuplesKt.to(C1619260s89.class, ConditionNode__ProtoDecoder.META), TuplesKt.to(C1619810s92.class, Feature__ProtoDecoder.META), TuplesKt.to(C1619750s8w.class, StrategyInfo__ProtoDecoder.META), TuplesKt.to(C1619790s90.class, IncrementStrategies__ProtoDecoder.META), TuplesKt.to(C1619250s88.class, BinaryNode__ProtoDecoder.META), TuplesKt.to(C1619500s8X.class, BoolNode__ProtoDecoder.META), TuplesKt.to(C1619310s8E.class, IdentifierNode__ProtoDecoder.META), TuplesKt.to(C1619300s8D.class, DoubleNode__ProtoDecoder.META), TuplesKt.to(C1619360s8J.class, ASTNode__ProtoDecoder.META), TuplesKt.to(NFA.class, NFA.f), TuplesKt.to(NfaPattern.class, NfaPattern.j), TuplesKt.to(C2519909nO.class, C2519909nO.d), TuplesKt.to(EventParamInfoList.class, EventParamInfoList.c), TuplesKt.to(C2488909iO.class, C2488909iO.c));
    }
}
