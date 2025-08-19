package com.bytedance.android.formatimpl.service;

import X.C12DF;
import X.C1531870prC;
import X.C19358710hi;
import X.C19358810hj;
import X.C19471010zp;
import X.C1E0Z;
import X.C21621519co;
import X.C300850Bk0;
import X.InterfaceC19319110bK;
import X.InterfaceC19359610hr;
import X.InterfaceC21621619cp;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.formatapi.service.IFormatOuterService;
import com.bytedance.android.formatimpl.profit.FormatVoiceChatActivity;
import com.bytedance.android.formatimpl.xplay.FormatLiveXplayEngine;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FormatOuterService implements IFormatOuterService {
    public static volatile FormatOuterService LIZ;

    public static FormatOuterService LJIIIZ() {
        if (LIZ == null) {
            synchronized (FormatOuterService.class) {
                if (LIZ == null) {
                    LIZ = new FormatOuterService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.formatapi.service.IFormatOuterService
    public final void LIZIZ() {
    }

    @Override // com.bytedance.android.formatapi.service.IFormatOuterService
    public final void LJI() {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.12DF] */
    @Override // com.bytedance.android.formatapi.service.IFormatOuterService
    public final C12DF LJ() {
        return new C1E0Z() { // from class: X.12DF
            @Override // X.C1E0Z
            public final FormatLiveXplayEngine LIZ() {
                return new FormatLiveXplayEngine();
            }

            @Override // X.C1E0Z
            public final boolean isExistCloudGameInstance() {
                boolean zIsExistCloudGameInstance = false;
                try {
                    zIsExistCloudGameInstance = XGroundPlayerService.Companion.get().isExistCloudGameInstance();
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    return zIsExistCloudGameInstance;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.for11.xpl.FormatLiveXplayService", "isExistCloudGameInstance", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return zIsExistCloudGameInstance;
                }
            }
        };
    }

    @Override // com.bytedance.android.formatapi.service.IFormatOuterService
    public final String LJFF() {
        return C1531870prC.LIZ();
    }

    @Override // com.bytedance.android.formatapi.service.IFormatOuterService
    public final boolean LJII() {
        return C1531870prC.LIZIZ();
    }

    public static IFormatOuterService LJIIIIZZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFormatOuterService.class, false);
        if (serviceFromMap != null) {
            return (IFormatOuterService) serviceFromMap;
        }
        return LJIIIZ();
    }

    @Override // com.bytedance.android.formatapi.service.IFormatOuterService
    public final void LIZJ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        C1531870prC.LIZJ(source);
    }

    @Override // com.bytedance.android.formatapi.service.IFormatOuterService
    public final void LIZLLL(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intent intent = new Intent(context, (Class<?>) FormatVoiceChatActivity.class);
        intent.putExtras(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.bytedance.android.formatapi.service.IFormatOuterService
    public final void LIZ(final C21621519co followLogParam, final C300850Bk0 followReqParam, final InterfaceC21621619cp followCallback) {
        Intrinsics.checkNotNullParameter(followReqParam, "followReqParam");
        Intrinsics.checkNotNullParameter(followLogParam, "followLogParam");
        Intrinsics.checkNotNullParameter(followCallback, "followCallback");
        InterfaceC19319110bK interfaceC19319110bKLIZJ = C19471010zp.LIZIZ.LIZJ();
        interfaceC19319110bKLIZJ.LJIIIZ(new InterfaceC19359610hr() { // from class: X.19cn
            @Override // X.InterfaceC19359610hr
            public final void onFollowFail(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (followReqParam.LIZIZ == 1) {
                    followCallback.onFollowFail(e);
                } else {
                    followCallback.LIZIZ(e);
                }
            }

            @Override // X.InterfaceC19359610hr
            public final void onFollowSuccess(FollowStatus followStatus) {
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(followStatus, "followStatus");
                if (followReqParam.LIZIZ == 1) {
                    if (followStatus.getFollowStatus() == 1 || followStatus.getFollowStatus() == 2) {
                        InterfaceC21621619cp interfaceC21621619cp = followCallback;
                        followStatus.getFollowStatus();
                        interfaceC21621619cp.LIZ();
                    }
                    if (followStatus.getFollowStatus() == 4) {
                        InterfaceC21621619cp interfaceC21621619cp2 = followCallback;
                        followStatus.getFollowStatus();
                        interfaceC21621619cp2.LIZJ();
                    }
                    FollowUserEvent followUserEvent = new FollowUserEvent("follow");
                    C21621519co c21621519co = followLogParam;
                    followUserEvent.LIZJ = c21621519co.LIZ;
                    followUserEvent.LJJLI = c21621519co.LIZIZ;
                    if (followStatus.getFollowStatus() == 2) {
                        str2 = "mutual";
                    } else {
                        str2 = "single";
                    }
                    followUserEvent.LJJZ = str2;
                    followUserEvent.LJLLLLLL = followStatus.getFollowStatus();
                    String userId = followStatus.getUserId();
                    followUserEvent.LJJJLL = userId;
                    followUserEvent.LLFII = userId;
                    String str3 = followLogParam.LIZLLL;
                    C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                    followUserEvent.LJ("previous_enter_from", str3, c8398039t);
                    followUserEvent.LJ("previous_enter_method", followLogParam.LJ, c8398039t);
                    followUserEvent.LJ("format_chat_id", followLogParam.LIZJ, c8398039t);
                    followUserEvent.post();
                    return;
                }
                InterfaceC21621619cp interfaceC21621619cp3 = followCallback;
                followStatus.getFollowStatus();
                interfaceC21621619cp3.LIZLLL();
                FollowUserEvent followUserEvent2 = new FollowUserEvent("follow_cancel");
                C21621519co c21621519co2 = followLogParam;
                followUserEvent2.LIZJ = c21621519co2.LIZ;
                followUserEvent2.LJJLI = c21621519co2.LIZIZ;
                if (followStatus.getFollowStatus() != 3 && followStatus.getFollowerStatus() != 1) {
                    str = "unfollow";
                } else {
                    str = "be_followed";
                }
                followUserEvent2.LJJZ = str;
                followUserEvent2.LJLLLLLL = followStatus.getFollowStatus();
                String userId2 = followStatus.getUserId();
                followUserEvent2.LJJJLL = userId2;
                followUserEvent2.LLFII = userId2;
                String str4 = followLogParam.LIZLLL;
                C8398039t c8398039t2 = InterfaceC1992507kW.LIZ;
                followUserEvent2.LJ("previous_enter_from", str4, c8398039t2);
                followUserEvent2.LJ("previous_enter_method", followLogParam.LJ, c8398039t2);
                followUserEvent2.LJ("format_chat_id", followLogParam.LIZJ, c8398039t2);
                followUserEvent2.post();
            }
        });
        C19358810hj c19358810hj = new C19358810hj();
        c19358810hj.LIZJ(followReqParam.LIZ);
        int i = followReqParam.LIZIZ;
        C19358710hi c19358710hi = c19358810hj.LIZ;
        c19358710hi.LIZJ = i;
        c19358710hi.LIZLLL = 700;
        c19358710hi.LJ = 700;
        c19358710hi.LJFF = 0;
        c19358710hi.LJIJ = 300258;
        interfaceC19319110bKLIZJ.LJIIZILJ(c19358810hj.LIZ());
    }
}
