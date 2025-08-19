package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.results.XBaseResultModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.im.service.share.ImWebSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS31S1400000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15ee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC20613715ee extends XCoreBridgeMethod {
    public final String a = "ICampaignDirectMessageMethod";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return "campaign.directMessage";
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final XBridgeMethod.Access getAccess() {
        return XBridgeMethod.Access.PRIVATE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v0, types: [X.15Fi] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.15Fg] */
    public final void LIZ(C20528315Eg params, final XBridgeMethod.Callback callback, XBridgePlatformType type) {
        IMUser iMUser;
        IExternalShareService shareService;
        ImWebSharePackage imWebSharePackage;
        final ?? r5 = new InterfaceC20531015Fh() { // from class: X.15Fg
            @Override // X.InterfaceC20531015Fh
            public final void onFailure(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                XCoreBridgeMethod.onFailure$default(this.LIZ, callback, 0, msg, null, 8, null);
            }

            @Override // X.InterfaceC20531015Fh
            public final void LIZ(C20531215Fj result, String msg) {
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(msg, "msg");
                this.LIZ.onSuccess(callback, new LinkedHashMap(), msg);
            }
        };
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(type, "type");
        for (Context baseContext = (Context) provideContext(Context.class); baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof Activity) {
                HashMap map = new HashMap();
                for (Map.Entry<String, Object> entry : params.LIZ.entrySet()) {
                    Object value = entry.getValue();
                    if (value != null) {
                        map.put(entry.getKey(), value);
                    }
                }
                final ?? r23 = new InterfaceC20613915eg() { // from class: X.15Fi
                    @Override // X.InterfaceC20613915eg
                    public final void onFailure() {
                        r5.onFailure("");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v0, types: [X.15Fj] */
                    @Override // X.InterfaceC20613915eg
                    public final void onSuccess() {
                        r5.LIZ(new XBaseResultModel() { // from class: X.15Fj
                            public static final /* synthetic */ int LIZ = 0;
                        }, "");
                    }
                };
                int i = Integer.parseInt(String.valueOf(map.get("type")));
                if (i != 1) {
                    if (i != 2) {
                        r23.onFailure();
                        return;
                    }
                    String strValueOf = String.valueOf(map.get("cid"));
                    IMConversation iMConversation = new IMConversation();
                    iMConversation.setConversationId(strValueOf);
                    iMUser = iMConversation;
                } else {
                    String strValueOf2 = String.valueOf(map.get("uid"));
                    IMUser iMUser2 = new IMUser();
                    iMUser2.setUid(strValueOf2);
                    iMUser = iMUser2;
                }
                try {
                    String title = String.valueOf(map.get(MiPushMessage.KEY_TITLE));
                    String desc = String.valueOf(map.get("desc"));
                    String strValueOf3 = String.valueOf(map.get("picUrl"));
                    String url = String.valueOf(map.get("webUrl"));
                    String strValueOf4 = String.valueOf(map.get("uiExtra"));
                    String strValueOf5 = String.valueOf(map.get("aweType"));
                    String strValueOf6 = String.valueOf(map.get("msgTrack"));
                    try {
                        String strValueOf7 = String.valueOf(map.get("bgUrl"));
                        String strValueOf8 = String.valueOf(map.get("hint"));
                        String urlV2 = String.valueOf(map.get("webUrlV2"));
                        String urlV2Version = String.valueOf(map.get("webUrlV2Version"));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("webUrl: ");
                        sb.append(url);
                        sb.append(", webUrlV2: ");
                        sb.append(urlV2);
                        sb.append(", webUrlV2Version: ");
                        sb.append(urlV2Version);
                        CampaignLogger.INSTANCE.i("Campaign_ChatHelper", StringBuilderCache.release(sb));
                        shareService = IMProxy.get().getShareService();
                        SharePackage.Builder builder = new SharePackage.Builder();
                        builder.itemType("web");
                        builder.getClass();
                        Intrinsics.checkNotNullParameter(title, "title");
                        builder.LIZJ = title;
                        Intrinsics.checkNotNullParameter(desc, "desc");
                        builder.LIZLLL = desc;
                        Intrinsics.checkNotNullParameter(urlV2, "urlV2");
                        builder.LJFF = urlV2;
                        Intrinsics.checkNotNullParameter(urlV2Version, "urlV2Version");
                        builder.LJI = urlV2Version;
                        Intrinsics.checkNotNullParameter(url, "url");
                        builder.LJ = url;
                        imWebSharePackage = new ImWebSharePackage(builder);
                        imWebSharePackage.a = strValueOf3;
                        imWebSharePackage.b = false;
                        Bundle extras = imWebSharePackage.getExtras();
                        extras.putString("hint", strValueOf8);
                        extras.putString("uiExtra", strValueOf4);
                        extras.putString("aweType", strValueOf5);
                        extras.putString("msgTrack", strValueOf6);
                        extras.putString("bgUrl", strValueOf7);
                        Bundle extras2 = imWebSharePackage.getExtras();
                        extras2.putString("thumb_url", imWebSharePackage.a);
                        extras2.putString("panel_name", "share_3row_panel");
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    shareService.LJJJLIIL(baseContext, iMUser, imWebSharePackage, new Callback() { // from class: X.15ef
                        @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                        public final void run(Object obj) {
                            String str;
                            Boolean bool = (Boolean) obj;
                            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("send message ");
                            if (bool.booleanValue()) {
                                str = "success";
                            } else {
                                str = "fail";
                            }
                            sb2.append(str);
                            campaignLogger.i("Campaign_ChatHelper", StringBuilderCache.release(sb2));
                            if (bool.booleanValue()) {
                                r23.onSuccess();
                            } else {
                                r23.onFailure();
                            }
                        }
                    });
                    return;
                } catch (Exception e3) {
                    e = e3;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.uti.cha21", "senme", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e);
                    r23.onFailure();
                    return;
                }
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        r5.onFailure("");
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
        boolean z;
        String string;
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        boolean z2 = true;
        if (iAccountUserServiceUserService != null && iAccountUserServiceUserService.isLogin()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            CampaignLogger.INSTANCE.i(this.a, "current not login, return fail");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("status", -2);
            onFailure(callback, 0, "not login", linkedHashMap);
            return;
        }
        Map<String, Object> map = params.toMap();
        String str2 = null;
        if (map.isEmpty()) {
            XCoreBridgeMethod.onFailure$default(this, callback, -3, null, null, 12, null);
            return;
        }
        C20528315Eg c20528315Eg = new C20528315Eg(map);
        Object obj = c20528315Eg.LIZ.get("uid");
        try {
            Object obj2 = c20528315Eg.LIZ.get("type");
            if (obj2 != null && (string = obj2.toString()) != null) {
                if (Integer.parseInt(string) == 1 && (!(obj instanceof String) || (str = (String) obj) == null || str.length() == 0)) {
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    campaignLogger.d(this.a, "uid is null or empty, use secUid");
                    Object obj3 = c20528315Eg.LIZ.get("secUid");
                    if (obj3 instanceof String) {
                        str2 = (String) obj3;
                    }
                    if (str2 != null && str2.length() != 0) {
                        z2 = false;
                    }
                    if (z2) {
                        campaignLogger.d(this.a, "error: secUid is null or empty");
                        HashMap map2 = new HashMap();
                        map2.put("status", -1);
                        onFailure(callback, 0, "secUid is null or empty", map2);
                        return;
                    }
                    IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                    if (iIMServiceCreateIIMServicebyMonsterPlugin == null) {
                        HashMap map3 = new HashMap();
                        map3.put("status", -1);
                        onFailure(callback, 0, "im service is null", map3);
                        return;
                    } else {
                        IExternalContactService contactService = iIMServiceCreateIIMServicebyMonsterPlugin.getContactService();
                        if (contactService == null) {
                            return;
                        }
                        contactService.LJJJJZI(null, str2, "direct_message_jsb", true, new ALambdaS31S1400000_42(str2, this, callback, c20528315Eg, type, 1));
                        return;
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.bri.ica", "h", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ(c20528315Eg, callback, type);
    }
}
