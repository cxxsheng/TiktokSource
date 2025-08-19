package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.AlbumSmartVideoBanCondition;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QOp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C673880QOp {
    public static final AlbumSmartVideoBanCondition LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return AlbumSmartVideoBanCondition.NORMAL;
        }
        try {
            Intrinsics.checkNotNull(str);
            return AlbumSmartVideoBanCondition.valueOf(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.ut.ban7", "paalbsmaviban1con18", "java/lang/Exception", ProfileManager.VERSION);
            return AlbumSmartVideoBanCondition.NORMAL;
        }
    }
}
