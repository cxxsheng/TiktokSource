package X;

import Y.AActionS50S0201000_3;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.message.model.AnchorStatusNotifyMessage;
import com.bytedance.android.livesdk.message.model.AnchorStatusPanelMessage;
import com.bytedance.android.livesdk.message.model.RealtimeSuggest;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.07XA, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07XA extends C1627510sLS implements OnMessageListener {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final CompositeDisposable b;
    public final C951570alE c;
    public final C951570alE d;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C07XA.class, "curReceiveSuggestMsg", "getCurReceiveSuggestMsg()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C07XA.class, "curReceivePanelMsg", "getCurReceivePanelMsg()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public C07XA(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.c = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.d = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.b = compositeDisposable;
        IMessageManager iMessageManagerLJ = C1461740o25.LJ(dataCenter);
        if (iMessageManagerLJ != null) {
            int intType = MessageType.ANCHOR_STATUS_SUGGEST_MESSAGE.getIntType();
            iMessageManagerLJ.addMessageListener(intType, this);
            Disposable disposableLIZ = Disposables.LIZ(new AActionS50S0201000_3(intType, iMessageManagerLJ, this, 1));
            Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
            RxUtilKt.LIZIZ(disposableLIZ, compositeDisposable);
            int intType2 = MessageType.ANCHOR_STATUS_PANEL_MESSAGE.getIntType();
            iMessageManagerLJ.addMessageListener(intType2, this);
            Disposable disposableLIZ2 = Disposables.LIZ(new AActionS50S0201000_3(intType2, iMessageManagerLJ, this, 1));
            Intrinsics.checkNotNullExpressionValue(disposableLIZ2, "fromAction(...)");
            RxUtilKt.LIZIZ(disposableLIZ2, compositeDisposable);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        String str;
        String str2;
        String string;
        if (iMessage instanceof AnchorStatusNotifyMessage) {
            ((InterfaceC1162304Zu) this.c.LIZ(this, e[0])).setValue(iMessage);
            AnchorStatusNotifyMessage anchorStatusNotifyMessage = (AnchorStatusNotifyMessage) iMessage;
            RealtimeSuggest suggest = anchorStatusNotifyMessage.getSuggest();
            String str3 = "ERROR-null";
            if (suggest == null || (str = suggest.c) == null) {
                str = "ERROR-null";
            }
            RealtimeSuggest suggest2 = anchorStatusNotifyMessage.getSuggest();
            if (suggest2 == null || (str2 = suggest2.d) == null) {
                str2 = "ERROR-null";
            }
            RealtimeSuggest suggest3 = anchorStatusNotifyMessage.getSuggest();
            if (suggest3 != null && (string = Integer.valueOf(suggest3.e).toString()) != null) {
                str3 = string;
            }
            JSONObject jSONObject = new JSONObject();
            C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_REALTIME_SUGGEST_MSG, null, null, null);
            jSONObject.put("suggest_key", str);
            jSONObject.put("suggest_schema_url", str2);
            jSONObject.put("duration", str3);
            c944660aa5LIZJ.LJ = jSONObject;
            c944660aa5LIZJ.LJFF = true;
            c944660aa5LIZJ.getClass();
            c944660aa5LIZJ.LIZ().LIZ();
            return;
        }
        if (!(iMessage instanceof AnchorStatusPanelMessage)) {
            return;
        }
        ((InterfaceC1162304Zu) this.d.LIZ(this, e[1])).setValue(iMessage);
    }
}
