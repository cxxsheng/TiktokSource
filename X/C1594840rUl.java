package X;

import Y.ACListenerS41S0100000_3;
import Y.ACListenerS9S0110000_16;
import android.content.Context;
import android.text.SpannableString;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ui.artist.ArtistTextView;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.pin.utils.PinAppLogger;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.OperateInfo;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.PinCommon;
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
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rUl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1594840rUl extends FrameLayout implements InterfaceC1595330rVY {
    public Map<Integer, View> a;
    public final ArtistTextView b;
    public final TextView c;
    public final TextView d;
    public final View e;
    public final LottieAnimationView f;
    public final HSImageView g;
    public final FrameLayout h;
    public final LinearLayout i;
    public final ConstraintLayout j;
    public final TextView k;
    public final Button l;

    /* renamed from: m, reason: collision with root package name */
    public final C1594840rUl f3478m;

    @Override // X.InterfaceC1595330rVY
    public View getView() {
        return this.f3478m;
    }

    @Override // X.InterfaceC1595330rVY
    public int getMinHeight() {
        return UtilityKotlinExtentionsKt.LJIIJ(74);
    }

    @Override // X.InterfaceC1595330rVY
    public int getContentHeight() {
        return LJ(R.id.content_layout).getHeight();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.vi.PinVideoHighlightPageItemView", "com_bytedance_android_livesdk_interactivity_pin_business_video_PinVideoHighlightPageItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1595330rVY
    public final void LIZIZ(HighlightItem item) {
        String str;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        Intrinsics.checkNotNullParameter(item, "item");
        C2497509jm c2497509jm = item.videoData;
        if (c2497509jm != null && !c2497509jm.isReviewing()) {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
                str = "anchor";
            } else if (C0C7H.LJIIJ().LJIIL()) {
                str = "guest";
            } else {
                str = "audience";
            }
            PinAppLogger.LJI(String.valueOf(item.itemId), str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1594840rUl(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        FrameLayout.inflate(context, R.layout.__res_0x7f0d3e94, this);
        ArtistTextView artistTextView = (ArtistTextView) LJ(R.id.zkr);
        this.b = artistTextView;
        this.c = (TextView) LJ(R.id._3fy_res_0x7f0abf46);
        this.d = (TextView) LJ(R.id.zd3);
        this.e = LJ(R.id.v7s);
        this.f = (LottieAnimationView) LJ(R.id._471_res_0x7f0aca08);
        this.g = (HSImageView) LJ(R.id.zd_);
        this.i = (LinearLayout) LJ(R.id.content_layout);
        this.h = (FrameLayout) LJ(R.id._4d7_res_0x7f0ac550);
        this.j = (ConstraintLayout) LJ(R.id.tdp);
        this.k = (TextView) LJ(R.id.ekm);
        this.l = (Button) LJ(R.id.ekg);
        artistTextView.setTextSize(C1621630sBy.LIZIZ(11.0f));
        artistTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
        artistTextView.setIncludeFontPadding(false);
        artistTextView.setMaxLines(1);
        artistTextView.setEllipsis("…");
        this.f3478m = this;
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
    public final void LIZJ(InterfaceC1595270rVS pinContainer, HighlightItem highlightItem) {
        String creator;
        Intrinsics.checkNotNullParameter(pinContainer, "pinContainer");
        Intrinsics.checkNotNullParameter(highlightItem, "highlightItem");
        boolean zIsAnchor = DataCenterExtensionsKt.isAnchor(pinContainer.getDataCenter(), false);
        final C2497509jm c2497509jm = highlightItem.videoData;
        if (c2497509jm == null) {
            this.b.setText("");
            this.d.setText("");
            this.i.setClickable(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, null);
            setClickable(false);
            return;
        }
        this.b.setEllipsis("… 分享视频");
        ArtistTextView artistTextView = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        sb.append(c2497509jm.g);
        sb.append(" 分享视频");
        artistTextView.setText(StringBuilderCache.release(sb));
        ImageModel imageModel = new ImageModel();
        ArrayList arrayList = new ArrayList();
        String str = c2497509jm.c;
        if (str != null) {
            arrayList.add(str);
        }
        imageModel.setUrls(arrayList);
        ImageUtil.LJ(this.g, imageModel, 0);
        if (c2497509jm.isReviewing()) {
            UtilityKotlinExtentionsKt.LJIL(this.e);
            this.f.playAnimation();
            this.d.setMaxLines(1);
            this.d.setAlpha(0.34f);
            this.h.setAlpha(0.34f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
            setClickable(false);
        } else {
            UtilityKotlinExtentionsKt.LJIJI(this.e);
            this.d.setMaxLines(2);
            this.d.setAlpha(1.0f);
            this.h.setAlpha(1.0f);
            this.f.pauseAnimation();
            setClickable(true);
            if (zIsAnchor) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, new View.OnLongClickListener() { // from class: X.0QSe
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view);
                        }
                        OperateMonitor.onLongClick(view, ViewOnLongClickListenerC674810QSe.class.getName());
                        return LIZ(this, view);
                    }

                    public static boolean LIZ(ViewOnLongClickListenerC674810QSe viewOnLongClickListenerC674810QSe, View view) {
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(System.currentTimeMillis());
                                sb2.append(",3,");
                                sb2.append(viewOnLongClickListenerC674810QSe.toString());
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
                            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.vi.PinVideoHighlightPageItemView$doBindView$longClickListener$1", "com_bytedance_android_livesdk_interactivity_pin_business_video_PinVideoHighlightPageItemView$doBindView$longClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        viewOnLongClickListenerC674810QSe.getClass();
                        C1594760rUd.LIZ(new C1595000rV1(c2497509jm));
                        if (Boolean.TRUE != null) {
                            return true;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                });
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS41S0100000_3(c2497509jm, 458));
        }
        String strLJJIII = c2497509jm.f;
        if (strLJJIII == null || strLJJIII.length() == 0) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aa4b);
        }
        this.d.setText(strLJJIII);
        PinCommon pinCommon = c2497509jm.j;
        if (pinCommon != null) {
            Text title = pinCommon.getTitle();
            if (title != null) {
                C1589500rM9.LIZIZ(title, new InterfaceC1589520rMB() { // from class: X.0rUp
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
                    C1589500rM9.LIZIZ(creatorText, new InterfaceC1589520rMB() { // from class: X.0rUy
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
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, new ACListenerS9S0110000_16(c2497509jm, zIsAnchor, 5));
                    this.l.setAlpha(1.0f);
                    return;
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, new View.OnClickListener() { // from class: X.04eK
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, ViewOnClickListenerC1189704eK.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1189704eK viewOnClickListenerC1189704eK, View view) {
                            String simpleName;
                            viewOnClickListenerC1189704eK.getClass();
                            ToastUtil.centerToast(R.string.__res_0x7f11aa42);
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(System.currentTimeMillis());
                                    sb2.append(",2,");
                                    sb2.append(viewOnClickListenerC1189704eK.toString());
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
                                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.vi.PinVideoHighlightPageItemView$doBindView$5", "com_bytedance_android_livesdk_interactivity_pin_business_video_PinVideoHighlightPageItemView$doBindView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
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
