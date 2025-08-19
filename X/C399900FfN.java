package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.DanmakuControlStruct;

@ABKey("danmaku_hint_in_aweme")
/* renamed from: X.0FfN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C399900FfN {
    public static String LIZ(Aweme aweme) {
        DanmakuControlStruct danmakuControlStruct;
        String str;
        if (!ABManager.getInstance().getBooleanValue(true, "danmaku_hint_in_aweme", 31744, true) || aweme == null || (danmakuControlStruct = aweme.danmakuControl) == null || (str = danmakuControlStruct.placeholder) == null || str.length() <= 0) {
            return null;
        }
        return str;
    }
}
