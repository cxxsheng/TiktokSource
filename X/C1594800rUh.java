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
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ui.artist.ArtistTextView;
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
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rUh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1594800rUh extends FrameLayout implements InterfaceC1595330rVY {
    public Map<Integer, View> a;
    public final ArtistTextView b;
    public final TextView c;
    public final TextView d;
    public final View e;
    public final LottieAnimationView f;
    public final ConstraintLayout g;
    public final TextView h;
    public final Button i;
    public final C1594800rUh j;

    @Override // X.InterfaceC1595330rVY
    public View getView() {
        return this.j;
    }

    @Override // X.InterfaceC1595330rVY
    public int getMinHeight() {
        return UtilityKotlinExtentionsKt.LJIIJ(54);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.com4.PinCommentHighlightPageItemView", "com_bytedance_android_livesdk_interactivity_pin_business_comment_PinCommentHighlightPageItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1594800rUh(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        FrameLayout.inflate(context, R.layout.__res_0x7f0d3e8e, this);
        ArtistTextView artistTextView = (ArtistTextView) LJ(R.id.tv_title);
        this.b = artistTextView;
        this.d = (TextView) LJ(R.id._1y4_res_0x7f0ab5b3);
        this.c = (TextView) LJ(R.id._3fy_res_0x7f0abf46);
        this.e = LJ(R.id.v7s);
        this.f = (LottieAnimationView) LJ(R.id._471_res_0x7f0aca08);
        this.g = (ConstraintLayout) LJ(R.id.tdp);
        this.h = (TextView) LJ(R.id.ekm);
        this.i = (Button) LJ(R.id.ekg);
        artistTextView.setTextSize(C1621630sBy.LIZIZ(11.0f));
        artistTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
        artistTextView.setIncludeFontPadding(false);
        artistTextView.setMaxLines(1);
        artistTextView.setEllipsis("…");
        this.j = this;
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
        CharSequence charSequenceLIZ = null;
        boolean zIsAnchor = DataCenterExtensionsKt.isAnchor(pinContainer.getDataCenter(), false);
        final C2496909jg c2496909jg = highlightItem.commentData;
        if (c2496909jg == null) {
            this.b.setText("");
            this.d.setText("");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, null);
            setClickable(false);
            return;
        }
        ArtistTextView artistTextView = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        sb.append(c2496909jg.d);
        artistTextView.setText(StringBuilderCache.release(sb));
        if (c2496909jg.isReviewing()) {
            UtilityKotlinExtentionsKt.LJIJI(this.d);
            UtilityKotlinExtentionsKt.LJIL(this.e);
            this.f.playAnimation();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, null);
            setClickable(false);
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(this.e);
        this.f.pauseAnimation();
        UtilityKotlinExtentionsKt.LJIL(this.d);
        TextView textView = this.d;
        String str = c2496909jg.c;
        if (str != null) {
            charSequenceLIZ = C0ATA.LIZ(14, str);
        }
        textView.setText(charSequenceLIZ);
        if (zIsAnchor) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, new View.OnLongClickListener() { // from class: X.0QSg
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, ViewOnLongClickListenerC674830QSg.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(ViewOnLongClickListenerC674830QSg viewOnLongClickListenerC674830QSg, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",3,");
                            sb2.append(viewOnLongClickListenerC674830QSg.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.com4.PinCommentHighlightPageItemView$doBindView$1", "com_bytedance_android_livesdk_interactivity_pin_business_comment_PinCommentHighlightPageItemView$doBindView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    viewOnLongClickListenerC674830QSg.getClass();
                    C1594760rUd.LIZ(new C1594770rUe(c2496909jg));
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        PinCommon pinCommon = c2496909jg.i;
        if (pinCommon != null) {
            Text title = pinCommon.getTitle();
            if (title != null) {
                C1589500rM9.LIZIZ(title, new InterfaceC1589520rMB() { // from class: X.0rUj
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
                UtilityKotlinExtentionsKt.LJIL(this.g);
                Text creatorText = operateInfo.getCreatorText();
                if (creatorText != null) {
                    C1589500rM9.LIZIZ(creatorText, new InterfaceC1589520rMB() { // from class: X.0rUq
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
                            this.LIZ.h.setText(rendResult.LIZ);
                        }

                        @Override // X.InterfaceC1589520rMB
                        public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                            Intrinsics.checkNotNullParameter(spannable, "spannable");
                            Intrinsics.checkNotNullParameter(info, "info");
                            this.LIZ.h.setText(spannable);
                        }
                    });
                }
                if (zIsAnchor || ((creator = operateInfo.getCreator()) != null && creator.equals(pinContainer.getCurrentUserId()))) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, new ACListenerS9S0110000_16(c2496909jg, zIsAnchor, 0));
                    this.i.setAlpha(1.0f);
                    return;
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, new View.OnClickListener() { // from class: X.04eF
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, ViewOnClickListenerC1189204eF.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1189204eF viewOnClickListenerC1189204eF, View view) {
                            String simpleName;
                            viewOnClickListenerC1189204eF.getClass();
                            ToastUtil.centerToast(R.string.__res_0x7f11aa42);
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(System.currentTimeMillis());
                                    sb2.append(",2,");
                                    sb2.append(viewOnClickListenerC1189204eF.toString());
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
                                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.com4.PinCommentHighlightPageItemView$doBindView$5", "com_bytedance_android_livesdk_interactivity_pin_business_comment_PinCommentHighlightPageItemView$doBindView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    this.i.setAlpha(0.34f);
                    return;
                }
            }
        }
        UtilityKotlinExtentionsKt.LJIJI(this.g);
    }
}
