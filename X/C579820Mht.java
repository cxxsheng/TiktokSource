package X;

import android.content.Context;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.DspMusicStateManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DspMusicContent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C579820Mht {
    @JvmStatic
    public static void LIZ(Message currentMessage, DspMusicContent dspMusicContent, Context context) {
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Boolean> lazy = DspMusicStateManager.LJ;
        String strLIZJ = C579910Mi2.LIZJ(currentMessage, dspMusicContent);
        C579910Mi2.LJI(currentMessage);
        if (C579910Mi2.LJ(currentMessage, dspMusicContent)) {
            EventBusWrapper.post(new C1714900ucP(currentMessage, strLIZJ));
        } else {
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f114a46, 1).show();
        }
    }
}
