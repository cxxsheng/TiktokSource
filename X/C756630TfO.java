package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.audio.AudioUtils;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;

/* renamed from: X.0TfO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public class C756630TfO implements InterfaceC765190TtC {
    public final boolean LIZIZ(Context context) {
        return AudioUtils.isOnExternalAudio(context);
    }

    public final void LIZJ(String str) {
        C2217251BjU.LIZIZ.LIZLLL(str);
    }

    public final boolean LIZ(ShareContext shareContext) {
        if (shareContext != null) {
            if (!TextUtils.isEmpty(shareContext.mClientKey) || (shareContext.getShareMobType() & 61440) == 4096) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LIZLLL(Activity activity, ShareContext shareContext) {
        if (activity == null) {
            activity = AppMonitor.INSTANCE.getCurrentActivity();
        }
        if (shareContext.getEnterIntoType() == BaseShareContext.EnterIntoType.ENTER_INTO_RECORD) {
            OpenPlatformServiceImpl.LJJIII().LJJII(activity, shareContext);
        } else {
            OpenPlatformServiceImpl.LJJIII().LJIILJJIL(activity, shareContext);
        }
    }
}
