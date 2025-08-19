package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.poi.share.PoiRankSharePackage;
import com.ss.android.ugc.aweme.poi.share.shareParams.PoiRankCommandParams;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.action.BaseCopyAction;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15qo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20689115qo implements InterfaceC1489010ok4 {
    public Context a;
    public View b;

    public C20689115qo() {
        EventBusWrapper.register(this);
    }

    @Override // X.InterfaceC1489010ok4
    public final void LIZ(Context context, JSONObject jSONObject, InterfaceC1489130okG iBridgeCallback, Map<String, Object> map, ContextProviderFactory contextProviderFactory) {
        Object obj;
        View view;
        Activity activity;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        boolean z;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(iBridgeCallback, "iBridgeCallback");
        this.a = context;
        if (map != null) {
            obj = map.get("container_webview_key");
        } else {
            obj = null;
        }
        if (obj instanceof View) {
            view = (View) obj;
        } else {
            view = null;
        }
        this.b = view;
        Object obj2 = this.a;
        if ((obj2 instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) obj2) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.03Vx
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    EventBusWrapper.unregister(this);
                }
            });
        }
        if (!(context instanceof Activity) || (activity = (Activity) context) == null || jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("card_info");
        String strOptString5 = jSONObject.optString("share_url");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("url");
        } else {
            strOptString = null;
        }
        if (strOptString == null) {
            strOptString = "";
        }
        String strOptString6 = jSONObject.optString(MiPushMessage.KEY_TITLE);
        Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
        if (jSONObjectOptJSONObject == null || (strOptString2 = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_TITLE)) == null) {
            strOptString2 = "";
        }
        if (jSONObjectOptJSONObject == null || (strOptString3 = jSONObjectOptJSONObject.optString("desc")) == null) {
            strOptString3 = "";
        }
        UrlModel urlModel = new UrlModel();
        if (jSONObjectOptJSONObject != null) {
            strOptString4 = jSONObjectOptJSONObject.optString("image_url");
        } else {
            strOptString4 = null;
        }
        urlModel.setUri(strOptString4);
        urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(urlModel.getUri()));
        String strOptString7 = jSONObject.optString("city_code");
        Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
        String strOptString8 = jSONObject.optString("rank_code");
        Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
        C20689215qp c20689215qp = new C20689215qp(strOptString5, strOptString, urlModel, strOptString6, strOptString2, strOptString3, strOptString7, jSONObject.optInt("can_switch"), strOptString8);
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType("poi_rank");
        String strLIZ = C1280360jJX.LIZ(c20689215qp.LIZ);
        if (strLIZ == null) {
            strLIZ = "";
        }
        builder.getClass();
        builder.LJ = strLIZ;
        builder.LJI(c20689215qp.LIZJ);
        builder.LIZ(c20689215qp.LIZJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("POI_RANK_");
        sb.append(c20689215qp.LJI);
        sb.append('_');
        sb.append(c20689215qp.LJII);
        builder.LIZIZ = StringBuilderCache.release(sb);
        Bundle bundle = builder.LJIIJ;
        bundle.putString("schema_type", "33");
        bundle.putString("panel_name", "share_3row_panel");
        bundle.putString(MiPushMessage.KEY_TITLE, c20689215qp.LIZLLL);
        bundle.putString("enter_from", "poi_video_leaderboard");
        bundle.putString("rank_code", c20689215qp.LJII);
        bundle.putString("city_code", c20689215qp.LJI);
        if (c20689215qp.LJIIIIZZ == 1) {
            z = true;
        } else {
            z = false;
        }
        bundle.putBoolean("can_switch", z);
        bundle.putString("update_time", c20689215qp.LJ);
        bundle.putSerializable("cover_url", c20689215qp.LJFF);
        bundle.putSerializable("video_cover", c20689215qp.LJFF);
        PoiRankSharePackage poiRankSharePackage = new PoiRankSharePackage(builder, c20689215qp);
        SharePanelConfig.Builder builder2 = new SharePanelConfig.Builder();
        ShareDependService.LIZ.getClass();
        C20664215mn.LIZ(builder2, C1081320e8V.LIZ().LJJJI(poiRankSharePackage, "", -1, null));
        ShareProxyService.shareService().injectUniversalConfig(builder2, activity, true);
        WechatChannel wechatChannel = new WechatChannel();
        PoiRankCommandParams poiRankCommandParams = PoiRankCommandParams.INSTANCE;
        builder2.addChannel(new CommandSharePlatformChannel(33, poiRankSharePackage, wechatChannel, (C20662215mT) null, poiRankCommandParams));
        builder2.addChannel(new CommandSharePlatformChannel(33, poiRankSharePackage, new WechatMomentChannel(), (C20662215mT) null, poiRankCommandParams));
        builder2.addChannel(new CommandSharePlatformChannel(33, poiRankSharePackage, new QQChannel(), (C20662215mT) null, poiRankCommandParams));
        builder2.addChannel(new CommandSharePlatformChannel(33, poiRankSharePackage, new QzoneChannel(), (C20662215mT) null, poiRankCommandParams));
        builder2.addChannel(new CommandSharePlatformChannel(33, poiRankSharePackage, new WeiboChannel(activity, null, 2, null), (C20662215mT) null, poiRankCommandParams));
        builder2.addSheetAction(new BaseCopyAction(33, "", true));
        builder2.sharePackage(poiRankSharePackage);
        builder2.setSchemeType(33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C1081320e8V.LIZ().LJIIIIZZ(activity, builder2.build(), R.style.__res_0x7f120718));
    }
}
