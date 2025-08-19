package com.bytedance.android.live.browser.jsbridge.upload;

import X.AbstractC1411940mjl;
import X.C04YG;
import X.C0Q7I;
import X.C0QAJ;
import X.C12M5;
import X.C1455460nrx;
import X.C1480860oWv;
import X.C1480900oWz;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C2520509nU;
import X.InterfaceC1162204Zt;
import X.InterfaceC1480980oX7;
import X.InterfaceC1485280oe3;
import Y.AConsumerS117S0100000_30;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.browser.jsbridge.base.CropAndUploadEmojiResultModel;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.profit.api.IProfitServiceExternal;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LIVE_UPLOAD_EMOJI_PICKED_MIN_WIDTH;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IThemeShowArea;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedFile;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.disposables.Disposable;
import java.io.File;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS80S0201000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class CropAndUploadEmojiMethod extends AbstractC1411940mjl<C1455460nrx, CropAndUploadEmojiResultModel> implements InterfaceC1480980oX7 {
    public final Fragment a;
    public Disposable b;
    public C0Q7I c;
    public String d;
    public String e;
    public final String f;

    @Override // X.InterfaceC1480980oX7
    public final /* synthetic */ void onCustomPanelPicked(String str, String str2, String str3) {
    }

    @Override // X.InterfaceC1480980oX7
    public final /* synthetic */ void onError(String str) {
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
        CropAndUploadEmojiResultModel cropAndUploadEmojiResultModel = new CropAndUploadEmojiResultModel();
        cropAndUploadEmojiResultModel.LIZ(CropAndUploadEmojiResultModel.Code.Success);
        cropAndUploadEmojiResultModel.LIZIZ(0);
        finishWithResult(cropAndUploadEmojiResultModel);
    }

    public CropAndUploadEmojiMethod(Fragment fragment) {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String currentUserIdStr;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.d = "";
        this.e = "";
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        this.f = (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) ? "0" : currentUserIdStr;
    }

    @Override // X.InterfaceC1480980oX7
    public final void onCustomEmojiPicked(String str, final int i) {
        File file = new File(str);
        MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
        multipartTypedOutput.addPart("file", new TypedFile("multipart/form-data", file));
        final long jUptimeMillis = SystemClock.uptimeMillis();
        final int length = (int) (file.length() / 1024);
        this.b = ((IProfitServiceExternal) ServiceManager.LJIIJ(IProfitServiceExternal.class)).uploadVipCustomEmoji(i, this.e, multipartTypedOutput).subscribe(new AConsumerS117S0100000_30((Function1) new Function1<C12M5<C2520509nU>, Unit>() { // from class: com.bytedance.android.live.browser.jsbridge.upload.CropAndUploadEmojiMethod.onCustomEmojiPicked.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C12M5<C2520509nU> c12m5) {
                boolean z;
                String str2;
                String idStr;
                String str3;
                InterfaceC1162204Zt<Room> room;
                Room value;
                ((IProfitServiceExternal) ServiceManager.LJIIJ(IProfitServiceExternal.class)).getPrivilegeSlardarMonitor().LJI(length, SystemClock.uptimeMillis() - jUptimeMillis, this.f);
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f1194c4));
                CropAndUploadEmojiMethod cropAndUploadEmojiMethod = this;
                int i2 = i;
                String str4 = cropAndUploadEmojiMethod.e;
                String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
                if (str4.length() > 0 && !Intrinsics.areEqual(currentUserIdStr, str4)) {
                    z = true;
                } else {
                    str4 = currentUserIdStr;
                    z = false;
                }
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                Pair[] pairArr = new Pair[6];
                pairArr[0] = TuplesKt.to("anchor_id", str4);
                if (z) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                pairArr[1] = TuplesKt.to("is_admin", str2);
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null || (idStr = value.getIdStr()) == null) {
                    idStr = "";
                }
                pairArr[2] = TuplesKt.to("room_id", idStr);
                pairArr[3] = TuplesKt.to("request_page", cropAndUploadEmojiMethod.d);
                if (i2 == 0) {
                    str3 = "4:3";
                } else {
                    str3 = "3:1";
                }
                pairArr[4] = TuplesKt.to("emoji_scale", str3);
                pairArr[5] = TuplesKt.to("emoji_type", "album");
                iLiveLoggerLIZLLL.sendLog("livesdk_livevip_anchor_emoji_upload_success", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
                CropAndUploadEmojiMethod cropAndUploadEmojiMethod2 = this;
                CropAndUploadEmojiResultModel cropAndUploadEmojiResultModel = new CropAndUploadEmojiResultModel();
                cropAndUploadEmojiResultModel.LIZ(CropAndUploadEmojiResultModel.Code.Success);
                cropAndUploadEmojiResultModel.LIZIZ(1);
                cropAndUploadEmojiMethod2.finishWithResult(cropAndUploadEmojiResultModel);
                return Unit.INSTANCE;
            }
        }, 344), new AConsumerS117S0100000_30((Function1) new ALambdaS80S0201000_30(this, length, file, 3), 344));
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1455460nrx params = (C1455460nrx) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Integer value = LIVE_UPLOAD_EMOJI_PICKED_MIN_WIDTH.INSTANCE.getValue();
        Integer value2 = new SSettingKey<Integer>() { // from class: X.04V5
            {
                Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT);
            }
        }.getValue();
        ILiveSDKService iLiveSDKService = (ILiveSDKService) ServiceManager.LJIIJ(ILiveSDKService.class);
        Fragment fragment = this.a;
        Intrinsics.checkNotNull(value);
        int iIntValue = value.intValue();
        Intrinsics.checkNotNull(value2);
        C0Q7I c0q7iCreateImagePicker = iLiveSDKService.createImagePicker(null, fragment, "upload_custom_emoji", iIntValue, value2.intValue(), value.intValue(), value2.intValue(), this, null, null);
        this.c = c0q7iCreateImagePicker;
        String str = "";
        if (c0q7iCreateImagePicker != null) {
            String strLIZIZ = params.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            C1480900oWz c1480900oWz = (C1480900oWz) c0q7iCreateImagePicker;
            c1480900oWz.LJFF = String.valueOf(System.currentTimeMillis());
            c1480900oWz.LJIJ = strLIZIZ;
            C1480860oWv.LJIIL(c1480900oWz.LIZ, c1480900oWz.LIZJ, 40005, C1480900oWz.LJJII, new String[0]);
        }
        String strLIZIZ2 = params.LIZIZ();
        if (strLIZIZ2 == null) {
            strLIZIZ2 = "";
        }
        this.d = strLIZIZ2;
        String strLIZ = params.LIZ();
        if (strLIZ != null) {
            str = strLIZ;
        }
        this.e = str;
    }
}
