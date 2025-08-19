package X;

import android.database.Cursor;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeSettingViewModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperPreviewData;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperPreviewDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAlbumSendLimitExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGifLimitSetting;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBg;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.exview.ExTextView;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lrm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560470Lrm extends MediaChooseViewHolder2 {
    public static final /* synthetic */ int r = 0;
    public ExTextView p;
    public FragmentManager q;

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2, X.C574150MXa
    public final void k2() {
        this.n = true;
        super.k2();
        Object objH2 = h2(R.id.lh_);
        Intrinsics.checkNotNullExpressionValue(objH2, "findViewById(...)");
        ExTextView exTextView = (ExTextView) objH2;
        Intrinsics.checkNotNullParameter(exTextView, "<set-?>");
        this.p = exTextView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2
    public final void s2(View view) {
        PhotoParam photoParamConvertToPhotoParam$default;
        String str;
        int scene = this.a.f.getScene();
        Map<String, String> map = null;
        switch (scene) {
            case 4:
            case 6:
                IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("WallpaperSettingDialogFragment bind chatRoomFragment : ");
                sb.append(this.q);
                sb.append(" ， click media");
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                FragmentActivity fragmentActivityI2 = i2();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityI2, "getActivity(...)");
                MediaModel mediaModel = this.i;
                String fromConversationId = this.a.f.getFromConversationId();
                Map<String, String> extraParams = this.a.f.getExtraParams();
                if (extraParams != null) {
                    str = extraParams.get("enter_from");
                } else {
                    str = null;
                }
                FragmentManager supportFragmentManager = this.q;
                if (mediaModel != null && fromConversationId != null) {
                    if (scene == 6) {
                        if (fragmentActivityI2 instanceof FragmentActivity) {
                            C552980Lfh c552980Lfh = WallpaperPreviewDialogFragment.Companion;
                            WallpaperPreviewData wallpaperPreviewData = new WallpaperPreviewData();
                            wallpaperPreviewData.setScene(1);
                            wallpaperPreviewData.setPhotoParam(MediaModel.convertToPhotoParam$default(mediaModel, false, 1, null));
                            c552980Lfh.getClass();
                            WallpaperPreviewDialogFragment wallpaperPreviewDialogFragmentLIZ = C552980Lfh.LIZ(wallpaperPreviewData, fromConversationId, str, supportFragmentManager);
                            if (wallpaperPreviewDialogFragmentLIZ != null) {
                                if (supportFragmentManager == null) {
                                    supportFragmentManager = fragmentActivityI2.getSupportFragmentManager();
                                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                                }
                                wallpaperPreviewDialogFragmentLIZ.show(supportFragmentManager, "WallpaperPreviewDialogFragment");
                                break;
                            }
                        }
                    } else {
                        WallpaperPreviewData wallpaperPreviewData2 = new WallpaperPreviewData();
                        wallpaperPreviewData2.setScene(1);
                        wallpaperPreviewData2.setPhotoParam(MediaModel.convertToPhotoParam$default(mediaModel, false, 1, null));
                        C553040Lfn.LIZ(fragmentActivityI2, wallpaperPreviewData2, fromConversationId, 2022, "chat_setting");
                        break;
                    }
                }
                break;
            case 5:
                t2();
                break;
            case 7:
                FragmentActivity fragmentActivityI22 = i2();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityI22, "getActivity(...)");
                MediaModel mediaModel2 = this.i;
                String fromConversationId2 = this.a.f.getFromConversationId();
                Map<String, String> extraParams2 = this.a.f.getExtraParams();
                if (extraParams2 != null) {
                    extraParams2.get("enter_from");
                }
                if (mediaModel2 != null && fromConversationId2 != null && (fragmentActivityI22 instanceof FragmentActivity)) {
                    ChatThemeBg chatThemeBg = new ChatThemeBg(null, null, null, null);
                    MediaHelper.INSTANCE.getClass();
                    String strLIZLLL = MediaHelper.LIZLLL(mediaModel2);
                    UrlModel urlModel = new UrlModel();
                    urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(strLIZLLL));
                    chatThemeBg.setUrlModel(urlModel);
                    chatThemeBg.setOriginParam(mediaModel2.convertToPhotoParam(false));
                    chatThemeBg.setType(1);
                    List<Integer> list = ChatThemeSettingViewModel.f;
                    ChatThemeSettingViewModel chatThemeSettingViewModelLIZ = C549820Lab.LIZ(fragmentActivityI22);
                    if (chatThemeSettingViewModelLIZ != null) {
                        chatThemeSettingViewModelLIZ.bl1(chatThemeBg);
                    }
                    EventBusWrapper.post(new C399000Fdv(false));
                    break;
                }
                break;
            case 8:
                Map<String, String> extraParams3 = this.a.f.getExtraParams();
                FragmentActivity fragmentActivityI23 = i2();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityI23, "getActivity(...)");
                String fromConversationId3 = this.a.f.getFromConversationId();
                WallpaperPreviewData wallpaperPreviewData3 = new WallpaperPreviewData();
                wallpaperPreviewData3.setScene(1);
                MediaModel mediaModel3 = this.i;
                if (mediaModel3 != null) {
                    photoParamConvertToPhotoParam$default = MediaModel.convertToPhotoParam$default(mediaModel3, false, 1, null);
                } else {
                    photoParamConvertToPhotoParam$default = null;
                }
                wallpaperPreviewData3.setPhotoParam(photoParamConvertToPhotoParam$default);
                if (extraParams3 != null) {
                    extraParams3.put("pic_rank", String.valueOf(getPosition() + 1));
                    extraParams3.put("pic_key", "");
                    map = extraParams3;
                }
                C552930Lfc.LIZ(fragmentActivityI23, fromConversationId3, wallpaperPreviewData3, map);
                break;
            default:
                super.s2(o2());
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C560470Lrm(View itemView, MediaChooseViewModel2 vm) {
        super(itemView, vm);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vm, "vm");
    }

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2
    public final void l2(MediaModel data, int i, int i2, Cursor cursor, int i3) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.isImage() || data.isGif()) {
            super.l2(data, i, i2, cursor, i3);
            RemoteImageView view = o2();
            C560640Ls3 c560640Ls3 = new C560640Ls3(i3, this.a.f.getStartClickTime(), this.a.i, this.a.f.getScene(), "im_album", C560470Lrm.class.getSimpleName());
            Intrinsics.checkNotNullParameter(view, "view");
            MediaHelper.INSTANCE.getClass();
            MediaHelper.LIZIZ(view, data, i, i2, c560640Ls3);
            this.a.i = false;
        }
        ExTextView exTextView = null;
        if (data.isGif()) {
            ExTextView exTextView2 = this.p;
            if (exTextView2 != null) {
                exTextView = exTextView2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("imageType");
            }
            exTextView.setVisibility(0);
            if (!ImAlbumSendLimitExp.LIZ() && data.getFileSize() > ImGifLimitSetting.LIZ().LIZIZ()) {
                View view2 = this.k;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                View view3 = this.k;
                if (view3 != null) {
                    view3.setBackgroundResource(R.color.__res_0x7f060183);
                }
                View view4 = this.k;
                if (view4 != null) {
                    view4.setAlpha(1.0f);
                    return;
                }
                return;
            }
            return;
        }
        ExTextView exTextView3 = this.p;
        if (exTextView3 != null) {
            exTextView = exTextView3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("imageType");
        }
        exTextView.setVisibility(8);
    }
}
