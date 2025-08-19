package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.impl.handler.share.MessageSendCallback;
import com.bytedance.minigame.merge.cpapi.impl.handler.share.SendMessageDialog;
import com.bytedance.unbridge.UNBridgeContext;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0woM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1799190woM implements InterfaceC1799230woQ {
    public final /* synthetic */ JSONObject LIZ;
    public final /* synthetic */ C1799200woN LIZIZ;

    @Override // X.InterfaceC1799230woQ
    public final void onSuccess(final JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" getShareInfo --> onSuccess-->");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        BdpLogger.d("ShareModule", StringBuilderCache.release(sb));
        C1799200woN c1799200woN = this.LIZIZ;
        final JSONObject jSONObject2 = c1799200woN.LJI;
        final JSONObject jSONObject3 = this.LIZ;
        final UNBridgeContext uNBridgeContext = c1799200woN.LIZ;
        C0J9U.LIZLLL(new Runnable() { // from class: X.0woL
            @Override // java.lang.Runnable
            public final void run() {
                C1799190woM c1799190woM = this.a;
                JSONObject jSONObject4 = jSONObject2;
                JSONObject jSONObject5 = jSONObject;
                JSONObject jSONObject6 = jSONObject3;
                final UNBridgeContext uNBridgeContext2 = uNBridgeContext;
                SendMessageDialog.sendMessage(c1799190woM.LIZIZ.LJII.LIZIZ, jSONObject4, jSONObject5, jSONObject6, "cp_api", new MessageSendCallback() { // from class: X.0woK
                    @Override // com.bytedance.minigame.merge.cpapi.impl.handler.share.MessageSendCallback
                    public final void onResult(int i, String str, int i2) throws JSONException {
                        MessageSendCallback.Companion companion = MessageSendCallback.Companion;
                        if (i == companion.getRESILT_SEND_SUCCEED()) {
                            HashMap map = new HashMap();
                            map.put("state", "success");
                            map.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "shareMessageToFriend:ok");
                            uNBridgeContext2.callBackResult(map);
                            return;
                        }
                        if (i == companion.getRESULT_SEND_CANCEL()) {
                            uNBridgeContext2.callBackFailed(10502, "cancel");
                        } else {
                            uNBridgeContext2.callBackFailed(i2, str);
                        }
                    }
                });
            }
        }, true);
    }

    public C1799190woM(C1799200woN c1799200woN, JSONObject jSONObject) {
        this.LIZIZ = c1799200woN;
        this.LIZ = jSONObject;
    }

    @Override // X.InterfaceC1799230woQ
    public final void onFailed(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getShareInfo onFailed-->");
        sb.append(i);
        sb.append("，");
        sb.append(str);
        BdpLogger.d("ShareModule", StringBuilderCache.release(sb));
        this.LIZIZ.LIZ.callBackFailed(i, str);
    }
}
