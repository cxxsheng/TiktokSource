package X;

import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.share.popview.PublishSuccessPopViewUtils;
import kotlin.Lazy;

/* renamed from: X.11FQ, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11FQ {
    public static final boolean LIZ(C16EX c16ex, Aweme aweme) {
        Lazy lazy = PublishSuccessPopViewUtils.LIZ;
        int intValue = ABManager.getInstance().getIntValue(false, "push_open_guidance", 31744, 2);
        if (intValue == 3 || intValue == 2) {
            InterfaceC2255241D8t interfaceC2255241D8tRpService = RelationService.INSTANCE.rpService();
            if (interfaceC2255241D8tRpService.LJFF() || (TextUtils.isEmpty(c16ex.LJI.getActivityH5Url()) && !interfaceC2255241D8tRpService.LJIILIIL(aweme))) {
                return true;
            }
        }
        return false;
    }
}
