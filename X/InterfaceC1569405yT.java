package X;

import android.content.DialogInterface;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;

/* renamed from: X.05yT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1569405yT extends InterfaceC1439640nSR, InterfaceC1439650nSS {
    void addOnKeyEventListener(DialogInterface.OnKeyListener onKeyListener);

    void addOnTouchEventListener(View.OnTouchListener onTouchListener);

    void addRadioStateCallback(RadioStateCallback radioStateCallback);

    @Override // X.InterfaceC1439640nSR
    void faceDetectHintView(boolean z);

    FrameLayout getAnchorStickerContainerView();

    void postOnViewModulePrepared(Runnable runnable);

    void removeOnKeyEventListener(DialogInterface.OnKeyListener onKeyListener);

    void removeOnTouchEventListener(View.OnTouchListener onTouchListener);

    void setAnchorFlingCallback(C061O c061o);

    void setLiveBroadcastFragment(C061U c061u);

    void setLiveStream(InterfaceC639450Ovs interfaceC639450Ovs);

    void setLiveVideoClientFactory(InterfaceC316240CLb interfaceC316240CLb);

    void showFilterName(String str, boolean z);

    void switchRecordEnable(boolean z);

    void updateSmallIllegalDialog(boolean z, CharSequence charSequence, CharSequence charSequence2);
}
