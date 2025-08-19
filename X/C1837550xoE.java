package X;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.service.IImMessageService;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0xoE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1837550xoE extends AbstractC1565830qjy {
    public long a;

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "sendGroupInviteCardToChat";
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1837550xoE(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1565830qjy
    public final void LIZIZ(JSONObject params, C1565820qjx iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        this.a = System.currentTimeMillis();
        try {
            if (!PlatformAbility.LIZIZ.getAccount().isLogin()) {
                iReturn.onFailed(0, "not login");
                C553401yz.LIZ(1, "sendGroupInviteCardToChat", System.currentTimeMillis() - this.a, String.valueOf(params), "not login", null);
                return;
            }
            String strOptString = params.optString("conversation_id");
            List listLIZIZ = JsonParseUtils.LIZIZ(params.optString("contact_list"), String.class);
            params.optString("enter_from");
            String strOptString2 = params.optString("group_name");
            String strOptString3 = params.optString("group_icon");
            Context context = getContext();
            if ((context instanceof Activity) && ((Activity) context) != null) {
                IImMessageService messageService = IMInternalProxy.get().getMessageService();
                Intrinsics.checkNotNull(listLIZIZ);
                Intrinsics.checkNotNull(strOptString);
                messageService.LJIILIIL(strOptString, strOptString2, strOptString3, listLIZIZ);
            } else {
                C553401yz.LIZ(2, "sendGroupInviteCardToChat", System.currentTimeMillis() - this.a, String.valueOf(params), "no else", null);
            }
            iReturn.LIZ("send success");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.pla.bul.xb.idl.sen26", "h", "java/lang/Exception", ProfileManager.VERSION);
            iReturn.onFailed(0, e.getMessage());
            C553401yz.LIZ(2, "sendGroupInviteCardToChat", System.currentTimeMillis() - this.a, String.valueOf(params), e.getMessage(), null);
        }
    }
}
