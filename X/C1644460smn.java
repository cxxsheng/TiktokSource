package X;

import android.content.Context;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0smn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1644460smn extends AbstractC1642130sj2 implements C07VH {
    public final C1647460srd e;
    public final C1647600srr f;

    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
    public final void LJIJI() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        C21223317um.LIZ("LivePet/GiftPlugin", "register plugin");
        C1647460srd c1647460srd = this.e;
        c1647460srd.getClass();
        c1647460srd.LJIIIIZZ(this, LJIL(), c1647460srd.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1644460smn(Context context, DataCenter dataCenter, C1647460srd giftInternalScopeService, C1647600srr openDialogService) {
        super(context, dataCenter);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(giftInternalScopeService, "giftInternalScopeService");
        Intrinsics.checkNotNullParameter(openDialogService, "openDialogService");
        this.e = giftInternalScopeService;
        this.f = openDialogService;
    }

    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
    public final boolean LJIIIZ(AbsPanel<?> absPanel, int i, int i2, IBaseUser toUser, boolean z, List<? extends IBaseUser> list, boolean z2, C1644440sml showInfo, C1645690som c1645690som, C1645690som c1645690som2, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo, String str, String str2, C1645720sop c1645720sop) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(toUser, "toUser");
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        if (absPanel != null) {
            lValueOf = Long.valueOf(absPanel.LIZJ());
        } else {
            lValueOf = null;
        }
        if (lValueOf == null) {
            C21223317um.LJ("LivePet/GiftPlugin", "gift id is null", null);
            return false;
        }
        InterfaceC1639840sfL interfaceC1639840sfLLJ = C1635900sYz.LJ();
        if (interfaceC1639840sfLLJ != null && interfaceC1639840sfLLJ.FW(lValueOf.longValue())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("intercepted gift_id = ");
            sb.append(lValueOf);
            C21223317um.LIZ("LivePet/GiftPlugin", StringBuilderCache.release(sb));
            this.f.LIZ("live_pet_special_gift");
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("not intercepted gift_id = ");
        sb2.append(lValueOf);
        C21223317um.LIZ("LivePet/GiftPlugin", StringBuilderCache.release(sb2));
        return false;
    }
}
