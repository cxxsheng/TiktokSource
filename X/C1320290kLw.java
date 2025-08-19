package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0kLw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320290kLw {
    public static final int LIZIZ(String str) {
        int iIntValue = -1;
        if (str != null) {
            try {
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
                if (intOrNull != null) {
                    iIntValue = intOrNull.intValue();
                    return iIntValue;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.hot1.ut.hot24", "tint3saf", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return iIntValue;
    }

    public static final boolean LIZ(HotSearchItem hotSearchItem, Aweme aweme) {
        String word;
        if (hotSearchItem == null || !TextUtils.equals(hotSearchItem.getWord(), aweme.getHotSpot())) {
            return false;
        }
        HotSearchItem parentWord = hotSearchItem.getParentWord();
        if (parentWord != null) {
            word = parentWord.getWord();
        } else {
            word = null;
        }
        if (!TextUtils.equals(word, aweme.getParentHotSpot())) {
            return false;
        }
        return true;
    }
}
