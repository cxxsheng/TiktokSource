package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.dux.button.DuxButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.data.AwemeModelManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.panel.flashmob.FlashMobFeedUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.StickerVideoConfig;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0koW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338010koW extends AbstractC1337230knG {
    public final C1338030koY G3;

    @Override // X.AbstractC1337230knG, X.AbstractC1338620kpV, X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // X.AbstractC1337230knG
    public final void C() {
        DuxButton duxButton = this.V2;
        if (duxButton != null) {
            duxButton.setIconResource(R.drawable.__res_0x7f081776);
        }
        DuxButton duxButton2 = this.V2;
        if (duxButton2 != null) {
            duxButton2.setText(getContext().getString(R.string.__res_0x7f1123db));
        }
    }

    @Override // X.AbstractC1337230knG
    public final void D() {
        DuxButton duxButton = this.o3;
        if (duxButton != null) {
            duxButton.setIconResource(R.drawable.__res_0x7f081778);
        }
        DuxButton duxButton2 = this.o3;
        if (duxButton2 != null) {
            duxButton2.setText(getContext().getString(R.string.__res_0x7f112412));
        }
    }

    @Override // X.AbstractC1337230knG
    public final void A() {
        InteractStickerStruct interactStickerStruct;
        String aid;
        String str;
        String str2;
        String strLIZ;
        FlashMobInfoStruct flashMobInfoStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        List<InteractStickerStruct> interactStickerStructs;
        Object next;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Aweme currentAweme = getCurrentAweme();
        FeedParam feedParam = this.P2;
        C1338030koY c1338030koY = this.G3;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        String str3 = null;
        if (currentAweme != null && (interactStickerStructs = currentAweme.getInteractStickerStructs()) != null) {
            Iterator<T> it = interactStickerStructs.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((InteractStickerStruct) next).getType() == 24) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            interactStickerStruct = (InteractStickerStruct) next;
        } else {
            interactStickerStruct = null;
        }
        StickerVideoConfig stickerVideoConfig = new StickerVideoConfig();
        FlashMobExtraData flashMobExtraData = new FlashMobExtraData(null, null, null, null, null, null, null, null, null);
        flashMobExtraData.setMode(0);
        flashMobExtraData.setAutoTitle(Boolean.FALSE);
        stickerVideoConfig.setFlashMobExtraData(flashMobExtraData);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        FlashMobFeedUtils.LIZIZ(context, currentAweme, stickerVideoConfig, "flash_mob_page_new_feed", "flash_mob_detail", string, true, c1338030koY, feedParam);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "flash_mob_detail");
        eventMapBuilderNewBuilder.appendParam("creation_id", string);
        eventMapBuilderNewBuilder.appendParam("shoot_way", "flash_mob_page_new_feed");
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        HashMap<String, String> map = feedParam.logExtra;
        if (map != null) {
            str = map.get("shoot_enter_detail_method");
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("shoot_enter_detail_method", str);
        if (interactStickerStruct != null && (flashMobInfoStruct2 = interactStickerStruct.flashMobInfo) != null) {
            str2 = flashMobInfoStruct2.text;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("flash_mob_title", str2);
        if (interactStickerStruct != null && (flashMobInfoStruct = interactStickerStruct.flashMobInfo) != null) {
            str3 = flashMobInfoStruct.id;
        }
        eventMapBuilderNewBuilder.appendParam("flash_mob_id", str3);
        eventMapBuilderNewBuilder.appendParam("previous_page", feedParam.getPreviousPage());
        eventMapBuilderNewBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
        AwemeModelManager.LIZ.getClass();
        eventMapBuilderNewBuilder.appendParam("last_group_id", AwemeModelManager.LIZ().LIZ);
        if (c1338030koY != null && (strLIZ = c1338030koY.LIZ()) != null) {
            if (strLIZ.length() == 0) {
                strLIZ = "{}";
            }
            JSONObject jSONObject = new JSONObject(strLIZ);
            String strOptString = jSONObject.optString("inspire_id");
            if (strOptString != null) {
                eventMapBuilderNewBuilder.appendParam("inspire_id", strOptString);
            }
            String strOptString2 = jSONObject.optString("inspire_type");
            if (strOptString2 != null) {
                eventMapBuilderNewBuilder.appendParam("inspire_type", strOptString2);
            }
            String strOptString3 = jSONObject.optString("inspire_channel");
            if (strOptString3 != null) {
                eventMapBuilderNewBuilder.appendParam("inspire_channel", strOptString3);
            }
        }
        IExternalService.Companion.asyncSpi(null).execute(new ALambdaS893S0100000_9(eventMapBuilderNewBuilder, 246));
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x02a3  */
    @Override // X.AbstractC1337230knG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void B() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1338010koW.B():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1338010koW(FeedParam _feedParam, C1338030koY c1338030koY) {
        super(_feedParam);
        Intrinsics.checkNotNullParameter(_feedParam, "_feedParam");
        this.G3 = c1338030koY;
    }

    public static Uri E(Uri uri, String str) {
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        builderBuildUpon.clearQuery();
        Intrinsics.checkNotNull(queryParameterNames);
        for (String str2 : queryParameterNames) {
            if (Intrinsics.areEqual(str2, "config")) {
                builderBuildUpon.appendQueryParameter(str2, str);
            } else {
                List<String> queryParameters = uri.getQueryParameters(str2);
                Intrinsics.checkNotNullExpressionValue(queryParameters, "getQueryParameters(...)");
                Iterator<T> it = queryParameters.iterator();
                while (it.hasNext()) {
                    builderBuildUpon.appendQueryParameter(str2, (String) it.next());
                }
            }
        }
        Uri uriBuild = builderBuildUpon.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }
}
