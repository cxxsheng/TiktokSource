package X;

import com.bytedance.android.live.broadcast.model.StartLiveStyle;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0B9S, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B9S extends PreviewDataContext {
    public static final /* synthetic */ KProperty<Object>[] e;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0B9S.class, "currentStartLiveStyle", "getCurrentStartLiveStyle()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    public C0B9S() {
        C1606420rnR.LIZ(this, StartLiveStyle.CLASSICAL, AFLambdaS390S0000000_32.get$arr$(332));
    }
}
