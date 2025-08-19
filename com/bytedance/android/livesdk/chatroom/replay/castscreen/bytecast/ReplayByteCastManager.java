package com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast;

import X.InterfaceC1786006sJ;
import android.content.Context;
import com.bytedance.android.livehostapi.business.IMiddlewareHostLiveByteCast;
import com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager;
import com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastPlayInfo;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastResolutionInfo;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS6S0000200_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class ReplayByteCastManager {
    public static LiveCastResolutionInfo LIZ;
    public static boolean LIZIZ;
    public static ReplayCastSourceUIDepend LIZLLL;
    public static WeakReference<InterfaceC1786006sJ> LJ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(104));
    public static final AtomicBoolean LJFF = new AtomicBoolean(false);

    public static final class GlobalPlayListener implements ILiveCastSourceUIPlayerListener {
        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final void onPlayerDeviceChanged(ILiveCastSourceUIDevice changedDevice) {
            Intrinsics.checkNotNullParameter(changedDevice, "changedDevice");
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final /* synthetic */ void onSwitchDecodeTypeResult(int i) {
            ILiveCastSourceUIPlayerListener.CC.$default$onSwitchDecodeTypeResult(this, i);
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final /* synthetic */ void onVideoSwitched(String str, String str2, boolean z, int i) {
            ILiveCastSourceUIPlayerListener.CC.$default$onVideoSwitched(this, str, str2, z, i);
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final void onComplete() {
            LiveCastResolutionInfo liveCastResolutionInfo = ReplayByteCastManager.LIZ;
            ReplayByteCastManager.LIZIZ(AFLambdaS299S0000000_3.get$arr$(98));
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final void onLoading() {
            LiveCastResolutionInfo liveCastResolutionInfo = ReplayByteCastManager.LIZ;
            ReplayByteCastManager.LIZIZ(AFLambdaS299S0000000_3.get$arr$(99));
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final void onPaused() {
            LiveCastResolutionInfo liveCastResolutionInfo = ReplayByteCastManager.LIZ;
            ReplayByteCastManager.LIZIZ(AFLambdaS299S0000000_3.get$arr$(100));
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final void onPlay() {
            LiveCastResolutionInfo liveCastResolutionInfo = ReplayByteCastManager.LIZ;
            ReplayByteCastManager.LIZIZ(AFLambdaS299S0000000_3.get$arr$(101));
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final void onStopPlay() {
            LiveCastResolutionInfo liveCastResolutionInfo = ReplayByteCastManager.LIZ;
            ReplayByteCastManager.LIZIZ(AFLambdaS299S0000000_3.get$arr$(103));
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final void onResolutionChanged(LiveCastResolutionInfo liveCastResolutionInfo) {
            LiveCastResolutionInfo liveCastResolutionInfo2 = ReplayByteCastManager.LIZ;
            ReplayByteCastManager.LIZIZ(new ALambdaS834S0100000_3(liveCastResolutionInfo, 115));
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final void onPositionUpdate(long j, long j2) {
            LiveCastResolutionInfo liveCastResolutionInfo = ReplayByteCastManager.LIZ;
            ReplayByteCastManager.LIZIZ(new ALambdaS6S0000200_3(j2, j, 4));
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final void onPlayError(int i, int i2, String errorMsg) {
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            LiveCastResolutionInfo liveCastResolutionInfo = ReplayByteCastManager.LIZ;
            ReplayByteCastManager.LIZIZ(AFLambdaS299S0000000_3.get$arr$(102));
        }
    }

    public static IMiddlewareHostLiveByteCast LIZJ() {
        return (IMiddlewareHostLiveByteCast) LIZJ.getValue();
    }

    public static boolean LIZLLL() {
        JSONObject castUISettings;
        IMiddlewareHostLiveByteCast iMiddlewareHostLiveByteCastLIZJ = LIZJ();
        if (iMiddlewareHostLiveByteCastLIZJ == null || (castUISettings = iMiddlewareHostLiveByteCastLIZJ.getCastUISettings()) == null || castUISettings.optInt("should_weaken", 0) != 0) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(Function0 block) {
        String videoId;
        LiveCastPlayInfo castingPlayInfo;
        Intrinsics.checkNotNullParameter(block, "block");
        IMiddlewareHostLiveByteCast iMiddlewareHostLiveByteCastLIZJ = LIZJ();
        String videoId2 = null;
        if (iMiddlewareHostLiveByteCastLIZJ != null && (castingPlayInfo = iMiddlewareHostLiveByteCastLIZJ.getCastingPlayInfo()) != null) {
            videoId = castingPlayInfo.getVideoId();
        } else {
            videoId = null;
        }
        ReplayCastSourceUIDepend replayCastSourceUIDepend = LIZLLL;
        if (replayCastSourceUIDepend != null) {
            videoId2 = replayCastSourceUIDepend.getVideoId();
        }
        if (Intrinsics.areEqual(videoId, videoId2)) {
            block.invoke();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        if (r1.LJIJ(r7, r0) == false) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a0 A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.bytedance.ies.sdk.widgets.DataCenter r7) {
        /*
            boolean r5 = X.C1704806fD.LIZ(r7)
            com.bytedance.android.livehostapi.business.IMiddlewareHostLiveByteCast r0 = LIZJ()
            r4 = 0
            if (r0 == 0) goto L40
            boolean r0 = r0.isCasting()
            if (r0 == 0) goto L40
            boolean r0 = LIZLLL()
            r6 = 2
            r3 = 1
            r2 = 0
            if (r0 == 0) goto L46
            com.bytedance.android.livehostapi.business.IMiddlewareHostLiveByteCast r1 = LIZJ()
            if (r1 == 0) goto L61
            com.bytedance.android.livehostapi.business.IMiddlewareHostLiveByteCast r0 = LIZJ()
            if (r0 == 0) goto L44
            com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice r0 = r0.getCastingDevice()
        L2a:
            boolean r0 = r1.isOfficalDevice(r0)
            if (r0 != r3) goto L61
        L30:
            X.06xf r1 = X.C1704906fE.LIZJ()
            if (r1 == 0) goto L7a
            if (r5 == 0) goto L41
            com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry r0 = com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry.CONTROL_ENTRY_CASTSCREEN
        L3a:
            boolean r0 = r1.LJIJ(r7, r0)
            if (r0 != 0) goto L7a
        L40:
            return r4
        L41:
            com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry r0 = com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry.CONTROL_ENTRY_CASTSCREEN_QUIET
            goto L3a
        L44:
            r0 = r2
            goto L2a
        L46:
            com.bytedance.android.livehostapi.business.IMiddlewareHostLiveByteCast r0 = LIZJ()
            if (r0 == 0) goto L61
            com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice r0 = r0.getCastingDevice()
            if (r0 == 0) goto L61
            java.lang.String r1 = r0.deviceName()
            if (r1 == 0) goto L61
            java.lang.String r0 = "鲜时光"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r4, r6, r2)
            if (r0 != r3) goto L61
            goto L30
        L61:
            kotlin.Lazy r0 = com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast.ReplayByteCastHelper.LIZ
            if (r7 == 0) goto L69
            com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r2 = com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt.LIZ(r7)
        L69:
            boolean r0 = LIZLLL()
            if (r0 != 0) goto L30
            if (r2 == 0) goto L30
            com.bytedance.android.livesdkapi.depend.model.live.episode.ShowExperienceInfo r0 = r2.showExperienceInfo
            if (r0 == 0) goto L30
            int r0 = r0.xiGuaTvCastConfig
            if (r0 != r3) goto L30
            return r4
        L7a:
            X.06f9 r0 = com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext.Q
            r0.getClass()
            com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext r0 = X.C1704406f9.LIZIZ(r7)
            if (r0 == 0) goto La0
            X.06ep r0 = r0.el1()
            if (r0 == 0) goto La0
            java.lang.Object r2 = r0.getValue()
            X.06jg r2 = (X.InterfaceC1732506jg) r2
            if (r2 == 0) goto La0
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r5)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = r2.LIZJ(r0, r1, r5)
            if (r0 != r3) goto La0
            return r4
        La0:
            r4 = 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast.ReplayByteCastManager.LIZ(com.bytedance.ies.sdk.widgets.DataCenter):boolean");
    }

    public static void LJ(Context context, DataCenter dataCenter) {
        InterfaceC1786006sJ interfaceC1786006sJ;
        if (LJFF.compareAndSet(false, true)) {
            IMiddlewareHostLiveByteCast iMiddlewareHostLiveByteCastLIZJ = LIZJ();
            if (iMiddlewareHostLiveByteCastLIZJ != null) {
                iMiddlewareHostLiveByteCastLIZJ.initCastUI();
            }
            IMiddlewareHostLiveByteCast iMiddlewareHostLiveByteCastLIZJ2 = LIZJ();
            if (iMiddlewareHostLiveByteCastLIZJ2 != null) {
                iMiddlewareHostLiveByteCastLIZJ2.addGlobalPlayListener(new GlobalPlayListener());
            }
        }
        if (context == null) {
            return;
        }
        LIZIZ = false;
        ReplayCastSourceUIDepend replayCastSourceUIDepend = LIZLLL;
        if (replayCastSourceUIDepend != null) {
            IMiddlewareHostLiveByteCast iMiddlewareHostLiveByteCastLIZJ3 = LIZJ();
            if (iMiddlewareHostLiveByteCastLIZJ3 == null || !iMiddlewareHostLiveByteCastLIZJ3.isCasting()) {
                Lazy lazy = ReplayByteCastEventHelper.LIZ;
                ILiveCastSourceUIManager iLiveCastSourceUIManager = (ILiveCastSourceUIManager) ReplayByteCastEventHelper.LIZ.getValue();
                if (iLiveCastSourceUIManager != null) {
                    iLiveCastSourceUIManager.logScreenCastEnter(new ALambdaS887S0100000_3(dataCenter, 257));
                }
            }
            if (LIZ(dataCenter)) {
                WeakReference<InterfaceC1786006sJ> weakReference = LJ;
                if (weakReference != null && (interfaceC1786006sJ = weakReference.get()) != null) {
                    interfaceC1786006sJ.LIZ();
                }
                IMiddlewareHostLiveByteCast iMiddlewareHostLiveByteCastLIZJ4 = LIZJ();
                if (iMiddlewareHostLiveByteCastLIZJ4 != null) {
                    iMiddlewareHostLiveByteCastLIZJ4.forceReplay(replayCastSourceUIDepend);
                    return;
                }
                return;
            }
            if (ReplayByteCastHelper.LJFF(dataCenter)) {
                IMiddlewareHostLiveByteCast iMiddlewareHostLiveByteCastLIZJ5 = LIZJ();
                if (iMiddlewareHostLiveByteCastLIZJ5 != null) {
                    iMiddlewareHostLiveByteCastLIZJ5.startCastSearchActivity(context, replayCastSourceUIDepend);
                    return;
                }
                return;
            }
            IMiddlewareHostLiveByteCast iMiddlewareHostLiveByteCastLIZJ6 = LIZJ();
            if (iMiddlewareHostLiveByteCastLIZJ6 == null) {
                return;
            }
            iMiddlewareHostLiveByteCastLIZJ6.startCastLandscapeSearchActivity(context, replayCastSourceUIDepend);
        }
    }
}
