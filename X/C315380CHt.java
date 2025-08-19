package X;

import com.bytedance.android.live.liveinteract.plantform.linksecurity.rts.model.LinkmicRtsKickOutContent;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.rts.model.LinkmicRtsUpdateLinkStatusContent;
import com.bytedance.android.livesdk.multilink.base.model.ILinkmicRtsUpdateLinkStatusContentKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0CHt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C315380CHt extends C1627510sLS implements C0CI1 {
    public static final C315370CHs h;
    public static final /* synthetic */ KProperty<Object>[] i;
    public final C951570alE b = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final Map<String, C315390CHu> c = new LinkedHashMap();
    public final C951570alE d = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE e = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE f = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE g = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C315380CHt.class, "linkTypeEvent", "getLinkTypeEvent()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C315380CHt.class, "silenceEvent", "getSilenceEvent()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C315380CHt.class, "kickOutEvent", "getKickOutEvent()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C315380CHt.class, "aedStateEvent", "getAedStateEvent()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C315380CHt.class, "roomRtsEvent", "getRoomRtsEvent()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl5);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
        h = new C315370CHs();
    }

    @Override // X.C0CI1
    public final void P61(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ((InterfaceC1162304Zu) this.g.LIZ(this, i[4])).setValue(message);
    }

    @Override // X.C0CI1
    public final void TA(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ((InterfaceC1162304Zu) this.f.LIZ(this, i[3])).setValue(message);
    }

    @Override // X.C0CI1
    public final void pW(LinkmicRtsKickOutContent msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC1162304Zu interfaceC1162304Zu = (InterfaceC1162304Zu) this.e.LIZ(this, i[2]);
        String linkMicIdStr = msg.getLinkMicIdStr();
        if (linkMicIdStr == null) {
            linkMicIdStr = "";
        }
        interfaceC1162304Zu.setValue(new C315400CHv(linkMicIdStr));
    }

    @Override // X.C0CI1
    public final void av0(LinkmicRtsUpdateLinkStatusContent msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        msg.getTargetLinkMicIdStr();
        String targetUid = ILinkmicRtsUpdateLinkStatusContentKt.getTargetUid(msg);
        targetUid.toString();
        String targetLinkMicIdStr = msg.getTargetLinkMicIdStr();
        String str = "";
        if (targetLinkMicIdStr == null) {
            targetLinkMicIdStr = "";
        }
        C0CEV c0cev = new C0CEV(msg.getLinkType(), targetUid, targetLinkMicIdStr, msg.getForceResumeVideoStream());
        C951570alE c951570alE = this.b;
        KProperty<?>[] kPropertyArr = i;
        ((InterfaceC1162304Zu) c951570alE.LIZ(this, kPropertyArr[0])).setValue(c0cev);
        String targetLinkMicIdStr2 = msg.getTargetLinkMicIdStr();
        if (targetLinkMicIdStr2 == null) {
            targetLinkMicIdStr2 = "";
        }
        String targetUid2 = ILinkmicRtsUpdateLinkStatusContentKt.getTargetUid(msg);
        targetUid2.toString();
        String targetLinkMicIdStr3 = msg.getTargetLinkMicIdStr();
        if (targetLinkMicIdStr3 != null) {
            str = targetLinkMicIdStr3;
        }
        C315390CHu c315390CHu = new C315390CHu(msg.getSilenceStatus(), targetUid2, str, msg.getForceResumeAudioStream());
        ((InterfaceC1162304Zu) this.d.LIZ(this, kPropertyArr[1])).setValue(c315390CHu);
        this.c.put(targetLinkMicIdStr2, c315390CHu);
    }
}
