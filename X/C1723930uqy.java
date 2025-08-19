package X;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.router.AbsOpenResultCallback;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel.PlusPanelStruct;
import com.ss.android.ugc.aweme.im.service.experiment.ImStrangerDetailOptSetting;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0uqy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723930uqy extends AbstractC1718440ui7 {
    public final String LJIIJ;
    public final PlusPanelStruct LJIIJJI;
    public final int LJIIL;

    @Override // X.AbstractC1722200uoB
    public final String LIZJ() {
        return "";
    }

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJ() {
        return R.drawable.__res_0x7f082842;
    }

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJFF() {
        return R.string.__res_0x7f114301;
    }

    @Override // X.AbstractC1718440ui7
    public final int LJIIJ() {
        return R.drawable.im_selector_redpacket_btn;
    }

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return this.LJIIL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1723930uqy(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJ = "";
        this.LJIIL = 4;
    }

    public final void LJIILL(Context context) {
        InterfaceC1731900v3p awemeFund = PlatformAbility.LIZIZ.getAwemeFund();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        if (awemeFund.LIZIZ((FragmentActivity) context, this.LIZ.LIZ.getConversationId(), this.LJIIJ, Intrinsics.areEqual(this.LJ, "action_bar"), ImStrangerDetailOptSetting.LIZ())) {
            C1719980ukb.LIZIZ(this.LJIIL, this.LIZ.LIZ.getConversationId());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1723930uqy(InputPanelParams params, PlusPanelStruct plusPanelStruct) {
        this(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJJI = plusPanelStruct;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1723930uqy(InputPanelParams params, String str) {
        this(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJ = str;
    }

    public final void LJIILLIIL(String str, boolean z) throws JSONException {
        String uid;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_success", z);
        if (!TextUtils.isEmpty(str)) {
            jSONObject.put("error_msg", str);
        }
        IMUser singleChatFromUser = this.LIZ.LIZ.getSingleChatFromUser();
        if (singleChatFromUser != null) {
            uid = singleChatFromUser.getUid();
        } else {
            uid = null;
        }
        jSONObject.put("to_user_id", uid);
        String conversationId = this.LIZ.LIZ.getConversationId();
        if (conversationId == null) {
            conversationId = "";
        }
        jSONObject.put("conversation_id", conversationId);
        ApmAgent.monitorEvent("im_red_packet_jump_schema_event", jSONObject, null, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            if (strOptString == null) {
                strOptString = "";
            }
            linkedHashMap.put(next, strOptString);
        }
        C1866710yZG.LJFF("im_red_packet_jump_schema_event", linkedHashMap);
    }

    @Override // X.AbstractC1722200uoB
    public final boolean LJII(final Context context, Fragment fragment) {
        String url;
        String secUid;
        Intrinsics.checkNotNullParameter(context, "context");
        PlusPanelStruct plusPanelStruct = this.LJIIJJI;
        if (plusPanelStruct != null) {
            url = plusPanelStruct.getAction();
        } else {
            url = null;
        }
        if (url != null && url.length() != 0) {
            IMModuleTag iMModuleTag = IMModuleTag.ReadPacket;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openChannel use schema ");
            sb.append(url);
            sb.append(' ');
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "CONVERSATION_ID", false, 2, (Object) null)) {
                url = StringsKt__StringsJVMKt.replace$default(url, "CONVERSATION_ID", this.LIZ.LIZ.getConversationId(), false, 4, (Object) null);
            }
            if (StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "OTHER_SEC_ID", false, 2, (Object) null) && this.LIZ.LIZ.isSingleChat()) {
                IMUser singleChatFromUser = this.LIZ.LIZ.getSingleChatFromUser();
                if (singleChatFromUser == null || (secUid = singleChatFromUser.getSecUid()) == null) {
                    secUid = "";
                }
                url = StringsKt__StringsJVMKt.replace$default(url, "OTHER_SEC_ID", secUid, false, 4, (Object) null);
            }
            Intrinsics.checkNotNullParameter(C1726060uuP.LIZ, "<this>");
            Intrinsics.checkNotNullParameter(url, "url");
            C16ET c16etLIZ = C1726060uuP.LIZ(url, "redpacket_send_page");
            c16etLIZ.LJFF = "smart_router";
            c16etLIZ.LJI = new AbsOpenResultCallback() { // from class: X.0uqz
                @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                public final void onSuccess() throws JSONException {
                    this.LIZ.LJIILLIIL("", true);
                }

                @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                public final void onFail(String str, String str2) throws JSONException {
                    this.LIZ.LJIILLIIL(str2, false);
                    if (C568800MCl.LJFF()) {
                        this.LIZ.LJIILL(context);
                        return;
                    }
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "RedPacketChannel$openChannel$1_onFail_handler");
                    final C1723930uqy c1723930uqy = this.LIZ;
                    final Context context2 = context;
                    transmitHandler.post(new Runnable() { // from class: X.0ur0
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c1723930uqy.LJIILL(context2);
                        }
                    });
                }
            };
            c16etLIZ.LIZIZ();
            return true;
        }
        IMLog2.LJIIJ(IMModuleTag.ReadPacket, "the schema is empty", null);
        LJIILL(context);
        return true;
    }
}
