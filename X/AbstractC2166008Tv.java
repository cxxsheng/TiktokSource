package X;

import android.content.Context;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.NoticeType;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.antiaddiction.AntiAddictionPushNormativeExp;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.antiaddiction.ButtonType;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Tv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public abstract class AbstractC2166008Tv {
    public final C2165908Tu LIZ;
    public final String LIZIZ;

    public abstract String LIZIZ(int i);

    public abstract String LIZLLL();

    public abstract void LJ();

    public abstract NoticeType LJFF();

    public AbstractC2166008Tv(C2165908Tu style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.LIZ = style;
        this.LIZIZ = null;
    }

    public final int LIZJ(ButtonType buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        int i = C2162008Sh.LIZ[buttonType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return this.LIZ.LIZ.get(2).intValue();
                }
                throw new NoWhenBranchMatchedException();
            }
            return this.LIZ.LIZ.get(1).intValue();
        }
        return this.LIZ.LIZ.get(0).intValue();
    }

    public void LJI(Context context, ButtonType buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        NoticeType noticeTypeLJFF = LJFF();
        String type = buttonType.getType();
        String str = this.LIZIZ;
        LJ();
        C2246431CpS.LIZIZ(noticeTypeLJFF, type, str, "2");
        if (!((Boolean) AntiAddictionPushNormativeExp.LIZ.getValue()).booleanValue()) {
            return;
        }
        InnerPushService.createIInnerPushServicebyMonsterPlugin(false).logInnerPush(new InnerPushMobParams("click_detail", C2246431CpS.LIZ(), ""), null);
    }
}
