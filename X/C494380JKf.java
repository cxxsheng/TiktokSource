package X;

import android.app.Activity;
import android.text.TextUtils;
import com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JKf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C494380JKf {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final BdpAppContext bdpAppContext, final FollowAwemeCallback callBack) {
        final AwemeService awemeService;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (bdpAppContext != null && (awemeService = (AwemeService) bdpAppContext.getService(AwemeService.class)) != null && awemeService.hasAwemeDepend()) {
            awemeService.getFollowAwemeModel(new AwemeCallback() { // from class: X.0JKg
                @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeCallback
                public final void onFailure(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    callBack.onFailure(-5, msg);
                }

                @Override // com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeCallback
                public final void onSuccess(FollowAwemeModel awemeModel) {
                    Intrinsics.checkNotNullParameter(awemeModel, "awemeModel");
                    if ((TextUtils.isEmpty(awemeModel.getUid()) || Intrinsics.areEqual("0", awemeModel.getUid())) && TextUtils.isEmpty(awemeModel.getSecUid())) {
                        callBack.onFailure(-5, "id is empty");
                        return;
                    }
                    if (!awemeService.hasLogin()) {
                        callBack.onFailure(-3, "no login");
                        return;
                    }
                    Activity currentActivity = bdpAppContext.getCurrentActivity();
                    if (currentActivity == null) {
                        callBack.onFailure(-4, "no activity");
                    } else {
                        awemeService.openAwemeUserProfile(currentActivity, awemeModel.getUid(), awemeModel.getSecUid(), awemeModel.getHasFollowedCallback(), callBack);
                    }
                }
            });
        } else {
            callBack.onFailure(-2, "feature is not supported in app");
        }
    }

    public static void LIZIZ(BdpAppContext bdpAppContext, String uid, String secUid, FollowAwemeCallback callBack) {
        AwemeService awemeService;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (TextUtils.isEmpty(uid) && TextUtils.isEmpty(secUid)) {
            callBack.onFailure(-5, "id is null");
            return;
        }
        if (bdpAppContext != null && (awemeService = (AwemeService) bdpAppContext.getService(AwemeService.class)) != null && awemeService.hasAwemeDepend()) {
            if (!awemeService.hasLogin()) {
                callBack.onFailure(-3, "no login");
                return;
            }
            Activity currentActivity = bdpAppContext.getCurrentActivity();
            if (currentActivity == null) {
                callBack.onFailure(-4, "no activity");
                return;
            } else {
                awemeService.openAwemeUserProfile(currentActivity, uid, secUid, true, callBack);
                return;
            }
        }
        callBack.onFailure(-2, "feature is not supported in app");
    }
}
