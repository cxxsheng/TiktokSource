package X;

import Y.ACListenerS9S0110000_16;
import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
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
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0rUm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1594850rUm extends FrameLayout implements InterfaceC1595330rVY {
    public Map<Integer, View> a;
    public final ArtistTextView b;
    public final TextView c;
    public final ArtistTextView d;
    public final TextView e;
    public final View f;
    public final LottieAnimationView g;
    public final ConstraintLayout h;
    public final TextView i;
    public final Button j;
    public final C1594850rUm k;

    @Override // X.InterfaceC1595330rVY
    public View getView() {
        return this.k;
    }

    @Override // X.InterfaceC1595330rVY
    public int getMinHeight() {
        return UtilityKotlinExtentionsKt.LJIIJ(72);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.qa.PinAnswerHighlightPageItemView", "com_bytedance_android_livesdk_interactivity_pin_business_qa_PinAnswerHighlightPageItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1594850rUm(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        FrameLayout.inflate(context, R.layout.__res_0x7f0d3eae, this);
        ArtistTextView artistTextView = (ArtistTextView) LJ(R.id.tv_title);
        this.b = artistTextView;
        this.c = (TextView) LJ(R.id._3fy_res_0x7f0abf46);
        ArtistTextView artistTextView2 = (ArtistTextView) LJ(R.id._22r_res_0x7f0abc93);
        this.d = artistTextView2;
        this.e = (TextView) LJ(R.id._1ou_res_0x7f0ab417);
        this.f = LJ(R.id.v7s);
        this.g = (LottieAnimationView) LJ(R.id._471_res_0x7f0aca08);
        this.h = (ConstraintLayout) LJ(R.id.tdp);
        this.i = (TextView) LJ(R.id.ekm);
        this.j = (Button) LJ(R.id.ekg);
        artistTextView.setTextSize(C1621630sBy.LIZIZ(11.0f));
        artistTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
        artistTextView.setIncludeFontPadding(true);
        artistTextView.setMaxLines(1);
        artistTextView.setEllipsis("…");
        artistTextView2.setTextSize(C1621630sBy.LIZIZ(11.0f));
        artistTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
        artistTextView2.setIncludeFontPadding(false);
        artistTextView2.setMaxLines(1);
        artistTextView2.setEllipsis("…”");
        this.k = this;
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
        CharSequence charSequenceLIZ;
        CharSequence charSequenceLIZ2;
        String creator;
        String strValueOf;
        Intrinsics.checkNotNullParameter(pinContainer, "pinContainer");
        Intrinsics.checkNotNullParameter(highlightItem, "highlightItem");
        boolean zIsAnchor = DataCenterExtensionsKt.isAnchor(pinContainer.getDataCenter(), false);
        final C2497309jk c2497309jk = highlightItem.answerData;
        if (c2497309jk == null) {
            this.b.setText("");
            this.d.setText("");
            this.e.setText("");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.e, null);
            this.e.setClickable(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, null);
            setClickable(false);
            return;
        }
        if (c2497309jk.e > 1) {
            String str = c2497309jk.f;
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                strValueOf = c2497309jk.f;
            } else {
                strValueOf = String.valueOf(c2497309jk.e);
            }
            ArtistTextView artistTextView = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("…等");
            sb.append(strValueOf);
            sb.append("人问");
            artistTextView.setEllipsis(StringBuilderCache.release(sb));
            ArtistTextView artistTextView2 = this.b;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('@');
            sb2.append(c2497309jk.g);
            sb2.append((char) 31561);
            sb2.append(strValueOf);
            sb2.append("人问");
            artistTextView2.setText(StringBuilderCache.release(sb2));
        } else {
            this.b.setEllipsis("… 问");
            ArtistTextView artistTextView3 = this.b;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('@');
            sb3.append(c2497309jk.g);
            sb3.append(" 问");
            artistTextView3.setText(StringBuilderCache.release(sb3));
        }
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append((CharSequence) "“");
        String str2 = c2497309jk.c;
        if (str2 != null) {
            charSequenceLIZ = C0ATA.LIZ(11, str2);
        } else {
            charSequenceLIZ = null;
        }
        SpannableStringBuilder spannableStringBuilderAppend2 = spannableStringBuilderAppend.append(charSequenceLIZ).append((CharSequence) "”");
        ArtistTextView artistTextView4 = this.d;
        Intrinsics.checkNotNull(spannableStringBuilderAppend2);
        artistTextView4.setText(spannableStringBuilderAppend2);
        if (c2497309jk.isReviewing()) {
            UtilityKotlinExtentionsKt.LJIJI(this.e);
            UtilityKotlinExtentionsKt.LJIL(this.f);
            this.g.playAnimation();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.e, null);
            this.e.setClickable(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, null);
            setClickable(false);
        } else {
            UtilityKotlinExtentionsKt.LJIJI(this.f);
            this.g.pauseAnimation();
            UtilityKotlinExtentionsKt.LJIL(this.e);
            TextView textView = this.e;
            String str3 = c2497309jk.d;
            if (str3 != null) {
                charSequenceLIZ2 = C0ATA.LIZ(14, str3);
            } else {
                charSequenceLIZ2 = null;
            }
            textView.setText(charSequenceLIZ2);
            if (zIsAnchor) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, C05F3.LIZ(500L, new ALambdaS916S0100000_32(c2497309jk, 808)));
                View.OnLongClickListener onLongClickListener = new View.OnLongClickListener() { // from class: X.0QSf
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view);
                        }
                        OperateMonitor.onLongClick(view, ViewOnLongClickListenerC674820QSf.class.getName());
                        return LIZ(this, view);
                    }

                    public static boolean LIZ(ViewOnLongClickListenerC674820QSf viewOnLongClickListenerC674820QSf, View view) {
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb4 = new StringBuilder();
                                sb4.append(System.currentTimeMillis());
                                sb4.append(",3,");
                                sb4.append(viewOnLongClickListenerC674820QSf.toString());
                                sb4.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb4.append(simpleName);
                                sb4.append(',');
                                sb4.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb4.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.qa.PinAnswerHighlightPageItemView$doBindView$longClickListener$1", "com_bytedance_android_livesdk_interactivity_pin_business_qa_PinAnswerHighlightPageItemView$doBindView$longClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        viewOnLongClickListenerC674820QSf.getClass();
                        C1594760rUd.LIZ(new C1595050rV6(c2497309jk));
                        if (Boolean.TRUE != null) {
                            return true;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                };
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.e, onLongClickListener);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, onLongClickListener);
            }
        }
        PinCommon pinCommon = c2497309jk.l;
        if (pinCommon != null) {
            Text title = pinCommon.getTitle();
            if (title != null) {
                C1589500rM9.LIZIZ(title, new InterfaceC1589520rMB() { // from class: X.0rUo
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
                UtilityKotlinExtentionsKt.LJIL(this.h);
                Text creatorText = operateInfo.getCreatorText();
                if (creatorText != null) {
                    C1589500rM9.LIZIZ(creatorText, new InterfaceC1589520rMB() { // from class: X.0rUr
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
                            this.LIZ.i.setText(rendResult.LIZ);
                        }

                        @Override // X.InterfaceC1589520rMB
                        public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                            Intrinsics.checkNotNullParameter(spannable, "spannable");
                            Intrinsics.checkNotNullParameter(info, "info");
                            this.LIZ.i.setText(spannable);
                        }
                    });
                }
                if (zIsAnchor || ((creator = operateInfo.getCreator()) != null && creator.equals(pinContainer.getCurrentUserId()))) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, new ACListenerS9S0110000_16(c2497309jk, zIsAnchor, 1));
                    this.j.setAlpha(1.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, null);
                    String creator2 = operateInfo.getCreator();
                    if (creator2 == null || !creator2.equals(pinContainer.getCurrentUserId())) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, C05F3.LIZ(500L, new ALambdaS916S0100000_32(c2497309jk, 809)));
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, new View.OnClickListener() { // from class: X.04eG
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1189304eG.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1189304eG viewOnClickListenerC1189304eG, View view) {
                        String simpleName;
                        viewOnClickListenerC1189304eG.getClass();
                        ToastUtil.centerToast(R.string.__res_0x7f11aa42);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb4 = new StringBuilder();
                                sb4.append(System.currentTimeMillis());
                                sb4.append(",2,");
                                sb4.append(viewOnClickListenerC1189304eG.toString());
                                sb4.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb4.append(simpleName);
                                sb4.append(',');
                                sb4.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb4.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pin5.bu.qa.PinAnswerHighlightPageItemView$doBindView$6", "com_bytedance_android_livesdk_interactivity_pin_business_qa_PinAnswerHighlightPageItemView$doBindView$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                this.j.setAlpha(0.34f);
                return;
            }
        }
        UtilityKotlinExtentionsKt.LJIJI(this.h);
    }
}
