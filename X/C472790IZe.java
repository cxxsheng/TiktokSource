package X;

import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.MultiOptional2;
import com.bytedance.bdp.appbase.chain.MultiOptional3;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0IZe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C472790IZe extends MultiOptional3<Object, Object, Object, Object> {
    public final /* synthetic */ MultiOptional2<Object, Object, Object> LIZJ;
    public final /* synthetic */ Function2<Flow, Object, Object> LIZLLL;

    @Override // com.bytedance.bdp.appbase.chain.MultiOptional3
    public final Chain<Object> LIZ(Object obj) {
        return this.LIZJ.LIZ(obj);
    }

    @Override // com.bytedance.bdp.appbase.chain.MultiOptional3
    public final Chain<Object> LIZIZ(Object obj) {
        return this.LIZJ.LIZIZ(obj);
    }

    @Override // com.bytedance.bdp.appbase.chain.MultiOptional3
    public final Chain<Object> LIZJ(Object obj) {
        Chain chainSimple = Chain.Companion.simple(obj);
        this.LIZJ.getClass();
        return chainSimple.map(this.LIZLLL);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C472790IZe(MultiOptional2<Object, Object, Object> multiOptional2, Function2<? super Flow, Object, Object> function2, Chain<Object> chain, boolean z) {
        super(chain, z);
        this.LIZJ = multiOptional2;
        this.LIZLLL = function2;
    }
}
