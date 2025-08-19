package X;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager;
import com.bytedance.android.livesdk.chatroom.model.interact.IVideoEqualRoomRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IVideoEqualRoomLiveCoreInfoBridge;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CF3, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CF3 extends CommonMultiLinkWindowManager {
    public int S;

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final C0CAX LJIIJJI() {
        return new C0CB3(this.c.LJIIJ(), this.c.LJIJJ(), this.c.LJIILIIL(), -2, 0, 16);
    }

    public final void LJL() {
        String str;
        IMultiRtcInfoBridge iMultiRtcInfoBridge;
        IVideoEqualRoomRtcInfo videoEqualRoomRtcInfo;
        Map<Long, String> rtcInfoMap;
        IMultiLiveCoreInfoBridge iMultiLiveCoreInfoBridge;
        IVideoEqualRoomLiveCoreInfoBridge videoEqualRoomLiveCoreInfo;
        Map<Long, String> liveCoreInfoMap;
        int i;
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        int i2 = 2;
        String str2 = null;
        if (c0c58LJIIL != null && (iMultiLiveCoreInfoBridge = c0c58LJIIL.LJIIZILJ) != null && (videoEqualRoomLiveCoreInfo = iMultiLiveCoreInfoBridge.getVideoEqualRoomLiveCoreInfo()) != null && (liveCoreInfoMap = videoEqualRoomLiveCoreInfo.getLiveCoreInfoMap()) != null) {
            if (this.w) {
                i = 3;
            } else {
                i = 2;
            }
            int i3 = this.S;
            if (i3 <= i) {
                str = liveCoreInfoMap.get(2L);
            } else if (i3 <= 4) {
                str = liveCoreInfoMap.get(4L);
            } else if (i3 <= 6) {
                str = liveCoreInfoMap.get(6L);
            } else {
                str = liveCoreInfoMap.get(9L);
            }
        } else {
            str = null;
        }
        C0C58 c0c58LJIIL2 = C0C58.LJIIL();
        if (c0c58LJIIL2 != null && (iMultiRtcInfoBridge = c0c58LJIIL2.LJIILIIL) != null && (videoEqualRoomRtcInfo = iMultiRtcInfoBridge.getVideoEqualRoomRtcInfo()) != null && (rtcInfoMap = videoEqualRoomRtcInfo.getRtcInfoMap()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getCurrentRtcInfo return ");
            sb.append(rtcInfoMap);
            ALogger.i("BaseMultiLinkWindowManager", StringBuilderCache.release(sb));
            if (this.w) {
                i2 = 3;
            }
            int i4 = this.S;
            str2 = i4 <= i2 ? rtcInfoMap.get(2L) : i4 <= 4 ? rtcInfoMap.get(4L) : i4 <= 6 ? rtcInfoMap.get(6L) : rtcInfoMap.get(9L);
        }
        this.g.j9(str2, str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void onSeiUpdated(SeiAppData seiAppData) {
        super.onSeiUpdated(seiAppData);
        if (seiAppData != null) {
            LJLIIL(seiAppData.LJII());
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJJIL(List<? extends AbstractC664820Pvh> windowList) {
        Intrinsics.checkNotNullParameter(windowList, "windowList");
        if (!this.w) {
            InterfaceC309940Byf.o2.getClass();
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ == null || !interfaceC309940ByfLIZ.isEngineOn()) {
                return;
            }
        }
        LJLIIL(windowList.size());
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLIIL(int r13) {
        /*
            r12 = this;
            int r0 = r12.S
            if (r0 != r13) goto L5
            return
        L5:
            if (r13 < 0) goto L8f
            r0 = 9
            if (r13 > r0) goto L8f
            r12.S = r13
            com.bytedance.ies.sdk.widgets.DataCenter r3 = r12.f
            r2 = 1
            if (r3 == 0) goto Lad
            java.lang.String r1 = "status_bar_is_visible"
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.Object r0 = r3.get(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto Lad
            boolean r11 = r0.booleanValue()
        L22:
            int r1 = r12.LJIIIIZZ()
            int r0 = r12.LJII()
            kotlin.Pair r1 = r12.LJIILIIL(r1, r0)
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto L90
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto L90
            boolean r0 = r0.isLiveTypeAudio()
            if (r0 != r2) goto L90
            X.0C62 r0 = X.C309360Bxj.LJFF()
            X.06ep r0 = r0.LJJ()
            if (r0 == 0) goto Lab
            java.lang.Object r0 = r0.getValue()
            X.0C5u r0 = (X.InterfaceC312270C5u) r0
            if (r0 == 0) goto Lab
            X.0C5w r0 = r0.LJJIII()
            if (r0 == 0) goto Lab
            com.bytedance.android.livesdkapi.depend.message.ClientUIInfo r7 = r0.LIZ()
        L62:
            X.0QCx r0 = X.C668690Q4q.LIZ
            int r4 = r12.S
            X.0CF4 r5 = new X.0CF4
            r5.<init>()
            r6 = 0
            kotlin.Triple r10 = new kotlin.Triple
            java.lang.Object r3 = r1.getFirst()
            java.lang.Object r2 = r1.getSecond()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "DynamicEqualMultiLinkWindowManager#updateLayoutConfigIfNeed, with windowCount = "
            r1.append(r0)
            r1.append(r13)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r10.<init>(r3, r2, r0)
            kotlin.Pair<java.lang.Integer, java.lang.Integer> r9 = r12.B
            r8 = r6
            X.C668690Q4q.LJFF(r4, r5, r6, r7, r8, r9, r10, r11)
        L8f:
            return
        L90:
            X.0C62 r0 = X.C309360Bxj.LJFF()
            X.06ep r0 = r0.LLIIZ()
            if (r0 == 0) goto Lab
            java.lang.Object r0 = r0.getValue()
            X.0CCE r0 = (X.C0CCE) r0
            if (r0 == 0) goto Lab
            X.0C5M r0 = r0.LJJIII()
            if (r0 == 0) goto Lab
            com.bytedance.android.livesdkapi.depend.message.ClientUIInfo r7 = r0.LJ
            goto L62
        Lab:
            r7 = 0
            goto L62
        Lad:
            r11 = 1
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CF3.LJLIIL(int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0CF3(Context context, ConstraintLayout containerView, LinkWindowLayoutConfig layoutConfig, C0CCV c0ccv, C0CHZ dataMergeCenter, DataCenter dataCenter, C0CFM callBack, LifecycleOwner lifecycleOwner, View interactEmojiLayout, GLSurfaceView renderContainer, InterfaceC639450Ovs interfaceC639450Ovs, C0C8C c0c8c) {
        super(context, containerView, layoutConfig, c0ccv, dataMergeCenter, dataCenter, callBack, lifecycleOwner, interactEmojiLayout, renderContainer, interfaceC639450Ovs, c0c8c);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(dataMergeCenter, "dataMergeCenter");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(interactEmojiLayout, "interactEmojiLayout");
        Intrinsics.checkNotNullParameter(renderContainer, "renderContainer");
    }
}
