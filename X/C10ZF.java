package X;

import Y.ACListenerS560S0100000_38;
import android.app.Activity;
import android.content.Context;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMAdLog;
import com.ss.android.ugc.aweme.im.service.model.IMChatExt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;

/* renamed from: X.10ZF, reason: invalid class name */
/* loaded from: classes33.dex */
public interface C10ZF {
    void LIZ(Activity activity, IMUser iMUser, int i, EnterChatParamsV2 enterChatParamsV2);

    boolean LIZIZ();

    void LIZJ(Context context, boolean z, Runnable runnable);

    void LIZLLL(Context context, boolean z, Runnable runnable, InterfaceC20861416dV interfaceC20861416dV);

    void LJ();

    void LJFF(Context context, RemoteImageView remoteImageView);

    void LJI(int i, Activity activity, IMAdLog iMAdLog, IMChatExt iMChatExt, IMUser iMUser, String str);

    void LJII(FragmentActivity fragmentActivity, boolean z, ACListenerS560S0100000_38 aCListenerS560S0100000_38);

    void LJIIIIZZ(TextView textView);
}
