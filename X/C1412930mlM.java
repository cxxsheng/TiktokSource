package X;

import X.C1637570sbg;
import X.C945080aal;
import Y.ACallableS391S0100000_3;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Single;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS155S1100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0mlM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1412930mlM implements BaseStatefulMethod.Provider {
    public final /* synthetic */ C1410900mi5 a;

    public C1412930mlM(C1410900mi5 c1410900mi5) {
        this.a = c1410900mi5;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
    public final BaseStatefulMethod provideMethod() {
        final C1410900mi5 c1410900mi5 = this.a;
        c1410900mi5.getClass();
        return new BaseStatefulMethod<JSONObject, JSONObject>() { // from class: X.0mlL
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
            public final void onTerminate() {
            }

            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
            public final void invoke(JSONObject jSONObject, CallContext context) throws JSONException {
                int length;
                final String string;
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context, "context");
                JSONArray jSONArrayOptJSONArray = params.optJSONArray("types");
                if (jSONArrayOptJSONArray != null) {
                    length = jSONArrayOptJSONArray.length();
                } else {
                    length = 0;
                }
                for (int i = 0; i < length; i++) {
                    if (jSONArrayOptJSONArray == null || (string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i)) == null) {
                        string = "";
                    }
                    if (string.length() > 0) {
                        final C1410900mi5 c1410900mi52 = c1410900mi5;
                        c1410900mi52.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Webcast");
                        sb.append(string);
                        Integer messageIntType = MessageType.getMessageIntType(StringBuilderCache.release(sb));
                        if (messageIntType != null) {
                            int iIntValue = messageIntType.intValue();
                            IMessageManager iMessageManager = c1410900mi52.LIZJ;
                            if (iMessageManager != null) {
                                iMessageManager.addMessageListener(iIntValue, new OnMessageListener() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.VenueMessageMethods$createMessageListener$1
                                    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                                    public final void onMessage(IMessage iMessage) {
                                        if (iMessage == null) {
                                            return;
                                        }
                                        Single singleFromCallable = Single.fromCallable(new ACallableS391S0100000_3(iMessage, 0));
                                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                                        singleFromCallable.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS155S1100000_30(c1410900mi52, string, 6), 331), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(c1410900mi52, 762), 331));
                                    }
                                });
                            }
                        }
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1);
                finishWithResult(jSONObject2);
            }
        };
    }
}
