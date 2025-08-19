package X;

import Y.ACListenerS45S0200000_33;
import Y.ACListenerS7S0300000_6;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnUnitType;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.SelectEpisodeButtonType;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.LVideoVipBottomActionDelegate$tryMoveToPreviewDouble$1;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.LVideoVipBottomActionDelegate$tryMoveToPreviewSingleHighlight$1;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.LVideoVipBottomActionDelegate$tryMoveToPreviewSingleNormal$1;
import com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.LVideoVipState;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType;
import com.ss.android.ugc.aweme.payment.trackevent.CeButtonType;
import com.ss.android.ugc.aweme.payment.trackevent.CePaidEntrance;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import com.ss.ugc.aweme.SelectEpisodeButtonStruct;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import t.TimonTransmit;

/* renamed from: X.0u00, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1691090u00 extends BaseBottomActionDelegate {
    public boolean LJIIIIZZ;
    public LVideoVipState LJIIIZ;
    public C1691750u14 LJIIJ;

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LIZ() {
        super.LIZ();
        this.LJIIIIZZ = false;
        this.LJIIJ = null;
        this.LJIIIZ = LVideoVipState.NONE;
    }

    public final SelectEpisodeButtonStruct LJIIL() {
        Aweme aweme;
        SelectEpisodeButtonStruct selectEpisodeButtonStruct;
        Aweme aweme2 = this.LIZLLL;
        boolean z = false;
        if (aweme2 != null && (selectEpisodeButtonStruct = aweme2.selectEpisodeButton) != null && selectEpisodeButtonStruct.buttonType == SelectEpisodeButtonType.LVIDEO_EPISODE.getType()) {
            z = true;
        }
        if (!z || (aweme = this.LIZLLL) == null) {
            return null;
        }
        return aweme.selectEpisodeButton;
    }

    public final EntertainmentButtonInfo LJIIIZ() {
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        Aweme aweme = this.LIZLLL;
        Object obj = null;
        if (aweme == null || (entertainmentUIConfig = aweme.entertainmentUiConfig) == null || (list = entertainmentUIConfig.flowBottomButtons) == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((EntertainmentButtonInfo) next).type == CeButtonType.BUTTON_TYPE_LONG_VIDEO_VIP.getValue()) {
                obj = next;
                break;
            }
        }
        return (EntertainmentButtonInfo) obj;
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIILLIIL() {
        LifecycleCoroutineScope lifecycleScope;
        LifecycleCoroutineScope lifecycleScope2;
        LVideoVipState lVideoVipState = this.LJIIIZ;
        LVideoVipState lVideoVipState2 = LVideoVipState.NONE;
        if (lVideoVipState == lVideoVipState2 && LJIIL() != null && LJIIIZ() != null) {
            this.LJIIIZ = LVideoVipState.PREVIEW_DOUBLE;
            LifecycleOwner lifecycleOwnerLJ = LJ();
            if (lifecycleOwnerLJ != null && (lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ)) != null) {
                BuildersKt__Builders_commonKt.launch$default(lifecycleScope2, null, null, new LVideoVipBottomActionDelegate$tryMoveToPreviewDouble$1(this, null), 3, null);
            }
            LJIJJLI(BtnUnitType.RIGHT_OF_DOUBLE);
            return;
        }
        if (this.LJIIIZ != lVideoVipState2 || LJIIIZ() == null) {
            return;
        }
        this.LJIIIZ = LVideoVipState.PREVIEW_SINGLE_NORMAL;
        LifecycleOwner lifecycleOwnerLJ2 = LJ();
        if (lifecycleOwnerLJ2 != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ2)) != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new LVideoVipBottomActionDelegate$tryMoveToPreviewSingleNormal$1(this, null), 3, null);
        }
        LJIJJLI(BtnUnitType.SINGLE);
        this.LJI.postDelayed(new Runnable() { // from class: X.0eh7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LifecycleCoroutineScope lifecycleScope3;
                C1691090u00 c1691090u00 = this.a;
                if (c1691090u00.LJIIIZ == LVideoVipState.PREVIEW_SINGLE_NORMAL) {
                    c1691090u00.LJIIIZ = LVideoVipState.PREVIEW_SINGLE_HIGHLIGHT;
                    LifecycleOwner lifecycleOwnerLJ3 = c1691090u00.LJ();
                    if (lifecycleOwnerLJ3 != null && (lifecycleScope3 = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLJ3)) != null) {
                        BuildersKt__Builders_commonKt.launch$default(lifecycleScope3, null, null, new LVideoVipBottomActionDelegate$tryMoveToPreviewSingleHighlight$1(c1691090u00, null), 3, null);
                    }
                    c1691090u00.LJIJJLI(BtnUnitType.SINGLE);
                }
            }
        }, 1000L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1691090u00(IFeedBottomBtnAbility feedBottomBtnAbility) {
        super(feedBottomBtnAbility);
        Intrinsics.checkNotNullParameter(feedBottomBtnAbility, "feedBottomBtnAbility");
        this.LJIIIZ = LVideoVipState.NONE;
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJ(DuxTextView duxTextView) {
        EntertainmentButtonInfo entertainmentButtonInfoLJIIIZ;
        EntertainmentButtonInfo entertainmentButtonInfoLJIIIZ2;
        LVideoVipState lVideoVipState = this.LJIIIZ;
        if (lVideoVipState == LVideoVipState.PREVIEW_SINGLE_NORMAL) {
            if (duxTextView != null && (entertainmentButtonInfoLJIIIZ2 = LJIIIZ()) != null) {
                duxTextView.setText(entertainmentButtonInfoLJIIIZ2.text);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS7S0300000_6(duxTextView, this, entertainmentButtonInfoLJIIIZ2, 47));
                return;
            }
            return;
        }
        if (lVideoVipState == LVideoVipState.PREVIEW_SINGLE_HIGHLIGHT && duxTextView != null && (entertainmentButtonInfoLJIIIZ = LJIIIZ()) != null) {
            duxTextView.setText(entertainmentButtonInfoLJIIIZ.text);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS7S0300000_6(duxTextView, this, entertainmentButtonInfoLJIIIZ, 48));
        }
    }

    public final void LJIJJLI(BtnUnitType btnUnitType) {
        String eventType;
        Object fromGroupId;
        FeedParam feedParamLJJ;
        String eventType2;
        String aid;
        MobTracker mobTracker = MobTracker.INSTANCE;
        VideoItemParams videoItemParams = this.LJ;
        String eventType3 = null;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        Aweme aweme = this.LIZLLL;
        mobTracker.getClass();
        Map mapLJII = MobTracker.LJII(aweme, eventType, false);
        if (mapLJII == null || (fromGroupId = mapLJII.get("from_group_id")) == null) {
            VideoItemParams videoItemParams2 = this.LJ;
            if (videoItemParams2 != null && (feedParamLJJ = videoItemParams2.LJJ()) != null) {
                fromGroupId = feedParamLJJ.getFromGroupId();
            } else {
                fromGroupId = null;
            }
        }
        VideoItemParams videoItemParams3 = this.LJ;
        if (videoItemParams3 != null) {
            eventType2 = videoItemParams3.getEventType();
        } else {
            eventType2 = null;
        }
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("ce_paid_entrance", CePaidEntrance.TRY_BUTTON.getValue());
        String str = "";
        if (fromGroupId == null) {
            fromGroupId = "";
        }
        pairArr[1] = TuplesKt.to("from_group_id", fromGroupId);
        C1697090u9g.LJIILJJIL(eventType2, "lv_member_btn_show", MapsKt__MapsKt.mapOf(pairArr), this.LIZLLL, null);
        Pair[] pairArr2 = new Pair[1];
        Aweme aweme2 = this.LIZLLL;
        if (aweme2 != null && (aid = aweme2.getAid()) != null) {
            str = aid;
        }
        pairArr2[0] = TuplesKt.to("ce_item_id", str);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr2);
        VideoItemParams videoItemParams4 = this.LJ;
        if (videoItemParams4 != null) {
            eventType3 = videoItemParams4.getEventType();
        }
        Map<? extends String, ? extends String> mapLJII2 = C1697090u9g.LJII(eventType3, "lv_member_btn_show", null, this.LIZLLL, null, Boolean.FALSE);
        if (mapLJII2 == null) {
            mapLJII2 = new LinkedHashMap<>();
        }
        mapMutableMapOf.putAll(mapLJII2);
        this.LIZIZ.LIZJ(false, btnUnitType, mapMutableMapOf);
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIJI(final DuxTextView duxTextView, DuxTextView duxTextView2) {
        EntertainmentButtonInfo entertainmentButtonInfoLJIIIZ;
        String str;
        if (this.LJIIIZ == LVideoVipState.PREVIEW_DOUBLE) {
            if (duxTextView != null) {
                duxTextView.setGravity(8388627);
                Drawable drawable = ContextCompat.getDrawable(duxTextView.getContext(), R.drawable.__res_0x7f082ce2);
                duxTextView.setCompoundDrawablePadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                final int intrinsicWidth = 0;
                if (drawable != null) {
                    drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                }
                duxTextView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
                if (drawable != null) {
                    intrinsicWidth = drawable.getIntrinsicWidth();
                }
                SelectEpisodeButtonStruct selectEpisodeButtonStructLJIIL = LJIIL();
                if (selectEpisodeButtonStructLJIIL == null || (str = selectEpisodeButtonStructLJIIL.titlePrefix) == null) {
                    str = "选集";
                }
                duxTextView.setText(str);
                TimonTransmit.android_view_View_post(duxTextView, new Runnable() { // from class: X.0cxT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context;
                        QContext qContext = this.a.LJFF;
                        if (qContext != null) {
                            context = qContext.context();
                        } else {
                            context = null;
                        }
                        duxTextView.setPadding(((int) ((((ScreenUtils.getScreenWidth(context) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 113, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) / 2) - (intrinsicWidth + duxTextView.getTextSize())) / 2)) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                    }
                });
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS45S0200000_33(duxTextView, this, 17));
            }
            if (duxTextView2 != null && (entertainmentButtonInfoLJIIIZ = LJIIIZ()) != null) {
                duxTextView2.setText(entertainmentButtonInfoLJIIIZ.text);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS7S0300000_6(duxTextView2, this, entertainmentButtonInfoLJIIIZ, 46));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIL(EntertainmentButtonInfo entertainmentButtonInfo, BtnUnitType btnUnitType) {
        String eventType;
        Object fromGroupId;
        FeedParam feedParamLJJ;
        String eventType2;
        String aid;
        FeedParam feedParamLJJ2;
        String eventType3;
        Object fromGroupId2;
        FeedParam feedParamLJJ3;
        String aid2;
        String strLJIIZILJ;
        FragmentActivity fragmentActivityActivity;
        String eventType4;
        FeedParam feedParamLJJ4;
        String str = entertainmentButtonInfo.schema;
        String eventType5 = null;
        String str2 = "";
        if (str != null) {
            Aweme aweme = this.LIZLLL;
            VideoItemParams videoItemParams = this.LJ;
            if (videoItemParams != null) {
                feedParamLJJ2 = videoItemParams.LJJ();
            } else {
                feedParamLJJ2 = null;
            }
            C03O8 c03o8LJI = C1691380u0T.LJI(aweme, feedParamLJJ2, false, "LVideoVipBottomActionDelegate", null, 16);
            MobTracker mobTracker = MobTracker.INSTANCE;
            VideoItemParams videoItemParams2 = this.LJ;
            if (videoItemParams2 != null) {
                eventType3 = videoItemParams2.getEventType();
            } else {
                eventType3 = null;
            }
            Aweme aweme2 = this.LIZLLL;
            mobTracker.getClass();
            Map mapLJII = MobTracker.LJII(aweme2, eventType3, false);
            if (mapLJII == null || (fromGroupId2 = mapLJII.get("from_group_id")) == null) {
                VideoItemParams videoItemParams3 = this.LJ;
                if (videoItemParams3 != null && (feedParamLJJ3 = videoItemParams3.LJJ()) != null) {
                    fromGroupId2 = feedParamLJJ3.getFromGroupId();
                } else {
                    fromGroupId2 = null;
                }
            }
            Map<String, String> mapLIZIZ = c03o8LJI.LIZIZ();
            mapLIZIZ.put("ce_paid_entrance", CePaidEntrance.TRY_BUTTON.getValue());
            Aweme aweme3 = this.LIZLLL;
            if (aweme3 == null || (aid2 = aweme3.getAid()) == null) {
                aid2 = "";
            }
            mapLIZIZ.put("a_id", aid2);
            Aweme aweme4 = this.LIZLLL;
            if (aweme4 == null) {
                strLJIIZILJ = "";
            } else {
                strLJIIZILJ = C1695730u7U.LJIIZILJ(aweme4);
            }
            mapLIZIZ.put("content_id", strLJIIZILJ);
            mapLIZIZ.put("video_type", String.valueOf(VideoType.LONG_VIDEO.getType()));
            if (fromGroupId2 == null) {
                fromGroupId2 = "";
            }
            mapLIZIZ.put("from_group_id", fromGroupId2);
            QContext qContext = this.LJFF;
            if (qContext != null) {
                fragmentActivityActivity = qContext.activity();
            } else {
                fragmentActivityActivity = null;
            }
            HashMap map = new HashMap(mapLIZIZ);
            Pair[] pairArr = new Pair[2];
            VideoItemParams videoItemParams4 = this.LJ;
            if (videoItemParams4 == null || (feedParamLJJ4 = videoItemParams4.LJJ()) == null || (eventType4 = feedParamLJJ4.getEventType()) == null) {
                eventType4 = "";
            }
            pairArr[0] = TuplesKt.to("enter_from", eventType4);
            String strLIZIZ = C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(this.LIZLLL));
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            pairArr[1] = TuplesKt.to("logid", strLIZIZ);
            C1694440u5P.LIZJ(fragmentActivityActivity, str, map, MapsKt__MapsKt.hashMapOf(pairArr), this.LIZLLL, null, null);
        }
        MobTracker mobTracker2 = MobTracker.INSTANCE;
        VideoItemParams videoItemParams5 = this.LJ;
        if (videoItemParams5 != null) {
            eventType = videoItemParams5.getEventType();
        } else {
            eventType = null;
        }
        Aweme aweme5 = this.LIZLLL;
        mobTracker2.getClass();
        Map mapLJII2 = MobTracker.LJII(aweme5, eventType, false);
        if (mapLJII2 == null || (fromGroupId = mapLJII2.get("from_group_id")) == null) {
            VideoItemParams videoItemParams6 = this.LJ;
            if (videoItemParams6 != null && (feedParamLJJ = videoItemParams6.LJJ()) != null) {
                fromGroupId = feedParamLJJ.getFromGroupId();
            } else {
                fromGroupId = null;
            }
        }
        VideoItemParams videoItemParams7 = this.LJ;
        if (videoItemParams7 != null) {
            eventType2 = videoItemParams7.getEventType();
        } else {
            eventType2 = null;
        }
        Pair[] pairArr2 = new Pair[2];
        pairArr2[0] = TuplesKt.to("ce_paid_entrance", CePaidEntrance.TRY_BUTTON.getValue());
        if (fromGroupId == null) {
            fromGroupId = "";
        }
        pairArr2[1] = TuplesKt.to("from_group_id", fromGroupId);
        C1697090u9g.LJIILJJIL(eventType2, "lv_member_btn_click", MapsKt__MapsKt.mapOf(pairArr2), this.LIZLLL, null);
        Pair[] pairArr3 = new Pair[1];
        Aweme aweme6 = this.LIZLLL;
        if (aweme6 != null && (aid = aweme6.getAid()) != null) {
            str2 = aid;
        }
        pairArr3[0] = TuplesKt.to("ce_item_id", str2);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr3);
        VideoItemParams videoItemParams8 = this.LJ;
        if (videoItemParams8 != null) {
            eventType5 = videoItemParams8.getEventType();
        }
        Map<? extends String, ? extends String> mapLJII3 = C1697090u9g.LJII(eventType5, "lv_member_btn_click", null, this.LIZLLL, null, Boolean.FALSE);
        if (mapLJII3 == null) {
            mapLJII3 = new LinkedHashMap<>();
        }
        mapMutableMapOf.putAll(mapLJII3);
        this.LIZIZ.LIZJ(false, btnUnitType, mapMutableMapOf);
    }

    @Override // com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate.BaseBottomActionDelegate, com.ss.android.ugc.aweme.payment.adcharge.bottomaction.IBottomActionDelegate
    public final void LJIILL(QContext qContext, VideoItemParams videoItemParams, Aweme aweme) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.LJIILL(qContext, videoItemParams, aweme);
        if (!this.LJIIIIZZ) {
            this.LJIIIIZZ = true;
            this.LJIIJ = (C1691750u14) ViewModelProviders.of(qContext.activity()).get(C1691750u14.class);
        }
    }
}
