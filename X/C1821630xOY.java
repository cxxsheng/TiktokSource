package X;

import Y.AUListenerS220S0100000_36;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Message;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.floatwindow.RoundKornerFrameLayout;
import com.bytedance.android.xr.business.manager.xr.RoomInfoUtils;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.business.IAvCallViewController$AvCallPreviewStyle;
import com.bytedance.android.xr.xrsdk_api.model.CallerState;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xOY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1821630xOY implements InterfaceC1821500xOL {
    public static final C1816020xFV h = new Object() { // from class: X.0xFV
    };
    public static final int i = C1814130xCS.LIZ(12).intValue();
    public static final int j = C1814130xCS.LIZ(32).intValue();
    public final FrameLayout a;
    public final List<C1821510xOM> b;
    public final InterfaceC1822240xPX c;
    public final XrRoomInfo d;
    public C1821510xOM e;
    public volatile boolean f;
    public HandlerC791140Utx g;

    @Override // X.InterfaceC1821500xOL
    public final void LJFF(C1821660xOb c1821660xOb) {
    }

    @Override // X.InterfaceC1821500xOL
    public final IAvCallViewController$AvCallPreviewStyle LJI() {
        return null;
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJIIIIZZ(ViewOnClickListenerC1812500x9p viewOnClickListenerC1812500x9p) {
    }

    public final void LJIIJJI(int i2) {
        Long lValueOf;
        C1821510xOM c1821510xOM = this.e;
        if (c1821510xOM != null) {
            lValueOf = Long.valueOf(c1821510xOM.LIZ);
        } else {
            lValueOf = null;
        }
        C1821620xOX c1821620xOXLJIILIIL = LJIILIIL(lValueOf);
        if (i2 <= 2) {
            if (c1821620xOXLJIILIIL != null) {
                c1821620xOXLJIILIIL.setCornerRadius(i);
            }
        } else {
            if (c1821620xOXLJIILIIL == null) {
                return;
            }
            c1821620xOXLJIILIIL.setCornerRadius(j);
        }
    }

    public final C1821620xOX LJIILIIL(Long l) {
        Long lValueOf;
        if (l != null) {
            l.longValue();
            int childCount = this.a.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = this.a.getChildAt(i2);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                if (childAt instanceof C1821620xOX) {
                    C1821620xOX c1821620xOX = (C1821620xOX) childAt;
                    C1821510xOM currentModel = c1821620xOX.getCurrentModel();
                    if (currentModel != null) {
                        lValueOf = Long.valueOf(currentModel.LIZ);
                    } else {
                        lValueOf = null;
                    }
                    if (Intrinsics.areEqual(lValueOf, l)) {
                        return c1821620xOX;
                    }
                }
            }
        }
        return null;
    }

    public static void LJIILL(C1821630xOY c1821630xOY) {
        c1821630xOY.getClass();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshContainer memberList = ");
        sb.append(c1821630xOY.b.size());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrVoipFloatWindowDelegate", StringBuilderCache.release(sb), 1);
        List<C1821510xOM> list = c1821630xOY.b;
        int childCount = c1821630xOY.a.getChildCount();
        int i2 = -1;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = c1821630xOY.a.getChildAt(i3);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            if (childAt instanceof C1821620xOX) {
                i2++;
                if (i2 < list.size()) {
                    C1821510xOM c1821510xOM = list.get(i2);
                    MemberInfoDisplayView memberInfoDisplayView = (MemberInfoDisplayView) childAt;
                    if (!Intrinsics.areEqual(c1821510xOM, memberInfoDisplayView.getCurrentModel())) {
                        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("addViewToContainer, callerModel.uid=");
                        sb2.append(c1821510xOM.LIZ);
                        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_preview] XrVoipFloatWindowDelegate", StringBuilderCache.release(sb2), 1);
                        memberInfoDisplayView.LJI(c1821510xOM);
                    }
                } else {
                    MemberInfoDisplayView memberInfoDisplayView2 = (MemberInfoDisplayView) childAt;
                    memberInfoDisplayView2.setCurrentModel(null);
                    memberInfoDisplayView2.setVisibility(8);
                }
            }
        }
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJIIJ(boolean z) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTextureViewSiz   ");
        sb.append(z);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrVoipFloatWindowDelegate", StringBuilderCache.release(sb), 1);
        int childCount = this.a.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.a.getChildAt(i2);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            if (childAt instanceof C1821620xOX) {
                C1821620xOX c1821620xOX = (C1821620xOX) childAt;
                c1821620xOX.setTextureViewSize(z);
                if (z) {
                    XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("setVoipCallFloatWindowShareBtnVisibility changeTextureViewCornerRadius ");
                    sb2.append(false);
                    C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_preview] XrFloat", StringBuilderCache.release(sb2), 1);
                    RoundKornerFrameLayout roundKornerFrameLayout = (RoundKornerFrameLayout) c1821620xOX.LJIIIIZZ(R.id._0fa_res_0x7f0aac3a);
                    h.getClass();
                    roundKornerFrameLayout.setCornerRadius(i);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(boolean r9) {
        /*
            r8 = this;
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r8.d
            r5 = 0
            if (r0 == 0) goto L92
            int r0 = r0.LJIILJJIL()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
        Ld:
            r4 = 1
            r3 = 0
            if (r6 == 0) goto L6f
            int r0 = r6.intValue()
            if (r0 == 0) goto L90
            int r0 = r6.intValue()
            if (r0 != r4) goto L57
            long r0 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
        L25:
            com.bytedance.android.xr.log.XrRtcLogger r2 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "changeShowMemberViewByNumberChange, memberCount="
            r1.<init>(r0)
            r1.append(r6)
            java.lang.String r0 = ", isCurrentShowRemoved="
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = ", showUid="
            r1.append(r0)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "[xr_preview] XrVoipFloatWindowDelegate"
            X.C1822560xQ3.LIZLLL(r2, r5, r0, r1, r4)
            if (r7 == 0) goto L56
            r7.longValue()
            long r0 = r7.longValue()
            r8.LJII(r0, r3)
        L56:
            return
        L57:
            int r1 = r6.intValue()
            r0 = 2
            if (r1 != r0) goto L6f
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r8.d
            if (r0 == 0) goto L90
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r2 = r0.LIZJ
            if (r2 == 0) goto L90
            long r0 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            java.lang.Long r7 = r2.getOtherImUid(r0)
            goto L25
        L6f:
            if (r9 == 0) goto L90
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r8.d
            if (r0 == 0) goto L90
            com.bytedance.android.xr.chatroom.data.server.ServerRoom r0 = r0.LIZJ
            if (r0 == 0) goto L90
            java.util.List r0 = r0.getParticipantList()
            if (r0 == 0) goto L90
            java.lang.Object r0 = r0.get(r3)
            com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant r0 = (com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant) r0
            if (r0 == 0) goto L90
            long r0 = r0.getUserImUid()
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
            goto L25
        L90:
            r7 = r5
            goto L25
        L92:
            r6 = r5
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1821630xOY.LIZLLL(boolean):void");
    }

    @Override // X.InterfaceC1821500xOL
    public final void LIZ(long j2, CameraState status) {
        Intrinsics.checkNotNullParameter(status, "status");
        C1821620xOX c1821620xOXLJIILIIL = LJIILIIL(Long.valueOf(j2));
        Object obj = null;
        if (c1821620xOXLJIILIIL != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onParticipantCameraStateChanged, newstatus = ");
            sb.append(status);
            sb.append(", oldStatus = ");
            C1821510xOM currentModel = c1821620xOXLJIILIIL.getCurrentModel();
            if (currentModel != null) {
                obj = currentModel.LJFF;
            }
            sb.append(obj);
            StringBuilderCache.release(sb);
            C1821510xOM currentModel2 = c1821620xOXLJIILIIL.getCurrentModel();
            if (currentModel2 != null && currentModel2.LJFF != status) {
                currentModel2.LJFF = status;
                c1821620xOXLJIILIIL.LJIIIZ();
                c1821620xOXLJIILIIL.LJIILIIL();
                return;
            }
            return;
        }
        Iterator<T> it = this.b.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((C1821510xOM) next).LIZ == j2) {
                obj = next;
                break;
            }
        }
        C1821510xOM c1821510xOM = (C1821510xOM) obj;
        if (c1821510xOM == null) {
            return;
        }
        c1821510xOM.LJFF = status;
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJIIIZ(List<C1821510xOM> memberList, Function0<Unit> initEnd) {
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        Intrinsics.checkNotNullParameter(initEnd, "initEnd");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initDisplayLayout, width = ");
        sb.append(this.a.getWidth());
        sb.append(", height = ");
        sb.append(this.a.getHeight());
        sb.append(", memberList: ");
        sb.append(memberList.size());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrVoipFloatWindowDelegate", StringBuilderCache.release(sb), 1);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("layoutDisplayContainer, start, memberList.size = ");
        sb2.append(memberList.size());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrVoipFloatWindowDelegate", StringBuilderCache.release(sb2), 1);
        LIZLLL(false);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrVoipFloatWindowDelegate", "layoutDisplayContainer, end", 1);
        initEnd.invoke();
        TransmitHandler transmitHandler = new TransmitHandler(this) { // from class: X.0Utx
            public final WeakReference<C1821630xOY> r;

            {
                Intrinsics.checkNotNullParameter(this, "absorbWindowDelegate");
                this.r = new WeakReference<>(this);
            }

            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                C1821630xOY c1821630xOY;
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    WeakReference<C1821630xOY> weakReference = this.r;
                    if (weakReference != null && (c1821630xOY = weakReference.get()) != null && msg.what == 2002) {
                        c1821630xOY.f = true;
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "XrVoipFloatWindowDelegate_initDisplayLayout_avatarChangeHandler");
        HandlerC791140Utx handlerC791140Utx = (HandlerC791140Utx) transmitHandler;
        this.g = handlerC791140Utx;
        if (handlerC791140Utx != null) {
            handlerC791140Utx.sendEmptyMessageDelayed(2002, 1000L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC1821500xOL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(int r12, long r13) {
        /*
            r11 = this;
            java.lang.Long r0 = java.lang.Long.valueOf(r13)
            X.0xOX r6 = r11.LJIILIIL(r0)
            r5 = 0
            r4 = 1
            r7 = 30
            r3 = 0
            if (r6 == 0) goto L59
            X.0xOM r0 = r6.getCurrentModel()
            if (r0 == 0) goto L59
            r2 = 2131383372(0x7f0a544c, float:1.8387116E38)
            if (r12 <= r7) goto L46
            X.0xOM r0 = r6.getCurrentModel()
            if (r0 == 0) goto Lbd
            com.bytedance.android.xr.xrsdk_api.model.CameraState r1 = r0.LJFF
        L22:
            com.bytedance.android.xr.xrsdk_api.model.CameraState r0 = com.bytedance.android.xr.xrsdk_api.model.CameraState.OPEN
            if (r1 == r0) goto L46
            X.0xOM r0 = r6.getCurrentModel()
            if (r0 == 0) goto L98
            long r0 = r0.LIZ
            long r9 = com.bytedance.android.xr.business.user.XrUserManager.LIZJ()
            int r8 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r8 != 0) goto L98
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r6.f3766t
            if (r0 == 0) goto L98
            com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager r0 = r0.LJIIIZ()
            if (r0 == 0) goto L98
            boolean r0 = r0.LJ()
            if (r0 != 0) goto L98
        L46:
            android.view.View r1 = r6.LJIIIIZZ(r2)
            r0 = 0
            r1.setAlpha(r0)
            android.view.View r1 = r6.LJIIIIZZ(r2)
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            r0 = 8
            r1.setVisibility(r0)
        L59:
            if (r12 <= r7) goto L97
        L5b:
            java.lang.Long r2 = java.lang.Long.valueOf(r13)
            if (r2 == 0) goto L97
            boolean r0 = r11.f
            if (r0 == 0) goto L97
            r11.f = r5
            com.bytedance.android.xr.group.room.XrRoomInfo r0 = r11.d
            if (r0 == 0) goto L85
            int r1 = r0.LJIILJJIL()
            r0 = 2
            if (r1 <= r0) goto L85
            X.0xOM r0 = r11.e
            if (r0 == 0) goto L7c
            long r0 = r0.LIZ
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
        L7c:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r0 != 0) goto L85
            r11.LJII(r13, r4)
        L85:
            X.0Utx r0 = r11.g
            r3 = 2002(0x7d2, float:2.805E-42)
            if (r0 == 0) goto L8e
            com.bytedance.qmi.handler.base.QmiHandler.removeMessages2(r0, r3)
        L8e:
            X.0Utx r2 = r11.g
            if (r2 == 0) goto L97
            r0 = 1000(0x3e8, double:4.94E-321)
            r2.sendEmptyMessageDelayed(r3, r0)
        L97:
            return
        L98:
            X.0xOM r0 = r6.getCurrentModel()
            if (r0 == 0) goto L5b
            int r0 = r12 + (-30)
            float r1 = (float) r0
            r0 = 1132396544(0x437f0000, float:255.0)
            float r1 = r1 / r0
            r0 = 1061997773(0x3f4ccccd, float:0.8)
            float r1 = r1 * r0
            r0 = 1045220557(0x3e4ccccd, float:0.2)
            float r1 = r1 + r0
            android.view.View r0 = r6.LJIIIIZZ(r2)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r0.setVisibility(r5)
            android.view.View r0 = r6.LJIIIIZZ(r2)
            r0.setAlpha(r1)
            goto L5b
        Lbd:
            r1 = r3
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1821630xOY.LIZJ(int, long):void");
    }

    public final void LJII(long j2, boolean z) {
        C1821620xOX c1821620xOX;
        Long lValueOf;
        C1821510xOM currentModel;
        Long lValueOf2;
        boolean z2;
        boolean z3;
        Long lValueOf3;
        CameraState cameraState;
        C1828450xZY c1828450xZY;
        C1821510xOM currentModel2;
        List<C1821510xOM> list = this.b;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = new StringBuilder("changeSubViewVisibility start, step_1, showUid=");
        sb.append(j2);
        sb.append(", memberList: ");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((C1821510xOM) it.next()).LIZ));
        }
        sb.append(arrayList);
        sb.append(", childViewSize=");
        sb.append(this.a.getChildCount());
        sb.append(", showAnim=");
        sb.append(z);
        C1821620xOX c1821620xOX2 = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrVoipFloatWindowDelegate", sb.toString(), 1);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            C1821510xOM c1821510xOM = list.get(i2);
            View childAt = this.a.getChildAt(i2);
            if (childAt instanceof C1821620xOX) {
                c1821620xOX = (C1821620xOX) childAt;
            } else {
                c1821620xOX = c1821620xOX2;
            }
            if (c1821510xOM.LIZ == j2) {
                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("changeSubViewVisibility, show_branch, showUid=");
                sb2.append(j2);
                sb2.append(", index=");
                sb2.append(i2);
                sb2.append(", toShowView=");
                sb2.append(c1821620xOX);
                sb2.append(", current.model=");
                if (c1821620xOX != null && (currentModel2 = c1821620xOX.getCurrentModel()) != null) {
                    lValueOf2 = Long.valueOf(currentModel2.LIZ);
                } else {
                    lValueOf2 = null;
                }
                sb2.append(lValueOf2);
                sb2.append(", toBindModel=");
                sb2.append(c1821510xOM.LIZ);
                sb2.append(", setVisible");
                String strRelease = StringBuilderCache.release(sb2);
                CameraState cameraState2 = null;
                C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_preview] XrVoipFloatWindowDelegate", strRelease, 1);
                if (c1821620xOX != null) {
                    c1821620xOX.LJI(c1821510xOM);
                    this.e = c1821620xOX.getCurrentModel();
                    LJIIJJI(this.b.size());
                    C1821510xOM c1821510xOM2 = this.e;
                    if (c1821510xOM2 != null) {
                        cameraState2 = c1821510xOM2.LJFF;
                    }
                    if (cameraState2 == CameraState.OPEN && c1821510xOM2 != null && c1821510xOM2.LIZJ != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (this.b.size() == 2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    c1821620xOX.LJIIL(z2, z3);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("bindCurrentShowView, uid=");
                    C1821510xOM currentModel3 = c1821620xOX.getCurrentModel();
                    if (currentModel3 != null) {
                        lValueOf3 = Long.valueOf(currentModel3.LIZ);
                    } else {
                        lValueOf3 = null;
                    }
                    sb3.append(lValueOf3);
                    sb3.append(", cameraState=");
                    C1821510xOM c1821510xOM3 = this.e;
                    if (c1821510xOM3 != null) {
                        cameraState = c1821510xOM3.LJFF;
                    } else {
                        cameraState = null;
                    }
                    sb3.append(cameraState);
                    sb3.append(", texture=");
                    C1821510xOM c1821510xOM4 = this.e;
                    if (c1821510xOM4 != null) {
                        c1828450xZY = c1821510xOM4.LIZJ;
                    } else {
                        c1828450xZY = null;
                    }
                    sb3.append(c1828450xZY);
                    sb3.append(", memberList.size = ");
                    sb3.append(this.b.size());
                    C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_preview] XrVoipFloatWindowDelegate", StringBuilderCache.release(sb3), 1);
                    c1821620xOX.setVisibility(0);
                    if (z) {
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                        if (duration != null) {
                            duration.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f));
                        }
                        duration.addUpdateListener(new AUListenerS220S0100000_36(c1821620xOX, 5));
                        duration.start();
                    } else {
                        c1821620xOX.setAlpha(1.0f);
                    }
                }
                c1821620xOX2 = null;
            } else {
                if (c1821620xOX != null) {
                    c1821620xOX.setVisibility(8);
                    ((ImageView) c1821620xOX.LJIIIIZZ(R.id.mg9)).setVisibility(8);
                    c1821620xOX.LJI(c1821510xOM);
                }
                XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("changeSubViewVisibility, step_3, hide_branch, index=");
                sb4.append(i2);
                sb4.append(", childView = ");
                sb4.append(c1821620xOX);
                sb4.append(",currentViewUid=");
                if (c1821620xOX != null && (currentModel = c1821620xOX.getCurrentModel()) != null) {
                    lValueOf = Long.valueOf(currentModel.LIZ);
                } else {
                    lValueOf = null;
                }
                sb4.append(lValueOf);
                sb4.append(", toBindModelUid=");
                sb4.append(c1821510xOM.LIZ);
                sb4.append(", setGone");
                c1821620xOX2 = null;
                C1822560xQ3.LIZLLL(xrRtcLogger3, null, "[xr_preview] XrVoipFloatWindowDelegate", StringBuilderCache.release(sb4), 1);
            }
        }
    }

    @Override // X.InterfaceC1821500xOL
    public final void LIZIZ(Integer num, C1821510xOM callerModel, Function0<Unit> animateDoneCallback) {
        Intrinsics.checkNotNullParameter(callerModel, "callerModel");
        Intrinsics.checkNotNullParameter(animateDoneCallback, "animateDoneCallback");
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        if (width == 0 && height == 0) {
            animateDoneCallback.invoke();
            this.a.invalidate();
        } else {
            LJIILL(this);
            animateDoneCallback.invoke();
        }
        LJIILJJIL(this.b.size() - 1, this.b.size(), false);
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addMember end, callerModel.imUid = ");
        sb.append(callerModel.LIZ);
        sb.append(", current size=");
        sb.append(this.b.size());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrVoipFloatWindowDelegate", StringBuilderCache.release(sb), 1);
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJIIL(long j2, Function1 onRemoveView, Function0 animateDoneCallback) {
        boolean z;
        Intrinsics.checkNotNullParameter(animateDoneCallback, "animateDoneCallback");
        Intrinsics.checkNotNullParameter(onRemoveView, "onRemoveView");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeMember, imuid = ");
        sb.append(j2);
        sb.append(", size = ");
        sb.append(this.b.size());
        sb.append(", isMain=");
        sb.append(XQContext.INSTANCE.isMainThread());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrVoipFloatWindowDelegate", StringBuilderCache.release(sb), 1);
        C1821510xOM c1821510xOM = this.e;
        if (c1821510xOM != null && c1821510xOM.LIZ == j2) {
            z = true;
        } else {
            z = false;
        }
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        if (width == 0 && height == 0) {
            this.a.invalidate();
            animateDoneCallback.invoke();
        } else {
            int size = this.b.size();
            if (z) {
                this.e = null;
            }
            animateDoneCallback.invoke();
            LJIILL(this);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("removeMember, complete, currentShowUser=");
            sb2.append(this.e);
            sb2.append(", memberList.size:");
            sb2.append(size);
            sb2.append("->");
            sb2.append(this.b.size());
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrVoipFloatWindowDelegate", StringBuilderCache.release(sb2), 1);
        }
        LJIILJJIL(this.b.size() + 1, this.b.size(), z);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrVoipFloatWindowDelegate", "removeMember, end, imuid = " + j2 + ", isCurrentShowingUid=" + z + ", current size = " + this.b.size(), 1);
    }

    public final void LJIILJJIL(int i2, int i3, boolean z) {
        CameraState cameraState;
        Long lValueOf;
        Long otherImUid;
        boolean z2;
        ServerRoom serverRoom;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleMemberSizeChange old=");
        sb.append(i2);
        sb.append(", new=");
        sb.append(i3);
        sb.append(", cameraState=");
        C1821510xOM c1821510xOM = this.e;
        Object obj = null;
        if (c1821510xOM != null) {
            cameraState = c1821510xOM.LJFF;
        } else {
            cameraState = null;
        }
        sb.append(cameraState);
        xrRtcLogger.LJI("[xr_preview] XrVoipFloatWindowDelegate", StringBuilderCache.release(sb));
        C1821510xOM c1821510xOM2 = this.e;
        if (c1821510xOM2 != null) {
            lValueOf = Long.valueOf(c1821510xOM2.LIZ);
        } else {
            lValueOf = null;
        }
        C1821620xOX c1821620xOXLJIILIIL = LJIILIIL(lValueOf);
        boolean z3 = false;
        if (i2 == 2) {
            if (i3 == 3) {
                if (c1821510xOM2 != null) {
                    obj = c1821510xOM2.LJFF;
                }
                if (obj == CameraState.OPEN && c1821510xOM2.LIZJ != null) {
                    this.c.LIZJ(false);
                    if (c1821620xOXLJIILIIL != null) {
                        if (this.b.size() == 2) {
                            z3 = true;
                        }
                        c1821620xOXLJIILIIL.LJIIL(true, z3);
                    }
                }
                this.c.LIZIZ(true);
            }
        } else if (i2 == 3 && i3 == 2) {
            Lazy lazy = RoomInfoUtils.LIZ;
            XrRoomInfo xrRoomInfoLIZ = RoomInfoUtils.LIZ();
            if (xrRoomInfoLIZ != null && (serverRoom = xrRoomInfoLIZ.LIZJ) != null) {
                otherImUid = serverRoom.getOtherImUid(XrUserManager.LIZJ());
            } else {
                otherImUid = null;
            }
            Iterator<T> it = this.b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                long j2 = ((C1821510xOM) next).LIZ;
                if (otherImUid != null && j2 == otherImUid.longValue()) {
                    obj = next;
                    break;
                }
            }
            C1821510xOM c1821510xOM3 = (C1821510xOM) obj;
            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleMemberSizeChange, 3->2, counterUid=");
            sb2.append(otherImUid);
            xrRtcLogger2.LJI("[xr_preview] XrVoipFloatWindowDelegate", StringBuilderCache.release(sb2));
            if (c1821510xOM3 != null && c1821510xOM3.LIZLLL == CallerState.ACCEPTED && c1821510xOM3.LJFF == CameraState.OPEN && c1821510xOM3.LIZJ != null) {
                this.c.LIZJ(true);
                if (c1821620xOXLJIILIIL != null) {
                    if (this.b.size() == 2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c1821620xOXLJIILIIL.LJIIL(true, z2);
                }
            }
            this.c.LIZIZ(false);
        }
        LJIIJJI(i3);
        LIZLLL(z);
    }

    public C1821630xOY(Context context, FrameLayout containerView, List memberList, C1821520xON callback, XrRoomInfo xrRoomInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = containerView;
        this.b = memberList;
        this.c = callback;
        this.d = xrRoomInfo;
        this.f = true;
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJ(long j2, CallerState status, C1828450xZY c1828450xZY, boolean z, boolean z2, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(status, "status");
        C1821620xOX c1821620xOXLJIILIIL = LJIILIIL(Long.valueOf(j2));
        Object obj = null;
        if (c1821620xOXLJIILIIL != null) {
            C1821510xOM currentModel = c1821620xOXLJIILIIL.getCurrentModel();
            if (currentModel != null) {
                obj = currentModel.LIZJ;
            }
            boolean z3 = !Intrinsics.areEqual(c1828450xZY, obj);
            C1821510xOM currentModel2 = c1821620xOXLJIILIIL.getCurrentModel();
            if (currentModel2 != null) {
                if (status != currentModel2.LIZLLL || !Intrinsics.areEqual(c1828450xZY, currentModel2.LIZJ)) {
                    if (status.compareTo(currentModel2.LIZLLL) > 0) {
                        currentModel2.LIZLLL = status;
                    }
                    if (c1828450xZY != null) {
                        currentModel2.LIZJ = c1828450xZY;
                    }
                }
                c1821620xOXLJIILIIL.LJIIJ(z3);
            }
        } else {
            Iterator<T> it = this.b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((C1821510xOM) next).LIZ == j2) {
                    obj = next;
                    break;
                }
            }
            C1821510xOM c1821510xOM = (C1821510xOM) obj;
            if (c1821510xOM != null && (status != c1821510xOM.LIZLLL || !Intrinsics.areEqual(c1828450xZY, c1821510xOM.LIZJ))) {
                if (status.compareTo(c1821510xOM.LIZLLL) > 0) {
                    c1821510xOM.LIZLLL = status;
                }
                c1821510xOM.LIZJ = c1828450xZY;
            }
        }
        if (function0 != null) {
            function0.invoke();
        }
    }
}
