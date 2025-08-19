package X;

import android.app.Activity;
import android.content.res.Resources;
import androidx.fragment.app.FragmentActivity;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.fund.base.utils.SelectPanelUtils;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pLh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1512340pLh extends AbstractC1498120oyl {
    public final String d = "XTtcjpayStartContactSelectPanelMethod";

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) throws Resources.NotFoundException {
        FragmentActivity fragmentActivity;
        InterfaceC1498110oyk params = (InterfaceC1498110oyk) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = ActivityStack.getTopActivity();
        }
        if ((ownerActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) ownerActivity) != null) {
            String conversationId = params.getConversationId();
            C1512350pLi c1512350pLi = new C1512350pLi();
            try {
                Map<String, Object> logExtra = params.getLogExtra();
                if (logExtra != null) {
                    JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(C09E0.LIZ(), logExtra);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "anyToJSONObject(...)");
                    Map<String, String> map = KtSafeMethodExtensionKt.toMap(jSONObjectAnyToJSONObject);
                    if (map != null) {
                        HashMap<String, String> map2 = new HashMap<>();
                        map2.putAll(map);
                        c1512350pLi.LIZ = map2;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.ba.xb.idl.xtt2", "h", "java/lang/Throwable", ProfileManager.VERSION);
            }
            String panelTitle = params.getPanelTitle();
            if (panelTitle == null || panelTitle.length() == 0) {
                panelTitle = fragmentActivity.getResources().getString(R.string.__res_0x7f11492b);
                Intrinsics.checkNotNullExpressionValue(panelTitle, "getString(...)");
            }
            c1512350pLi.LIZIZ = panelTitle;
            c1512350pLi.LIZJ = Integer.valueOf(R.drawable.__res_0x7f080de0);
            SelectPanelUtils.LIZ(fragmentActivity, conversationId, c1512350pLi, new InterfaceC1512360pLj() { // from class: X.0pLk
                @Override // X.InterfaceC1512360pLj
                public final void LIZIZ() {
                    C0MRZ.LIZIZ(this.d, "onInvokeFailed");
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "startContactSelectPanel failed", null, 4, null);
                }

                @Override // X.InterfaceC1512360pLj
                public final void LIZ(IMContact iMContact) {
                    String str;
                    List<String> urlList;
                    if (iMContact != null) {
                        CompletionBlock<InterfaceC1498130oym> completionBlock = callback;
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1498130oym.class);
                        InterfaceC1498130oym interfaceC1498130oym = (InterfaceC1498130oym) xBaseModelCreateXModel;
                        InterfaceC1498140oyn interfaceC1498140oyn = (InterfaceC1498140oyn) XBridgeKTXKt.createXModel(InterfaceC1498140oyn.class);
                        InterfaceC1512380pLl interfaceC1512380pLl = (InterfaceC1512380pLl) XBridgeKTXKt.createXModel(InterfaceC1512380pLl.class);
                        interfaceC1512380pLl.setUid(iMContact.getUidS());
                        interfaceC1512380pLl.setSecUid(iMContact.getSecUid());
                        UrlModel displayAvatar = iMContact.getDisplayAvatar();
                        if (displayAvatar == null || (urlList = displayAvatar.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
                            str = "";
                        }
                        interfaceC1512380pLl.setAvatarUrl(str);
                        interfaceC1512380pLl.setNickName(iMContact.getNickName());
                        interfaceC1512380pLl.setDisplayName(iMContact.getDisplayName());
                        interfaceC1512380pLl.setUserName(iMContact.getUserName());
                        interfaceC1498140oyn.setSelectedItem(interfaceC1512380pLl);
                        interfaceC1498130oym.setCjData(interfaceC1498140oyn);
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        return;
                    }
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, ownerActivity, C23435090c.LIZJ(R.string.__res_0x7f11492c), null, null, 0, false, null, false, 252, null);
                }
            });
            return;
        }
        C0MRZ.LIZIZ(this.d, "activity is not FragmentActivity");
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "startContactSelectPanel failed", null, 4, null);
    }
}
