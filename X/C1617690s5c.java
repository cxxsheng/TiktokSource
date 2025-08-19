package X;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.EpisodeBasicInfo;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.MatchRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.MatchTabFrame;
import com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;
import kotlin.jvm.internal.AFLambdaS428S0000000_15;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS940S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s5c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1617690s5c extends BaseQrCodeShareHelper implements ILiveQrCodeShareHelper {
    public String LJII = "";
    public String LJIIIIZZ = "";
    public final String LJIIIZ;

    @Override // com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper
    public final float LJIILL() {
        return 280.0f;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d3f3a;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper
    public final int LJIJ() {
        return R.layout.__res_0x7f0d3f3b;
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final String getRelatedReviewContent() {
        return "";
    }

    public C1617690s5c() {
        InterfaceC1725406iX interfaceC1725406iXLIZLLL;
        String backgroundColor;
        InterfaceC1162704Zy<Episode> episode;
        Episode value;
        EpisodeBasicInfo episodeBasicInfo;
        InterfaceC1725406iX interfaceC1725406iXLIZLLL2;
        InterfaceC1162704Zy<Episode> episode2;
        Episode value2;
        IBaseUser owner;
        IImageModel avatarThumb;
        ImageModel avatarThumb2;
        InterfaceC1725406iX interfaceC1725406iXLIZLLL3;
        InterfaceC1162704Zy<Episode> episode3;
        Episode value3;
        EpisodeBasicInfo episodeBasicInfo2;
        IImageModel shareIcon;
        ImageModel imageModel;
        InterfaceC1725406iX interfaceC1725406iXLIZLLL4;
        InterfaceC1162704Zy<Episode> episode4;
        Episode value4;
        IImageModel iImageModel;
        ImageModel imageModel2;
        InterfaceC1162204Zt<Room> room;
        Room value5;
        InterfaceC1162204Zt<Room> room2;
        Room value6;
        EpisodeExtraInfo episodeExtraInfo;
        MatchRoomInfo matchRoomInfo;
        IImageModel shareIcon2;
        InterfaceC1162204Zt<Room> room3;
        Room value7;
        User owner2;
        InterfaceC1162204Zt<Room> room4;
        Room value8;
        EpisodeExtraInfo episodeExtraInfo2;
        MatchRoomInfo matchRoomInfo2;
        MatchTabFrame matchTabFrame;
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if ((roomContextLIZLLL == null || (room4 = roomContextLIZLLL.getRoom()) == null || (value8 = room4.getValue()) == null || (episodeExtraInfo2 = value8.episodeExtra) == null || (matchRoomInfo2 = episodeExtraInfo2.matchRoomInfo) == null || (matchTabFrame = matchRoomInfo2.getMatchTabFrame()) == null || (backgroundColor = matchTabFrame.getBackgroundColor()) == null) && ((interfaceC1725406iXLIZLLL = C1756906nc.LIZLLL(null)) == null || (episode = ((ReplayDataContext) interfaceC1725406iXLIZLLL).getEpisode()) == null || (value = episode.getValue()) == null || (episodeBasicInfo = value.episodeBasicInfo) == null || (backgroundColor = episodeBasicInfo.getBackgroundColor()) == null)) {
            backgroundColor = "#161734";
        }
        this.LJIIIZ = backgroundColor;
        List<C1617730s5g> list = CollectionsKt__CollectionsKt.listOf((Object[]) new C1617730s5g[]{new C1617730s5g(new ALambdaS887S0100000_3(this, 422)), new C1617730s5g(new ALambdaS887S0100000_3(this, 423)), new C1617730s5g(new ALambdaS914S0100000_30(this, 1070)), new C1617730s5g(new ALambdaS914S0100000_30(this, 1071))});
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZJ = list;
        ArrayList arrayList = new ArrayList();
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if ((roomContextLIZLLL2 != null && (room3 = roomContextLIZLLL2.getRoom()) != null && (value7 = room3.getValue()) != null && (owner2 = value7.getOwner()) != null && (avatarThumb2 = owner2.getAvatarThumb()) != null) || ((interfaceC1725406iXLIZLLL2 = C1756906nc.LIZLLL(null)) != null && (episode2 = ((ReplayDataContext) interfaceC1725406iXLIZLLL2).getEpisode()) != null && (value2 = episode2.getValue()) != null && (owner = value2.getOwner()) != null && (avatarThumb = owner.getAvatarThumb()) != null && (avatarThumb2 = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, avatarThumb)) != null)) {
            arrayList.add(new C1617750s5i(avatarThumb2, AFLambdaS428S0000000_15.get$arr$(4)));
        }
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if ((roomContextLIZLLL3 != null && (room2 = roomContextLIZLLL3.getRoom()) != null && (value6 = room2.getValue()) != null && (episodeExtraInfo = value6.episodeExtra) != null && (matchRoomInfo = episodeExtraInfo.matchRoomInfo) != null && (shareIcon2 = matchRoomInfo.getShareIcon()) != null && (imageModel = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, shareIcon2)) != null) || ((interfaceC1725406iXLIZLLL3 = C1756906nc.LIZLLL(null)) != null && (episode3 = ((ReplayDataContext) interfaceC1725406iXLIZLLL3).getEpisode()) != null && (value3 = episode3.getValue()) != null && (episodeBasicInfo2 = value3.episodeBasicInfo) != null && (shareIcon = episodeBasicInfo2.getShareIcon()) != null && (imageModel = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, shareIcon)) != null)) {
            arrayList.add(new C1617750s5i(imageModel, AFLambdaS414S0000000_1.get$arr$(0)));
        }
        RoomContext roomContextLIZLLL4 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if ((roomContextLIZLLL4 != null && (room = roomContextLIZLLL4.getRoom()) != null && (value5 = room.getValue()) != null && (imageModel2 = value5.background) != null) || ((interfaceC1725406iXLIZLLL4 = C1756906nc.LIZLLL(null)) != null && (episode4 = ((ReplayDataContext) interfaceC1725406iXLIZLLL4).getEpisode()) != null && (value4 = episode4.getValue()) != null && (iImageModel = value4.background) != null && (imageModel2 = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iImageModel)) != null)) {
            arrayList.add(new C1617750s5i(imageModel2, new ALambdaS940S0100000_3(this, 3)));
        }
        this.LIZIZ = arrayList;
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final void setSavePicBitmap(Bitmap bitmap) {
        ILiveQrCodeShareHelper.DefaultImpls.setSavePicBitmap(this, bitmap);
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final void LIZ(String matchSchedule) {
        Intrinsics.checkNotNullParameter(matchSchedule, "matchSchedule");
        this.LJII = matchSchedule;
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final Object LJFF(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        return null;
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
        this.LJIIIIZZ = matchTiming;
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final void LIZLLL(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        LJIL(CollectionsKt__CollectionsKt.mutableListOf(new C1617770s5k(new ImageModel(), bitmap)));
    }

    public static void LJJII(View view, boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uhb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        UtilityKotlinExtentionsKt.LJJIFFI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, z);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ug4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        UtilityKotlinExtentionsKt.LJJIFFI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, z);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper
    public final void LJIIJJI(final View view, final Bitmap bitmap, final boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        final ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ujw);
        if (imageView != null) {
            MainThreadPostUtils.LJ(new Runnable() { // from class: X.0700
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    float fLJIIIZ = (UtilityKotlinExtentionsKt.LJIIIZ(240.0f) - 2) / bitmap.getWidth();
                    Matrix matrix = new Matrix();
                    matrix.postScale(fLJIIIZ, fLJIIIZ);
                    Bitmap bitmap2 = bitmap;
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap2, 0, 0, bitmap2.getWidth(), bitmap.getHeight(), matrix, true);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    if (!z) {
                        int iLJIIIZ = (int) UtilityKotlinExtentionsKt.LJIIIZ(289.0f);
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight() > iLJIIIZ) {
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), iLJIIIZ);
                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                            C1617690s5c c1617690s5c = this;
                            View view2 = view;
                            c1617690s5c.getClass();
                            C1617690s5c.LJJII(view2, true);
                        } else {
                            C1617690s5c c1617690s5c2 = this;
                            View view3 = view;
                            c1617690s5c2.getClass();
                            C1617690s5c.LJJII(view3, false);
                        }
                    }
                    imageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                }
            });
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uhf);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.LJIIIZ)));
        }
    }
}
