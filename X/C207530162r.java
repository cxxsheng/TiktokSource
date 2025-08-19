package X;

import Y.ACListenerS18S0200000_4;
import Y.ACListenerS54S0200000_42;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.basic.utils.NearbyStateMobHelper;
import com.ss.android.ugc.aweme.dito.poi.component.DataType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.poi.model.PoiAddress;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.162r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207530162r extends BaseDitoView<C943603fj> {
    public Map<Integer, View> v;
    public final int w;

    public final int getMaxWidth() {
        return this.w;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        super.onCreate();
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2879, this);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onResume() {
        SimplePoiInfoStruct simplePoiInfoStructLJ;
        String aid;
        C207532162t c207532162tLIZJ;
        SimplePoiInfoStruct simplePoiInfoStructLJ2;
        C207532162t c207532162tLIZJ2;
        Aweme awemeLIZ;
        C207532162t c207532162tLIZJ3;
        Map<String, Object> params = getParams();
        int position = getPosition();
        DitoViewModel ditoViewModel = getDitoViewModel();
        C943603fj model = getModel();
        String poiBackendType = null;
        if (model != null && (c207532162tLIZJ3 = model.LIZJ()) != null) {
            simplePoiInfoStructLJ = c207532162tLIZJ3.LJ();
        } else {
            simplePoiInfoStructLJ = null;
        }
        EventMapBuilder eventMapBuilderLJ = C207521162i.LJ(position, ditoViewModel, simplePoiInfoStructLJ, "like_video", new Function1[0]);
        C943603fj model2 = getModel();
        if (model2 != null && (c207532162tLIZJ2 = model2.LIZJ()) != null && (awemeLIZ = c207532162tLIZJ2.LIZ()) != null) {
            aid = awemeLIZ.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderLJ.appendParam("group_id", aid);
        C943603fj model3 = getModel();
        if (model3 != null && (c207532162tLIZJ = model3.LIZJ()) != null && (simplePoiInfoStructLJ2 = c207532162tLIZJ.LJ()) != null) {
            poiBackendType = simplePoiInfoStructLJ2.getPoiBackendType();
        }
        eventMapBuilderLJ.appendParam("poi_backend_type", poiBackendType);
        params.put("component_mob_map", eventMapBuilderLJ.builder());
        super.onResume();
    }

    public final C207536162x getCoverData() {
        C207532162t c207532162tLIZJ;
        Aweme awemeLIZ;
        List<String> urlList;
        C943603fj model = getModel();
        UrlModel cover = null;
        if (model == null || (c207532162tLIZJ = model.LIZJ()) == null || (awemeLIZ = c207532162tLIZJ.LIZ()) == null) {
            return null;
        }
        if (awemeLIZ.isLive()) {
            User author = awemeLIZ.getAuthor();
            if (author != null) {
                DataType dataType = DataType.LIVE;
                UrlModel avatarLarger = author.roomCover;
                if (avatarLarger == null) {
                    avatarLarger = author.getAvatarLarger();
                }
                return new C207536162x(dataType, 1.4545455f, avatarLarger);
            }
            return new C207536162x(DataType.LIVE, 4);
        }
        if (awemeLIZ.isImage()) {
            List<ImageInfo> imageInfos = awemeLIZ.getImageInfos();
            if (imageInfos != null && imageInfos.size() > 0 && imageInfos.get(0) != null) {
                return new C207536162x(DataType.IMAGE, 1.4545455f, imageInfos.get(0).getLabelLarge());
            }
            return new C207536162x(DataType.IMAGE, 4);
        }
        Video video = awemeLIZ.getVideo();
        if (video != null) {
            UrlModel cover2 = video.getCover();
            if (cover2 == null || (urlList = cover2.getUrlList()) == null || !urlList.isEmpty()) {
                cover = video.getCover();
            }
            return new C207536162x(DataType.VIDEO, 1.4545455f, cover);
        }
        return new C207536162x(DataType.VIDEO, 4);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        C207532162t c207532162tLIZJ;
        C207532162t c207532162tLIZJ2;
        String poiName;
        String optionName;
        String businessAreaName;
        PoiAddress poiAddress;
        String distance;
        UrlModel avatarMedium;
        User author;
        UrlModel iconLightUrl;
        long jLongValue;
        int cost;
        super.LJJJJI();
        C943603fj model = getModel();
        String strLIZ = null;
        if (model != null) {
            c207532162tLIZJ = model.LIZJ();
        } else {
            c207532162tLIZJ = null;
        }
        if (c207532162tLIZJ == null) {
            setVisibility(8);
        }
        setVisibility(0);
        C943603fj model2 = getModel();
        if (model2 != null && (c207532162tLIZJ2 = model2.LIZJ()) != null) {
            C207536162x coverData = getCoverData();
            if (coverData != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(coverData.LIZJ));
                lightenImageRequestBuilderLoad.with(getContext());
                lightenImageRequestBuilderLoad.callerId("poi_city_feed");
                lightenImageRequestBuilderLoad.into((ISmartImageView) LJJJJZI(R.id.tuq));
                lightenImageRequestBuilderLoad.display();
            }
            TextView textView = (TextView) LJJJJZI(R.id.tv__res_0x7f0a829a);
            SimplePoiInfoStruct simplePoiInfoStructLJ = c207532162tLIZJ2.LJ();
            if (simplePoiInfoStructLJ != null) {
                poiName = simplePoiInfoStructLJ.getPoiName();
            } else {
                poiName = null;
            }
            textView.setText(poiName);
            TextView textView2 = (TextView) LJJJJZI(R.id.twa);
            SimplePoiInfoStruct simplePoiInfoStructLJ2 = c207532162tLIZJ2.LJ();
            if (simplePoiInfoStructLJ2 != null) {
                optionName = simplePoiInfoStructLJ2.getOptionName();
            } else {
                optionName = null;
            }
            textView2.setText(optionName);
            TextView textView3 = (TextView) LJJJJZI(R.id.tvj);
            SimplePoiInfoStruct simplePoiInfoStructLJ3 = c207532162tLIZJ2.LJ();
            if (simplePoiInfoStructLJ3 == null || (businessAreaName = simplePoiInfoStructLJ3.getBusinessAreaName()) == null) {
                SimplePoiInfoStruct simplePoiInfoStructLJ4 = c207532162tLIZJ2.LJ();
                if (simplePoiInfoStructLJ4 != null && (poiAddress = simplePoiInfoStructLJ4.getPoiAddress()) != null) {
                    businessAreaName = poiAddress.city;
                } else {
                    businessAreaName = null;
                }
            }
            textView3.setText(businessAreaName);
            LJJJJZI(R.id.tvw).setVisibility(8);
            SimplePoiInfoStruct simplePoiInfoStructLJ5 = c207532162tLIZJ2.LJ();
            boolean z = true;
            if (simplePoiInfoStructLJ5 != null && (cost = (int) simplePoiInfoStructLJ5.getCost()) != 0) {
                LJJJJZI(R.id.tvw).setVisibility(0);
                ((TextView) LJJJJZI(R.id.tvw)).setText(getContext().getString(R.string.__res_0x7f116a55, String.valueOf(cost)));
            }
            TextView textView4 = (TextView) LJJJJZI(R.id.twn);
            SimplePoiInfoStruct simplePoiInfoStructLJ6 = c207532162tLIZJ2.LJ();
            if (simplePoiInfoStructLJ6 != null) {
                distance = simplePoiInfoStructLJ6.getDistance();
            } else {
                distance = null;
            }
            textView4.setText(distance);
            if (c207532162tLIZJ2.LJFF() != null) {
                if (TiktokSkinHelper.isNightMode()) {
                    iconLightUrl = c207532162tLIZJ2.LJFF().getIconUrl();
                } else {
                    iconLightUrl = c207532162tLIZJ2.LJFF().getIconLightUrl();
                }
                if (iconLightUrl == null) {
                    LJJJJZI(R.id.tv5).setVisibility(8);
                } else {
                    LJJJJZI(R.id.tv5).setVisibility(0);
                    FrescoHelper.LIZJ((SimpleDraweeView) LJJJJZI(R.id.tv5), iconLightUrl);
                }
                LJJJJZI(R.id.tv4).setVisibility(0);
                TextView textView5 = (TextView) LJJJJZI(R.id.tvx);
                Context context = getContext();
                Object[] objArr = new Object[1];
                Long price = c207532162tLIZJ2.LJFF().getPrice();
                if (price != null) {
                    jLongValue = price.longValue();
                } else {
                    jLongValue = 0;
                }
                objArr[0] = C207522162j.LIZ(jLongValue);
                textView5.setText(context.getString(R.string.__res_0x7f116a9e, objArr));
                ((TextView) LJJJJZI(R.id.tv3)).setText(c207532162tLIZJ2.LJFF().getSpuName());
            } else {
                LJJJJZI(R.id.tv4).setVisibility(8);
            }
            RemoteImageView remoteImageView = (RemoteImageView) LJJJJZI(R.id.tuo);
            Aweme awemeLIZ = c207532162tLIZJ2.LIZ();
            if (awemeLIZ != null && (author = awemeLIZ.getAuthor()) != null) {
                avatarMedium = author.getAvatarMedium();
            } else {
                avatarMedium = null;
            }
            FrescoHelper.LJIIJJI(avatarMedium, remoteImageView);
            TextView textView6 = (TextView) LJJJJZI(R.id.tun);
            C961610b1Q c961610b1QLIZIZ = c207532162tLIZJ2.LIZIZ();
            if (c961610b1QLIZIZ != null) {
                strLIZ = c961610b1QLIZIZ.LIZ();
            }
            textView6.setText(strLIZ);
            C961610b1Q c961610b1QLIZIZ2 = c207532162tLIZJ2.LIZIZ();
            if (c961610b1QLIZIZ2 == null || !c961610b1QLIZIZ2.LIZIZ()) {
                z = false;
            }
            if (z) {
                LJJJJZI(R.id.tv1).setVisibility(0);
                LJJJJZI(R.id.tvi).setVisibility(0);
                TimonTransmit.android_view_View_post(LJJJJZI(R.id.tun), new Runnable() { // from class: X.045A
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Rect rect = new Rect();
                        this.a.LJJJJZI(R.id.tv1).getLocalVisibleRect(rect);
                        if (rect.right == 0) {
                            ((TextView) this.a.LJJJJZI(R.id.tun)).setMaxWidth((this.a.LJJJJZI(R.id.tun).getWidth() - this.a.LJJJJZI(R.id.tvi).getWidth()) - DimensUtilKt.getDp(6));
                        }
                    }
                });
            } else {
                ((TextView) LJJJJZI(R.id.tun)).setMaxWidth(UIUtils.getScreenWidth(getContext()));
                LJJJJZI(R.id.tv1).setVisibility(8);
                LJJJJZI(R.id.tvi).setVisibility(8);
            }
            ((TextView) LJJJJZI(R.id.tv__res_0x7f0a8299)).setText(c207532162tLIZJ2.LIZJ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS18S0200000_4(this, c207532162tLIZJ2, 101));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJJJZI(R.id.tuq), new ACListenerS54S0200000_42(this, c207532162tLIZJ2, 22));
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.03gC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    View viewLJJJJZI = this.a.LJJJJZI(R.id.c7z);
                    ViewGroup.LayoutParams layoutParams = this.a.LJJJJZI(R.id.c7z).getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.rightMargin = this.a.LJJJJZI(R.id.twn).getWidth();
                        marginLayoutParams2 = marginLayoutParams;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJJJJZI, marginLayoutParams2);
                }
            });
        }
    }

    public final View LJJJJZI(int i) {
        if (this.v == null) {
            this.v = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.v.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.v.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.com3.DitoCollectDiggCardView", "com_ss_android_ugc_aweme_collect_component_DitoCollectDiggCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final PoiBundle LJJJLIIL(SimplePoiInfoStruct simplePoiInfoStruct) {
        Map<String, String> mapLIZLLL;
        C207532162t c207532162tLIZJ;
        if (simplePoiInfoStruct == null) {
            return new PoiBundle();
        }
        PoiBundle poiBundle = new PoiBundle();
        poiBundle.poiId = simplePoiInfoStruct.getPoiId();
        poiBundle.poiName = simplePoiInfoStruct.getPoiName();
        poiBundle.from = "life_personal_favourite_page";
        poiBundle.enterMethod = "click_like_video_label";
        poiBundle.filterOption = C207521162i.LJFF(getDitoViewModel());
        poiBundle.sortOption = C207521162i.LJIIIIZZ(getDitoViewModel());
        poiBundle.collectRank = String.valueOf(getPosition());
        Pair<String, String> pairLJII = C207521162i.LJII(getDitoViewModel());
        poiBundle.quickFilterTypeService = pairLJII.getFirst();
        poiBundle.quickFilterTypeClass = pairLJII.getSecond();
        poiBundle.tabName = "like_video";
        C163C.LIZIZ(getDitoViewModel(), poiBundle);
        HashMap<String, String> map = new HashMap<>();
        JSONObject jSONObject = new JSONObject();
        C943603fj model = getModel();
        if (model != null && (c207532162tLIZJ = model.LIZJ()) != null) {
            mapLIZLLL = c207532162tLIZJ.LIZLLL();
        } else {
            mapLIZLLL = null;
        }
        C207528162p.LIZ(map, mapLIZLLL);
        C207528162p.LIZJ(map, getDitoViewModel(), jSONObject);
        map.put("tab_name", poiBundle.tabName);
        map.put("content_type", "like_video");
        if (jSONObject.length() > 0) {
            map.put("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        poiBundle.extraSessionParams = map;
        C2401111IsM.LIZIZ.LLLLLILLIL().LJFF();
        NearbyStateMobHelper.LIZ.LJIILLIIL("collection_poi", poiBundle.extraSessionParams);
        return poiBundle;
    }

    public final void LJJJLL(SimplePoiInfoStruct simplePoiInfoStruct, String str) {
        String aid;
        C207532162t c207532162tLIZJ;
        SimplePoiInfoStruct simplePoiInfoStructLJ;
        C207532162t c207532162tLIZJ2;
        Aweme awemeLIZ;
        EventMapBuilder eventMapBuilderLJ = C207521162i.LJ(getPosition(), getDitoViewModel(), simplePoiInfoStruct, "like_video", new Function1[0]);
        C943603fj model = getModel();
        String poiBackendType = null;
        if (model != null && (c207532162tLIZJ2 = model.LIZJ()) != null && (awemeLIZ = c207532162tLIZJ2.LIZ()) != null) {
            aid = awemeLIZ.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderLJ.appendParam("group_id", aid);
        C943603fj model2 = getModel();
        if (model2 != null && (c207532162tLIZJ = model2.LIZJ()) != null && (simplePoiInfoStructLJ = c207532162tLIZJ.LJ()) != null) {
            poiBackendType = simplePoiInfoStructLJ.getPoiBackendType();
        }
        eventMapBuilderLJ.appendParam("poi_backend_type", poiBackendType);
        eventMapBuilderLJ.appendParam("content_type", "poi");
        eventMapBuilderLJ.appendParam("click_area", str);
        C207521162i.LIZIZ(eventMapBuilderLJ, getDitoViewModel());
        Map<String, String> mapBuilder = eventMapBuilderLJ.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("click_personal_collection", mapBuilder);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C207530162r(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = new LinkedHashMap();
        this.w = UIUtils.getScreenWidth(context);
    }
}
