package X;

import com.bytedance.android.livesdk.message.model.AnchorStatusPanelMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Wx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1919207Wx extends C04YA implements InterfaceC1918907Wu {
    public final String c = "";

    @Override // X.InterfaceC1918907Wu
    public final void LJJZZI() {
    }

    @Override // X.InterfaceC1918907Wu
    public final void LLJJI() {
    }

    @Override // X.InterfaceC1918907Wu
    public final void LLLILZ(C09V6 bizMessage) {
        Intrinsics.checkNotNullParameter(bizMessage, "bizMessage");
    }

    @Override // X.InterfaceC1918907Wu
    public final void V1(AnchorStatusPanelMessage panelData) {
        Intrinsics.checkNotNullParameter(panelData, "panelData");
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/tabs/LiveDummyTabFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveDummyTabFragment";
    }

    @Override // X.InterfaceC1918907Wu
    public final int getType() {
        return 0;
    }

    @Override // X.InterfaceC1918907Wu
    public final void onTabSelected() {
    }

    @Override // X.InterfaceC1918907Wu
    public final String Ua() {
        return this.c;
    }
}
