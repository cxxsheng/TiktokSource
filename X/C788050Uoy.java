package X;

import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Uoy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788050Uoy implements InterfaceC1079360e5L {
    public static final C788050Uoy LIZ = new C788050Uoy();
    public static final LruCache<String, String> LIZIZ = new LruCache<>(CameraPositionSearchWaitTime.DEFAULT);

    @Override // X.InterfaceC1079360e5L
    public final String LIZ(String str) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(LIZIZ.get(str))) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public final void LIZIZ(Aweme aweme, boolean z) {
        if (aweme != null) {
            if (aweme.isAd() || z) {
                LIZIZ.put(aweme.getAid(), aweme.getAid());
            }
        }
    }

    public final void LIZJ(List<? extends Aweme> list, boolean z) {
        if (list == null) {
            return;
        }
        Iterator<? extends Aweme> it = list.iterator();
        while (it.hasNext()) {
            LIZIZ(it.next(), z);
        }
    }
}
