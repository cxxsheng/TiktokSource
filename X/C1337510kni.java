package X;

import Y.ACListenerS5S0300000_3;
import android.graphics.drawable.Animatable;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicDiversion;
import com.ss.android.ugc.aweme.music.v2.presenter.MusicDetailHeadPresenter;
import com.ss.android.ugc.aweme.musicdsp.MDPromotedMusicStruct;
import com.ss.android.ugc.aweme.musicdsp.MusicDetailHeaderPageData;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0kni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1337510kni implements InterfaceC1337480knf {
    public C06RF LIZ;
    public Boolean LIZIZ;
    public LinearLayout LIZJ;
    public SmartImageView LIZLLL;
    public TextView LJ;
    public HashMap<String, String> LJFF;

    @Override // X.InterfaceC1337480knf
    public final void LIZJ(MusicDetailHeadPresenter musicDetailHeadPresenter) {
        this.LIZ = musicDetailHeadPresenter;
    }

    @Override // X.InterfaceC1337480knf
    public final void LIZIZ(int i) {
        LinearLayout linearLayout = this.LIZJ;
        if (linearLayout != null) {
            linearLayout.setVisibility(i);
        }
        if (Intrinsics.areEqual(this.LIZIZ, Boolean.FALSE) && i == 0) {
            this.LIZIZ = Boolean.TRUE;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) this.LJFF);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("promote_ticker_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.detail.MusicDetailPromotionViewController", "com.ss.android.ugc.aweme.music.detail.MusicDetailPromotionViewController", "logPromotionTickerShow", "()V", "0");
        }
    }

    public final void LIZLLL(ViewGroup root) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.LIZJ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.pmh);
        this.LIZLLL = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.f_p_res_0x7f0a2c77);
        this.LJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id._2p__res_0x7f0aba9b);
        this.LIZIZ = Boolean.FALSE;
    }

    public final void LJ(int i) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) this.LJFF);
        eventMapBuilderNewBuilder.appendParam("click_area", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("promote_ticker_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.detail.MusicDetailPromotionViewController", "com.ss.android.ugc.aweme.music.detail.MusicDetailPromotionViewController", "logPromotionTickerClick", "(I)V", "0");
    }

    @Override // X.InterfaceC1337480knf
    public final void LIZ(Music music, MusicDetailHeaderPageData musicDetailHeaderPageData, MDPromotedMusicStruct promotionInfo) {
        UrlModel imageUrl;
        String string;
        String lunaSongId;
        String groupId;
        HashMap map;
        MusicDiversion musicDiversion;
        Intrinsics.checkNotNullParameter(promotionInfo, "promotionInfo");
        SmartImageView smartImageView = this.LIZLLL;
        final WeakReference weakReference = null;
        if (smartImageView != null) {
            weakReference = new WeakReference(smartImageView);
        }
        if (TiktokSkinHelper.isNightMode()) {
            imageUrl = promotionInfo.getDarkImageUrl();
        } else {
            imageUrl = promotionInfo.getImageUrl();
        }
        HashMap<String, String> map2 = new HashMap<>();
        String str = "";
        if (music == null || (string = Long.valueOf(music.getId()).toString()) == null) {
            string = "";
        }
        map2.put("music_id", string);
        if (music == null || (musicDiversion = music.musicDiversion) == null || (lunaSongId = musicDiversion.getLunaSongId()) == null) {
            lunaSongId = "";
        }
        map2.put("meta_song_id", lunaSongId);
        if (musicDetailHeaderPageData == null || (groupId = musicDetailHeaderPageData.getGroupId()) == null) {
            groupId = "";
        }
        map2.put("group_id", groupId);
        if (music != null) {
            if (music.isPgc()) {
                str = "PGC";
            } else if (!music.isPgc()) {
                str = "UGC";
            }
        }
        map2.put("music_type", str);
        if (music != null) {
            try {
                map = new HashMap();
                String extra = music.getExtra();
                if (extra != null) {
                    JSONObject jSONObject = new JSONObject(extra);
                    map.put("is_high_follow", C427220GiL.LIZ(jSONObject.optBoolean("is_high_follow_user")));
                    JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "track_params");
                    Iterator<String> itKeys = jSONObject2.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        try {
                            Result.m1866constructorimpl((String) map.put(next, jSONObject2.get(next).toString()));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.de.mus38", "gmexd", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mu.de.mus38", "gmexd", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
                HashMap map3 = new HashMap();
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = map3;
                }
                map = (HashMap) objCreateFailure;
                if (map != null) {
                }
            }
            map2.putAll(map);
        }
        this.LJFF = map2;
        if (imageUrl != null) {
            FrescoHelper.LJII(this.LIZLLL, imageUrl, Priority.MEDIUM, new BaseControllerListener<ImageInfo>() { // from class: X.0C31
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                    SmartImageView smartImageView2;
                    ViewGroup.LayoutParams layoutParams;
                    if (((ImageInfo) obj) != null) {
                        WeakReference<SmartImageView> weakReference2 = weakReference;
                        if (weakReference2 != null) {
                            smartImageView2 = weakReference2.get();
                        } else {
                            smartImageView2 = null;
                        }
                        float width = r6.getWidth() / r6.getHeight();
                        if (smartImageView2 != null && (layoutParams = smartImageView2.getLayoutParams()) != null) {
                            ViewGroup.LayoutParams layoutParams2 = smartImageView2.getLayoutParams();
                            if (layoutParams2 != null) {
                                layoutParams2.width = (int) (layoutParams.height * width);
                            }
                            smartImageView2.requestLayout();
                        }
                    }
                }
            });
        }
        TextView textView = this.LJ;
        if (textView != null) {
            String description = promotionInfo.getDescription();
            if (description == null) {
                description = "使用此歌拍视频，有机会得流量扶持";
            }
            textView.setText(description);
        }
        SmartImageView smartImageView2 = this.LIZLLL;
        if (smartImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView2, new ACListenerS5S0300000_3(smartImageView2, this, promotionInfo, 26));
        }
        TextView textView2 = this.LJ;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS5S0300000_3(textView2, this, promotionInfo, 27));
        }
    }
}
