package X;

import android.graphics.drawable.Drawable;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.browser.jsbridge.base.GetVipPanelCustomBackgroundResultModel;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IThemeShowArea;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nrs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1455410nrs extends AbstractC1412130mk4<C1455430nru, GetVipPanelCustomBackgroundResultModel> implements InterfaceC1480980oX7 {
    public final Fragment a;
    public C0Q7I b;
    public final Integer c;

    @Override // X.InterfaceC1480980oX7
    public final /* synthetic */ void onCustomEmojiPicked(String str, int i) {
    }

    @Override // X.InterfaceC1480980oX7
    public final void onPicked(String filePath, String originDate, IThemeShowArea iThemeShowArea, C0QAJ c0qaj, int i) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(originDate, "originDate");
    }

    @Override // X.InterfaceC1480980oX7
    public final /* synthetic */ void onVipEmojiTemplatePicked(Drawable drawable, String str) {
    }

    @Override // X.InterfaceC1480980oX7
    public final void onCanceled() {
        GetVipPanelCustomBackgroundResultModel getVipPanelCustomBackgroundResultModel = new GetVipPanelCustomBackgroundResultModel();
        getVipPanelCustomBackgroundResultModel.LIZ(GetVipPanelCustomBackgroundResultModel.Code.Success);
        getVipPanelCustomBackgroundResultModel.LIZIZ(new C1455450nrw());
        getVipPanelCustomBackgroundResultModel.LIZJ("On pick canceled.");
        finishWithResult(getVipPanelCustomBackgroundResultModel);
    }

    public C1455410nrs(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.c = new SSettingKey<Integer>() { // from class: X.0nrv
        }.getValue();
    }

    @Override // X.InterfaceC1480980oX7
    public final void onError(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        GetVipPanelCustomBackgroundResultModel getVipPanelCustomBackgroundResultModel = new GetVipPanelCustomBackgroundResultModel();
        getVipPanelCustomBackgroundResultModel.LIZ(GetVipPanelCustomBackgroundResultModel.Code.Success);
        getVipPanelCustomBackgroundResultModel.LIZIZ(new C1455450nrw());
        getVipPanelCustomBackgroundResultModel.LIZJ(errorMsg);
        finishWithResult(getVipPanelCustomBackgroundResultModel);
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1455430nru params = (C1455430nru) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        ILiveSDKService iLiveSDKService = (ILiveSDKService) ServiceManager.LJIIJ(ILiveSDKService.class);
        Fragment fragment = this.a;
        Integer minLength = this.c;
        Intrinsics.checkNotNullExpressionValue(minLength, "minLength");
        int iIntValue = minLength.intValue();
        Integer minLength2 = this.c;
        Intrinsics.checkNotNullExpressionValue(minLength2, "minLength");
        int iIntValue2 = minLength2.intValue();
        Integer minLength3 = this.c;
        Intrinsics.checkNotNullExpressionValue(minLength3, "minLength");
        int iIntValue3 = minLength3.intValue();
        Integer minLength4 = this.c;
        Intrinsics.checkNotNullExpressionValue(minLength4, "minLength");
        C0Q7I c0q7iCreateImagePicker = iLiveSDKService.createImagePicker(null, fragment, "upload_custom_vip_panel", iIntValue, iIntValue2, iIntValue3, minLength4.intValue(), this, null, null);
        this.b = c0q7iCreateImagePicker;
        if (c0q7iCreateImagePicker != null) {
            String strLIZIZ = params.LIZIZ();
            String str = "";
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            String strLIZ = params.LIZ();
            if (strLIZ != null) {
                str = strLIZ;
            }
            C1480900oWz c1480900oWz = (C1480900oWz) c0q7iCreateImagePicker;
            c1480900oWz.LJFF = String.valueOf(System.currentTimeMillis());
            c1480900oWz.LJIJ = strLIZIZ;
            c1480900oWz.LJIJI = str;
            C1480860oWv.LJIIJJI(c1480900oWz.LIZ, c1480900oWz.LIZJ, 40010, C1480900oWz.LJJII, null);
            C2359291HGy.LIZLLL().sendLog("livesdk_livevip_cover_set_page_upload_album_show", MapsKt__MapsKt.mapOf(TuplesKt.to("request_page", strLIZIZ), TuplesKt.to("cover_status", str)), Room.class);
        }
    }

    @Override // X.InterfaceC1480980oX7
    public final void onCustomPanelPicked(String portrait, String background, String message) {
        Intrinsics.checkNotNullParameter(portrait, "portrait");
        Intrinsics.checkNotNullParameter(background, "background");
        Intrinsics.checkNotNullParameter(message, "message");
        GetVipPanelCustomBackgroundResultModel getVipPanelCustomBackgroundResultModel = new GetVipPanelCustomBackgroundResultModel();
        getVipPanelCustomBackgroundResultModel.LIZ(GetVipPanelCustomBackgroundResultModel.Code.Success);
        C1455450nrw c1455450nrw = new C1455450nrw();
        c1455450nrw.LIZIZ(portrait);
        c1455450nrw.LIZ(background);
        getVipPanelCustomBackgroundResultModel.LIZIZ(c1455450nrw);
        getVipPanelCustomBackgroundResultModel.LIZJ(message);
        finishWithResult(getVipPanelCustomBackgroundResultModel);
    }
}
