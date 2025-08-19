package X;

import Y.AObjectS134S0000000_43;
import androidx.lifecycle.LiveData;
import com.bytedance.android.livesdk.link.model.IMultiChannelInfo;
import com.bytedance.android.livesdk.link.model.bridge.IPreRTCLinkUserInfo;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfoKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.16pm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20937516pm extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final InterfaceC1487320ohL b;
    public final InterfaceC20901816k1 c;
    public final C20937316pk d;
    public final C20937716po e;
    public final C951570alE f;
    public final C951570alE g;
    public final C951570alE h;
    public final C951570alE i;
    public final C951570alE j;
    public final C951570alE k;
    public final C951570alE l;

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f4324m;
    public final Map<String, Boolean> n;
    public boolean o;

    public final InterfaceC1162704Zy<Map<String, Boolean>> Zk1() {
        return (InterfaceC1162704Zy) this.k.LIZ(this, p[5]);
    }

    public final InterfaceC1162704Zy<Map<Long, IPreRTCLinkUserInfo>> al1() {
        return (InterfaceC1162704Zy) this.f.LIZ(this, p[0]);
    }

    public final InterfaceC1162704Zy<C785470Uko> bl1() {
        return (InterfaceC1162704Zy) this.f4324m.LIZ(this, p[7]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C20937516pm.class, "preRtcInfoMap", "getPreRtcInfoMap()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C20937516pm.class, "multiLinkLoadEvent", "getMultiLinkLoadEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C20937516pm.class, "onStartRtcEvent", "getOnStartRtcEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C20937516pm.class, "onRtcUserJoinEvent", "getOnRtcUserJoinEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C20937516pm.class, "onNewFrameRenderEvent", "getOnNewFrameRenderEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C20937516pm.class, "frameRenderState", "getFrameRenderState()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C20937516pm.class, "onRenderedFrameInvalidEvent", "getOnRenderedFrameInvalidEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(C20937516pm.class, "rtcForwardData", "getRtcForwardData()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl8);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    public final void cl1(String linkmicId, AbstractC20938816pz renderView) {
        Object obj;
        Intrinsics.checkNotNullParameter(linkmicId, "linkmicId");
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        C20937716po c20937716po = this.e;
        c20937716po.getClass();
        AbstractC20938816pz abstractC20938816pz = c20937716po.LIZJ.get(linkmicId);
        if (abstractC20938816pz != null) {
            obj = abstractC20938816pz.LIZ;
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, renderView.LIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFirstFrame same content ");
            sb.append(linkmicId);
            sb.append(' ');
            sb.append(renderView);
            C21223317um.LIZJ(4, "ttlive_anchor_connect_frame", StringBuilderCache.release(sb), null);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onFirstVideoFrame ");
        sb2.append(linkmicId);
        sb2.append(' ');
        sb2.append(renderView);
        C21223317um.LJ("ttlive_anchor_connect_frame", StringBuilderCache.release(sb2), null);
        c20937716po.LIZJ.put(linkmicId, renderView);
        if (renderView.LIZIZ) {
            c20937716po.LIZ().LIZ(TuplesKt.to(linkmicId, renderView));
        }
        c20937716po.LIZLLL();
    }

    public final void dl1(String linkmicId, AbstractC20938816pz renderView) {
        Object obj;
        Intrinsics.checkNotNullParameter(linkmicId, "linkmicId");
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        C20937716po c20937716po = this.e;
        c20937716po.getClass();
        AbstractC20938816pz abstractC20938816pz = c20937716po.LIZJ.get(linkmicId);
        if (abstractC20938816pz != null) {
            obj = abstractC20938816pz.LIZ;
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, renderView.LIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFirstFrameRender same content ");
            sb.append(linkmicId);
            sb.append(' ');
            sb.append(renderView);
            C21223317um.LIZJ(4, "ttlive_anchor_connect_frame", StringBuilderCache.release(sb), null);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onFirstVideoFrameRender ");
        sb2.append(linkmicId);
        sb2.append(' ');
        sb2.append(renderView);
        C21223317um.LJ("ttlive_anchor_connect_frame", StringBuilderCache.release(sb2), null);
        c20937716po.LIZJ.put(linkmicId, renderView);
        if (renderView.LIZIZ) {
            c20937716po.LIZ().LIZ(TuplesKt.to(linkmicId, renderView));
        }
        c20937716po.LIZLLL();
    }

    public C20937516pm(InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC20901816k1 interfaceC20901816k1) {
        C20937316pk c20937316pk = new C20937316pk(interfaceC20901816k1, interfaceC1487320ohL);
        C20937716po c20937716po = new C20937716po(interfaceC20901816k1);
        this.b = interfaceC1487320ohL;
        this.c = interfaceC20901816k1;
        this.d = c20937316pk;
        this.e = c20937716po;
        this.f = C1606420rnR.LIZIZ(this, new AObjectS134S0000000_43(299));
        this.g = C1606450rnU.LIZ(this, new AObjectS134S0000000_43(301));
        this.h = C1606450rnU.LIZ(this, new AObjectS134S0000000_43(302));
        this.i = C1606450rnU.LIZ(this, new AObjectS134S0000000_43(291));
        this.j = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.k = C1606420rnR.LIZIZ(this, new AObjectS134S0000000_43(292));
        this.l = C1606450rnU.LIZ(this, new AObjectS134S0000000_43(293));
        this.f4324m = C1606420rnR.LIZIZ(this, new AObjectS134S0000000_43(294));
        this.n = new LinkedHashMap();
        c20937316pk.LIZJ = this;
        c20937716po.LIZIZ = this;
    }

    public final void el1(IPreRtcInfo iPreRtcInfo, IMultiChannelInfo iMultiChannelInfo, String source) {
        String strSimpleString;
        String strLIZ;
        AbstractC20956016sl value;
        long version;
        String strSimpleString2;
        InterfaceC20938316pu interfaceC20938316puLLILIL;
        LiveData<AbstractC20956016sl> liveDataCg;
        Intrinsics.checkNotNullParameter(source, "source");
        C20937316pk c20937316pk = this.d;
        c20937316pk.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryUpdatePushRtcStreamInfo source=");
        sb.append(source);
        sb.append(' ');
        C20937516pm c20937516pm = null;
        if (iPreRtcInfo != null) {
            strSimpleString = IPreRtcInfoKt.simpleString(iPreRtcInfo);
        } else {
            strSimpleString = null;
        }
        sb.append(strSimpleString);
        sb.append(' ');
        if (iMultiChannelInfo != null) {
            strLIZ = C263050ACm.LIZ(iMultiChannelInfo);
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        sb.append(' ');
        InterfaceC20901816k1 interfaceC20901816k1 = c20937316pk.LIZIZ;
        if (interfaceC20901816k1 != null && (interfaceC20938316puLLILIL = interfaceC20901816k1.LLILIL()) != null && (liveDataCg = interfaceC20938316puLLILIL.Cg()) != null) {
            value = liveDataCg.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        C21223317um.LIZ("ttlive_anchor_connect_forward", StringBuilderCache.release(sb));
        if (iPreRtcInfo != null && iMultiChannelInfo != null) {
            if (!Intrinsics.areEqual(source, "linkSwitchChannel")) {
                IPreRtcInfo iPreRtcInfo2 = c20937316pk.LIZLLL;
                long version2 = -1;
                if (iPreRtcInfo2 != null) {
                    version = iPreRtcInfo2.getVersion();
                } else {
                    version = -1;
                }
                if (version == iPreRtcInfo.getVersion()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("preRtcInfo same version source=");
                    sb2.append(source);
                    C21223317um.LJ("ttlive_anchor_connect_forward", StringBuilderCache.release(sb2), null);
                    return;
                }
                IPreRtcInfo iPreRtcInfo3 = c20937316pk.LIZLLL;
                if (iPreRtcInfo3 != null) {
                    version2 = iPreRtcInfo3.getVersion();
                }
                if (version2 > iPreRtcInfo.getVersion()) {
                    InterfaceC20901816k1 interfaceC20901816k12 = c20937316pk.LIZIZ;
                    if (interfaceC20901816k12 == null || interfaceC20901816k12.J() == null) {
                        return;
                    }
                    IPreRtcInfo iPreRtcInfo4 = c20937316pk.LIZLLL;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("preRtcInfo version rollback source=");
                    sb3.append(source);
                    sb3.append(" current=");
                    if (iPreRtcInfo4 != null) {
                        strSimpleString2 = IPreRtcInfoKt.simpleString(iPreRtcInfo4);
                    } else {
                        strSimpleString2 = null;
                    }
                    sb3.append(strSimpleString2);
                    sb3.append(" new=");
                    sb3.append(IPreRtcInfoKt.simpleString(iPreRtcInfo));
                    C21223317um.LIZJ(4, "ttlive_anchor_connect", StringBuilderCache.release(sb3), null);
                    return;
                }
            }
            c20937316pk.LIZIZ(iPreRtcInfo);
            c20937316pk.LJ = iMultiChannelInfo;
            if (!iMultiChannelInfo.getUseMultiChannel()) {
                return;
            }
            IMultiChannelInfo iMultiChannelInfo2 = c20937316pk.LJ;
            IPreRtcInfo iPreRtcInfo5 = c20937316pk.LIZLLL;
            if (iMultiChannelInfo2 == null || iPreRtcInfo5 == null) {
                return;
            }
            C20937516pm c20937516pm2 = c20937316pk.LIZJ;
            if (c20937516pm2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rtcConnectModel");
            } else {
                c20937516pm = c20937516pm2;
            }
            c20937316pk.LIZ(iMultiChannelInfo2, iPreRtcInfo5, source, c20937516pm.n);
        }
    }
}
