package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.google.common.collect.Lists;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.CommonShareDialog;
import com.ss.android.ugc.aweme.refactor.main.share.improve.action.OpenInBrowserAction;
import com.ss.android.ugc.aweme.services.CrossPlatformLegacyServiceImpl;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15qI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20685915qI implements InterfaceC1514710pPW {
    public final List<String> LIZ;

    public C20685915qI() {
        ArrayList arrayListLIZ = Lists.LIZ("copylink", "qrcode", "browser", "refresh");
        Intrinsics.checkNotNullExpressionValue(arrayListLIZ, "newArrayList(...)");
        this.LIZ = arrayListLIZ;
    }

    @Override // X.InterfaceC1514710pPW
    public final void LIZIZ(Context context, C1514730pPY c1514730pPY) {
        Intrinsics.checkNotNullParameter(context, "context");
        CrossPlatformLegacyServiceImpl.createICrossPlatformLegacyServicebyMonsterPlugin(false).directlyShare(new WeakReference<>(context), c1514730pPY.LIZIZ);
    }

    @Override // X.InterfaceC1514710pPW
    public final void LIZ(Activity activity, C1514730pPY c1514730pPY, ContextProviderFactory contextProviderFactory) {
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        if (TextUtils.isEmpty(c1514730pPY.LIZ)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("enter_from", "h5_page");
        map.put("scene_id", "1004");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("h5_click_more_button", map, "com.ss.android.ugc.aweme.commercialize.depend.rifle.ShareDependImpl", "com.ss.android.ugc.aweme.commercialize.depend.rifle.ShareDependImpl", "show", "(Landroid/app/Activity;Lcom/bytedance/ies/android/rifle/initializer/depend/global/RifleShareParams;Landroid/webkit/WebView;Lcom/bytedance/ies/bullet/core/model/context/ContextProviderFactory;)V", "0");
        SharePanelConfig.Builder builder = new SharePanelConfig.Builder();
        builder.addChannel(new WechatChannel());
        builder.addChannel(new WechatMomentChannel());
        builder.addChannel(new QQChannel());
        builder.addChannel(new QzoneChannel());
        builder.addChannel(new WeiboChannel(activity, null, 2, null));
        SharePackage.Builder builder2 = new SharePackage.Builder();
        builder2.itemType("");
        builder.sharePackage(new SharePackage(builder2));
        builder.shareTitle(R.string.__res_0x7f1181c2);
        builder.cancelTitle(R.string.__res_0x7f110cca);
        builder.supportIm(false);
        builder.hideNotInstalledChannel(true);
        if (((ArrayList) this.LIZ).contains("copylink") && (str = c1514730pPY.LIZ) != null) {
            builder.addSheetAction(new C20673015oD(str, ""));
        }
        if (((ArrayList) this.LIZ).contains("qrcode")) {
            builder.addSheetAction(new C20667415nJ());
        }
        String host = Uri.parse(c1514730pPY.LIZ).getHost();
        ArrayList arrayList = new ArrayList(Arrays.asList("iesdouyin.com", "douyincdn.com", "douyin.com", "snssdk.com", "amemv.com"));
        arrayList.addAll(C818910Vxe.LIZ.LJIIL().getCache());
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (true) {
            if (it.hasNext()) {
                if (C276700Am9.LIZ(host, (String) it.next())) {
                    break;
                }
            } else {
                builder.banOutsideChannel();
                break;
            }
        }
        ((ArrayList) this.LIZ).contains("refresh");
        if (((ArrayList) this.LIZ).contains("browser")) {
            builder.addSheetAction(new OpenInBrowserAction());
        }
        builder.listener(new C1094410eTc() { // from class: X.0kyV
            @Override // X.C1094410eTc, X.InterfaceC1093660eSP
            public final void LIZJ(InterfaceC1094210eTI channel, boolean z, SharePackage sharePackage, Context context) {
                Intrinsics.checkNotNullParameter(channel, "channel");
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.C1094410eTc, X.InterfaceC1093650eSO
            public final void LIZLLL(SheetAction action, SharePackage sharePackage, Context context) {
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
            }
        });
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CommonShareDialog(currentActivity, builder.build(), R.style.__res_0x7f120718));
    }
}
