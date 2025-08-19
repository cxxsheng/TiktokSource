package X;

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;

/* renamed from: X.061U, reason: invalid class name */
/* loaded from: classes34.dex */
public interface C061U {
    View.OnTouchListener Rg();

    ViewGroup TF();

    RadioStateCallback getRadioStateCallback();

    void reportLiveEndMonitor(String str, int i, String str2);

    DialogInterface.OnKeyListener zb();
}
