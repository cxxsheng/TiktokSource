package X;

import android.view.View;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AudienceMsgOptPanelStub;

/* renamed from: X.0rI7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1587000rI7 {
    void LIZ(AudienceMsgOptPanelStub audienceMsgOptPanelStub);

    PropertyOwner<C2582509xU> LIZIZ();

    void LIZJ();

    boolean LIZLLL(IBaseLiveMessage iBaseLiveMessage, View view, InterfaceC1588210rK4 interfaceC1588210rK4);

    void destroy();

    void hidePanel();

    boolean isDialogShowing();
}
