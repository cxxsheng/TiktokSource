package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.suggest.CommentExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.Params;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0a4u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925330a4u extends FrameLayout {
    public final GridLayout a;
    public final View b;
    public final TextView c;
    public Room d;

    public final TextView getScrollTextView() {
        return this.c;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.roo25.SearchRoomBackPreviewCardView", "com_ss_android_ugc_aweme_feed_widget_roombacksearchcard_SearchRoomBackPreviewCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C925330a4u(Context context, Function0 closeAction) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
        FrameLayout.inflate(context, R.layout.__res_0x7f0d2277, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j8p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (GridLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wy3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS16S0200000_2(closeAction, this, 557));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new View.OnClickListener() { // from class: X.04gf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1204204gf.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1204204gf viewOnClickListenerC1204204gf, View view) {
                String simpleName;
                viewOnClickListenerC1204204gf.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1204204gf.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.roo25.SearchRoomBackPreviewCardView$2", "com_ss_android_ugc_aweme_feed_widget_roombacksearchcard_SearchRoomBackPreviewCardView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public static void LIZ(C925450a56 c925450a56, VHPreviewContext vHPreviewContext) {
        String str;
        Integer numValueOf;
        Long l;
        List<Word> list;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("words_source", "related_search_anchor_live");
        JSONObject jSONObject = null;
        if (c925450a56 != null) {
            str = c925450a56.LJII;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("impr_id", str);
        if (c925450a56 != null && (list = c925450a56.LJIILJJIL) != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("words_num", numValueOf);
        eventMapBuilderNewBuilder.appendParam("search_position", vHPreviewContext.j);
        if (c925450a56 != null) {
            l = c925450a56.LJFF;
        } else {
            l = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_group_id", l);
        if (c925450a56 != null) {
            jSONObject = c925450a56.LJ;
        }
        eventMapBuilderNewBuilder.appendParam("after_feed_params", String.valueOf(jSONObject));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.roombacksearchcard.SearchRoomBackPreviewCardView", "com.ss.android.ugc.aweme.feed.widget.roombacksearchcard.SearchRoomBackPreviewCardView", "mobTrendingShow", "(Lcom/ss/android/ugc/aweme/feed/widget/bottomsearch/SearchWordExtraInfo;Lcom/bytedance/livesdk/preview/viewmodel/VHPreviewContext;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(X.C925450a56 r14, com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r15) {
        /*
            if (r14 == 0) goto L96
            java.util.List<com.ss.android.ugc.aweme.discover.model.suggest.Word> r0 = r14.LJIILJJIL
            if (r0 == 0) goto L96
            int r3 = r0.size()
            r2 = 0
        Lb:
            if (r2 >= r3) goto L96
            r5 = 0
            if (r14 == 0) goto L94
            java.util.List<com.ss.android.ugc.aweme.discover.model.suggest.Word> r0 = r14.LJIILJJIL
            if (r0 == 0) goto L94
            java.lang.Object r6 = kotlin.collections.CollectionsKt.getOrNull(r0, r2)
            com.ss.android.ugc.aweme.discover.model.suggest.Word r6 = (com.ss.android.ugc.aweme.discover.model.suggest.Word) r6
        L1a:
            java.lang.String r7 = "prelive_trending_words_info"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "words_source"
            java.lang.String r0 = "related_search_anchor_live"
            r4.appendParam(r1, r0)
            if (r6 == 0) goto L92
            java.lang.String r1 = r6.getId()
        L2d:
            java.lang.String r0 = "group_id"
            r4.appendParam(r0, r1)
            java.lang.String r0 = "words_position"
            r4.appendParam(r0, r2)
            java.lang.String r1 = r15.j
            java.lang.String r0 = "search_position"
            r4.appendParam(r0, r1)
            if (r6 == 0) goto L90
            java.lang.String r1 = r6.getWord()
        L44:
            java.lang.String r0 = "words_content"
            r4.appendParam(r0, r1)
            if (r14 == 0) goto L8e
            boolean r0 = r14.LIZ()
            r1 = 1
            if (r0 != r1) goto L8e
        L52:
            java.lang.String r0 = "is_valid"
            r4.appendParam(r0, r1)
            if (r14 == 0) goto L8c
            java.lang.Long r1 = r14.LIZJ
        L5b:
            java.lang.String r0 = "valid_ts"
            r4.appendParam(r0, r1)
            if (r14 == 0) goto L8a
            org.json.JSONObject r0 = r14.LJ
        L64:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "after_feed_params"
            r4.appendParam(r0, r1)
            if (r14 == 0) goto L71
            java.lang.String r5 = r14.LJIIIIZZ
        L71:
            java.lang.String r0 = "pitaya_upload_info"
            r4.appendParam(r0, r5)
            java.util.Map r8 = r4.builder()
            java.lang.String r9 = "com.ss.android.ugc.aweme.feed.widget.roombacksearchcard.SearchRoomBackPreviewCardView"
            java.lang.String r10 = "com.ss.android.ugc.aweme.feed.widget.roombacksearchcard.SearchRoomBackPreviewCardView"
            java.lang.String r11 = "mobTryShow"
            java.lang.String r12 = "(Lcom/ss/android/ugc/aweme/feed/widget/bottomsearch/SearchWordExtraInfo;Lcom/bytedance/livesdk/preview/viewmodel/VHPreviewContext;)V"
            java.lang.String r13 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r7, r8, r9, r10, r11, r12, r13)
            int r2 = r2 + 1
            goto Lb
        L8a:
            r0 = r5
            goto L64
        L8c:
            r1 = r5
            goto L5b
        L8e:
            r1 = 0
            goto L52
        L90:
            r1 = r5
            goto L44
        L92:
            r1 = r5
            goto L2d
        L94:
            r6 = r5
            goto L1a
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C925330a4u.LIZJ(X.0a56, com.bytedance.livesdk.preview.viewmodel.VHPreviewContext):void");
    }

    public static void LIZIZ(C925450a56 c925450a56, VHPreviewContext vHPreviewContext, int i) {
        Word word;
        String recallSource;
        String str;
        String id;
        String word2;
        Long l;
        String ecomCoverImageUrl;
        String ecomSearchResultProductId;
        String recommendReason;
        Params params;
        CommentExtraInfo extraInfo;
        Params params2;
        CommentExtraInfo extraInfo2;
        Params params3;
        CommentExtraInfo extraInfo3;
        Params params4;
        List<Word> list;
        JSONObject jSONObject = null;
        if (c925450a56 != null && (list = c925450a56.LJIILJJIL) != null) {
            word = (Word) CollectionsKt___CollectionsKt.getOrNull(list, i);
        } else {
            word = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("words_source", "related_search_anchor_live");
        if (word != null && (params4 = word.getParams()) != null) {
            recallSource = params4.getRecallSource();
        } else {
            recallSource = null;
        }
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, recallSource);
        if (c925450a56 != null) {
            str = c925450a56.LJII;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("impr_id", str);
        if (word != null) {
            id = word.getId();
        } else {
            id = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", id);
        eventMapBuilderNewBuilder.appendParam("words_position", i);
        eventMapBuilderNewBuilder.appendParam("search_position", vHPreviewContext.j);
        if (word != null) {
            word2 = word.getWord();
        } else {
            word2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("words_content", word2);
        if (c925450a56 != null) {
            l = c925450a56.LJFF;
        } else {
            l = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_group_id", l);
        if (word != null && (params3 = word.getParams()) != null && (extraInfo3 = params3.getExtraInfo()) != null) {
            ecomCoverImageUrl = extraInfo3.getEcomCoverImageUrl();
        } else {
            ecomCoverImageUrl = null;
        }
        eventMapBuilderNewBuilder.appendParam("words_url", ecomCoverImageUrl);
        if (word != null && (params2 = word.getParams()) != null && (extraInfo2 = params2.getExtraInfo()) != null) {
            ecomSearchResultProductId = extraInfo2.getEcomSearchResultProductId();
        } else {
            ecomSearchResultProductId = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_result_id", ecomSearchResultProductId);
        if (word != null && (params = word.getParams()) != null && (extraInfo = params.getExtraInfo()) != null) {
            recommendReason = extraInfo.getRecommendReason();
        } else {
            recommendReason = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("tag_type", recommendReason);
        if (c925450a56 != null) {
            jSONObject = c925450a56.LJ;
        }
        eventMapBuilderNewBuilder.appendParam("after_feed_params", String.valueOf(jSONObject));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.roombacksearchcard.SearchRoomBackPreviewCardView", "com.ss.android.ugc.aweme.feed.widget.roombacksearchcard.SearchRoomBackPreviewCardView", "mobTrendingWordsShow", "(Lcom/ss/android/ugc/aweme/feed/widget/bottomsearch/SearchWordExtraInfo;Lcom/bytedance/livesdk/preview/viewmodel/VHPreviewContext;I)V", "0");
    }
}
