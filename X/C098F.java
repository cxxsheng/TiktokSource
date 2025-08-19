package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import defpackage.IPDetailPageCacheManager;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.098F, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C098F extends C1225190hsY {
    public final String LJJJLL() {
        String eventType = LJJIZ().getEventType();
        if (eventType == null) {
            return "";
        }
        return eventType;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        IPDetailPageCacheManager.LIZLLL(LJJIJLIJ(), "recommend_page_ip_title_info", LJJJLL(), null, "ysz_ip_detail_page_from_video_profile");
    }

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        String str;
        String str2;
        String str3;
        String str4;
        AlbumInfoStruct albumInfoStruct;
        AlbumInfoStruct albumInfoStruct2;
        AlbumInfoStruct albumInfoStruct3;
        AlbumInfoStruct albumInfoStruct4;
        EpisodeInfoStructNew episodeInfoStructNew;
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJJJIL(view, qModel);
        Aweme aweme = LJJIZ().getAweme();
        if (aweme != null) {
            final boolean zLIZLLL = C1693080u3D.LIZLLL(aweme);
            final boolean zLJIILIIL = C1693080u3D.LJIILIIL(aweme);
            getQuery().LJJ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.longvideo.DPPLongVideoEntInfoPresenter$bindPaidTag$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    int i;
                    View viewLJJIJL = this.this$0.getQuery().LJIIJ(R.id.gge).LJJIJL();
                    int i2 = 0;
                    if (viewLJJIJL != null) {
                        if (zLIZLLL) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        viewLJJIJL.setVisibility(i);
                    }
                    View viewLJJIJL2 = this.this$0.getQuery().LJIIJ(R.id.ggd).LJJIJL();
                    if (viewLJJIJL2 != null) {
                        if (!zLJIILIIL) {
                            i2 = 8;
                        }
                        viewLJJIJL2.setVisibility(i2);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        Aweme aweme2 = LJJIZ().getAweme();
        if (aweme2 != null) {
            getQuery().LJJ(new ALambdaS529S0200000_4(this, aweme2, 40));
        }
        if (LJJIZ().getAweme() != null) {
            getQuery().LJJ(new ALambdaS835S0100000_4(this, 219));
        }
        if (LJJIZ().getAweme() != null) {
            getQuery().LJJ(new ALambdaS835S0100000_4(this, 218));
        }
        Aweme aweme3 = LJJIZ().getAweme();
        if (aweme3 != null) {
            HashMap map = new HashMap();
            map.put("enter_from", "recommend_page");
            map.put("block_type", "ip_title_info");
            LVideoBriefStruct lVideoBriefStruct = aweme3.lvideoBrief;
            String str5 = null;
            if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
                str = episodeInfoStructNew.episodeId;
            } else {
                str = null;
            }
            map.put("episode_id", String.valueOf(str));
            LVideoBriefStruct lVideoBriefStruct2 = aweme3.lvideoBrief;
            if (lVideoBriefStruct2 != null && (albumInfoStruct4 = lVideoBriefStruct2.albumInfo) != null) {
                str2 = albumInfoStruct4.albumId;
            } else {
                str2 = null;
            }
            map.put("album_id", String.valueOf(str2));
            map.put("group_source", String.valueOf(C1695730u7U.LJJIFFI(aweme3)));
            LVideoBriefStruct lVideoBriefStruct3 = aweme3.lvideoBrief;
            if (lVideoBriefStruct3 != null && (albumInfoStruct3 = lVideoBriefStruct3.albumInfo) != null) {
                str3 = albumInfoStruct3.compassId;
            } else {
                str3 = null;
            }
            map.put("ysz_cid", String.valueOf(str3));
            LVideoBriefStruct lVideoBriefStruct4 = aweme3.lvideoBrief;
            if (lVideoBriefStruct4 != null && (albumInfoStruct2 = lVideoBriefStruct4.albumInfo) != null) {
                str4 = albumInfoStruct2.title;
            } else {
                str4 = null;
            }
            map.put("ysz_name", String.valueOf(str4));
            LVideoBriefStruct lVideoBriefStruct5 = aweme3.lvideoBrief;
            if (lVideoBriefStruct5 != null && (albumInfoStruct = lVideoBriefStruct5.albumInfo) != null) {
                str5 = albumInfoStruct.albumType;
            }
            map.put("ysz_type", String.valueOf(str5));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("lvideo_info_show", map, "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.longvideo.DPPLongVideoEntInfoPresenter", "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.longvideo.DPPLongVideoEntInfoPresenter", "mobShow", "()V", "0");
        }
    }
}
