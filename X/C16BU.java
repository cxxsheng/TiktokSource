package X;

import O.O;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.im.service.share.ImWebSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.16BU, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16BU extends C16BT implements StatefulMethod {
    public long d;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
        IMConversation iMConversation;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        final C16BV params = (C16BV) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        this.d = System.currentTimeMillis();
        Number type2 = params.getType();
        if (Intrinsics.areEqual((Object) type2, (Object) 1)) {
            String uid = params.getUid();
            IMUser iMUser = new IMUser();
            iMUser.setUid(uid);
            iMConversation = iMUser;
        } else if (Intrinsics.areEqual((Object) type2, (Object) 2)) {
            String cid = params.getCid();
            IMConversation iMConversation2 = new IMConversation();
            iMConversation2.setConversationId(cid);
            iMConversation = iMConversation2;
        } else {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "unknown type", null, 4, null);
            C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), "unknown type", null);
            return;
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "activity is null", null, 4, null);
            C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), "activity is null", null);
            return;
        }
        try {
            String title = params.getTitle();
            String desc = params.getDesc();
            String picUrl = params.getPicUrl();
            String webUrl = params.getWebUrl();
            String webUrlV2 = params.getWebUrlV2();
            String str = "";
            if (webUrlV2 == null) {
                webUrlV2 = "";
            }
            String webUrlV2Version = params.getWebUrlV2Version();
            if (webUrlV2Version != null) {
                str = webUrlV2Version;
            }
            String uiExtra = params.getUiExtra();
            String bgUrl = params.getBgUrl();
            String aweType = params.getAweType();
            String msgTrack = params.getMsgTrack();
            String hint = params.getHint();
            try {
                CrashlyticsWrapper.log(4, "shareWebToChat", "start to share ");
                IExternalShareService shareService = IMProxy.get().getShareService();
                SharePackage.Builder builder = new SharePackage.Builder();
                builder.itemType("web");
                builder.LJI(title);
                builder.LIZ(desc);
                builder.LJII(webUrl);
                builder.LJI = str;
                builder.LJFF = webUrlV2;
                ImWebSharePackage imWebSharePackage = new ImWebSharePackage(builder);
                imWebSharePackage.a = picUrl;
                int iIntValue = 0;
                imWebSharePackage.b = false;
                Bundle extras = imWebSharePackage.getExtras();
                extras.putString("hint", hint);
                extras.putString("uiExtra", uiExtra);
                extras.putString("aweType", aweType);
                extras.putString("msgTrack", msgTrack);
                extras.putString("bgUrl", bgUrl);
                Bundle extras2 = imWebSharePackage.getExtras();
                String hideToast = params.getHideToast();
                if (hideToast != null && Integer.parseInt(hideToast) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                extras2.putBoolean("hideToast", z);
                Number hideBottomTips = params.getHideBottomTips();
                if (hideBottomTips != null && hideBottomTips.intValue() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                extras2.putBoolean("hideBottomTips", z2);
                Number onceClose = params.getOnceClose();
                if (onceClose != null && onceClose.intValue() != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                extras2.putBoolean("once_close", z3);
                Number halfScreen = params.getHalfScreen();
                if (halfScreen != null && halfScreen.intValue() != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                extras2.putBoolean("half_screen", z4);
                extras2.putString("exclude_group_type", params.getExcludeGroupType());
                extras2.putString("big_pic_url", params.getBigPicUrl());
                extras2.putString("small_icon_url", params.getSmallIconUrl());
                extras2.putString("activity_slogan", params.getActivitySlogan());
                extras2.putString("share_id", params.getShareId());
                extras2.putString("scene_type", params.getSceneType());
                Number disableForward = params.getDisableForward();
                if (disableForward != null) {
                    iIntValue = disableForward.intValue();
                }
                extras2.putInt("disable_forward", iIntValue);
                Bundle extras3 = imWebSharePackage.getExtras();
                extras3.putString("thumb_url", imWebSharePackage.a);
                extras3.putString("panel_name", "share_3row_panel");
                try {
                    shareService.LJJIJ(currentActivity, iMConversation, imWebSharePackage, new Callback() { // from class: X.16BX
                        @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                        public final void run(Object obj) {
                            Boolean bool = (Boolean) obj;
                            XBaseResultModel xBaseResultModel = (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC20775616Bj.class));
                            String strValueOf = null;
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, xBaseResultModel, null, 2, null);
                            String str2 = this.a;
                            String strValueOf2 = String.valueOf(params.toJSON());
                            int i = !bool.booleanValue() ? 1 : 0;
                            if (!bool.booleanValue()) {
                                strValueOf = String.valueOf(xBaseResultModel);
                            }
                            C553401yz.LIZ(i, str2, System.currentTimeMillis() - this.d, strValueOf2, strValueOf, null);
                        }
                    });
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.br.sha186", "h", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, O.C("catch exception:", e.getMessage()), null, 4, null);
                    C553401yz.LIZ(2, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), e.getMessage(), null);
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }
}
