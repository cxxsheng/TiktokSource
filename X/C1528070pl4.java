package X;

import com.GlobalProxyLancet;
import com.bytedance.android.anniex.lite.task.AnnieXLynxEnginePreloadTask$work$2;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0pl4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528070pl4 extends AbstractC1528160plD {
    public final ContextProviderFactory LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1528070pl4(C1527980pkv config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZIZ = new ContextProviderFactory();
    }

    @Override // X.AbstractC1528160plD
    public final Unit LIZIZ(CoroutineScope coroutineScope, C1528010pky c1528010pky) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnnieXLynxEnginePreloadTask$work$2(c1528010pky, this, null), 2, null);
        return Unit.INSTANCE;
    }

    @Override // X.AbstractC1528160plD
    public final /* bridge */ /* synthetic */ Object LIZ(CoroutineScope coroutineScope, C1528010pky c1528010pky, SuspendLambda suspendLambda) {
        return LIZIZ(coroutineScope, c1528010pky);
    }
}
