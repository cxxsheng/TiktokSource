package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.others.BusinessExtraData;
import com.ss.android.ugc.aweme.sticker.IInteractStickerService;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.InteractStickerServiceImpl;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0tLt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1666220tLt extends AbstractC946720adP {
    @Override // X.AbstractC946720adP
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.AbstractC946720adP
    public final InterfaceC1665500tKj LIZIZ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC1666920tN1 abstractC1666920tN1 = new AbstractC1666920tN1(context) { // from class: X.0tVI
            public BusinessExtraData n;

            @Override // X.AbstractC1666920tN1
            public final void LIZJ() {
            }

            @Override // X.AbstractC1666920tN1
            public String getBubbleTitle() {
                return "";
            }

            public final BusinessExtraData getBusinessExtraData() {
                return this.n;
            }

            @Override // X.AbstractC1666920tN1
            public final View LIZ() {
                String popIcon;
                String popText;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                LinearLayout linearLayout = new LinearLayout(getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                CircleImageView circleImageView = new CircleImageView(getContext());
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) UIUtils.dip2Px(getContext(), 32.0f), (int) UIUtils.dip2Px(getContext(), 32.0f));
                layoutParams2.setMargins(0, 0, (int) UIUtils.dip2Px(getContext(), 8.0f), 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(circleImageView, layoutParams2);
                circleImageView.getHierarchy().setPlaceholderImage(R.drawable.__res_0x7f08409f);
                circleImageView.getHierarchy().setFailureImage(R.drawable.__res_0x7f08409f);
                BusinessExtraData businessExtraData = this.n;
                if (businessExtraData != null) {
                    popIcon = businessExtraData.getPopIcon();
                } else {
                    popIcon = null;
                }
                FrescoHelper.bindImage((RemoteImageView) circleImageView, popIcon);
                DmtTextView dmtTextView = new DmtTextView(getContext());
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060095));
                dmtTextView.setTextSize(13.0f);
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2);
                layoutParams3.weight = 1.0f;
                layoutParams3.topMargin = (int) UIUtils.dip2Px(getContext(), 1.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams3);
                dmtTextView.setMaxLines(1);
                dmtTextView.setGravity(16);
                BusinessExtraData businessExtraData2 = this.n;
                if (businessExtraData2 != null) {
                    popText = businessExtraData2.getPopText();
                } else {
                    popText = null;
                }
                dmtTextView.setText(popText);
                TextPaint paint = dmtTextView.getPaint();
                if (paint != null) {
                    paint.setFakeBoldText(true);
                }
                dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
                AutoRTLImageView autoRTLImageView = new AutoRTLImageView(getContext(), null);
                autoRTLImageView.setImageResource(R.drawable.__res_0x7f084dfd);
                linearLayout.addView(circleImageView);
                linearLayout.addView(dmtTextView);
                linearLayout.addView(autoRTLImageView);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(this, 4663));
                return linearLayout;
            }

            @Override // X.AbstractC1666920tN1
            public final void LJ() {
                String stickerId;
                String str;
                String str2;
                String str3;
                String str4;
                String schemaUrlWebFirst;
                String schemaUrlWebFirst2;
                String starAtlasLogExtra;
                String creativeIdStr;
                String logExtra;
                String str5;
                String logExtra2;
                Aweme aweme;
                AnchorInfo anchorInfo;
                AwemeRawAd awemeRawAdLIZIZ;
                AwemeRawAd awemeRawAdLIZIZ2;
                AwemeStarAtlas starAtlasInfo;
                C1665280tKN c1665280tKN;
                C1665280tKN c1665280tKN2;
                C1665280tKN c1665280tKN3;
                C1665280tKN c1665280tKN4;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                BusinessExtraData businessExtraData = this.n;
                String str6 = null;
                if (businessExtraData != null) {
                    stickerId = businessExtraData.getStickerId();
                } else {
                    stickerId = null;
                }
                eventMapBuilderNewBuilder.appendParam("prop_id", stickerId);
                InteractStickerParams interactStickerParams = getInteractStickerParams();
                if (interactStickerParams != null && (c1665280tKN4 = interactStickerParams.LJIJI) != null) {
                    str = c1665280tKN4.LIZ;
                } else {
                    str = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                InteractStickerParams interactStickerParams2 = getInteractStickerParams();
                if (interactStickerParams2 != null && (c1665280tKN3 = interactStickerParams2.LJIJI) != null) {
                    str2 = c1665280tKN3.LIZLLL;
                } else {
                    str2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("log_pb", str2);
                InteractStickerParams interactStickerParams3 = getInteractStickerParams();
                if (interactStickerParams3 != null && (c1665280tKN2 = interactStickerParams3.LJIJI) != null) {
                    str3 = c1665280tKN2.LIZIZ;
                } else {
                    str3 = null;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", str3);
                InteractStickerParams interactStickerParams4 = getInteractStickerParams();
                if (interactStickerParams4 != null && (c1665280tKN = interactStickerParams4.LJIJI) != null) {
                    str4 = c1665280tKN.LIZJ;
                } else {
                    str4 = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", str4);
                BusinessExtraData businessExtraData2 = this.n;
                if (businessExtraData2 != null) {
                    schemaUrlWebFirst = businessExtraData2.getSchemaUrlWebFirst();
                } else {
                    schemaUrlWebFirst = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_method", LJIIJ(schemaUrlWebFirst));
                BusinessExtraData businessExtraData3 = this.n;
                if (businessExtraData3 != null) {
                    schemaUrlWebFirst2 = businessExtraData3.getSchemaUrlWebFirst();
                } else {
                    schemaUrlWebFirst2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("url", schemaUrlWebFirst2);
                eventMapBuilderNewBuilder.appendParam("is_from_ad", CommonAdDataBaseUtils.LJIIIZ(getAweme()));
                Aweme aweme2 = getAweme();
                if (aweme2 != null && (starAtlasInfo = aweme2.getStarAtlasInfo()) != null) {
                    starAtlasLogExtra = starAtlasInfo.getStarAtlasLogExtra();
                } else {
                    starAtlasLogExtra = null;
                }
                eventMapBuilderNewBuilder.appendParamIfNotNull("star_atlas_log_extra", starAtlasLogExtra);
                Aweme aweme3 = getAweme();
                if (aweme3 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null) {
                    creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr();
                } else {
                    creativeIdStr = null;
                }
                eventMapBuilderNewBuilder.appendParamIfNotNull("cid", creativeIdStr);
                Aweme aweme4 = getAweme();
                if (aweme4 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme4)) != null) {
                    logExtra = awemeRawAdLIZIZ.getLogExtra();
                } else {
                    logExtra = null;
                }
                HashMap mapLJIIIZ = LJIIIZ(logExtra);
                if (mapLJIIIZ != null) {
                    str5 = (String) mapLJIIIZ.get("clickid");
                } else {
                    str5 = null;
                }
                eventMapBuilderNewBuilder.appendParamIfNotNull("clickid", str5);
                Aweme aweme5 = getAweme();
                if (aweme5 != null && (anchorInfo = aweme5.getAnchorInfo()) != null) {
                    logExtra2 = anchorInfo.getLogExtra();
                } else {
                    logExtra2 = null;
                }
                HashMap mapLJIIIZ2 = LJIIIZ(logExtra2);
                if (mapLJIIIZ2 != null) {
                    str6 = (String) mapLJIIIZ2.get("clickid_natural");
                }
                eventMapBuilderNewBuilder.appendParamIfNotNull("clickid_natural", str6);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("function_prop_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.common.business.BusinessInteractStickerView", "com.ss.android.ugc.aweme.sticker.common.business.BusinessInteractStickerView", "mobClickSticker", "()V", "0");
                if (getAweme() != null && (aweme = getAweme()) != null && aweme.isAd()) {
                    FeedRawAdLogServiceImpl.LJLLI().LJJJI(getContext(), getAweme());
                    IInteractStickerService iInteractStickerServiceLJII = InteractStickerServiceImpl.LJII();
                    BusinessExtraData businessExtraData4 = this.n;
                    if (businessExtraData4 != null) {
                        businessExtraData4.getStickerId();
                    }
                    iInteractStickerServiceLJII.LIZ();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:122:0x020c  */
            /* JADX WARN: Removed duplicated region for block: B:96:0x01a1  */
            @Override // X.AbstractC1666920tN1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ() {
                /*
                    Method dump skipped, instructions count: 563
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1672050tVI.LIZIZ():void");
            }

            public final void setBusinessExtraData(BusinessExtraData businessExtraData) {
                this.n = businessExtraData;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            public static HashMap LJIIIZ(String str) {
                try {
                    return (HashMap) GsonUtil.fromJson(str, (Class) new HashMap().getClass());
                } catch (JsonSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.com.bu.BusinessInteractStickerView", "gmex", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    return null;
                }
            }

            public static String LJIIJ(String str) {
                String host;
                if (TextUtils.isEmpty(str)) {
                    return "";
                }
                Uri uri = Uri.parse(str);
                if (uri != null) {
                    host = uri.getHost();
                } else {
                    host = null;
                }
                if (TextUtils.equals(host, "webview")) {
                    return "web_url";
                }
                return "open_url";
            }

            @Override // X.AbstractC1666920tN1, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.com.bu.BusinessInteractStickerView", "com_ss_android_ugc_aweme_sticker_common_business_BusinessInteractStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // X.AbstractC1666920tN1
            public final void LJFF(MotionEvent motionEvent) {
                long curPosition;
                String trackList;
                float f;
                float f2;
                float f3;
                float f4;
                RectF rectF;
                boolean zContains;
                String string;
                String stickerIDs;
                List listSplit$default;
                String stickerId;
                long pts;
                if (motionEvent != null && getSceneType() == InteractSceneType.INTERACT) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    InterfaceC1666970tN6 callback = getCallback();
                    if (callback != null) {
                        curPosition = callback.getCurPosition();
                    } else {
                        curPosition = 0;
                    }
                    InteractStickerStruct data = getData();
                    try {
                        Gson gson = GsonProvider.CC.get().getGson();
                        if (data != null) {
                            trackList = data.getTrackList();
                        } else {
                            trackList = null;
                        }
                        List list = (List) GsonProtectorUtils.fromJson(gson, trackList, new TypeToken<List<? extends NormalTrackTimeStamp>>() { // from class: X.0kJI
                        }.getType());
                        if (list != null) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : list) {
                                NormalTrackTimeStamp normalTrackTimeStamp = (NormalTrackTimeStamp) obj;
                                if (normalTrackTimeStamp != null) {
                                    if (normalTrackTimeStamp.getPts() == -1) {
                                        if (curPosition > ((long) normalTrackTimeStamp.getStartTime())) {
                                            arrayList.add(obj);
                                        }
                                    } else {
                                        pts = normalTrackTimeStamp.getPts();
                                    }
                                } else {
                                    pts = 0;
                                }
                                long j = curPosition - pts;
                                if (-160 <= j && j < 161) {
                                    arrayList.add(obj);
                                }
                            }
                            List<NormalTrackTimeStamp> listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList);
                            if (listFilterNotNull != null) {
                                if ((listFilterNotNull instanceof Collection) && listFilterNotNull.isEmpty()) {
                                    return;
                                }
                                for (NormalTrackTimeStamp normalTrackTimeStamp2 : listFilterNotNull) {
                                    if (getInteractStickerParams() == null) {
                                        rectF = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
                                    } else {
                                        InteractStickerParams interactStickerParams = getInteractStickerParams();
                                        if (interactStickerParams != null) {
                                            f = interactStickerParams.LIZ;
                                        } else {
                                            f = 0.0f;
                                        }
                                        float width = f * normalTrackTimeStamp2.getWidth();
                                        InteractStickerParams interactStickerParams2 = getInteractStickerParams();
                                        if (interactStickerParams2 != null) {
                                            f2 = interactStickerParams2.LIZIZ;
                                        } else {
                                            f2 = 0.0f;
                                        }
                                        float height = f2 * normalTrackTimeStamp2.getHeight();
                                        InteractStickerParams interactStickerParams3 = getInteractStickerParams();
                                        if (interactStickerParams3 != null) {
                                            f3 = interactStickerParams3.LIZ;
                                        } else {
                                            f3 = 0.0f;
                                        }
                                        float f5 = 2;
                                        float x2 = (f3 * normalTrackTimeStamp2.getX()) - (width / f5);
                                        InteractStickerParams interactStickerParams4 = getInteractStickerParams();
                                        if (interactStickerParams4 != null) {
                                            f4 = interactStickerParams4.LIZIZ;
                                        } else {
                                            f4 = 0.0f;
                                        }
                                        float y2 = (f4 * normalTrackTimeStamp2.getY()) - (height / f5);
                                        rectF = new RectF(x2, y2, width + x2, height + y2);
                                    }
                                    float rotation = normalTrackTimeStamp2.getRotation();
                                    if (Math.abs(rotation) <= 0.0f) {
                                        zContains = rectF.contains(x, y);
                                    } else {
                                        float fCenterX = rectF.centerX();
                                        float fCenterY = rectF.centerY();
                                        double d = -rotation;
                                        float fSin = (float) Math.sin(Math.toRadians(d));
                                        float fCos = (float) Math.cos(Math.toRadians(d));
                                        float f6 = x - fCenterX;
                                        float f7 = y - fCenterY;
                                        zContains = rectF.contains((fCenterX + (f6 * fCos)) - (f7 * fSin), fCenterY + (f7 * fCos) + (f6 * fSin));
                                    }
                                    if (zContains) {
                                        Aweme aweme = getAweme();
                                        if (aweme != null && (stickerIDs = aweme.getStickerIDs()) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) stickerIDs, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && (!(listSplit$default instanceof Collection) || !listSplit$default.isEmpty())) {
                                            for (Object obj2 : listSplit$default) {
                                                BusinessExtraData businessExtraData = this.n;
                                                if (businessExtraData != null) {
                                                    stickerId = businessExtraData.getStickerId();
                                                } else {
                                                    stickerId = null;
                                                }
                                                if (Intrinsics.areEqual(obj2, stickerId)) {
                                                    LJIIIIZZ(motionEvent.getRawX(), motionEvent.getRawY());
                                                    LJ();
                                                    return;
                                                }
                                            }
                                        }
                                        Context context2 = getContext();
                                        BusinessExtraData businessExtraData2 = this.n;
                                        if (businessExtraData2 == null || (string = businessExtraData2.getOfflineToast()) == null) {
                                            string = getContext().getString(R.string.__res_0x7f110eb3);
                                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                        }
                                        DmtToast.makeNeutralToast(context2, string).show();
                                        return;
                                    }
                                }
                            }
                        }
                    } catch (JsonSyntaxException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.com.bu.BusinessInteractStickerView", "getCurStickerLocation", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                        CrashlyticsWrapper.log("InteractStickerUtils.kt : e " + e);
                    }
                }
            }

            @Override // X.AbstractC1666920tN1, X.InterfaceC1665500tKj
            public final void W9(InteractStickerStruct data, InteractStickerParams interactStickerParams, InteractSceneType interactSceneType, Aweme aweme, InterfaceC1666970tN6 callback) {
                BusinessExtraData businessExtraData;
                String stickerId;
                String str;
                String str2;
                String str3;
                String str4;
                String schemaUrlWebFirst;
                C1665280tKN c1665280tKN;
                C1665280tKN c1665280tKN2;
                C1665280tKN c1665280tKN3;
                C1665280tKN c1665280tKN4;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(interactSceneType, "interactSceneType");
                Intrinsics.checkNotNullParameter(callback, "callback");
                super.W9(data, interactStickerParams, interactSceneType, aweme, callback);
                String schemaUrlWebFirst2 = null;
                try {
                    businessExtraData = (BusinessExtraData) GsonProvider.CC.get().getGson().fromJson(JSONObjectProtectorUtils.getString(new JSONObject(data.getAttr()), "interaction_extra"), BusinessExtraData.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.com.bu.BusinessInteractStickerView", "bid", "java/lang/Exception", ProfileManager.VERSION);
                    businessExtraData = null;
                }
                this.n = businessExtraData;
                if (aweme != null && aweme.isAd()) {
                    FeedRawAdLogServiceImpl.LJLLI().LJJIIZ(getContext(), aweme);
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (businessExtraData != null) {
                    stickerId = businessExtraData.getStickerId();
                } else {
                    stickerId = null;
                }
                eventMapBuilderNewBuilder.appendParam("prop_id", stickerId);
                if (interactStickerParams != null && (c1665280tKN4 = interactStickerParams.LJIJI) != null) {
                    str = c1665280tKN4.LIZ;
                } else {
                    str = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                if (interactStickerParams != null && (c1665280tKN3 = interactStickerParams.LJIJI) != null) {
                    str2 = c1665280tKN3.LIZLLL;
                } else {
                    str2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("log_pb", str2);
                if (interactStickerParams != null && (c1665280tKN2 = interactStickerParams.LJIJI) != null) {
                    str3 = c1665280tKN2.LIZIZ;
                } else {
                    str3 = null;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", str3);
                if (interactStickerParams != null && (c1665280tKN = interactStickerParams.LJIJI) != null) {
                    str4 = c1665280tKN.LIZJ;
                } else {
                    str4 = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", str4);
                if (businessExtraData != null) {
                    schemaUrlWebFirst = businessExtraData.getSchemaUrlWebFirst();
                } else {
                    schemaUrlWebFirst = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_method", LJIIJ(schemaUrlWebFirst));
                if (businessExtraData != null) {
                    schemaUrlWebFirst2 = businessExtraData.getSchemaUrlWebFirst();
                }
                eventMapBuilderNewBuilder.appendParam("url", schemaUrlWebFirst2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("function_prop_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.common.business.BusinessInteractStickerView", "com.ss.android.ugc.aweme.sticker.common.business.BusinessInteractStickerView", "bindData", "(Lcom/ss/android/ugc/aweme/sticker/data/InteractStickerStruct;Lcom/ss/android/ugc/aweme/sticker/InteractStickerParams;Lcom/ss/android/ugc/aweme/base/InteractSceneType;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/base/BaseInteractStickerCallback;)V", "0");
            }

            @Override // X.AbstractC1666920tN1, X.InterfaceC1665500tKj
            public final void Y9(InteractStickerStruct struct, NormalTrackTimeStamp location, C1665620tKv containerPosition, InteractStickerContainer container, int i, int i2, Integer num) {
                Intrinsics.checkNotNullParameter(struct, "struct");
                Intrinsics.checkNotNullParameter(location, "location");
                Intrinsics.checkNotNullParameter(containerPosition, "containerPosition");
                Intrinsics.checkNotNullParameter(container, "container");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -1));
                setVisibility(0);
            }
        };
        this.LIZJ = abstractC1666920tN1;
        return abstractC1666920tN1;
    }
}
