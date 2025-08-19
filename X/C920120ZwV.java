package X;

import android.view.View;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.performance.FeedNoStreamMonitor;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0ZwV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920120ZwV extends VHPreviewContext {
    public static final /* synthetic */ KProperty<Object>[] G2;
    public InterfaceC927440a8J C2;
    public InterfaceC2238708j8<C21629419e5> L1;
    public C1318760kJT T1;
    public WidgetManager V1;
    public View b2;
    public InterfaceC927010a7c g2;
    public VideoViewHolderProducerParams u2;
    public IFeedViewHolder v2;
    public Aweme x2;
    public final FeedNoStreamMonitor P1 = new FeedNoStreamMonitor(this.f7904X);
    public final C951570alE p2 = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE y2 = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));

    public final InterfaceC1616790s4A<C916980ZrR> tl1() {
        return (InterfaceC1616790s4A) this.y2.LIZ(this, G2[1]);
    }

    public final InterfaceC1616790s4A<C776400UQx> ul1() {
        return (InterfaceC1616790s4A) this.p2.LIZ(this, G2[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C920120ZwV.class, "cleanModel", "getCleanModel()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C920120ZwV.class, "adMannorWidgetVisibilityChange", "getAdMannorWidgetVisibilityChange()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        G2 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }
}
