package X;

import X.C1081650e92;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareService;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.im.service.share.callback.IImFetchBulletDataCallback;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene;
import com.ss.android.ugc.aweme.im.share.api.sharelist.IMShareContactType;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.miniapp_api.model.GlobalMicroAppParams;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.MicroAppSharePackage;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.MicroAppShareToDailyChannel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.MiniAppCopyLinkChannel;
import com.ss.android.ugc.aweme.refactor.main.share.improve.DynamicShareDialog;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15qj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20688615qj {
    @JvmStatic
    public static MicroAppSharePackage LIZ(GlobalMicroAppParams.MicroShareInfo shareContent, MicroAppSharePackage microAppSharePackage) {
        boolean zIsGame;
        String str;
        String appId;
        OnMicroShareEventListener onMicroShareEventListener;
        String appName;
        String appSummary;
        GlobalMicroAppParams.AppInfoEntity appInfo;
        String str2;
        Bundle extras;
        Intrinsics.checkNotNullParameter(shareContent, "shareContent");
        String appId2 = null;
        FrescoHelper.LJIJJ(shareContent.getImageUrl(), null);
        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(shareContent.getSchema());
        boolean z = false;
        if (schemaInfo != null) {
            zIsGame = schemaInfo.isGame();
        } else {
            zIsGame = false;
        }
        if (!zIsGame && !TextUtils.isEmpty(shareContent.getScreenShotPath())) {
            str = "pic";
        } else {
            str = "game";
        }
        String shareImagePath = shareContent.getShareImagePath();
        if (zIsGame && C1027510cji.LIZ(shareImagePath)) {
            str = "pic";
        }
        SharePackage.Builder builder = new SharePackage.Builder();
        GlobalMicroAppParams.AppInfoEntity appInfo2 = shareContent.getAppInfo();
        String str3 = "";
        if (appInfo2 == null || (appId = appInfo2.getAppId()) == null) {
            appId = "";
        }
        builder.LIZIZ = appId;
        String title = shareContent.getTitle();
        if (title == null) {
            title = "";
        }
        builder.LIZJ = title;
        String desc = shareContent.getDesc();
        if (desc == null) {
            desc = "";
        }
        builder.LIZLLL = desc;
        String strLIZ = C1280360jJX.LIZ(shareContent.getUgUrl());
        if (strLIZ != null) {
            str3 = strLIZ;
        }
        builder.LJ = str3;
        builder.itemType(str);
        MicroAppSharePackage microAppSharePackage2 = new MicroAppSharePackage(builder);
        if (microAppSharePackage != null) {
            onMicroShareEventListener = microAppSharePackage.a;
        } else {
            onMicroShareEventListener = null;
        }
        microAppSharePackage2.a = onMicroShareEventListener;
        Bundle extras2 = microAppSharePackage2.getExtras();
        if (microAppSharePackage != null && (extras = microAppSharePackage.getExtras()) != null) {
            extras2.putAll(extras);
        }
        extras2.putString("panel_name", "share_2row_panel");
        extras2.putString("schema_type", "12");
        extras2.putString("schema", shareContent.getSchema());
        GlobalMicroAppParams.AppInfoEntity appInfo3 = shareContent.getAppInfo();
        if (appInfo3 != null) {
            appName = appInfo3.getAppName();
        } else {
            appName = null;
        }
        extras2.putString("app_name", appName);
        GlobalMicroAppParams.AppInfoEntity appInfo4 = shareContent.getAppInfo();
        if (appInfo4 != null) {
            appSummary = appInfo4.getAppSummary();
        } else {
            appSummary = null;
        }
        extras2.putString("app_summary", appSummary);
        extras2.putString("thumb_url", shareContent.getImageUrl());
        extras2.putString("screen_shot_path", shareContent.getScreenShotPath());
        GlobalMicroAppParams.AppInfoEntity appInfo5 = shareContent.getAppInfo();
        if ((appInfo5 != null && appInfo5.getType() == 2) || ((appInfo = shareContent.getAppInfo()) != null && appInfo.getType() == 7)) {
            z = true;
        }
        extras2.putBoolean("is_game", z);
        extras2.putString("query", shareContent.getQueryString());
        GlobalMicroAppParams.AppInfoEntity appInfo6 = shareContent.getAppInfo();
        if (appInfo6 != null) {
            appId2 = appInfo6.getAppId();
        }
        extras2.putString(Constants.APP_ID, appId2);
        extras2.putString(MiPushMessage.KEY_EXTRA, shareContent.getExtra());
        extras2.putString("bdp_any_params", shareContent.getBdpAnyParam());
        extras2.putString("bdp_log_params", shareContent.getBdpLogParam());
        extras2.putBoolean("hideToast", true);
        extras2.putBoolean("isShieldSelf", shareContent.isShieldSelf());
        if (shareContent.getImMsgType() > -1 && !TextUtils.isEmpty(shareContent.getImMsgContent())) {
            extras2.putInt("im_msg_type", shareContent.getImMsgType());
            extras2.putString("im_msg_content", shareContent.getImMsgContent());
        }
        if (shareContent.isShieldSelf()) {
            str2 = "incentive";
        } else {
            str2 = "inside";
        }
        extras2.putString("position", str2);
        if (Intrinsics.areEqual(str, "pic") && C1027510cji.LIZ(shareImagePath)) {
            UrlModel urlModel = new UrlModel();
            urlModel.setUri(shareImagePath);
            extras2.putSerializable("video_cover", urlModel);
        }
        return microAppSharePackage2;
    }

    public static InterfaceC20704415tH LIZIZ(Activity activity, final OnMicroShareEventListener listener, boolean z, boolean z2, Bundle bundle, ArrayList arrayList, int i) {
        boolean z3;
        int i2;
        Bundle extraBundle = bundle;
        boolean z4 = z2;
        int i3 = 0;
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z4 = true;
        }
        if ((i & 16) != 0) {
            extraBundle = new Bundle();
        }
        ArrayList arrayList2 = null;
        if ((i & 32) == 0) {
            arrayList2 = arrayList;
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(extraBundle, "extraBundle");
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType("game");
        MicroAppSharePackage microAppSharePackage = new MicroAppSharePackage(builder);
        microAppSharePackage.a = listener;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sharePackage: ");
        sb.append(microAppSharePackage.hashCode());
        sb.append(", extras: ");
        sb.append(microAppSharePackage.getExtras());
        ALog.i("MicroAppSharePackage", StringBuilderCache.release(sb));
        Bundle extras = microAppSharePackage.getExtras();
        extras.putSerializable(IImFetchBulletDataCallback.class.getCanonicalName(), C20684815q7.class);
        extras.putBoolean("data_ready", false);
        extras.putString("share_panel_id", IMProxy.get().getShareService().LJLILLLLZI("mp"));
        microAppSharePackage.getExtras().putAll(extraBundle);
        microAppSharePackage.getExtras().putString("enter_from", "mp");
        microAppSharePackage.addMobParam("unique_id", "mp");
        if (z && ((BdpShareService) BdpManager.getInst().getService(BdpShareService.class)).isShareToDailyEnable(2)) {
            z3 = true;
        } else {
            z3 = false;
        }
        IExternalShareService shareService = IMProxy.get().getShareService();
        SharePanelScene sharePanelScene = SharePanelScene.MINI_PROGRAM_SHARE_PANEL;
        if (shareService.LJIILJJIL(sharePanelScene.getScene()) && (activity instanceof FragmentActivity)) {
            final C20688715qk c20688715qk = new C20688715qk(activity, extraBundle, listener, microAppSharePackage, arrayList2, z4, z3);
            C1089850eMG c1089850eMG = new C1089850eMG();
            c1089850eMG.LIZIZ(sharePanelScene.getScene());
            c1089850eMG.LIZJ = true;
            c1089850eMG.LIZIZ = microAppSharePackage;
            ArrayList arrayList3 = new ArrayList();
            if (!c20688715qk.d) {
                arrayList3.add(ShareFunctionKey.SHARE_TO_STORY.getFunctionKey());
            }
            ArrayList<String> arrayList4 = c20688715qk.g;
            if (arrayList4 != null) {
                Iterator<String> it = arrayList4.iterator();
                while (it.hasNext()) {
                    arrayList3.add(it.next());
                }
            }
            c1089850eMG.LJFF = arrayList3;
            c1089850eMG.LJ = new IImShareCallback() { // from class: com.ss.android.ugc.aweme.share.config.producer.MicroAppShareConfigProducer$getShareCallback$1
                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onContactSelect(IMContact iMContact) {
                    IImShareCallback.DefaultImpls.onContactSelect(this, iMContact);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareResult(boolean z5) {
                    IImShareCallback.DefaultImpls.onShareResult(this, z5);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public boolean onPreShare(SharePackage sharePackage) {
                    return IImShareCallback.DefaultImpls.onPreShare(this, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareCancel(SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    c20688715qk.e.onCancel("");
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareFailed(SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    c20688715qk.e.onFail("");
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onDataNotReady(SharePackage sharePackage, Function1<? super SharePackage, Unit> function1) {
                    IImShareCallback.DefaultImpls.onDataNotReady(this, sharePackage, function1);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareComplete(SharePackage sharePackage, List<? extends IMContact> list) {
                    IImShareCallback.DefaultImpls.onShareComplete(this, sharePackage, list);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareStart(SharePackage sharePackage, List<? extends IMContact> list) {
                    IImShareCallback.DefaultImpls.onShareStart(this, sharePackage, list);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareSuccessWithSingleUser(SharePackage sharePackage, IMContact iMContact) {
                    IImShareCallback.DefaultImpls.onShareSuccessWithSingleUser(this, sharePackage, iMContact);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareSuccess(SharePackage sharePackage, boolean z5) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    c20688715qk.e.onSuccess("");
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareSuccessWithUser(SharePackage sharePackage, List<? extends IMContact> contractList) {
                    Intrinsics.checkNotNullParameter(contractList, "contractList");
                    c20688715qk.e.onSuccess(null, contractList);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onChannelShare(String channel, SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(channel, "channel");
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    onChannelShare(channel, false, sharePackage, c20688715qk.a);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onDismiss(Long l, SharePackage sharePackage, Context context) {
                    IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onPanelHeadClick(boolean z5, IMContact iMContact, String str) {
                    IImShareCallback.DefaultImpls.onPanelHeadClick(this, z5, iMContact, str);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onSendMessageSuccess(Conversation conversation, Message message, SharePackage sharePackage) {
                    IImShareCallback.DefaultImpls.onSendMessageSuccess(this, conversation, message, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareFailedWithUser(SharePackage sharePackage, List<? extends IMContact> list, IMError iMError) {
                    IImShareCallback.DefaultImpls.onShareFailedWithUser(this, sharePackage, list, iMError);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onSendMessageFailed(Conversation conversation, Message message, IMError iMError, SharePackage sharePackage) {
                    IImShareCallback.DefaultImpls.onSendMessageFailed(this, conversation, message, iMError, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onDismiss(Long l, SharePackage sharePackage, Context context, Bundle bundle2) {
                    IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context, bundle2);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onChannelShare(String channelKey, boolean z5, SharePackage sharePackage, Context context) {
                    Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (!Intrinsics.areEqual(channelKey, IMShareContactType.CONTACT.getKey()) && !Intrinsics.areEqual(channelKey, IMShareContactType.RECENT.getKey())) {
                        if (C1081650e92.LIZIZ(channelKey)) {
                            c20688715qk.e.onItemClick("chat_merge", true);
                            return;
                        }
                        return;
                    }
                    c20688715qk.e.onItemClick("chat_mergeIM", true);
                }
            };
            c1089850eMG.LIZLLL = !c20688715qk.c;
            c1089850eMG.LJIIIZ = new C1838710xq6(0);
            c1089850eMG.LJIIJ = 34;
            c1089850eMG.LJIIIIZZ = c20688715qk.f.getBoolean("is_landscape");
            c1089850eMG.LJJIFFI = true;
            c1089850eMG.LJII = c20688715qk.f.getBoolean("is_landscape");
            C1089860eMH config = c1089850eMG.LIZ();
            Intrinsics.checkNotNullParameter(config, "config");
            c20688715qk.h = config;
            IExternalShareService shareService2 = IMProxy.get().getShareService();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            shareService2.openSharePanel((FragmentActivity) activity, config);
            return c20688715qk;
        }
        SharePanelConfig.Builder builder2 = new SharePanelConfig.Builder();
        if (z4) {
            builder2.addChannel(new MiniAppCopyLinkChannel(microAppSharePackage));
            builder2.addChannel(new WechatMomentChannel());
            builder2.addChannel(new WechatChannel());
            builder2.addChannel(new QQChannel());
            builder2.addChannel(new QzoneChannel());
            if (arrayList2 != null) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    builder2.banChannel((String) it2.next());
                }
            }
        }
        builder2.addChannel(new ImChannel(4, microAppSharePackage, "", i3));
        if (z3) {
            builder2.addChannel(new MicroAppShareToDailyChannel());
        }
        ShareProxyService.shareService().injectUniversalConfig(builder2, activity, true);
        builder2.sharePackage(microAppSharePackage);
        builder2.setSchemeType(34);
        builder2.imHooker(new InterfaceC1087550eIY() { // from class: X.15pr
            @Override // X.InterfaceC1087550eIY
            public final void LIZJ(boolean z5) {
            }

            @Override // X.InterfaceC1087550eIY
            public final boolean onPreShare(SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                return true;
            }

            @Override // X.InterfaceC1087550eIY
            public final void LIZ(SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                listener.onSuccess("");
            }

            @Override // X.InterfaceC1087550eIY
            public final void onShareCancel(SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                listener.onCancel("");
            }

            @Override // X.InterfaceC1087550eIY
            public final void onShareFailed(SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                listener.onFail("");
            }

            @Override // X.InterfaceC1087550eIY
            public final void LIZIZ(SharePackage sharePackage, List<? extends Object> list) {
                C1087630eIg.LIZJ(this, sharePackage, list);
            }

            @Override // X.InterfaceC1087550eIY
            public final void onDataNotReady(SharePackage sharePackage, Function1<? super SharePackage, Unit> function1) {
                C1087630eIg.LIZIZ(sharePackage, function1);
            }

            @Override // X.InterfaceC1087550eIY
            public final void onShareSuccessWithUser(SharePackage sharePackage, List<? extends Object> contractList) {
                Intrinsics.checkNotNullParameter(contractList, "contractList");
                listener.onSuccess(null, contractList);
            }

            @Override // X.InterfaceC1087550eIY
            public final void onChannelShare(String channel, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(channel, "channel");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                listener.onItemClick(channel, true);
            }
        });
        builder2.listener(new InterfaceC1093650eSO() { // from class: X.15ql
            @Override // X.InterfaceC1093650eSO
            public final void LIZIZ(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC1093650eSO
            public final void LIZLLL(SheetAction action, SharePackage sharePackage, Context context) {
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC1093650eSO
            public final void LIZ(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
                listener.onCancel("");
            }

            @Override // X.InterfaceC1093660eSP
            public final void LIZJ(InterfaceC1094210eTI interfaceC1094210eTI, boolean z5, SharePackage sharePackage, Context context) {
                C1553570qQC.LIZ(interfaceC1094210eTI, context);
            }
        });
        builder2.setTipsParams((ITipParams) new C1838710xq6(0));
        SharePanelConfig sharePanelConfigBuild = builder2.build();
        if (z) {
            i2 = R.style.__res_0x7f120718;
        } else {
            i2 = R.style.__res_0x7f120703;
        }
        DynamicShareDialog dynamicShareDialog = new DynamicShareDialog(activity, sharePanelConfigBuild, i2);
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(dynamicShareDialog, new DialogInterface.OnCancelListener() { // from class: X.15qn
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                listener.onCancel("");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dynamicShareDialog);
        return dynamicShareDialog;
    }
}
