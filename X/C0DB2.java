package X;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.concurrent.Callable;

/* renamed from: X.0DB2, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DB2<V> implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        C340680DHb c340680DHb = new C340680DHb();
        c340680DHb.f = "shop_comment_card";
        c340680DHb.C = "product_card";
        c340680DHb.f1492t = null;
        c340680DHb.g1 = "product_card";
        c340680DHb.c = null;
        c340680DHb.d = "";
        C335970CzY.LIZJ(c340680DHb, null);
        c340680DHb.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c340680DHb.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c340680DHb;
    }
}
