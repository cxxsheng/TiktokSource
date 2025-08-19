package X;

import Y.AActionS602S0100000_43;
import Y.AObjectS180S0100000_43;
import androidx.lifecycle.MediatorLiveData;
import com.bytedance.android.livesdk.link.model.IProfitInteractionScoreAnchorInfo;
import com.bytedance.android.livesdk.link.model.IProfitInteractionScoreMessage;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.16fn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20875616fn extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] i;
    public Disposable f;
    public final C951570alE b = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE c = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE d = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE e = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE g = C1606420rnR.LIZ(this, "0", AFLambdaS390S0000000_32.get$arr$(332));
    public final AObjectS180S0100000_43 h = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 64);

    public final long al1() {
        return dl1().getValue().longValue();
    }

    public final InterfaceC1162704Zy<IProfitInteractionScoreMessage> bl1() {
        return (InterfaceC1162704Zy) this.b.LIZ(this, i[0]);
    }

    public final InterfaceC1162204Zt<String> cl1() {
        return (InterfaceC1162204Zt) this.g.LIZ(this, i[4]);
    }

    public final InterfaceC1162204Zt<Long> dl1() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, i[1]);
    }

    public final InterfaceC1162704Zy<Map<String, IProfitInteractionScoreAnchorInfo>> fl1() {
        return (InterfaceC1162704Zy) this.e.LIZ(this, i[3]);
    }

    public final InterfaceC1162204Zt<Integer> hl1() {
        return (InterfaceC1162204Zt) this.d.LIZ(this, i[2]);
    }

    public final boolean il1() {
        if (bl1().getValue() != null) {
            return true;
        }
        return false;
    }

    public final boolean Zk1() {
        if (!C20467914wE.LIZ.LIZ() || !il1() || !C20875116fi.LIZ(hl1().getValue().intValue())) {
            return false;
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C20875616fn.class, "currentMessage", "getCurrentMessage()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C20875616fn.class, "linkStartTimeStamp", "getLinkStartTimeStamp()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C20875616fn.class, "scoreShowStatus", "getScoreShowStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C20875616fn.class, "multiAnchorData", "getMultiAnchorData()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C20875616fn.class, "linkRecordTime", "getLinkRecordTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public C20875616fn() throws Throwable {
        Yk1().subscribe(new AActionS602S0100000_43(this, 26));
    }

    public final String el1() {
        String strLIZJ;
        StringBuilder sb = new StringBuilder("ProfitInteractionDataContext{scoreShowStatus:");
        sb.append(hl1().getValue().intValue());
        sb.append(",multiAnchorData:");
        Map<String, IProfitInteractionScoreAnchorInfo> value = fl1().getValue();
        if (value != null) {
            strLIZJ = C0PH7.LIZJ(value);
        } else {
            strLIZJ = null;
        }
        sb.append(strLIZJ);
        sb.append(",linkStartTimeStamp:");
        sb.append(dl1().getValue().longValue());
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String gl1(String str) {
        Map<String, IProfitInteractionScoreAnchorInfo> value;
        IProfitInteractionScoreAnchorInfo iProfitInteractionScoreAnchorInfo;
        if (!il1() || str == null || (value = fl1().getValue()) == null || (iProfitInteractionScoreAnchorInfo = value.get(str)) == null) {
            return null;
        }
        return iProfitInteractionScoreAnchorInfo.getScoreStr();
    }
}
