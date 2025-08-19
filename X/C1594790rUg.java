package X;

import Y.ACListenerS9S0110000_16;
import android.content.Context;
import android.text.SpannableString;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.openplatform.api.constant.LaunchParamConstant$Scene;
import com.bytedance.android.live.ui.artist.ArtistTextView;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.utils.LiveRoomEventParamUtils;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.OperateInfo;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.PinCommon;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0rUg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1594790rUg extends FrameLayout implements InterfaceC1595330rVY {
    public Map<Integer, View> a;
    public final ArtistTextView b;
    public final TextView c;
    public final View d;
    public final View e;
    public final LottieAnimationView f;
    public final HSImageView g;
    public final TextView h;
    public final TextView i;
    public final ConstraintLayout j;
    public final TextView k;
    public final Button l;

    /* renamed from: m, reason: collision with root package name */
    public final C1594790rUg f3477m;

    @Override // X.InterfaceC1595330rVY
    public View getView() {
        return this.f3477m;
    }

    @Override // X.InterfaceC1595330rVY
    public int getMinHeight() {
        return UtilityKotlinExtentionsKt.LJIIJ(74);
    }

    @Override // X.InterfaceC1595330rVY
    public int getContentHeight() {
        return LJ(R.id.content_layout).getHeight();
    }

    @Override // X.InterfaceC1595330rVY
    public final void LIZIZ(HighlightItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    public final View LJ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.microapp.PinMicroAppHighlightPageItemView", "com_bytedance_android_livesdk_interactivity_pin_business_microapp_PinMicroAppHighlightPageItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1594790rUg(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        FrameLayout.inflate(context, R.layout.__res_0x7f0d3e92, this);
        ArtistTextView artistTextView = (ArtistTextView) LJ(R.id.tv_title);
        this.b = artistTextView;
        this.c = (TextView) LJ(R.id._3fy_res_0x7f0abf46);
        this.e = LJ(R.id.v7s);
        this.f = (LottieAnimationView) LJ(R.id._471_res_0x7f0aca08);
        this.d = LJ(R.id.qy2);
        this.g = (HSImageView) LJ(R.id.m___res_0x7f0a590a);
        this.h = (TextView) LJ(R.id._2oz_res_0x7f0aba67);
        this.i = (TextView) LJ(R.id._2oy_res_0x7f0aba66);
        this.j = (ConstraintLayout) LJ(R.id.tdp);
        this.k = (TextView) LJ(R.id.ekm);
        this.l = (Button) LJ(R.id.ekg);
        artistTextView.setTextSize(C1621630sBy.LIZIZ(11.0f));
        artistTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
        artistTextView.setIncludeFontPadding(false);
        artistTextView.setMaxLines(1);
        artistTextView.setEllipsis("…");
        this.f3477m = this;
    }

    @Override // X.InterfaceC1595330rVY
    public final void LIZ(InterfaceC1595270rVS interfaceC1595270rVS, HighlightItem highlightItem) {
        C1594990rV0.LIZIZ(interfaceC1595270rVS, highlightItem);
    }

    @Override // X.InterfaceC1595330rVY
    public final void LIZLLL(InterfaceC1595270rVS interfaceC1595270rVS, HighlightItem highlightItem) {
        C1594990rV0.LIZ(interfaceC1595270rVS, highlightItem);
    }

    @Override // X.InterfaceC1595330rVY
    public final void LIZJ(InterfaceC1595270rVS pinContainer, HighlightItem highlightItem) throws JSONException {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        InterfaceC1702406ep<C1585850rGG> interfaceC1702406epFq;
        C1585850rGG value;
        String creator;
        Intrinsics.checkNotNullParameter(pinContainer, "pinContainer");
        Intrinsics.checkNotNullParameter(highlightItem, "highlightItem");
        boolean zIsAnchor = DataCenterExtensionsKt.isAnchor(pinContainer.getDataCenter(), false);
        final C2497109ji c2497109ji = highlightItem.microAppData;
        if (c2497109ji == null) {
            this.b.setText("");
            UtilityKotlinExtentionsKt.LJIJI(this.d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, null);
            setClickable(false);
            return;
        }
        ArtistTextView artistTextView = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        sb.append(c2497109ji.h);
        sb.append(" 分享小程序");
        artistTextView.setText(StringBuilderCache.release(sb));
        if (c2497109ji.isReviewing()) {
            UtilityKotlinExtentionsKt.LJIJI(this.d);
            UtilityKotlinExtentionsKt.LJIL(this.e);
            this.f.playAnimation();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
            setClickable(false);
        } else {
            UtilityKotlinExtentionsKt.LJIJI(this.e);
            this.f.pauseAnimation();
            UtilityKotlinExtentionsKt.LJIL(this.d);
            this.h.setText(c2497109ji.e);
            this.i.setText(c2497109ji.f);
            ImageLoader.LJIIJ(this.g, c2497109ji.d);
            if (zIsAnchor) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, new View.OnLongClickListener() { // from class: X.0QSd
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view);
                        }
                        OperateMonitor.onLongClick(view, ViewOnLongClickListenerC674800QSd.class.getName());
                        return LIZ(this, view);
                    }

                    public static boolean LIZ(ViewOnLongClickListenerC674800QSd viewOnLongClickListenerC674800QSd, View view) {
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(System.currentTimeMillis());
                                sb2.append(",3,");
                                sb2.append(viewOnLongClickListenerC674800QSd.toString());
                                sb2.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb2.append(simpleName);
                                sb2.append(',');
                                sb2.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb2.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.microapp.PinMicroAppHighlightPageItemView$doBindView$1", "com_bytedance_android_livesdk_interactivity_pin_business_microapp_PinMicroAppHighlightPageItemView$doBindView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        viewOnLongClickListenerC674800QSd.getClass();
                        C1594760rUd.LIZ(new C1595010rV2(c2497109ji));
                        if (Boolean.TRUE != null) {
                            return true;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                });
            }
            final String str = c2497109ji.g;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new View.OnClickListener() { // from class: X.0nC4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws JSONException {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1429490nC4.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1429490nC4 viewOnClickListenerC1429490nC4, View view) throws JSONException {
                    InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor2;
                    C1594790rUg c1594790rUg = viewOnClickListenerC1429490nC4.a;
                    String str2 = str;
                    c1594790rUg.getClass();
                    String simpleName = null;
                    if (str2 != null) {
                        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor2 = roomContextLIZLLL.isAnchor()) != null) {
                            interfaceC1702306eoIsAnchor2.getValue().booleanValue();
                        }
                        String liveRoomEnterFromMerge = LiveRoomEventParamUtils.getLiveRoomEnterFromMerge();
                        Intrinsics.checkNotNullExpressionValue(liveRoomEnterFromMerge, "getLiveRoomEnterFromMerge(...)");
                        Pair<String, Map<String, String>> pairLIZ = C1469610oEm.LIZ(str2, "live_other", liveRoomEnterFromMerge, "comment_pin", "comment_pin", LaunchParamConstant$Scene.LIZJ, false);
                        if (pairLIZ != null) {
                            C2359291HGy.LIZLLL().sendLogNoPrefix("mp_click", pairLIZ.getSecond(), Room.class);
                            C1606010rmm.LIZIZ.LJIJJ().openMiniApp(pairLIZ.getFirst(), null);
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(viewOnClickListenerC1429490nC4.toString());
                            sb2.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.microapp.PinMicroAppHighlightPageItemView$doBindView$2", "com_bytedance_android_livesdk_interactivity_pin_business_microapp_PinMicroAppHighlightPageItemView$doBindView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            InterfaceC1580710r7y interfaceC1580710r7yLIZIZ = C1580720r7z.LIZIZ();
            if (interfaceC1580710r7yLIZIZ != null && (interfaceC1702406epFq = interfaceC1580710r7yLIZIZ.Fq()) != null && (value = interfaceC1702406epFq.getValue()) != null) {
                value.LIZ(str);
            }
            if (str != null) {
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null) {
                    interfaceC1702306eoIsAnchor.getValue().booleanValue();
                }
                String liveRoomEnterFromMerge = LiveRoomEventParamUtils.getLiveRoomEnterFromMerge();
                Intrinsics.checkNotNullExpressionValue(liveRoomEnterFromMerge, "getLiveRoomEnterFromMerge(...)");
                Pair<String, Map<String, String>> pairLIZ = C1469610oEm.LIZ(str, "live_other", liveRoomEnterFromMerge, "comment_pin", "comment_pin", LaunchParamConstant$Scene.LIZJ, false);
                if (pairLIZ != null) {
                    C2359291HGy.LIZLLL().sendLogNoPrefix("mp_show", pairLIZ.getSecond(), Room.class);
                    C1606010rmm.LIZIZ.LJIJJ().preloadMiniApp(pairLIZ.getFirst());
                }
            }
        }
        PinCommon pinCommon = c2497109ji.j;
        if (pinCommon != null) {
            Text title = pinCommon.getTitle();
            if (title != null) {
                C1589500rM9.LIZIZ(title, new InterfaceC1589520rMB() { // from class: X.0rUk
                    @Override // X.InterfaceC1589520rMB
                    public final void LIZ(IImageModel model) {
                        Intrinsics.checkNotNullParameter(model, "model");
                    }

                    @Override // X.InterfaceC1589520rMB
                    public final void LIZIZ(C1592980rRl rendResult) {
                        Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                    }

                    @Override // X.InterfaceC1589520rMB
                    public final void LIZLLL(C1592980rRl rendResult) {
                        Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                        this.LIZ.c.setText(rendResult.LIZ);
                        UtilityKotlinExtentionsKt.LJIJI(this.LIZ.b);
                        UtilityKotlinExtentionsKt.LJIL(this.LIZ.c);
                    }

                    @Override // X.InterfaceC1589520rMB
                    public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                        Intrinsics.checkNotNullParameter(spannable, "spannable");
                        Intrinsics.checkNotNullParameter(info, "info");
                        this.LIZ.c.setText(spannable);
                        UtilityKotlinExtentionsKt.LJIJI(this.LIZ.b);
                        UtilityKotlinExtentionsKt.LJIL(this.LIZ.c);
                    }
                });
            }
            OperateInfo operateInfo = pinCommon.getOperateInfo();
            if (operateInfo != null) {
                UtilityKotlinExtentionsKt.LJIL(this.j);
                Text creatorText = operateInfo.getCreatorText();
                if (creatorText != null) {
                    C1589500rM9.LIZIZ(creatorText, new InterfaceC1589520rMB() { // from class: X.0rUx
                        @Override // X.InterfaceC1589520rMB
                        public final void LIZ(IImageModel model) {
                            Intrinsics.checkNotNullParameter(model, "model");
                        }

                        @Override // X.InterfaceC1589520rMB
                        public final void LIZIZ(C1592980rRl rendResult) {
                            Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                        }

                        @Override // X.InterfaceC1589520rMB
                        public final void LIZLLL(C1592980rRl rendResult) {
                            Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                            this.LIZ.k.setText(rendResult.LIZ);
                        }

                        @Override // X.InterfaceC1589520rMB
                        public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                            Intrinsics.checkNotNullParameter(spannable, "spannable");
                            Intrinsics.checkNotNullParameter(info, "info");
                            this.LIZ.k.setText(spannable);
                        }
                    });
                }
                if (zIsAnchor || ((creator = operateInfo.getCreator()) != null && creator.equals(pinContainer.getCurrentUserId()))) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, new ACListenerS9S0110000_16(c2497109ji, zIsAnchor, 4));
                    this.l.setAlpha(1.0f);
                    return;
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, new View.OnClickListener() { // from class: X.04eJ
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, ViewOnClickListenerC1189604eJ.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1189604eJ viewOnClickListenerC1189604eJ, View view) {
                            String simpleName;
                            viewOnClickListenerC1189604eJ.getClass();
                            ToastUtil.centerToast(R.string.__res_0x7f11aa42);
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(System.currentTimeMillis());
                                    sb2.append(",2,");
                                    sb2.append(viewOnClickListenerC1189604eJ.toString());
                                    sb2.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb2.append(simpleName);
                                    sb2.append(',');
                                    sb2.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb2.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.microapp.PinMicroAppHighlightPageItemView$doBindView$6", "com_bytedance_android_livesdk_interactivity_pin_business_microapp_PinMicroAppHighlightPageItemView$doBindView$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    this.l.setAlpha(0.34f);
                    return;
                }
            }
        }
        UtilityKotlinExtentionsKt.LJIJI(this.j);
    }
}
