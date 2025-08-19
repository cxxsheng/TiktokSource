package X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;

/* renamed from: X.0Ml2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public interface InterfaceC581770Ml2 {
    String LIZ();

    void LIZIZ(Message message, SystemContent systemContent);

    void LIZJ(Message message, SystemContent systemContent, TextView textView, boolean z);

    void LIZLLL(View view);

    boolean LJ();

    void LJFF(SystemContent systemContent, RemoteImageView remoteImageView, boolean z);

    void LJI(Message message, SystemContent systemContent, Context context, SessionInfo sessionInfo);

    void LJII(Message message, SessionInfo sessionInfo, SystemContent systemContent);

    void LJIIIIZZ(SystemContent systemContent, RemoteImageView remoteImageView, int i);
}
