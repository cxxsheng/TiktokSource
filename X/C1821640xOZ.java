package X;

import android.content.Context;
import android.os.Message;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.group.commonpreview.MemberInfoDisplayView;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.business.IAvCallViewController$AvCallPreviewStyle;
import com.bytedance.android.xr.xrsdk_api.model.CallerState;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xOZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1821640xOZ implements InterfaceC1821500xOL {
    public final FrameLayout a;
    public final List<C1821510xOM> b;
    public C1821510xOM c;
    public C1821650xOa d;
    public volatile boolean e;
    public HandlerC791110Utu f;

    @Override // X.InterfaceC1821500xOL
    public final void LIZ(long j, CameraState status) {
        Intrinsics.checkNotNullParameter(status, "status");
    }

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

    @Override // X.InterfaceC1821500xOL
    public final void LJIIJ(boolean z) {
    }

    public final C1821650xOa LIZLLL(Long l) {
        Long lValueOf;
        if (l != null) {
            l.longValue();
            int childCount = this.a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.a.getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                if (childAt instanceof C1821650xOa) {
                    C1821650xOa c1821650xOa = (C1821650xOa) childAt;
                    C1821510xOM currentModel = c1821650xOa.getCurrentModel();
                    if (currentModel != null) {
                        lValueOf = Long.valueOf(currentModel.LIZ);
                    } else {
                        lValueOf = null;
                    }
                    if (Intrinsics.areEqual(lValueOf, l)) {
                        return c1821650xOa;
                    }
                }
            }
        }
        return null;
    }

    public static void LJII(C1821640xOZ c1821640xOZ) {
        c1821640xOZ.getClass();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshContainer memberList = ");
        sb.append(c1821640xOZ.b.size());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFeedShareFloatWindowDelegate", StringBuilderCache.release(sb), 1);
        List<C1821510xOM> list = c1821640xOZ.b;
        int childCount = c1821640xOZ.a.getChildCount();
        int i = -1;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = c1821640xOZ.a.getChildAt(i2);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            if (childAt instanceof C1821650xOa) {
                i++;
                if (i < list.size()) {
                    C1821510xOM c1821510xOM = list.get(i);
                    MemberInfoDisplayView memberInfoDisplayView = (MemberInfoDisplayView) childAt;
                    if (!Intrinsics.areEqual(c1821510xOM, memberInfoDisplayView.getCurrentModel())) {
                        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("addViewToContainer, callerModel.uid=");
                        sb2.append(c1821510xOM.LIZ);
                        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_preview] XrFeedShareFloatWindowDelegate", StringBuilderCache.release(sb2), 1);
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
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFeedShareFloatWindowDelegate", StringBuilderCache.release(sb), 1);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("layoutDisplayContainer, start, memberList.size = ");
        sb2.append(memberList.size());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFeedShareFloatWindowDelegate", StringBuilderCache.release(sb2), 1);
        TransmitHandler transmitHandler = new TransmitHandler(this) { // from class: X.0Utu
            public final WeakReference<C1821640xOZ> r;

            {
                Intrinsics.checkNotNullParameter(this, "absorbWindowDelegate");
                this.r = new WeakReference<>(this);
            }

            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                C1821640xOZ c1821640xOZ;
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    WeakReference<C1821640xOZ> weakReference = this.r;
                    if (weakReference != null && (c1821640xOZ = weakReference.get()) != null && msg.what == 2002) {
                        c1821640xOZ.e = true;
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "XrFeedShareFloatWindowDelegate_initDisplayLayout_avatarChangeHandler");
        HandlerC791110Utu handlerC791110Utu = (HandlerC791110Utu) transmitHandler;
        this.f = handlerC791110Utu;
        if (handlerC791110Utu != null) {
            handlerC791110Utu.sendEmptyMessageDelayed(2002, 1000L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    @Override // X.InterfaceC1821500xOL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(int r18, long r19) {
        /*
            Method dump skipped, instructions count: 654
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1821640xOZ.LIZJ(int, long):void");
    }

    public C1821640xOZ(Context context, FrameLayout containerView, List memberList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(memberList, "memberList");
        this.a = containerView;
        this.b = memberList;
        this.e = true;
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
            LJII(this);
            animateDoneCallback.invoke();
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addMember end, callerModel.imUid = ");
        sb.append(callerModel.LIZ);
        sb.append(", current size=");
        sb.append(this.b.size());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFeedShareFloatWindowDelegate", StringBuilderCache.release(sb), 1);
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJIIL(long j, Function1 onRemoveView, Function0 animateDoneCallback) {
        boolean z;
        Intrinsics.checkNotNullParameter(animateDoneCallback, "animateDoneCallback");
        Intrinsics.checkNotNullParameter(onRemoveView, "onRemoveView");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeMember, imuid = ");
        sb.append(j);
        sb.append(", size = ");
        sb.append(this.b.size());
        sb.append(", isMain=");
        sb.append(XQContext.INSTANCE.isMainThread());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFeedShareFloatWindowDelegate", StringBuilderCache.release(sb), 1);
        C1821510xOM c1821510xOM = this.c;
        if (c1821510xOM != null && c1821510xOM.LIZ == j) {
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
                this.c = null;
            }
            animateDoneCallback.invoke();
            LJII(this);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("removeMember, complete, currentShowUser=");
            sb2.append(this.c);
            sb2.append(", memberList.size:");
            sb2.append(size);
            sb2.append("->");
            sb2.append(this.b.size());
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFeedShareFloatWindowDelegate", StringBuilderCache.release(sb2), 1);
        }
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_preview] XrFeedShareFloatWindowDelegate", "removeMember, end, imuid = " + j + ", isCurrentShowingUid=" + z + ", current size = " + this.b.size(), 1);
    }

    @Override // X.InterfaceC1821500xOL
    public final void LJ(long j, CallerState status, C1828450xZY c1828450xZY, boolean z, boolean z2, Function0<Unit> function0) {
        Object next;
        Intrinsics.checkNotNullParameter(status, "status");
        C1821650xOa c1821650xOaLIZLLL = LIZLLL(Long.valueOf(j));
        if (c1821650xOaLIZLLL != null) {
            C1821510xOM currentModel = c1821650xOaLIZLLL.getCurrentModel();
            if (currentModel != null) {
                if (status != currentModel.LIZLLL || !Intrinsics.areEqual(c1828450xZY, currentModel.LIZJ)) {
                    if (status.compareTo(currentModel.LIZLLL) > 0) {
                        currentModel.LIZLLL = status;
                    }
                    if (c1828450xZY != null) {
                        currentModel.LIZJ = c1828450xZY;
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        Iterator<T> it = this.b.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1821510xOM) next).LIZ == j) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1821510xOM c1821510xOM = (C1821510xOM) next;
        if (c1821510xOM == null) {
            return;
        }
        if (status == c1821510xOM.LIZLLL && Intrinsics.areEqual(c1828450xZY, c1821510xOM.LIZJ)) {
            return;
        }
        if (status.compareTo(c1821510xOM.LIZLLL) > 0) {
            c1821510xOM.LIZLLL = status;
        }
        if (c1828450xZY == null) {
            return;
        }
        c1821510xOM.LIZJ = c1828450xZY;
    }
}
