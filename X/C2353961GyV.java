package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS167S0400000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.1GyV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2353961GyV extends AbstractC2354141Gyn<C2353941GyT, C2354121Gyl> {
    @Override // X.AbstractC2354141Gyn
    public final void LIZ(C2353941GyT c2353941GyT, Function1<? super C2354121Gyl, Unit> outputcallback) {
        C2353941GyT inputContext = c2353941GyT;
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(outputcallback, "outputcallback");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        IMGrowthAsyncExtKt.LIZLLL(new ALambdaS167S0400000_51(this, (C2353961GyV) inputContext, (C2353941GyT) booleanRef, (Ref.BooleanRef) outputcallback, (Function1<? super C2354121Gyl, Unit>) 15));
        IMGrowthAsyncExtKt.LIZLLL(new ALambdaS167S0400000_51(this, (C2353961GyV) inputContext, (C2353941GyT) booleanRef, (Ref.BooleanRef) outputcallback, (Function1<? super C2354121Gyl, Unit>) 16));
    }

    public final void LIZIZ(C2353941GyT c2353941GyT, Function1<? super C2354121Gyl, Unit> function1) {
        String str = c2353941GyT.LJII;
        String str2 = c2353941GyT.LJIIIIZZ;
        if (C1900090zR6.LIZ(str) && C1900090zR6.LIZ(str2)) {
            IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" checkFinish pictureProcessResult imagePath ");
            sb.append(str);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" checkFinish pictureProcessResult videoPath ");
            sb2.append(str2);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            AbstractC2354141Gyn<Input, Output> abstractC2354141Gyn = this.LIZIZ;
            if (abstractC2354141Gyn == 0) {
                C2354121Gyl c2354121Gyl = new C2354121Gyl();
                c2354121Gyl.LIZ = true;
                c2354121Gyl.LIZIZ = this.LIZ;
                function1.invoke(c2354121Gyl);
                return;
            }
            abstractC2354141Gyn.LIZ(c2353941GyT, function1);
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, " checkFinish not finish", null);
    }
}
