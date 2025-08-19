package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.music.model.OriginalMaterial;
import com.ss.android.ugc.aweme.shortvideo.LikeCollectionType;
import com.ss.android.ugc.aweme.trends.model.TrendCollectInfoStruct;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.TrendsInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0kkO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335450kkO extends RecyclerView.ViewHolder implements InterfaceC1031000cpL {
    public final SmartImageView a;
    public final DuxTextView b;
    public final DuxTextView c;
    public final DuxImageView d;
    public final DuxTextView e;
    public TrendCollectInfoStruct f;

    @Override // X.InterfaceC1031000cpL
    public final void K1() {
        String flashMobId;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "collection_flash_mob");
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, "flash_mob");
        TrendCollectInfoStruct trendCollectInfoStruct = this.f;
        String flashMobTitle = null;
        if (trendCollectInfoStruct != null) {
            flashMobId = trendCollectInfoStruct.getFlashMobId();
        } else {
            flashMobId = null;
        }
        eventMapBuilderNewBuilder.appendParam("flash_mob_id", flashMobId);
        TrendCollectInfoStruct trendCollectInfoStruct2 = this.f;
        if (trendCollectInfoStruct2 != null) {
            flashMobTitle = trendCollectInfoStruct2.getFlashMobTitle();
        }
        eventMapBuilderNewBuilder.appendParam("flash_mob_title", flashMobTitle);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_personal_collection", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.viewholder.TrendCollectViewHolder", "com.ss.android.ugc.aweme.favorites.viewholder.TrendCollectViewHolder", "onShowItem", "()V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1335450kkO(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i_z_res_0x7f0a3f50);
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i_4_res_0x7f0a3f55);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i_3_res_0x7f0a3f54);
        this.d = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i_2_res_0x7f0a3f53);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i_1_res_0x7f0a3f52);
    }

    public final void i2(String str) {
        String flashMobId;
        FlashMobInfoStruct flashMob;
        String flashMobTitle;
        FlashMobInfoStruct flashMob2;
        String trendsId;
        String flashMobTitle2;
        Long ugId;
        Long majorUgId;
        Long minorUgId;
        String trendsId2;
        TrendCollectInfoStruct trendCollectInfoStruct;
        TrendCollectInfoStruct trendCollectInfoStruct2;
        TrendCollectInfoStruct trendCollectInfoStruct3;
        Long ugId2;
        TrendCollectInfoStruct trendCollectInfoStruct4;
        String trendsId3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        TrendCollectInfoStruct trendCollectInfoStruct5 = this.f;
        String musicId = null;
        if (trendCollectInfoStruct5 == null || (flashMobId = trendCollectInfoStruct5.getFlashMobId()) == null) {
            TrendCollectInfoStruct trendCollectInfoStruct6 = this.f;
            if (trendCollectInfoStruct6 != null && (flashMob = trendCollectInfoStruct6.getFlashMob()) != null) {
                flashMobId = flashMob.id;
            } else {
                flashMobId = null;
            }
        }
        eventMapBuilderNewBuilder.appendParam("flash_mob_id", flashMobId);
        TrendCollectInfoStruct trendCollectInfoStruct7 = this.f;
        if (trendCollectInfoStruct7 == null || (flashMobTitle = trendCollectInfoStruct7.getFlashMobTitle()) == null) {
            TrendCollectInfoStruct trendCollectInfoStruct8 = this.f;
            if (trendCollectInfoStruct8 != null && (flashMob2 = trendCollectInfoStruct8.getFlashMob()) != null) {
                flashMobTitle = flashMob2.text;
            } else {
                flashMobTitle = null;
            }
        }
        eventMapBuilderNewBuilder.appendParam("flash_mob_title", flashMobTitle);
        TrendCollectInfoStruct trendCollectInfoStruct9 = this.f;
        if (trendCollectInfoStruct9 != null) {
            trendsId = trendCollectInfoStruct9.getTrendsId();
        } else {
            trendsId = null;
        }
        eventMapBuilderNewBuilder.appendParam("trends_id", trendsId);
        TrendCollectInfoStruct trendCollectInfoStruct10 = this.f;
        if (trendCollectInfoStruct10 == null || (flashMobTitle2 = trendCollectInfoStruct10.getTrendsDetailTitle()) == null) {
            TrendCollectInfoStruct trendCollectInfoStruct11 = this.f;
            if (trendCollectInfoStruct11 != null) {
                flashMobTitle2 = trendCollectInfoStruct11.getFlashMobTitle();
            } else {
                flashMobTitle2 = null;
            }
        }
        eventMapBuilderNewBuilder.appendParam("trends_name", flashMobTitle2);
        TrendCollectInfoStruct trendCollectInfoStruct12 = this.f;
        if (trendCollectInfoStruct12 != null) {
            ugId = trendCollectInfoStruct12.getUgId();
        } else {
            ugId = null;
        }
        Object objCreateFailure = "ugid";
        eventMapBuilderNewBuilder.appendParam("ugid", ugId);
        TrendCollectInfoStruct trendCollectInfoStruct13 = this.f;
        if (trendCollectInfoStruct13 != null) {
            majorUgId = trendCollectInfoStruct13.getMajorUgId();
        } else {
            majorUgId = null;
        }
        eventMapBuilderNewBuilder.appendParam("major_ug_id", majorUgId);
        TrendCollectInfoStruct trendCollectInfoStruct14 = this.f;
        if (trendCollectInfoStruct14 != null) {
            minorUgId = trendCollectInfoStruct14.getMinorUgId();
        } else {
            minorUgId = null;
        }
        eventMapBuilderNewBuilder.appendParam("minor_ug_id", minorUgId);
        try {
            TrendCollectInfoStruct trendCollectInfoStruct15 = this.f;
            if (trendCollectInfoStruct15 != null) {
                trendsId2 = trendCollectInfoStruct15.getTrendsId();
            } else {
                trendsId2 = null;
            }
            if (trendsId2 == null || ((trendCollectInfoStruct4 = this.f) != null && (trendsId3 = trendCollectInfoStruct4.getTrendsId()) != null && Long.parseLong(trendsId3) == 0)) {
                TrendCollectInfoStruct trendCollectInfoStruct16 = this.f;
                if ((trendCollectInfoStruct16 != null && trendCollectInfoStruct16.getFlashMobId() != null) || (((trendCollectInfoStruct = this.f) != null && trendCollectInfoStruct.getFlashMobTitle() != null) || ((trendCollectInfoStruct2 = this.f) != null && trendCollectInfoStruct2.getFlashMob() != null))) {
                    objCreateFailure = "ugc_flash";
                } else {
                    TrendCollectInfoStruct trendCollectInfoStruct17 = this.f;
                    if (trendCollectInfoStruct17 == null || trendCollectInfoStruct17.getUgId() == null || ((trendCollectInfoStruct3 = this.f) != null && (ugId2 = trendCollectInfoStruct3.getUgId()) != null && ugId2.longValue() == 0)) {
                        objCreateFailure = "music_id";
                    }
                }
            } else {
                objCreateFailure = "hot";
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fav1.vie.tre5", "gtre1ty", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "music_id";
        }
        eventMapBuilderNewBuilder.appendParam("trends_type", (String) objCreateFailure);
        TrendCollectInfoStruct trendCollectInfoStruct18 = this.f;
        if (trendCollectInfoStruct18 != null) {
            musicId = trendCollectInfoStruct18.getMusicId();
        }
        eventMapBuilderNewBuilder.appendParam("music_id", musicId);
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_flash_mob_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.viewholder.TrendCollectViewHolder", "com.ss.android.ugc.aweme.favorites.viewholder.TrendCollectViewHolder", "mobEnterFlashMobDetail", "(Ljava/lang/String;)V", "0");
    }

    public final void h2(TrendCollectInfoStruct trendCollectInfoStruct, String str) {
        Long longOrNull;
        String title;
        String jSONString;
        List<OriginalMaterial> originalMaterials;
        C1335460kkP c1335460kkP = new C1335460kkP();
        String itemId = trendCollectInfoStruct.getItemId();
        if (itemId != null) {
            c1335460kkP.LIZ.putString("aweme_id", itemId);
        }
        TrendsInfo trendsInfo = new TrendsInfo();
        String trendsId = trendCollectInfoStruct.getTrendsId();
        Long longOrNull2 = null;
        if (trendsId != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(trendsId);
        } else {
            longOrNull = null;
        }
        trendsInfo.id = C0G0D.LJII(longOrNull);
        trendsInfo.flashMobId = trendCollectInfoStruct.getFlashMobId();
        trendsInfo.flashMobTitle = trendCollectInfoStruct.getFlashMobTitle();
        String trendsDetailTitle = trendCollectInfoStruct.getTrendsDetailTitle();
        if (trendsDetailTitle != null && trendsDetailTitle.length() != 0) {
            title = trendCollectInfoStruct.getTrendsDetailTitle();
        } else {
            title = trendCollectInfoStruct.getTitle();
        }
        trendsInfo.title = title;
        trendsInfo.ugId = C0G0D.LJII(trendCollectInfoStruct.getUgId());
        trendsInfo.majorUgId = C0G0D.LJII(trendCollectInfoStruct.getMajorUgId());
        trendsInfo.minorUgId = C0G0D.LJII(trendCollectInfoStruct.getMinorUgId());
        String musicId = trendCollectInfoStruct.getMusicId();
        if (musicId != null) {
            longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(musicId);
        }
        trendsInfo.musicId = C0G0D.LJII(longOrNull2);
        trendsInfo.useCount = C0G0D.LJII(trendCollectInfoStruct.getUseCount());
        List<OriginalMaterial> originalMaterials2 = trendCollectInfoStruct.getOriginalMaterials();
        if (originalMaterials2 == null || originalMaterials2.isEmpty() || (originalMaterials = trendCollectInfoStruct.getOriginalMaterials()) == null || (jSONString = FormatExtensionKtKt.toJSONString(originalMaterials)) == null) {
            jSONString = "";
        }
        trendsInfo.originalMaterials = jSONString;
        c1335460kkP.LIZ.putSerializable("trends_info", trendsInfo);
        c1335460kkP.LIZ.putString("trneds_page_enter_method", str);
        c1335460kkP.LIZJ(4);
        c1335460kkP.LIZIZ(MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", "personal_homepage"), TuplesKt.to("enter_method", str)));
        String collectMaterial = trendCollectInfoStruct.getCollectMaterial();
        if (collectMaterial != null) {
            c1335460kkP.LIZ.putString("trends_detail_collect_material", collectMaterial);
        }
        Integer collectMaterialValid = trendCollectInfoStruct.getCollectMaterialValid();
        if (collectMaterialValid != null) {
            c1335460kkP.LIZ.putInt("trends_detail_collect_material_valid", collectMaterialValid.intValue());
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.itemView.getContext(), "aweme://trends/detail/");
        smartRouteBuildRoute.withParam(c1335460kkP.LIZ);
        smartRouteBuildRoute.open();
        C1289670jYY.LJ = Integer.valueOf(LikeCollectionType.COLLECTION_FLASH_MOB.getType());
    }
}
