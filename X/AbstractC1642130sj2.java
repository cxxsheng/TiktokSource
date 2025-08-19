package X;

import android.content.Context;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.gift.platform.business.GiftPluginType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sj2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1642130sj2 implements InterfaceC1642450sjY, InterfaceC1648860stt {
    public final /* synthetic */ C1642140sj3 a;
    public final /* synthetic */ C1642140sj3 b;
    public final DataCenter c;
    public WeakReference<Context> d;

    @Override // X.InterfaceC1648860stt
    public final void LIZ() {
        this.b.getClass();
    }

    @Override // X.InterfaceC1648860stt
    public void LIZJ(long j, Integer num) {
    }

    @Override // X.InterfaceC1648860stt
    public final void LJFF() {
        this.b.getClass();
    }

    @Override // X.InterfaceC1648860stt
    public boolean LJII(AbsPanel<?> absPanel, int i, int i2, IBaseUser toUser, boolean z, List<? extends IBaseUser> list, C1644440sml showInfo, C1645690som c1645690som, C1645690som c1645690som2, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo, String str, int i3, String str2, C1645720sop c1645720sop) {
        Intrinsics.checkNotNullParameter(toUser, "toUser");
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        this.b.LJII(absPanel, i, i2, toUser, z, list, showInfo, c1645690som, c1645690som2, iGiftBuffInfo, dIYGiftCardInfo, str, i3, str2, c1645720sop);
        return false;
    }

    public boolean LJIIIIZZ(AbsPanel<?> absPanel, SelectedStatus selectedStatus, Integer num) {
        Intrinsics.checkNotNullParameter(selectedStatus, "selectedStatus");
        return false;
    }

    @Override // X.InterfaceC1648860stt
    public boolean LJIIIZ(AbsPanel<?> absPanel, int i, int i2, IBaseUser toUser, boolean z, List<? extends IBaseUser> list, boolean z2, C1644440sml showInfo, C1645690som c1645690som, C1645690som c1645690som2, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo, String str, String str2, C1645720sop c1645720sop) {
        Intrinsics.checkNotNullParameter(toUser, "toUser");
        Intrinsics.checkNotNullParameter(showInfo, "showInfo");
        this.b.LJIIIZ(absPanel, i, i2, toUser, z, list, z2, showInfo, c1645690som, c1645690som2, iGiftBuffInfo, dIYGiftCardInfo, str, str2, c1645720sop);
        return false;
    }

    @Override // X.InterfaceC1642450sjY
    public C1642230sjC<?> LJIIJJI() {
        this.a.getClass();
        return null;
    }

    @Override // X.InterfaceC1642450sjY
    public final void LJIILIIL() {
        this.a.getClass();
    }

    @Override // X.InterfaceC1648860stt
    public void LJIILJJIL() {
        this.b.getClass();
    }

    @Override // X.InterfaceC1648860stt
    public void LJIILL(AbsPanel absPanel) {
        this.b.getClass();
    }

    @Override // X.InterfaceC1648860stt
    public void LJIJ() {
        this.b.getClass();
    }

    @Override // X.InterfaceC1648860stt
    public void LJIJI() {
        this.b.getClass();
    }

    @Override // X.InterfaceC1642450sjY
    public void LJIJJ() {
        this.a.getClass();
    }

    public GiftPluginType LJIL() {
        this.a.getClass();
        return C1642140sj3.b;
    }

    @Override // X.InterfaceC1642450sjY
    public void onDestroy() {
        this.d.clear();
    }

    public final Context getContext() {
        return this.d.get();
    }

    @Override // X.InterfaceC1648860stt
    public void LIZIZ(IGift gift) {
        Intrinsics.checkNotNullParameter(gift, "gift");
        this.b.getClass();
    }

    @Override // X.InterfaceC1642450sjY
    public void LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a.getClass();
    }

    @Override // X.InterfaceC1648860stt
    public void LJIIJ(ISendGiftResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.b.getClass();
    }

    @Override // X.InterfaceC1642450sjY
    public AbsPanel<?> LJIILLIIL(IGift gift) {
        Intrinsics.checkNotNullParameter(gift, "gift");
        this.a.getClass();
        return null;
    }

    @Override // X.InterfaceC1642450sjY
    public void LJIIZILJ(IGiftPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.a.getClass();
    }

    public AbstractC1642130sj2(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        C1642140sj3 c1642140sj3 = C1642140sj3.a;
        this.a = c1642140sj3;
        this.b = c1642140sj3;
        this.c = dataCenter;
        this.d = new WeakReference<>(context);
    }
}
