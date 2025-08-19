package X;

import com.bytedance.android.live.profit.privilege.model.danmu.DanmakuTabList;
import com.bytedance.android.live.profit.privilege.model.paygrade.PayGrade;
import com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTouchData;
import com.bytedance.android.live.profit.privilege.model.touch.TouchPositionData;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.17s3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21206417s3 extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final C951570alE b = C1606420rnR.LIZ(this, new DanmakuTabList(new ArrayList(), true, false, -1, 0, ""), AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE c = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE d = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE e = C1606420rnR.LIZ(this, new TouchPositionData(null, true, null), AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE f = C1606420rnR.LIZ(this, new PayGrade(0, 0, 0, 0, null, null, null, null, false, 0, null), AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE g = C1606420rnR.LIZ(this, new GiftPanelTouchData(null), AFLambdaS390S0000000_32.get$arr$(332));

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C21206417s3.class, "danmakuTabList", "getDanmakuTabList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C21206417s3.class, "isInDanmakuMode", "isInDanmakuMode()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C21206417s3.class, "bubbleRefId", "getBubbleRefId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C21206417s3.class, "touchPositionData", "getTouchPositionData()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C21206417s3.class, "payGrade", "getPayGrade()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C21206417s3.class, "giftPanelTouchData", "getGiftPanelTouchData()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }
}
