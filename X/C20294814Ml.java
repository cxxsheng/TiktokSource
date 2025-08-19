package X;

import com.ss.android.ugc.aweme.c2page.common.mob.dispatcher.C2MobEventName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Ml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20294814Ml {
    public static final /* synthetic */ int LIZJ = 0;
    public final C1231650i2y LIZ;
    public final AbstractC20294114Me<?>[] LIZIZ;

    public C20294814Ml(C1231650i2y config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        int length = C2MobEventName.values().length;
        AbstractC20294114Me<?>[] abstractC20294114MeArr = new AbstractC20294114Me[length];
        for (int i = 0; i < length; i++) {
            abstractC20294114MeArr[i] = null;
        }
        this.LIZIZ = abstractC20294114MeArr;
        for (Map.Entry<C2MobEventName, AbstractC20294114Me<?>> entry : this.LIZ.a.entrySet()) {
            this.LIZIZ[entry.getKey().ordinal()] = entry.getValue();
        }
    }

    public final Map<String, String> LIZ(C2MobEventName eventName, Object obj) {
        AbstractC20294114Me<?> abstractC20294114Me;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if ((obj != null && !Intrinsics.areEqual(obj.getClass(), eventName.getExtraClass())) || (abstractC20294114Me = this.LIZIZ[eventName.ordinal()]) == null) {
            return null;
        }
        Class<?> contextClass = eventName.getContextClass();
        if (Intrinsics.areEqual(contextClass, InterfaceC2205021BBp.class)) {
            if (abstractC20294114Me instanceof AbstractC20294514Mi) {
                return abstractC20294114Me.LIZIZ(obj);
            }
            if (!(abstractC20294114Me instanceof AbstractC20294214Mf)) {
                return null;
            }
            return abstractC20294114Me.LIZIZ(obj);
        }
        if (Intrinsics.areEqual(contextClass, C1BCY.class)) {
            if (abstractC20294114Me instanceof AbstractC20294314Mg) {
                return abstractC20294114Me.LIZIZ(obj);
            }
            if (!(abstractC20294114Me instanceof AbstractC20294014Md)) {
                return null;
            }
            return abstractC20294114Me.LIZIZ(obj);
        }
        if (!Intrinsics.areEqual(contextClass, C1BCS.class)) {
            return null;
        }
        if (abstractC20294114Me instanceof AbstractC20294614Mj) {
            return abstractC20294114Me.LIZIZ(obj);
        }
        if (!(abstractC20294114Me instanceof AbstractC20294714Mk)) {
            return null;
        }
        return abstractC20294114Me.LIZIZ(obj);
    }
}
