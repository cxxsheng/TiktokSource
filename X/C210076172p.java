package X;

import com.bytedance.android.livesdk.link.model.IMultiPKModeInfo;
import com.bytedance.live.datacontext.ConstantKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.172p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210076172p extends C1627510sLS implements InterfaceC20901516jy {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final C17G4 b;
    public final C951570alE c;
    public final C951570alE d;
    public final C951570alE e;
    public final C951570alE f;
    public final C951570alE g;

    public final InterfaceC1162704Zy<AnonymousClass1730> Zk1() {
        return (InterfaceC1162704Zy) this.f.LIZ(this, h[3]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C210076172p.class, "service", "getService()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C210076172p.class, "linkingInvitePreloadUtils", "getLinkingInvitePreloadUtils()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C210076172p.class, "preloadCompleteEvent", "getPreloadCompleteEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C210076172p.class, "multiPkModeInfo", "getMultiPkModeInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C210076172p.class, "lastMultiPkModeInfo", "getLastMultiPkModeInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl5);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public C210076172p(C17G4 roomContext) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.b = roomContext;
        this.c = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.d = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.e = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.f = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.g = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    }

    public final void al1(IMultiPKModeInfo iMultiPKModeInfo, String str, String source) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateMultiPkModeInfo from ");
        sb.append(source);
        sb.append(": ");
        if (iMultiPKModeInfo != null) {
            strLIZIZ = C210077172q.LIZIZ(iMultiPKModeInfo);
        } else {
            strLIZIZ = null;
        }
        sb.append(strLIZIZ);
        C21223317um.LIZJ(4, "ttlive_anchor_link_multi_pk", StringBuilderCache.release(sb), null);
        if (iMultiPKModeInfo == null) {
            return;
        }
        AnonymousClass1730 anonymousClass1730 = new AnonymousClass1730(iMultiPKModeInfo, str);
        AnonymousClass1730 value = Zk1().getValue();
        if (value == null) {
            Zk1().setValue(anonymousClass1730);
            ((InterfaceC1162304Zu) this.g.LIZ(this, h[4])).setValue(value);
        } else if (iMultiPKModeInfo.getVersion() >= value.LIZ.getVersion()) {
            Zk1().setValue(anonymousClass1730);
            ((InterfaceC1162304Zu) this.g.LIZ(this, h[4])).setValue(value);
        }
    }
}
