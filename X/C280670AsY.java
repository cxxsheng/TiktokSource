package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.componentx.ability.AbilityCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AsY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280670AsY extends AbilityCenter {
    public final String LIZJ;

    public C280670AsY(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZJ = tag;
    }

    @Override // com.bytedance.android.live.core.tetris.componentx.ability.AbilityCenter, X.InterfaceC1572905z2
    public final <T extends InterfaceC1445020nb7> void LIZIZ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerAbility: ");
        sb.append(clazz.getSimpleName());
        ALogger.i(str, StringBuilderCache.release(sb));
        super.LIZIZ(clazz);
    }

    @Override // com.bytedance.android.live.core.tetris.componentx.ability.AbilityCenter, X.InterfaceC1572905z2
    public final <T extends InterfaceC1445020nb7> T getAbility(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        T t2 = (T) super.getAbility(clazz);
        String str = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAbility: ");
        sb.append(clazz.getSimpleName());
        ALogger.i(str, StringBuilderCache.release(sb));
        return t2;
    }

    @Override // com.bytedance.android.live.core.tetris.componentx.ability.AbilityCenter, X.InterfaceC1572905z2
    public final <T extends InterfaceC1445020nb7> void LIZ(Class<T> clazz, T ability) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerAbility: ");
        sb.append(clazz.getSimpleName());
        ALogger.i("StartLiveSceneAbilityCenter", StringBuilderCache.release(sb));
        super.LIZ(clazz, ability);
    }
}
