package Y;

import X.AbstractC1715550udS;
import X.C1715560udT;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.SpecialResources;
import com.ss.android.ugc.aweme.emoji.interactive.SpecialResourceLoader;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.PreloadScene;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class ACallableS63S0300000_34 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS63S0300000_34 aCallableS63S0300000_34) {
        ((SpecialResourceLoader) aCallableS63S0300000_34.l0).LIZJ((SpecialResources) aCallableS63S0300000_34.l1, (Function1) aCallableS63S0300000_34.l2);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS63S0300000_34 aCallableS63S0300000_34) {
        ((C1715560udT) aCallableS63S0300000_34.l0).LIZJ((AbstractC1715550udS) aCallableS63S0300000_34.l1, (PreloadScene) aCallableS63S0300000_34.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b3 A[Catch: Exception -> 0x00f7, all -> 0x0114, TryCatch #1 {Exception -> 0x00f7, blocks: (B:3:0x000a, B:6:0x001f, B:8:0x0027, B:10:0x0031, B:11:0x003e, B:13:0x0046, B:22:0x00a3, B:24:0x00b3, B:25:0x00d5, B:14:0x0054, B:16:0x0065, B:18:0x006b, B:19:0x0079, B:21:0x0096), top: B:33:0x000a, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d5 A[Catch: Exception -> 0x00f7, all -> 0x0114, TRY_LEAVE, TryCatch #1 {Exception -> 0x00f7, blocks: (B:3:0x000a, B:6:0x001f, B:8:0x0027, B:10:0x0031, B:11:0x003e, B:13:0x0046, B:22:0x00a3, B:24:0x00b3, B:25:0x00d5, B:14:0x0054, B:16:0x0065, B:18:0x006b, B:19:0x0079, B:21:0x0096), top: B:33:0x000a, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$1(Y.ACallableS63S0300000_34 r9) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS63S0300000_34.call$1(Y.ACallableS63S0300000_34):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS63S0300000_34(Object obj, SpecialResourceLoader specialResourceLoader, SpecialResources specialResources, Function1<? super Boolean, Unit> function1) {
        this.$t = function1;
        this.l0 = obj;
        this.l1 = specialResourceLoader;
        this.l2 = specialResources;
    }
}
