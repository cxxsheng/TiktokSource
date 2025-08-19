package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AudiencePanelItemSymbol;

/* renamed from: X.0BpL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public interface InterfaceC304160BpL {
    AudiencePanelItemSymbol LIZ();

    void LIZIZ(IBaseLiveMessage iBaseLiveMessage, InterfaceC1588060rJp interfaceC1588060rJp);

    boolean canShow();

    View getView(Context context);

    void onClick(View view);

    void onDestroyView();
}
