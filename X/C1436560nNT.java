package X;

import com.bytedance.android.live.effect.api.IMiddlewareEffectService;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryType;
import com.bytedance.android.live.effect.base.sharedpref.IEffectPluginProperty;
import com.bytedance.android.live.utility.ServiceManager;
import java.util.EnumMap;

/* renamed from: X.0nNT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1436560nNT<T> implements IEffectPluginProperty<T> {
    public final EnumMap<LiveEffectContextFactoryDelegate$Type, C289860BHp<T>> LIZ = new EnumMap<>(LiveEffectContextFactoryDelegate$Type.class);
    public final String LIZIZ;
    public final T LIZJ;

    @Override // com.bytedance.android.live.effect.base.sharedpref.IEffectPluginProperty
    public final T getValue() {
        return LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT);
    }

    @Override // com.bytedance.android.live.effect.base.sharedpref.IEffectPluginProperty
    public final void setValue(T t2) {
        LIZJ(LiveEffectContextFactoryDelegate$Type.DEFAULT, t2);
    }

    public final T LIZ(LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type) {
        if (liveEffectContextFactoryDelegate$Type == null) {
            liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        }
        LIZIZ(liveEffectContextFactoryDelegate$Type);
        C289860BHp<T> c289860BHp = this.LIZ.get(liveEffectContextFactoryDelegate$Type);
        T t2 = (T) C289910BHu.LIZJ(c289860BHp);
        if (t2 == null) {
            T t3 = (T) C289870BHq.LIZIZ(c289860BHp);
            LIZJ(liveEffectContextFactoryDelegate$Type, t3);
            return t3;
        }
        return t2;
    }

    @Override // com.bytedance.android.live.effect.base.sharedpref.IEffectPluginProperty
    public final T getValue(LiveEffectContextFactoryType liveEffectContextFactoryType) {
        return LIZ((LiveEffectContextFactoryDelegate$Type) ((IMiddlewareEffectService) ServiceManager.getService(IMiddlewareEffectService.class)).convertLiveEffectContextFactoryType(liveEffectContextFactoryType));
    }

    public final void LIZIZ(LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type) {
        if (this.LIZ.containsKey(liveEffectContextFactoryDelegate$Type) && this.LIZ.get(liveEffectContextFactoryDelegate$Type) != null) {
            return;
        }
        if (liveEffectContextFactoryDelegate$Type.getSpName() == null) {
            this.LIZ.put((EnumMap<LiveEffectContextFactoryDelegate$Type, C289860BHp<T>>) liveEffectContextFactoryDelegate$Type, (LiveEffectContextFactoryDelegate$Type) new C289860BHp<>(this.LIZIZ, this.LIZJ));
        } else {
            this.LIZ.put((EnumMap<LiveEffectContextFactoryDelegate$Type, C289860BHp<T>>) liveEffectContextFactoryDelegate$Type, (LiveEffectContextFactoryDelegate$Type) new C289860BHp<>(liveEffectContextFactoryDelegate$Type.getSpName(), this.LIZIZ, this.LIZJ));
        }
    }

    public C1436560nNT(String str, T t2) {
        this.LIZIZ = str;
        this.LIZJ = t2;
    }

    public final void LIZJ(LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type, T t2) {
        if (liveEffectContextFactoryDelegate$Type == null) {
            liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        }
        LIZIZ(liveEffectContextFactoryDelegate$Type);
        C289910BHu.LJ(this.LIZ.get(liveEffectContextFactoryDelegate$Type), t2);
    }

    @Override // com.bytedance.android.live.effect.base.sharedpref.IEffectPluginProperty
    public final void setValue(LiveEffectContextFactoryType liveEffectContextFactoryType, T t2) {
        LIZJ((LiveEffectContextFactoryDelegate$Type) ((IMiddlewareEffectService) ServiceManager.getService(IMiddlewareEffectService.class)).convertLiveEffectContextFactoryType(liveEffectContextFactoryType), t2);
    }
}
