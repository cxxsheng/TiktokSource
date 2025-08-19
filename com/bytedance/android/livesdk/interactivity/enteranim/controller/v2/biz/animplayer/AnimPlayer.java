package com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer;

import X.C1599860rcr;
import X.C1604150rjm;
import X.InterfaceC1604510rkM;
import X.InterfaceC1702506eq;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.interactivity.InteractivityContext;
import com.bytedance.android.livesdk.interactivity.InteractivityPlatformContext;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* loaded from: classes27.dex */
public abstract class AnimPlayer<T extends BaseEnterUserMessage> {
    public final InteractivityPlatformContext LIZ;
    public final DataCenter LIZIZ;

    public enum PlayerType {
        WindScreen,
        Vigo,
        SmallEnterAnim,
        HotsoonDriveEnter,
        DouyinDefault,
        UnKnownEffect,
        HotsoonDriveWebp,
        CustomEnter,
        LevelEnter,
        WebpEnter,
        EnterAnim,
        BigEnterAnim,
        Ecom,
        GameDownLoad,
        SpecialEnterAnim,
        OpenAssetVideo,
        Mp4EnhancedEnter
    }

    public boolean LIZ(C1599860rcr c1599860rcr) {
        return true;
    }

    public abstract PlayerType LIZIZ();

    public abstract void LIZJ(T t2, Context context, C1604150rjm c1604150rjm, ViewGroup viewGroup, InterfaceC1604510rkM interfaceC1604510rkM);

    public final boolean LIZLLL() {
        InteractivityPlatformContext interactivityPlatformContext = this.LIZ;
        if (interactivityPlatformContext == null) {
            return false;
        }
        InteractivityContext interactivityContext = (InteractivityContext) interactivityPlatformContext;
        LiveRoomEnvStateHolder liveRoomEnvStateHolder = (LiveRoomEnvStateHolder) ((InterfaceC1702506eq) interactivityContext.V0.LIZ(interactivityContext, InteractivityContext.v1[14])).getValue();
        if (liveRoomEnvStateHolder == null) {
            return false;
        }
        return liveRoomEnvStateHolder.h;
    }

    public AnimPlayer(InteractivityPlatformContext interactivityPlatformContext, DataCenter dataCenter) {
        this.LIZ = interactivityPlatformContext;
        this.LIZIZ = dataCenter;
    }
}
