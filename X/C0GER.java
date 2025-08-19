package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GER, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GER {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Object obj, String transformType) {
        Intrinsics.checkNotNullParameter(transformType, "transformType");
        if (obj == null) {
            return "";
        }
        try {
            if (Intrinsics.areEqual(transformType, "demo")) {
                Aweme aweme = (Aweme) obj;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                String authorUid = aweme.getAuthorUid();
                Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
                return authorUid;
            }
            if (!Intrinsics.areEqual(transformType, "StringTransformer")) {
                return "";
            }
            String t2 = (String) obj;
            Intrinsics.checkNotNullParameter(t2, "t");
            return t2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.w.rec.tra19.sho138", "texstr2", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }
}
