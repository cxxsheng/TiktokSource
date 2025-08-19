package X;

import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15pn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20682815pn {
    public final Activity LIZ;
    public final Fragment LIZIZ;
    public final Aweme LIZJ;
    public final InterfaceC2238708j8<C21629419e5> LIZLLL;
    public final Bundle LJ;
    public final int LJFF;
    public final String LJI;
    public final String LJII;

    /* JADX WARN: Type inference failed for: r0v32, types: [T, kotlin.Unit] */
    public final Dialog LIZ() {
        User author;
        CommandServiceImpl.LIZJ().LJIJJLI(this.LIZ);
        boolean zLJIIIIZZ = C1390260mAn.LJIIIIZZ(C1390260mAn.LJI(this.LIZJ));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if ((!privacyPermissionService.LIZ(this.LIZJ) || !C10W6.LJIL(this.LIZJ.getAuthor())) && !zLJIIIIZZ) {
                Aweme aweme = this.LIZJ;
                Intrinsics.checkNotNullParameter(aweme, "<this>");
                if (!aweme.isProhibited() && !aweme.isDelete()) {
                    boolean zLIZ = privacyPermissionService.LIZ(aweme);
                    boolean zLJIIJJI = privacyPermissionService.LJIIJJI(aweme);
                    if (zLIZ) {
                        DmtToast.makeNegativeToast(ApplicationHolder.getApplication(), R.string.__res_0x7f11b77c).show();
                        return null;
                    }
                    if (zLJIIJJI && ((author = aweme.getAuthor()) == null || author.getFollowStatus() != 2)) {
                        DmtToast.makeNegativeToast(ApplicationHolder.getApplication(), R.string.__res_0x7f11b77c).show();
                        return null;
                    }
                } else {
                    DmtToast.makeNegativeToast(ApplicationHolder.getApplication(), R.string.__res_0x7f11b77c).show();
                    return null;
                }
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (CoinShareManagerServiceImpl.LJJIJLIJ().LIZ()) {
            this.LJ.putBoolean("key_share_im_relation_select_activity_need_callback", true);
        }
        Set<Integer> set = AwemeSharePackage.b;
        Aweme aweme2 = this.LIZJ;
        Activity activity = this.LIZ;
        int i = this.LJFF;
        String eventType = this.LJI;
        Intrinsics.checkNotNullExpressionValue(eventType, "eventType");
        String enterMethod = this.LJII;
        Intrinsics.checkNotNullExpressionValue(enterMethod, "enterMethod");
        AwemeSharePackage awemeSharePackageLJFF = AwemeSharePackage.Companion.LJFF(aweme2, activity, i, eventType, enterMethod, this.LJ);
        EventBusWrapper.post(new C1084110eD0(this.LIZJ));
        DuxPopupNotice.Companion.getClass();
        DuxPopupNotice.Companion.LIZ();
        return ShareFeedImpl.LJJI().LJIJI(this.LIZ, this.LIZIZ, this.LIZJ, new C1086990eHe(this.LIZLLL, new C20682915po(this)), awemeSharePackageLJFF, this.LJ);
    }

    public C20682815pn(Activity activity, Fragment fragment, Aweme aweme, InterfaceC2238708j8 eventListener, Bundle extras) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.LIZ = activity;
        this.LIZIZ = fragment;
        this.LIZJ = aweme;
        this.LIZLLL = eventListener;
        this.LJ = extras;
        this.LJFF = extras.getInt("page_type");
        this.LJI = extras.getString("event_type", "");
        this.LJII = extras.getString("enter_method", "");
    }
}
