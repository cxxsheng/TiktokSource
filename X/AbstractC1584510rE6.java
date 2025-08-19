package X;

import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import com.bytedance.android.livesdk.interactivity.comment.input.panel.ScreenChatPanelProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rE6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1584510rE6 implements InterfaceC1584520rE7 {
    public final /* synthetic */ InterfaceC1584520rE7 LIZ;

    @Override // X.InterfaceC1584520rE7
    public final void LIZ() {
        this.LIZ.LIZ();
    }

    @Override // X.InterfaceC1584520rE7
    public final void LIZIZ(BaseEmoji baseEmoji, String str) {
        this.LIZ.LIZIZ(baseEmoji, str);
    }

    public abstract void LIZJ();

    public abstract int LIZLLL();

    public abstract boolean LJ();

    public abstract void LJFF(C1584530rE8 c1584530rE8);

    public abstract void LJI();

    @Override // X.InterfaceC1584520rE7
    public final void dismissDialog() {
        this.LIZ.dismissDialog();
    }

    public AbstractC1584510rE6(InterfaceC1584520rE7 emojiPanelBridge) {
        C1584540rE9 screenChatPanelBridge = ScreenChatPanelProvider.LIZ;
        Intrinsics.checkNotNullParameter(emojiPanelBridge, "emojiPanelBridge");
        Intrinsics.checkNotNullParameter(screenChatPanelBridge, "screenChatPanelBridge");
        this.LIZ = emojiPanelBridge;
    }
}
