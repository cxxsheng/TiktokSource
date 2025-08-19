package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.anchor.BdpAnchorConfig;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.anchor.BdpAnchorService;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J8S, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J8S implements BdpAnchorService {
    public final String a = "添加到视频";
    public final String b = "将此页添加到直播";
    public final String c = "删除添加";

    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.anchor.BdpAnchorService
    public final BdpAnchorConfig getAnchorConfig(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        SchemaInfo schemeInfo = appContext.getAppInfo().getSchemeInfo();
        if (schemeInfo == null) {
            return null;
        }
        String scene = schemeInfo.getScene();
        String customField = schemeInfo.getCustomField("anchorAction");
        if (customField == null) {
            customField = "ADD";
        }
        BdpAnchorConfig.Builder builder = new BdpAnchorConfig.Builder();
        builder.setBackgroundColor("#FE2C55");
        builder.setAction(customField);
        builder.setExtra(scene);
        if (!Intrinsics.areEqual(scene, MicroConstants.Scene.PUBLISH_ANCHOR_POINT) && !Intrinsics.areEqual(scene, MicroConstants.Scene.PUBLISH_PAGE)) {
            if (!Intrinsics.areEqual(scene, MicroConstants.Scene.LIVE_ANCHOR_POINT) || appContext.getAppInfo().isGame()) {
                return null;
            }
            if (Intrinsics.areEqual(customField, "REMOVE")) {
                builder.setTitle(this.c);
            } else {
                builder.setTitle(this.b);
            }
            HashMap<String, String> map = new HashMap<>();
            map.put("prePlainText", "\n您正在使用直播间小程序分享功能，使用前请仔细阅读并同意\n");
            map.put("postPlainText", "");
            map.put("gravity", "17");
            map.put("linkText", "《小程序分享功能服务条款》");
            map.put("linkColor", "#04498d");
            map.put("linkAddr", "https://aweme.snssdk.com/falcon/ecommerce/rn/aggrement/micro_modal_legal_terms");
            builder.setNeedShowAuthDialog(true);
            builder.setAuthDialogText(map);
            builder.setPopupWindowListener(new BdpAnchorConfig.PopupWindowListener() { // from class: X.0J8T
                @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.anchor.BdpAnchorConfig.PopupWindowListener
                public final void onCancel(HashMap<String, String> liveMp) {
                    Intrinsics.checkNotNullParameter(liveMp, "liveMp");
                    this.LIZ.getClass();
                    liveMp.put("eventName", "onCancel");
                    BdpPool.execute(new ALambdaS842S0100000_11(liveMp, (HashMap<String, String>) 485));
                }

                @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.anchor.BdpAnchorConfig.PopupWindowListener
                public final void onConfirm(HashMap<String, String> liveMp) {
                    Intrinsics.checkNotNullParameter(liveMp, "liveMp");
                    this.LIZ.getClass();
                    liveMp.put("eventName", "onConfirm");
                    BdpPool.execute(new ALambdaS842S0100000_11(liveMp, (HashMap<String, String>) 485));
                }

                @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.anchor.BdpAnchorConfig.PopupWindowListener
                public final void onShow(HashMap<String, String> liveMp) {
                    Intrinsics.checkNotNullParameter(liveMp, "liveMp");
                    this.LIZ.getClass();
                    liveMp.put("eventName", "onShow");
                    BdpPool.execute(new ALambdaS842S0100000_11(liveMp, (HashMap<String, String>) 485));
                }
            });
            return builder.build();
        }
        builder.setTitle(this.a);
        builder.setAction("ADD");
        builder.setChannel(UGCMonitor.TYPE_VIDEO);
        return builder.build();
    }
}
