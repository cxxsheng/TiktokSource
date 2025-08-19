package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.CommerceLabelStruct;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* renamed from: X.0FoE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405390FoE {
    public static final JSONObject LIZ(CommerceLabelStruct commerceLabelStruct) {
        Object objCreateFailure;
        String str;
        try {
            if (commerceLabelStruct == null || (str = commerceLabelStruct.extra) == null) {
                str = "";
            }
            objCreateFailure = new JSONObject(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.eco.eco23", "gexjsonob", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (JSONObject) objCreateFailure;
    }

    public static final boolean LIZIZ(Aweme aweme) {
        String nickname;
        boolean z = true;
        if (aweme.getEcomTopStoreLabel() == null && aweme.getEcomFriendBoughtLabel() == null) {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nickname: ");
        User author = aweme.getAuthor();
        if (author != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(", isShowEcomTagGroupModule: ");
        sb.append(z);
        ALog.i("EcomTagGroupModule", StringBuilderCache.release(sb));
        return z;
    }
}
