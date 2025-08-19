package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.IStickerService;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RVS, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RVS implements IStickerMob {
    public C0JXF a = null;

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LIZ(boolean z, Pair<String, String>... extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LIZIZ(int i, long j) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LJ(long j, String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LJFF(Effect effect, boolean z, boolean z2, String enterMethod, Pair<String, String>... extras) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(extras, "extras");
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LJIIJJI(int i, int i2, String categoryKey, List list) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void mobPropPanelShow(String panelType, String enterMethod, Boolean bool) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void mobTabClick(String categoryKey, String str) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final InterfaceC703200RbP LIZLLL() {
        return C699770RQe.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LJIIIZ(Effect effect, String str, String str2) {
        IStickerMob.DefaultImpls.mobPropCancel(this, str, effect, str2);
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LJIIIIZZ(String str, List list, List list2, List list3) {
        IStickerMob.DefaultImpls.LIZ(list, list2, list3, str);
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LIZJ(Effect effect, String str, String enterMethod, int i, String tabType, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobPropShow,is delegate null:");
        if (this.a == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(",effect_id:");
        sb.append(effect.getEffectId());
        sb.append(",tabName:");
        sb.append(str);
        sb.append(",position:");
        sb.append(i);
        StringBuilderCache.release(sb);
        if (this.a == null) {
            return;
        }
        IStickerService.FaceSticker faceStickerLIZIZ = C1434690nKS.LIZIZ(effect);
        Intrinsics.checkNotNull(faceStickerLIZIZ);
        C1434670nKQ.LIZ(faceStickerLIZIZ);
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LJIIJ(Effect effect, boolean z, String str, String enterMethod, int i, boolean z2, Bundle bundle) {
        boolean z3;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobPropClick,is delegate null:");
        if (this.a == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        sb.append(z3);
        sb.append(",effect_id:");
        sb.append(effect.getEffectId());
        sb.append(",tabName:");
        sb.append(str);
        sb.append(",position:");
        sb.append(i);
        StringBuilderCache.release(sb);
        if (this.a == null) {
            return;
        }
        IStickerService.FaceSticker faceStickerLIZIZ = C1434690nKS.LIZIZ(effect);
        Intrinsics.checkNotNull(faceStickerLIZIZ);
        C1434670nKQ.LIZ(faceStickerLIZIZ);
        throw null;
    }
}
