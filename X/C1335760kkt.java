package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.StickerVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.CurPlayVideoRecord;
import com.ss.android.ugc.aweme.shortvideo.LikeCollectionType;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kkt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335760kkt extends RecyclerView.ViewHolder implements InterfaceC1031000cpL {
    public final SmartImageView a;
    public final DuxTextView b;
    public final DuxTextView c;
    public final DuxTextView d;
    public final DuxImageView e;
    public final ViewGroup f;
    public final DuxTextView g;
    public final DuxTextView h;
    public FlashMobInfoStruct i;

    @Override // X.InterfaceC1031000cpL
    public final void K1() {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "collection_flash_mob");
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, "flash_mob");
        FlashMobInfoStruct flashMobInfoStruct = this.i;
        String str2 = null;
        if (flashMobInfoStruct != null) {
            str = flashMobInfoStruct.id;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("flash_mob_id", str);
        FlashMobInfoStruct flashMobInfoStruct2 = this.i;
        if (flashMobInfoStruct2 != null) {
            str2 = flashMobInfoStruct2.text;
        }
        eventMapBuilderNewBuilder.appendParam("flash_mob_title", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_personal_collection", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.viewholder.FlashMobCollectViewHolder", "com.ss.android.ugc.aweme.favorites.viewholder.FlashMobCollectViewHolder", "onShowItem", "()V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1335760kkt(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i_z_res_0x7f0a3f50);
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i_4_res_0x7f0a3f55);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i_3_res_0x7f0a3f54);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i_y_res_0x7f0a3f4f);
        this.e = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i_2_res_0x7f0a3f53);
        this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i_x_res_0x7f0a3f4e);
        this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i_0_res_0x7f0a3f51);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i_1_res_0x7f0a3f52);
    }

    public final void h2(final FlashMobInfoStruct flashMobInfoStruct) {
        final View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C559490LqC.LIZIZ(10L);
        final String strLIZ = C500380Jd3.LIZ();
        final RecordConfig.Builder builder = new RecordConfig.Builder();
        builder.creationId(strLIZ);
        builder.enterFrom("personal_homepage");
        builder.shootWay("flash_mob_collection");
        Long l = flashMobInfoStruct.relatedMusicId;
        if (l != null) {
            builder.musicId(String.valueOf(l));
        }
        Long l2 = flashMobInfoStruct.relatedStickerId;
        if (l2 != null) {
            builder.sticker(String.valueOf(l2));
        }
        StickerVideoConfig stickerVideoConfig = new StickerVideoConfig();
        FlashMobExtraData flashMobExtraData = new FlashMobExtraData(null, null, null, null, null, null, null, null, null);
        flashMobExtraData.setMode(2);
        flashMobExtraData.setFlashMobId(flashMobInfoStruct.id);
        flashMobExtraData.setFlashMobTitle(flashMobInfoStruct.text);
        flashMobExtraData.setType(Integer.valueOf(flashMobInfoStruct.type));
        stickerVideoConfig.setFlashMobExtraData(flashMobExtraData);
        builder.stickerVideoConfig(stickerVideoConfig);
        IExternalService orDefault$default = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null);
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        orDefault$default.asyncService(context, "flash_mob_collection", new SimpleServiceLoadCallback() { // from class: X.0kku
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IRecordService iRecordServiceRecordService = service.uiService().recordService();
                Context context2 = itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                iRecordServiceRecordService.startRecord(context2, builder.build());
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                eventMapBuilderNewBuilder.appendParam("creation_id", strLIZ);
                eventMapBuilderNewBuilder.appendParam("shoot_way", "flash_mob_collection");
                eventMapBuilderNewBuilder.appendParam("group_id", CurPlayVideoRecord.INSTANCE.getVideoId());
                eventMapBuilderNewBuilder.appendParam("from_group_id", C1289670jYY.LIZIZ());
                eventMapBuilderNewBuilder.appendParam("flash_mob_title", flashMobInfoStruct.text);
                eventMapBuilderNewBuilder.appendParam("prop_id", flashMobInfoStruct.relatedStickerId);
                eventMapBuilderNewBuilder.appendParam("flash_mob_id", flashMobInfoStruct.id);
                eventMapBuilderNewBuilder.appendParam("previous_page", "personal_homepage");
                eventMapBuilderNewBuilder.appendParam("previous_tab", "collection_flash_mob");
                eventMapBuilderNewBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("shoot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.viewholder.FlashMobCollectViewHolder", "com.ss.android.ugc.aweme.favorites.viewholder.FlashMobCollectViewHolder$joinFlashMob$2", "onLoad", "(Lcom/ss/android/ugc/aweme/services/AsyncAVService;J)V", "0");
            }
        });
        C1289670jYY.LJ = Integer.valueOf(LikeCollectionType.COLLECTION_FLASH_MOB.getType());
    }

    public static void i2(FlashMobInfoStruct flashMobInfoStruct, String str) {
        C559490LqC.LIZIZ(10L);
        InteractStickerStruct interactStickerStruct = new InteractStickerStruct();
        interactStickerStruct.setType(24);
        interactStickerStruct.setTextStruct(flashMobInfoStruct.text);
        interactStickerStruct.flashMobInfo = flashMobInfoStruct;
        HashMap<String, Object> map = new HashMap<>();
        map.put("is_full_page", ProfileManager.VERSION);
        Boolean bool = Boolean.TRUE;
        map.put("is_collected", bool);
        map.put("from_collect_cell", bool);
        Long l = flashMobInfoStruct.relatedStickerId;
        if (l != null) {
            map.put("sticker_id", Long.valueOf(l.longValue()));
        }
        Long l2 = flashMobInfoStruct.relatedMusicId;
        if (l2 != null) {
            map.put("music_id", Long.valueOf(l2.longValue()));
        }
        map.put("enter_from", "personal_homepage");
        map.put("enter_method", str);
        C1338160kol.LIZIZ.LJI(interactStickerStruct, null, map);
        C1289670jYY.LJ = Integer.valueOf(LikeCollectionType.COLLECTION_FLASH_MOB.getType());
    }
}
