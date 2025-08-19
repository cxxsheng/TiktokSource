package X;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.room.api.userinfo.event.ReportConstant$BusinessSource;
import com.bytedance.android.live.room.report.ReportTracer;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.07eV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1955207eV {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJFF() {
        ActivityUtil.LIZ.getClass();
        if (!NetworkUtils.isNetworkAvailable(ActivityUtil.LIZLLL())) {
            ToastUtil.centerToast(R.string.__res_0x7f11a789);
            ALogger.i("ReportServiceTrack", "network is unavailable");
            ReportTracer.LJFF("network is unavailable");
            return false;
        }
        return true;
    }

    public static boolean LJ() {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        InterfaceC1485280oe3 interfaceC1485280oe3User2;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User2 = iUserService.user()) != null && interfaceC1485280oe3User2.isLogin()) {
            return true;
        }
        ReportTracer.LJFF("current user isn't login");
        Bundle bundle = new Bundle();
        IUserService iUserService2 = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService2 != null && (interfaceC1485280oe3User = iUserService2.user()) != null) {
            ActivityUtil.LIZ.getClass();
            Activity activityLIZLLL = ActivityUtil.LIZLLL();
            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
            builder.setMsg(C1621630sBy.LJJIII(R.string.__res_0x7f11946d));
            builder.setFromType(-1);
            builder.setEnterFrom("live_detail");
            builder.setActionType("user_report");
            builder.setSource("popup");
            builder.setBundle(bundle);
            Observable<IBaseUser> observableLogin = interfaceC1485280oe3User.login(activityLIZLLL, builder.build());
            if (observableLogin != null) {
                observableLogin.subscribe(new LiveEmptyObserver<IBaseUser>() { // from class: X.07eh
                });
            }
        }
        return false;
    }

    public static boolean LIZLLL(String str) {
        if (str != null && !TextUtils.isEmpty(str)) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(IBaseUser iBaseUser) {
        Long longOrNull;
        if (iBaseUser == null) {
            C1956307eg.LIZ("targetUser is null");
            ReportTracer.LJFF("targetUser is null");
            return false;
        }
        String idString = iBaseUser.getIdString();
        if (idString != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(idString)) != null && longOrNull.longValue() == 0 && LIZLLL(iBaseUser.getSecUid()) && LIZLLL(iBaseUser.getWebcastId())) {
            C1956307eg.LIZ("targetUser id is null, or targetUser secUid is 0");
            ReportTracer.LJFF("targetUser id is null, or targetUser secUid is 0");
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(IRoom iRoom) {
        String secUid;
        if (iRoom != null && iRoom.getId() != 0) {
            String ownerUserIdString = iRoom.getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(ownerUserIdString);
            if (longOrNull == null || longOrNull.longValue() != 0) {
                IBaseUser owner = iRoom.getOwner();
                if (owner != null) {
                    secUid = owner.getSecUid();
                } else {
                    secUid = null;
                }
                if (!LIZLLL(secUid)) {
                    return true;
                }
            }
            C1956307eg.LIZ("room ownerUserId is 0, or room owner secUid is empty");
            ReportTracer.LJFF("room ownerUserId is 0, or room owner secUid is empty");
            return false;
        }
        C1956307eg.LIZ("room is null, or room id is 0");
        ReportTracer.LJFF("room is null, or room id is 0");
        return false;
    }

    public static boolean LIZJ(ReportConstant$BusinessSource businessSource, IBaseUser iBaseUser, IRoom iRoom) {
        Intrinsics.checkNotNullParameter(businessSource, "businessSource");
        ReportTracer.LIZIZ(ReportTracer.EventName.params_check);
        if (LJFF() && LJ() && LIZ(iBaseUser) && LIZIZ(iRoom)) {
            return true;
        }
        return false;
    }
}
