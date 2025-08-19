package com.bytedance.android.livesdk.interactivity.medialink.contract;

import X.C1606420rnR;
import X.C1606450rnU;
import X.C1627510sLS;
import X.C17IF;
import X.C20893716ii;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo;
import com.bytedance.live.datacontext.ConstantKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.MapKt;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class MediaMultiAnchorLinkContext extends C1627510sLS {
    public static final C20893716ii o;
    public static final /* synthetic */ KProperty<Object>[] p;
    public final C951570alE b = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE c = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE d = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE e = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE f = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE g = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE h = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE i = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE j = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE k = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE l = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f6631m = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE n;

    public final InterfaceC1162204Zt<C17IF> dY0() {
        return (InterfaceC1162204Zt) this.n.LIZ(this, p[13]);
    }

    public final InterfaceC1162204Zt<Long> getChannelId() {
        return (InterfaceC1162204Zt) this.g.LIZ(this, p[5]);
    }

    public final InterfaceC1162704Zy<MultiChannelInfo> getMultiChannelInfo() {
        return (InterfaceC1162704Zy) this.l.LIZ(this, p[10]);
    }

    public MediaMultiAnchorLinkContext() {
        C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(277));
        this.n = C1606420rnR.LIZ(this, new C17IF() { // from class: X.17IK
        }, AFLambdaS390S0000000_32.get$arr$(332));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MediaMultiAnchorLinkContext.class, "service", "getService()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MediaMultiAnchorLinkContext.class, "commonService", "getCommonService()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(MediaMultiAnchorLinkContext.class, "enlargeService", "getEnlargeService()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(MediaMultiAnchorLinkContext.class, "layoutService", "getLayoutService()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(MediaMultiAnchorLinkContext.class, "windowCount", "getWindowCount()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(MediaMultiAnchorLinkContext.class, "channelId", "getChannelId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(MediaMultiAnchorLinkContext.class, "linkerId", "getLinkerId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(MediaMultiAnchorLinkContext.class, "inviteeList", "getInviteeList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(MediaMultiAnchorLinkContext.class, "connectionContext", "getConnectionContext()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(MediaMultiAnchorLinkContext.class, "rtcInfo", "getRtcInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(MediaMultiAnchorLinkContext.class, "multiChannelInfo", "getMultiChannelInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(MediaMultiAnchorLinkContext.class, "inviteType", "getInviteType()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(MediaMultiAnchorLinkContext.class, "anchorLeave", "getAnchorLeave()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(MediaMultiAnchorLinkContext.class, "unloadSource", "getUnloadSource()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl14);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14};
        o = new C20893716ii();
    }

    public final void Zk1(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setChannelId ");
        sb.append(getChannelId().getValue().longValue());
        sb.append("->");
        sb.append(j);
        ALogger.e("ttlive_anchor_link", StringBuilderCache.release(sb));
        getChannelId().setValue(Long.valueOf(j));
    }

    public final void al1(MultiChannelInfo multiChannelInfo, boolean z) {
        Map<Long, String> mutableMap;
        Map<Long, String> channelMap;
        MultiChannelInfo value;
        if (multiChannelInfo != null) {
            if (getMultiChannelInfo().getValue() == null) {
                getMultiChannelInfo().setValue(multiChannelInfo);
                return;
            }
            if (z && (value = getMultiChannelInfo().getValue()) != null) {
                value.setChannelMap(MapKt.kmpMapOf(new Pair[0]));
            }
            MultiChannelInfo value2 = getMultiChannelInfo().getValue();
            if (value2 == null) {
                return;
            }
            MultiChannelInfo value3 = getMultiChannelInfo().getValue();
            if (value3 != null && (channelMap = value3.getChannelMap()) != null && (mutableMap = MapsKt__MapsKt.toMutableMap(channelMap)) != null) {
                Map<Long, String> channelMap2 = multiChannelInfo.getChannelMap();
                if (channelMap2 == null) {
                    channelMap2 = MapsKt__MapsKt.emptyMap();
                }
                mutableMap.putAll(channelMap2);
            } else {
                mutableMap = null;
            }
            value2.setChannelMap(mutableMap);
            return;
        }
        getMultiChannelInfo().setValue(multiChannelInfo);
    }
}
