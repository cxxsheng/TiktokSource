package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.06pQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1768106pQ extends C1627510sLS {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f1224m;
    public long b;
    public long c;
    public String d;
    public boolean e;
    public boolean f;
    public final C951570alE g;
    public final C951570alE h;
    public final C951570alE i;
    public final C951570alE j;
    public final C951570alE k;
    public final C951570alE l;

    public final InterfaceC1162204Zt<C1715306gu> Zk1() {
        return (InterfaceC1162204Zt) this.j.LIZ(this, f1224m[3]);
    }

    public final InterfaceC1162204Zt<Long> al1() {
        return (InterfaceC1162204Zt) this.g.LIZ(this, f1224m[0]);
    }

    public final InterfaceC1162204Zt<Boolean> cl1() {
        return (InterfaceC1162204Zt) this.k.LIZ(this, f1224m[4]);
    }

    public final InterfaceC1162204Zt<Boolean> dl1() {
        return (InterfaceC1162204Zt) this.l.LIZ(this, f1224m[5]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1768106pQ.class, "currentTime", "getCurrentTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1768106pQ.class, "totalTime", "getTotalTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1768106pQ.class, "currentDisplayTime", "getCurrentDisplayTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C1768106pQ.class, "atLatest", "getAtLatest()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C1768106pQ.class, "isCastPlaying", "isCastPlaying()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C1768106pQ.class, "isSupportStreamTimeShift", "isSupportStreamTimeShift()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        f1224m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public C1768106pQ() {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "CastStreamTimeShiftContext_<init>_handler");
        this.d = "";
        this.f = true;
        this.g = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.h = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.i = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.j = C1606420rnR.LIZ(this, new C1715306gu(true, false), AFLambdaS390S0000000_32.get$arr$(332));
        Boolean bool = Boolean.FALSE;
        this.k = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.l = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bl1(com.bytedance.ies.sdk.widgets.DataCenter r10) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1768106pQ.bl1(com.bytedance.ies.sdk.widgets.DataCenter):void");
    }
}
