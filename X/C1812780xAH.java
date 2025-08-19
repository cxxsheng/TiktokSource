package X;

import Y.ACListenerS48S0200000_36;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.effect.XrGameExtra;
import com.bytedance.android.xr.business.effect.panel.view.GamePanelStyle;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.group.room.UpdateAction;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.BizInfo;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.android.xr.xrsdk_api.model.RecordState;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xAH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1812780xAH extends AbstractC1816750xGg<C1813080xAl> {
    public final InterfaceC1812530x9s a;
    public final String b;
    public final int c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final C1812760xAF h;
    public C1813080xAl i;

    @Override // X.AbstractC1816750xGg
    public final void h2() {
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(this.b);
        if (xrRoomInfoLIZJ != null) {
            xrRoomInfoLIZJ.LJJIZ(this.h);
        }
    }

    @Override // X.AbstractC1816750xGg
    public final void j2() {
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(this.b);
        if (xrRoomInfoLIZJ != null) {
            xrRoomInfoLIZJ.LJJJJIZL(this.h);
        }
    }

    public final TextView l2() {
        return (TextView) this.g.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k2() {
        /*
            r7 = this;
            X.0xAl r0 = r7.i
            if (r0 == 0) goto L4c
            boolean r1 = r0.LIZIZ
            r0 = 1
            if (r1 != r0) goto L4c
        L9:
            java.lang.String r3 = "getContext(...)"
            r2 = 2131260703(0x7f08751f, float:1.8138313E38)
            r5 = 2131101263(0x7f06064f, float:1.781493E38)
            r4 = 2131260702(0x7f08751e, float:1.8138311E38)
            java.lang.String r6 = "#57161823"
            if (r0 == 0) goto L61
            android.widget.TextView r1 = r7.l2()
            r0 = 2131868285(0x7f11ba7d, float:1.9370636E38)
            r1.setText(r0)
            int r1 = r7.c
            com.bytedance.android.xr.business.effect.panel.view.GamePanelStyle r0 = com.bytedance.android.xr.business.effect.panel.view.GamePanelStyle.COMBINED_PANEL
            int r0 = r0.getValue()
            if (r1 != r0) goto L4e
            android.widget.TextView r1 = r7.l2()
            android.view.View r0 = r7.itemView
            android.content.Context r0 = r0.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            android.content.res.Resources r0 = r0.getResources()
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r0, r5)
            r1.setTextColor(r0)
            android.widget.TextView r0 = r7.l2()
            r0.setBackgroundResource(r2)
            return
        L4c:
            r0 = 0
            goto L9
        L4e:
            android.widget.TextView r1 = r7.l2()
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r6)
            r1.setTextColor(r0)
            android.widget.TextView r0 = r7.l2()
            r0.setBackgroundResource(r4)
            return
        L61:
            boolean r0 = r7.m2()
            if (r0 == 0) goto L97
            android.widget.TextView r1 = r7.l2()
            r0 = 2131868299(0x7f11ba8b, float:1.9370665E38)
            r1.setText(r0)
            android.widget.TextView r2 = r7.l2()
            android.view.View r0 = r7.itemView
            android.content.Context r0 = r0.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131101252(0x7f060644, float:1.7814908E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r1, r0)
            r2.setTextColor(r0)
            android.widget.TextView r1 = r7.l2()
            r0 = 2131260700(0x7f08751c, float:1.8138307E38)
            r1.setBackgroundResource(r0)
            return
        L97:
            android.widget.TextView r1 = r7.l2()
            r0 = 2131868298(0x7f11ba8a, float:1.9370663E38)
            r1.setText(r0)
            int r1 = r7.c
            com.bytedance.android.xr.business.effect.panel.view.GamePanelStyle r0 = com.bytedance.android.xr.business.effect.panel.view.GamePanelStyle.COMBINED_PANEL
            int r0 = r0.getValue()
            if (r1 != r0) goto Lcb
            android.widget.TextView r1 = r7.l2()
            android.view.View r0 = r7.itemView
            android.content.Context r0 = r0.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            android.content.res.Resources r0 = r0.getResources()
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r0, r5)
            r1.setTextColor(r0)
            android.widget.TextView r0 = r7.l2()
            r0.setBackgroundResource(r2)
            return
        Lcb:
            android.widget.TextView r1 = r7.l2()
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r6)
            r1.setTextColor(r0)
            android.widget.TextView r0 = r7.l2()
            r0.setBackgroundResource(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1812780xAH.k2():void");
    }

    public final boolean m2() {
        int size;
        String name;
        XrGameExtra xrGameExtraLIZ;
        Effect effect;
        List<ServerRoomParticipant> listLJIILLIIL;
        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap = C1817110xHG.LIZ;
        XrRoomInfo xrRoomInfoLIZJ = C1817110xHG.LIZJ(this.b);
        boolean z = true;
        if (xrRoomInfoLIZJ != null && (listLJIILLIIL = xrRoomInfoLIZJ.LJIILLIIL(Long.valueOf(XrUserManager.LIZJ()))) != null) {
            ArrayList arrayList = new ArrayList();
            for (ServerRoomParticipant serverRoomParticipant : listLJIILLIIL) {
                ServerRoomParticipant serverRoomParticipant2 = serverRoomParticipant;
                Integer userStatus = serverRoomParticipant2.getUserStatus();
                int value = VoipStatus.ONTHECALL.getValue();
                if (userStatus == null || userStatus.intValue() != value) {
                    Integer userStatus2 = serverRoomParticipant2.getUserStatus();
                    int value2 = VoipStatus.ACCEPTED.getValue();
                    if (userStatus2 == null || userStatus2.intValue() != value2) {
                    }
                }
                arrayList.add(serverRoomParticipant);
            }
            size = arrayList.size();
        } else {
            size = 0;
        }
        int i = size + 1;
        synchronized (this) {
            C1813080xAl c1813080xAl = this.i;
            name = null;
            if (c1813080xAl != null) {
                Intrinsics.checkNotNull(c1813080xAl);
                xrGameExtraLIZ = C1812790xAI.LIZ(c1813080xAl.LIZ);
            } else {
                xrGameExtraLIZ = null;
            }
        }
        if (xrGameExtraLIZ != null && xrGameExtraLIZ.isAvilable() && i < xrGameExtraLIZ.getMin_count()) {
            z = false;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isParticipantEnough, currentItem!!.effect = ");
        C1813080xAl c1813080xAl2 = this.i;
        if (c1813080xAl2 != null && (effect = c1813080xAl2.LIZ) != null) {
            name = effect.getName();
        }
        sb.append(name);
        sb.append(", isEnough = ");
        sb.append(z);
        sb.append(", currentGameExtra = ");
        sb.append(xrGameExtraLIZ);
        xrRtcLogger.LJI("csj_debug_11", StringBuilderCache.release(sb));
        return z;
    }

    @Override // X.AbstractC1816750xGg
    public final void i2(int i, List list) {
        C1813080xAl c1813080xAl;
        boolean z;
        String strRelease;
        if (list != null) {
            c1813080xAl = (C1813080xAl) ((ArrayList) list).get(i);
        } else {
            c1813080xAl = null;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindData, effectGameItem = ");
        if (c1813080xAl == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        xrRtcLogger.LJI("csj_debug_11", StringBuilderCache.release(sb));
        if (c1813080xAl != null) {
            ((TextView) this.d.getValue()).setText(c1813080xAl.LIZ.getName());
            TextView textView = (TextView) this.e.getValue();
            Effect effect = c1813080xAl.LIZ;
            Intrinsics.checkNotNullParameter(effect, "effect");
            XrGameExtra xrGameExtraLIZ = C1812790xAI.LIZ(effect);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getCountDes, gameExtra = ");
            sb2.append(xrGameExtraLIZ);
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrGameExtraUtils", StringBuilderCache.release(sb2), 1);
            if (xrGameExtraLIZ.isAvilable()) {
                if (xrGameExtraLIZ.getMax_count() == xrGameExtraLIZ.getMin_count()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(xrGameExtraLIZ.getMin_count());
                    sb3.append(" 人互动");
                    strRelease = StringBuilderCache.release(sb3);
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(xrGameExtraLIZ.getMin_count());
                    sb4.append('-');
                    sb4.append(xrGameExtraLIZ.getMax_count());
                    sb4.append(" 人互动");
                    strRelease = StringBuilderCache.release(sb4);
                }
            } else {
                strRelease = "";
            }
            textView.setText(strRelease);
            List<String> urlList = c1813080xAl.LIZ.getIconUrl().getUrlList();
            if (!urlList.isEmpty()) {
                ((SimpleDraweeView) this.f.getValue()).setImageURI(urlList.get(0));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(l2(), new ACListenerS48S0200000_36(c1813080xAl, this, 0));
            this.i = c1813080xAl;
            k2();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0xAF] */
    public C1812780xAH(ViewGroup parent, C1812540x9t callback, String roomId, int i) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (i == GamePanelStyle.COMBINED_PANEL.getValue()) {
            i2 = R.layout.__res_0x7f0d4545;
        } else {
            i2 = R.layout.__res_0x7f0d4544;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i2, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.a = callback;
        this.b = roomId;
        this.c = i;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 50));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 48));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 49));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 51));
        this.h = new InterfaceC1816770xGi() { // from class: X.0xAF
            @Override // X.InterfaceC1816770xGi
            public final void LJI(boolean z) {
            }

            @Override // X.InterfaceC1816770xGi
            public final void LJII(long j, String str, boolean z) {
            }

            @Override // X.InterfaceC1816770xGi
            public final void LJIIIZ(BizInfo bizInfo) {
            }

            @Override // X.InterfaceC1816770xGi
            public final void LIZJ(String str, long j, CameraState status) {
                Intrinsics.checkNotNullParameter(status, "status");
            }

            @Override // X.InterfaceC1816770xGi
            public final void LIZLLL(String str, long j, RecordState status) {
                Intrinsics.checkNotNullParameter(status, "status");
            }

            @Override // X.InterfaceC1816770xGi
            public final void LJIILJJIL(String str, UpdateAction updateAction, long j, int i3, Integer num) {
                Intrinsics.checkNotNullParameter(updateAction, "updateAction");
                int i4 = C1812750xAE.LIZ[updateAction.ordinal()];
                if (i4 != 1 && i4 != 2 && i4 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                this.a.k2();
            }
        };
    }
}
