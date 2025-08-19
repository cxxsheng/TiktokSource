package X;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ssposter.model.TicketGenerateResponse;
import com.bytedance.android.livesdk.chatroom.ssposter.model.TicketInfo;
import com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper;
import com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS428S0000000_15;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0s5e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1617710s5e extends BaseQrCodeShareHelper implements ILiveQrCodeShareHelper {
    public final IUser LJII;
    public boolean LJIIIIZZ;
    public String LJIIIZ;

    @Override // com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper
    public final float LJIILL() {
        return 280.0f;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d41a3;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper
    public final int LJIJ() {
        return R.layout.__res_0x7f0d41a3;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper
    public final String LJIJI() {
        return "TicketQrCodeShareHelper";
    }

    @Override // com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper, X.InterfaceC1618870s7W
    public final int LJIIIZ() {
        if (this.LJIIIIZZ) {
            return R.id.ul1;
        }
        return 0;
    }

    public C1617710s5e() {
        IUser currentUser;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUser = interfaceC1485280oe3User.getCurrentUser();
        } else {
            currentUser = null;
        }
        this.LJII = currentUser;
        this.LJIIIIZZ = true;
        this.LJIIIZ = "";
        List<C1617730s5g> list = CollectionsKt__CollectionsKt.listOf((Object[]) new C1617730s5g[]{new C1617730s5g(new ALambdaS914S0100000_30(this, 1072)), new C1617730s5g(new ALambdaS890S0100000_6(this, 552))});
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZJ = list;
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final String getRelatedReviewContent() throws JSONException {
        IImageModel avatarThumb;
        String uri;
        String nickName;
        JSONArray jSONArray = new JSONArray();
        IUser iUser = this.LJII;
        if (iUser != null && (nickName = iUser.getNickName()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("biz", ProfileManager.VERSION);
            jSONObject.put(MiPushMessage.KEY_CONTENT, nickName);
            jSONArray.put(jSONObject);
        }
        IUser iUser2 = this.LJII;
        if (iUser2 != null && (avatarThumb = iUser2.getAvatarThumb()) != null && (uri = avatarThumb.getUri()) != null) {
            if (StringsKt__StringsJVMKt.startsWith$default(uri, "100x100/", false, 2, null)) {
                uri = StringsKt__StringsJVMKt.replaceFirst$default(uri, "100x100/", "", false, 4, (Object) null);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("biz", "4");
            jSONObject2.put(MiPushMessage.KEY_CONTENT, uri);
            jSONArray.put(jSONObject2);
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final void setSavePicBitmap(Bitmap bitmap) {
        ILiveQrCodeShareHelper.DefaultImpls.setSavePicBitmap(this, bitmap);
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final void LIZ(String matchSchedule) {
        Intrinsics.checkNotNullParameter(matchSchedule, "matchSchedule");
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final void LIZLLL(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final void LJI(ImageModel raceLogo) {
        Intrinsics.checkNotNullParameter(raceLogo, "raceLogo");
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final void LJII(ImageModel imageModel) {
        Intrinsics.checkNotNullParameter(imageModel, "imageModel");
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final void LJIIIIZZ(String matchTiming) {
        Intrinsics.checkNotNullParameter(matchTiming, "matchTiming");
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final Object LJFF(String json) {
        TicketGenerateResponse ticketGenerateResponse;
        boolean z;
        TicketInfo ticketInfo;
        List<ImageModel> backUpImageList;
        ImageModel imageModel;
        String str;
        IImageModel avatarThumb;
        List<ImageModel> ticketImgList;
        Long template;
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            ticketGenerateResponse = (TicketGenerateResponse) GsonHelper.get().fromJson(json, TicketGenerateResponse.class);
            if (ticketGenerateResponse == null) {
                ticketGenerateResponse = new TicketGenerateResponse();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ssp.uti.tic2", "seticj", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("transfer json error， json：");
            sb.append(json);
            ALogger.e("ticket_share", StringBuilderCache.release(sb), e);
            ticketGenerateResponse = new TicketGenerateResponse();
        }
        TicketInfo ticketInfo2 = ticketGenerateResponse.getTicketInfo();
        if (ticketInfo2 != null && (template = ticketInfo2.getTemplate()) != null && template.longValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        this.LJIIIIZZ = z;
        TicketInfo ticketInfo3 = ticketGenerateResponse.getTicketInfo();
        if ((ticketInfo3 != null && (ticketImgList = ticketInfo3.getTicketImgList()) != null && (imageModel = (ImageModel) CollectionsKt___CollectionsKt.firstOrNull((List) ticketImgList)) != null) || ((ticketInfo = ticketGenerateResponse.getTicketInfo()) != null && (backUpImageList = ticketInfo.getBackUpImageList()) != null && (imageModel = (ImageModel) CollectionsKt___CollectionsKt.firstOrNull((List) backUpImageList)) != null)) {
            LJIL(CollectionsKt__CollectionsKt.mutableListOf(new C1617770s5k(imageModel, null)));
        }
        List<String> seqStr = ticketGenerateResponse.getSeqStr();
        if (seqStr == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) seqStr)) == null) {
            str = "";
        }
        this.LJIIIZ = str;
        ArrayList arrayList = new ArrayList();
        IUser iUser = this.LJII;
        if (iUser != null && (avatarThumb = iUser.getAvatarThumb()) != null) {
            Object objLIZ = ModelUtilsKt.LIZ(ImageModel.class, avatarThumb);
            Intrinsics.checkNotNull(objLIZ);
            arrayList.add(new C1617750s5i((ImageModel) objLIZ, AFLambdaS428S0000000_15.get$arr$(5)));
        }
        this.LIZIZ = arrayList;
        return ticketGenerateResponse;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper
    public final void LJIIJJI(View view, final Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        final ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ujw);
        if (imageView != null) {
            MainThreadPostUtils.LJ(new Runnable() { // from class: X.0QMa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    imageView.setImageBitmap(bitmap);
                }
            });
        }
    }
}
