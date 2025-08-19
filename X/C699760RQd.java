package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RQd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C699760RQd implements IStickerMob {
    public static final C699760RQd a = new C699760RQd();

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LIZ(boolean z, Pair<String, String>... extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LIZIZ(int i, long j) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.mob.IStickerMob
    public final void LIZJ(Effect effect, String str, String enterMethod, int i, String tabType, Bundle bundle) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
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
    public final void LJIIJ(Effect effect, boolean z, String str, String enterMethod, int i, boolean z2, Bundle bundle) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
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
}
