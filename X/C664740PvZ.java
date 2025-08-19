package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.dynamicelement.MultiLinkMicSeatGiftIconElement;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.message.model.IAnchorGuideInfo;
import com.bytedance.android.livesdk.message.model.IAnchorGuideInfoItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0PvZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664740PvZ extends C664690PvU {
    public TextView A;
    public LinearLayout B;
    public HSImageView C;
    public TextView D;
    public LottieAnimationView E;
    public TextView F;
    public AnimatorSet G;
    public LinearLayout y;
    public HSImageView z;

    @Override // X.C664690PvU, X.AbstractC663290PtE
    public final int LJIILIIL() {
        return R.layout.__res_0x7f0d3de9;
    }

    @Override // X.C664690PvU, X.AbstractC663290PtE
    public final String LJIILL() {
        return "MultiLinkAudioCommonFirstUserGuestMicSeatBasicLayer";
    }

    @Override // X.C664690PvU, X.C664680PvT, X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        C666540PyT.LIZ("audio_layer_update", "MultiLinkAudioFirstUserMicSeatBasicLayer#onCreate", false);
        this.E = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.kca);
        this.F = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.kbz);
        this.y = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.kb1);
        this.z = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.kb0);
        this.A = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.kb2);
        this.B = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.kb4);
        this.C = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.kb3);
        this.D = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.kb6);
    }

    @Override // X.C664690PvU, X.C664680PvT, X.InterfaceC663840Pu7
    public final /* bridge */ /* synthetic */ void LIZIZ(C664550PvG c664550PvG, int i) {
        LIZIZ(i, c664550PvG);
    }

    @Override // X.C664690PvU, X.C664680PvT
    /* renamed from: LJJIIZI */
    public final void LIZIZ(int i, C664550PvG itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        super.LIZIZ(i, itemData);
    }

    @Override // X.C664690PvU, X.C664680PvT, X.InterfaceC663840Pu7
    public final /* bridge */ /* synthetic */ void LJIIIZ(C664550PvG c664550PvG, int i, Bundle bundle) {
        LJIIIZ(c664550PvG, i, bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C664740PvZ(MicSeatScene scene, LinkWindowLayoutConfig layoutConfig, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(scene, layoutConfig, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
    }

    @Override // X.C664690PvU, X.C664680PvT
    /* renamed from: LJJIJ */
    public final void LJIIIZ(C664550PvG itemData, int i, Bundle payload) {
        C664560PvH c664560PvH;
        C664600PvL c664600PvL;
        LinkMicQuickInteractView linkMicQuickInteractView;
        CharSequence text;
        List<IAnchorGuideInfoItem> infoItems;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.LJIIIZ(itemData, i, payload);
        Iterator<String> it = payload.keySet().iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next(), "payload_key_audio_anchor_guest_info_update")) {
                C664550PvG c664550PvG = this.e;
                if ((c664550PvG instanceof C664560PvH) && (c664560PvH = (C664560PvH) c664550PvG) != null && (c664600PvL = c664560PvH.LJIJ) != null) {
                    IAnchorGuideInfo iAnchorGuideInfo = c664600PvL.LIZIZ;
                    if (iAnchorGuideInfo != null && (infoItems = iAnchorGuideInfo.getInfoItems()) != null && infoItems.size() >= 3) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("right = ");
                        sb.append(infoItems.get(0).getContent());
                        sb.append(", left = ");
                        sb.append(infoItems.get(1).getContent());
                        sb.append(", description = ");
                        sb.append(infoItems.get(2).getContent());
                        String strRelease = StringBuilderCache.release(sb);
                        boolean z = C666540PyT.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("bindAnchorGuideInfo, content = ");
                        sb2.append(strRelease);
                        C666540PyT.LIZ("AudioAnchorGuide", StringBuilderCache.release(sb2), false);
                        int i2 = 0;
                        do {
                            IAnchorGuideInfoItem iAnchorGuideInfoItem = infoItems.get(i2);
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    if (TextUtils.isEmpty(iAnchorGuideInfoItem.getContent())) {
                                        TextView textView = this.F;
                                        if (textView != null) {
                                            textView.setVisibility(8);
                                        }
                                    } else {
                                        TextView textView2 = this.F;
                                        if (textView2 != null) {
                                            textView2.setText(iAnchorGuideInfoItem.getContent());
                                        }
                                    }
                                } else if (TextUtils.isEmpty(iAnchorGuideInfoItem.getContent())) {
                                    LinearLayout linearLayout = this.y;
                                    if (linearLayout != null) {
                                        linearLayout.setVisibility(4);
                                    }
                                } else {
                                    TextView textView3 = this.A;
                                    if (textView3 != null) {
                                        textView3.setText(iAnchorGuideInfoItem.getContent());
                                    }
                                    if (iAnchorGuideInfoItem.getIconModel() == null) {
                                        HSImageView hSImageView = this.z;
                                        if (hSImageView != null) {
                                            hSImageView.setVisibility(8);
                                        }
                                    } else {
                                        int iLIZJ = C1621630sBy.LIZJ(14.0f);
                                        LiveImageUtils.LJIIL(this.z, iAnchorGuideInfoItem.getIconModel(), iLIZJ, iLIZJ);
                                    }
                                }
                            } else if (TextUtils.isEmpty(iAnchorGuideInfoItem.getContent())) {
                                LinearLayout linearLayout2 = this.B;
                                if (linearLayout2 != null) {
                                    linearLayout2.setVisibility(4);
                                }
                            } else {
                                TextView textView4 = this.D;
                                if (textView4 != null) {
                                    textView4.setText(iAnchorGuideInfoItem.getContent());
                                }
                                if (iAnchorGuideInfoItem.getIconModel() == null) {
                                    HSImageView hSImageView2 = this.C;
                                    if (hSImageView2 != null) {
                                        hSImageView2.setVisibility(8);
                                    }
                                } else {
                                    int iLIZJ2 = C1621630sBy.LIZJ(14.0f);
                                    LiveImageUtils.LJIIL(this.C, iAnchorGuideInfoItem.getIconModel(), iLIZJ2, iLIZJ2);
                                }
                            }
                            i2++;
                        } while (i2 < 3);
                    }
                    C306580BtF.k.getClass();
                    if (!C306570BtE.LJ()) {
                        C307130Bu8.e.getClass();
                        if (!C307120Bu7.LJII()) {
                            int iLIZJ3 = C1621630sBy.LIZJ(30.0f);
                            MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement = this.f1981m;
                            if (multiLinkMicSeatGiftIconElement != null) {
                                linkMicQuickInteractView = multiLinkMicSeatGiftIconElement.LIZIZ;
                            } else {
                                linkMicQuickInteractView = null;
                            }
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linkMicQuickInteractView, (Property<LinkMicQuickInteractView, Float>) View.ALPHA, 1.0f, 0.0f);
                            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.F, (Property<TextView, Float>) View.ALPHA, 0.0f, 1.0f);
                            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.setDuration(240L);
                            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0CJL
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    LinkMicQuickInteractView linkMicQuickInteractView2;
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement2 = this.a.f1981m;
                                    if (multiLinkMicSeatGiftIconElement2 != null && (linkMicQuickInteractView2 = multiLinkMicSeatGiftIconElement2.LIZIZ) != null) {
                                        linkMicQuickInteractView2.setVisibility(8);
                                    }
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    CharSequence text2;
                                    TextView textView5;
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    TextView textView6 = this.a.F;
                                    if (textView6 != null) {
                                        text2 = textView6.getText();
                                    } else {
                                        text2 = null;
                                    }
                                    if (!TextUtils.isEmpty(text2) && (textView5 = this.a.F) != null) {
                                        textView5.setVisibility(0);
                                    }
                                }
                            });
                            float f = iLIZJ3;
                            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.B, (Property<LinearLayout, Float>) View.TRANSLATION_Y, f, 0.0f);
                            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(...)");
                            objectAnimatorOfFloat3.setDuration(800L);
                            objectAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.03f, 0.2f, 0.16f, 0.99f));
                            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.B, (Property<LinearLayout, Float>) View.ALPHA, 0.0f, 1.0f);
                            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat4, "ofFloat(...)");
                            objectAnimatorOfFloat4.setDuration(400L);
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSet2.setStartDelay(240L);
                            animatorSet2.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat3);
                            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.0Pvk
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    CharSequence text2;
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    TextView textView5 = this.a.D;
                                    if (textView5 != null) {
                                        text2 = textView5.getText();
                                    } else {
                                        text2 = null;
                                    }
                                    if (!TextUtils.isEmpty(text2)) {
                                        LinearLayout linearLayout3 = this.a.B;
                                        if (linearLayout3 != null) {
                                            linearLayout3.setVisibility(0);
                                        }
                                        LinearLayout linearLayout4 = this.a.B;
                                        if (linearLayout4 != null) {
                                            linearLayout4.setAlpha(0.0f);
                                        }
                                    }
                                }
                            });
                            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.y, (Property<LinearLayout, Float>) View.TRANSLATION_Y, f, 0.0f);
                            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat5, "ofFloat(...)");
                            objectAnimatorOfFloat5.setInterpolator(PathInterpolatorCompat.create(0.14f, 1.0f, 0.34f, 1.0f));
                            objectAnimatorOfFloat5.setDuration(800L);
                            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.y, (Property<LinearLayout, Float>) View.ALPHA, 0.0f, 1.0f);
                            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat6, "ofFloat(...)");
                            objectAnimatorOfFloat6.setDuration(400L);
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            animatorSet3.setStartDelay(640L);
                            animatorSet3.playTogether(objectAnimatorOfFloat6, objectAnimatorOfFloat5);
                            TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.0Pvl
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    CharSequence text2;
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    TextView textView5 = this.a.A;
                                    if (textView5 != null) {
                                        text2 = textView5.getText();
                                    } else {
                                        text2 = null;
                                    }
                                    if (!TextUtils.isEmpty(text2)) {
                                        LinearLayout linearLayout3 = this.a.y;
                                        if (linearLayout3 != null) {
                                            linearLayout3.setVisibility(0);
                                        }
                                        LinearLayout linearLayout4 = this.a.y;
                                        if (linearLayout4 != null) {
                                            linearLayout4.setAlpha(0.0f);
                                        }
                                    }
                                }
                            });
                            ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.F, (Property<TextView, Float>) View.ALPHA, 1.0f, 0.0f);
                            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat7, "ofFloat(...)");
                            objectAnimatorOfFloat7.setDuration(240L);
                            objectAnimatorOfFloat7.setStartDelay(5480L);
                            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat7, new AnimatorListenerAdapter() { // from class: X.0CJK
                                public DelegateAnimatorListener _d_p;

                                /* JADX WARN: Removed duplicated region for block: B:30:0x0062  */
                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void onAnimationEnd(android.animation.Animator r4) {
                                    /*
                                        r3 = this;
                                        java.lang.String r0 = "animation"
                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                                        X.0PvZ r0 = r3.a
                                        android.widget.TextView r1 = r0.F
                                        r0 = 8
                                        if (r1 == 0) goto L10
                                        r1.setVisibility(r0)
                                    L10:
                                        X.0PvZ r0 = r3.a
                                        android.widget.TextView r1 = r0.F
                                        if (r1 == 0) goto L1b
                                        java.lang.String r0 = ""
                                        r1.setText(r0)
                                    L1b:
                                        X.0PvZ r0 = r3.a
                                        com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.dynamicelement.MultiLinkMicSeatGiftIconElement r0 = r0.f1981m
                                        if (r0 == 0) goto L2a
                                        com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView r1 = r0.LIZIZ
                                        if (r1 == 0) goto L2a
                                        r0 = 1065353216(0x3f800000, float:1.0)
                                        r1.setAlpha(r0)
                                    L2a:
                                        X.0PvZ r0 = r3.a
                                        X.0PvG r0 = r0.e
                                        if (r0 == 0) goto L3e
                                        X.0CI6 r0 = r0.LJIIJ
                                        if (r0 == 0) goto L3e
                                        com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r0.LIZ
                                        if (r0 == 0) goto L3e
                                        boolean r0 = r0.isOpenSendGift()
                                        if (r0 == 0) goto L6d
                                    L3e:
                                        X.0PvZ r2 = r3.a
                                        com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.dynamicelement.MultiLinkMicSeatGiftIconElement r0 = r2.f1981m
                                        if (r0 == 0) goto L4c
                                        com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView r1 = r0.LIZIZ
                                        if (r1 == 0) goto L4c
                                        r0 = 0
                                        r1.setVisibility(r0)
                                    L4c:
                                        X.0BtE r0 = X.C306580BtF.k
                                        r0.getClass()
                                        boolean r0 = X.C306570BtE.LJ()
                                        if (r0 != 0) goto L62
                                        X.0Bu7 r0 = X.C307130Bu8.e
                                        r0.getClass()
                                        boolean r0 = X.C307120Bu7.LJII()
                                        if (r0 == 0) goto L6d
                                    L62:
                                        com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.dynamicelement.MultiLinkMicSeatGiftIconElement r0 = r2.f1981m
                                        if (r0 == 0) goto L6d
                                        com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView r0 = r0.LIZIZ
                                        if (r0 == 0) goto L6d
                                        com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIJI(r0)
                                    L6d:
                                        com.bytedance.android.livesdk.rxbus.RxBus r1 = com.bytedance.android.livesdk.rxbus.RxBus.LIZJ()
                                        X.0CEh r0 = new X.0CEh
                                        r0.<init>()
                                        r1.LIZ(r0)
                                        return
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C0CJK.onAnimationEnd(android.animation.Animator):void");
                                }
                            });
                            float f2 = -f;
                            ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.B, (Property<LinearLayout, Float>) View.TRANSLATION_Y, 0.0f, f2);
                            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat8, "ofFloat(...)");
                            objectAnimatorOfFloat8.setDuration(800L);
                            objectAnimatorOfFloat8.setInterpolator(PathInterpolatorCompat.create(0.84f, 0.02f, 0.75f, 0.99f));
                            ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(this.B, (Property<LinearLayout, Float>) View.ALPHA, 1.0f, 0.0f);
                            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat9, "ofFloat(...)");
                            objectAnimatorOfFloat9.setDuration(320L);
                            AnimatorSet animatorSet4 = new AnimatorSet();
                            animatorSet4.setStartDelay(5000L);
                            animatorSet4.playTogether(objectAnimatorOfFloat8, objectAnimatorOfFloat9);
                            TimonTransmit.android_animation_Animator_addListener(animatorSet4, new AnimatorListenerAdapter() { // from class: X.0Pvm
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    LinearLayout linearLayout3 = this.a.B;
                                    if (linearLayout3 != null) {
                                        linearLayout3.setVisibility(8);
                                    }
                                    TextView textView5 = this.a.D;
                                    if (textView5 != null) {
                                        textView5.setText("");
                                    }
                                }
                            });
                            ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(this.y, (Property<LinearLayout, Float>) View.TRANSLATION_Y, 0.0f, f2);
                            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat10, "ofFloat(...)");
                            objectAnimatorOfFloat10.setInterpolator(PathInterpolatorCompat.create(0.4f, 0.0f, 0.68f, 0.06f));
                            objectAnimatorOfFloat10.setDuration(760L);
                            ObjectAnimator objectAnimatorOfFloat11 = ObjectAnimator.ofFloat(this.y, (Property<LinearLayout, Float>) View.ALPHA, 1.0f, 0.0f);
                            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat11, "ofFloat(...)");
                            objectAnimatorOfFloat11.setDuration(320L);
                            AnimatorSet animatorSet5 = new AnimatorSet();
                            animatorSet5.setStartDelay(5040L);
                            animatorSet5.playTogether(objectAnimatorOfFloat10, objectAnimatorOfFloat11);
                            TimonTransmit.android_animation_Animator_addListener(animatorSet5, new AnimatorListenerAdapter() { // from class: X.0Pvn
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    LinearLayout linearLayout3 = this.a.y;
                                    if (linearLayout3 != null) {
                                        linearLayout3.setVisibility(8);
                                    }
                                    TextView textView5 = this.a.A;
                                    if (textView5 != null) {
                                        textView5.setText("");
                                    }
                                }
                            });
                            this.G = new AnimatorSet();
                            TextView textView5 = this.F;
                            if (textView5 != null) {
                                text = textView5.getText();
                            } else {
                                text = null;
                            }
                            if (TextUtils.isEmpty(text)) {
                                AnimatorSet animatorSet6 = this.G;
                                if (animatorSet6 != null) {
                                    animatorSet6.playTogether(animatorSet2, animatorSet3, animatorSet5, animatorSet4, objectAnimatorOfFloat7);
                                }
                            } else {
                                AnimatorSet animatorSet7 = this.G;
                                if (animatorSet7 != null) {
                                    animatorSet7.playTogether(animatorSet, animatorSet2, animatorSet3, animatorSet5, animatorSet4, objectAnimatorOfFloat7);
                                }
                            }
                            AnimatorSet animatorSet8 = this.G;
                            if (animatorSet8 != null) {
                                animatorSet8.start();
                            }
                            LottieAnimationView lottieAnimationView = this.E;
                            if (lottieAnimationView != null) {
                                lottieAnimationView.setVisibility(0);
                            }
                            LottieAnimationView lottieAnimationView2 = this.E;
                            if (lottieAnimationView2 != null) {
                                lottieAnimationView2.setAnimation("radio_guide_oval.json");
                            }
                            LottieAnimationView lottieAnimationView3 = this.E;
                            if (lottieAnimationView3 != null) {
                                lottieAnimationView3.playAnimation();
                            }
                        }
                    }
                }
            }
        }
    }
}
