package X;

import com.bytedance.live.zdanmaku.DanmakuController;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rg1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1601820rg1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1601800rfz a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ Function1 c;

    public RunnableC1601820rg1(C1601800rfz c1601800rfz, Function1 function1, Function1 function12) {
        this.a = c1601800rfz;
        this.b = function1;
        this.c = function12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DanmakuController<T> danmakuController = this.a.LJI;
        Function1 function1 = this.b;
        final Function1 function12 = this.c;
        CollectionsKt__MutableCollectionsKt.removeAll((List) danmakuController.LIZLLL, (Function1) new ALambdaS916S0100000_32(function1, 989));
        CollectionsKt__MutableCollectionsKt.removeAll(danmakuController.LJ, new ALambdaS916S0100000_32(function1, 990));
        CollectionsKt__MutableCollectionsKt.removeAll(danmakuController.LIZJ, new Function1<Object, Boolean>() { // from class: com.bytedance.live.zdanmaku.DanmakuController$clearAllDanmaku$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Object it) {
                Function1 function13 = function12;
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                return Boolean.valueOf(((Boolean) function13.invoke(it)).booleanValue());
            }
        });
    }
}
