package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.12m1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C19895012m1 implements InterfaceC19890612lJ {
    public final int LIZJ() {
        InterfaceC19895112m2 interfaceC19895112m2LIZ = C19889812lB.LIZ();
        if (interfaceC19895112m2LIZ != null) {
            return interfaceC19895112m2LIZ.getCurIndex();
        }
        return -1;
    }

    public final Aweme LIZLLL() {
        InterfaceC19895112m2 interfaceC19895112m2LIZ = C19889812lB.LIZ();
        if (interfaceC19895112m2LIZ != null) {
            return interfaceC19895112m2LIZ.getCurrentAweme();
        }
        return null;
    }

    public final int LJ() {
        InterfaceC19895112m2 interfaceC19895112m2LIZ = C19889812lB.LIZ();
        if (interfaceC19895112m2LIZ != null) {
            return interfaceC19895112m2LIZ.getItemCount();
        }
        return 0;
    }

    public final Aweme LIZIZ(int i) {
        InterfaceC19895112m2 interfaceC19895112m2LIZ = C19889812lB.LIZ();
        if (interfaceC19895112m2LIZ != null) {
            try {
                return interfaceC19895112m2LIZ.getAwemeByIndex(i);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.con2.MLAwemeAdapterHelper$1", "getAwemeByIndex", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public final Aweme LIZ(String str) {
        IFeedViewHolder viewHolderByAwemeId;
        try {
            InterfaceC19895112m2 interfaceC19895112m2LIZ = C19889812lB.LIZ();
            if (interfaceC19895112m2LIZ != null && (viewHolderByAwemeId = interfaceC19895112m2LIZ.getViewHolderByAwemeId(str)) != null) {
                return viewHolderByAwemeId.getAweme();
            }
            return AwemeService.LJIJI().getAwemeById(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.con2.MLAwemeAdapterHelper$1", "getAwemeById", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean LJFF(String str, InterfaceC19895112m2 interfaceC19895112m2, int i) {
        Aweme awemeByIndex = interfaceC19895112m2.getAwemeByIndex(i);
        if (awemeByIndex != null && TextUtils.equals(awemeByIndex.getAid(), str)) {
            return true;
        }
        return false;
    }
}
