package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v67, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1733320v67 {
    public static final /* synthetic */ int LIZ = 0;

    public static IMUser LIZJ(Aweme aweme) {
        String authorUid;
        String secAuthorUid;
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        c0ff8.LIZ.LIZ = authorUid;
        if (aweme != null) {
            secAuthorUid = aweme.getSecAuthorUid();
        } else {
            secAuthorUid = null;
        }
        c0ff8.LIZ.LIZIZ = secAuthorUid;
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "AwemeFastReplyManager-getAwemeAuthor";
        return IMUserRepository.LJIILJJIL(userRequestParam, null);
    }

    public static boolean LIZ(IMContact receiver, String str, C1848030y58 params, IImShareCallback iImShareCallback) {
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(params, "params");
        Context contextLIZJ = C1740710vI2.LIZJ();
        if (str != null && !TextUtils.isEmpty(str)) {
            int length = str.length() - 1;
            int i2 = 0;
            boolean z2 = false;
            while (i2 <= length) {
                if (!z2) {
                    i = i2;
                } else {
                    i = length;
                }
                if (Intrinsics.compare((int) str.charAt(i), 32) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z2) {
                    if (!z) {
                        z2 = true;
                    } else {
                        i2++;
                    }
                } else {
                    if (!z) {
                        break;
                    }
                    length--;
                }
            }
            if (TextUtils.isEmpty(str.subSequence(i2, length + 1).toString())) {
                UIUtils.displayToast(contextLIZJ, R.string.__res_0x7f1144e0);
                return false;
            }
            params.LIZJ.LIZ.LIZIZ(receiver, str, params, iImShareCallback);
            return true;
        }
        UIUtils.displayToast(contextLIZJ, R.string.__res_0x7f1144df);
        return false;
    }

    public static boolean LIZIZ(IMUser receiver, Aweme aweme, String str, Map map) {
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Context contextLIZJ = C1740710vI2.LIZJ();
        if (str != null && !TextUtils.isEmpty(str)) {
            int length = str.length() - 1;
            int i2 = 0;
            boolean z2 = false;
            while (i2 <= length) {
                if (!z2) {
                    i = i2;
                } else {
                    i = length;
                }
                if (Intrinsics.compare((int) str.charAt(i), 32) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z2) {
                    if (!z) {
                        z2 = true;
                    } else {
                        i2++;
                    }
                } else {
                    if (!z) {
                        break;
                    }
                    length--;
                }
            }
            if (TextUtils.isEmpty(str.subSequence(i2, length + 1).toString())) {
                UIUtils.displayToast(contextLIZJ, R.string.__res_0x7f1144e0);
                return false;
            }
            C1754270vdu.LIZIZ().LIZ(receiver, str, aweme, null, map, false, 0, 1, null, null, null);
            return true;
        }
        UIUtils.displayToast(contextLIZJ, R.string.__res_0x7f1144df);
        return false;
    }
}
