package Y;

import X.C1416260mqj;
import X.C1430760nE7;
import X.C1480470oWI;
import X.C2257071DFu;
import X.C2532809pT;
import X.C944660aa5;
import X.InterfaceC1407830md8;
import X.InterfaceC1408120mdb;
import X.InterfaceC1427810n9M;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.verify.api.ZhimaVerifyApi;
import com.bytedance.android.live.core.verify.responbean.CertificationSubmit;
import com.bytedance.android.live.core.verify.utils.IdentityVerifyUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.AnchorStickerWrapperWidget;
import com.bytedance.android.livesdk.widget.LiveLoadingDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakContainer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.ugc.live.sdk.platform.imbroadcast.IMBroadcast;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class AConsumerS28S2100000_30 implements Consumer {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws JSONException {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$0(AConsumerS28S2100000_30 aConsumerS28S2100000_30, Object obj) throws JSONException {
        C1480470oWI c1480470oWI = (C1480470oWI) aConsumerS28S2100000_30.l2;
        String str = aConsumerS28S2100000_30.s0;
        String str2 = aConsumerS28S2100000_30.s1;
        c1480470oWI.getClass();
        if (!((C2532809pT) ((ExtraResponse) obj).LIZJ).c && !c1480470oWI.p) {
            if (TextUtils.isEmpty(c1480470oWI.g) && c1480470oWI.getViewInterface() != null) {
                c1480470oWI.getViewInterface().zB0();
            } else {
                c1480470oWI.LJJLI(AnchorStickerWrapperWidget.D, c1480470oWI.g);
            }
        } else {
            C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_STICKER_SET, null, null, null);
            c944660aa5LIZJ.LJIILIIL(0);
            c944660aa5LIZJ.LIZ().LIZ();
        }
        boolean z = c1480470oWI.p;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isInAuditing", z);
        if (str == null) {
            str = "";
        }
        jSONObject.put("textSticker", str);
        if (str2 == null) {
            str2 = "";
        }
        jSONObject.put("imageSticker", str2);
        C944660aa5 c944660aa5LIZJ2 = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_CURRENT_EXISTED_DECORATIONS, null, null, null);
        c944660aa5LIZJ2.LIZJ(String.valueOf(z));
        c944660aa5LIZJ2.LJ = jSONObject;
        c944660aa5LIZJ2.LIZ().LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$2(AConsumerS28S2100000_30 aConsumerS28S2100000_30, Object obj) {
        String secUserId;
        final C1416260mqj c1416260mqj = (C1416260mqj) aConsumerS28S2100000_30.l2;
        final String str = aConsumerS28S2100000_30.s0;
        final String str2 = aConsumerS28S2100000_30.s1;
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        LiveLoadingDialog liveLoadingDialog = c1416260mqj.f;
        if (liveLoadingDialog != null && liveLoadingDialog.isShowing()) {
            c1416260mqj.f.dismiss();
        }
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", "minor");
        bundle.putString("request_page", c1416260mqj.g);
        bundle.putString("popup_source", c1416260mqj.h);
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && iUserService.user().isLogin()) {
            secUserId = iUserService.user().getSecUserId(iUserService.user().getCurrentUserIdStr());
        } else {
            secUserId = null;
        }
        IdentityVerifyUtil.LJIILJJIL(c1416260mqj.getActivity(), bundle, (CertificationSubmit) c1430760nE7.data, new InterfaceC1407830md8() { // from class: X.0mf3
            @Override // X.InterfaceC1407830md8
            public final Observable onGetZhiMaSubmit(Map map) {
                String str3 = str;
                String str4 = str2;
                HashMap map2 = (HashMap) map;
                map2.put("real_name", str3);
                map2.put("cert_id", str4);
                map2.put(Scene.SCENE_SERVICE, ProfileManager.VERSION);
                return ((ZhimaVerifyApi) LiveClient.get().getService(ZhimaVerifyApi.class)).getCertificationSubmit(map);
            }
        }, new InterfaceC1408120mdb() { // from class: X.0mf4
            @Override // X.InterfaceC1408120mdb
            public final void onVerify(boolean z, Map map) {
                C1416260mqj c1416260mqj2 = c1416260mqj;
                if (z) {
                    if (c1416260mqj2.getActivity() != null) {
                        Intent intent = new Intent();
                        intent.putExtra("key_verify_result", 3);
                        c1416260mqj2.getActivity().setResult(-1, intent);
                        c1416260mqj2.getActivity().finish();
                        return;
                    }
                    return;
                }
                c1416260mqj2.getClass();
            }
        }, "recharge", secUserId, true);
    }

    public static final void accept$1(AConsumerS28S2100000_30 aConsumerS28S2100000_30, Object data) {
        IMBroadcast iMBroadcast = (IMBroadcast) aConsumerS28S2100000_30.l2;
        String str = aConsumerS28S2100000_30.s0;
        String str2 = aConsumerS28S2100000_30.s1;
        Intrinsics.checkNotNullExpressionValue(data, "data");
        WeakContainer<InterfaceC1427810n9M> weakContainer = iMBroadcast.LIZIZ.get(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatch im broadcast data: [");
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        sb.append(']');
        C2257071DFu.LIZ(StringBuilderCache.release(sb));
        if (weakContainer != null && !weakContainer.isEmpty()) {
            Iterator<InterfaceC1427810n9M> it = weakContainer.iterator();
            while (it.hasNext()) {
                try {
                    it.next().LIZ(data, str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.u.l.sd.pla.imbroadcast.IMBroadcast", "dispatchIMBroadcast", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("listener consume data throw exception: ");
                    sb2.append(th.getMessage());
                    C2257071DFu.LIZ(StringBuilderCache.release(sb2));
                }
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("no listener for ");
        sb3.append(str);
        sb3.append(", drop");
        C2257071DFu.LIZ(StringBuilderCache.release(sb3));
    }

    public AConsumerS28S2100000_30(Object obj, String str, String str2, int i) {
        this.$t = i;
        this.l2 = obj;
        this.s0 = str;
        this.s1 = str2;
    }
}
