package com.bytedance.android.livesdk.interactivity.textmessage.viewholder;

import X.AbstractC1587520rIx;
import X.AbstractC1588890rLA;
import X.C04AJ;
import X.C051M;
import X.C1214250hau;
import X.C1586990rI6;
import X.C1587850rJU;
import X.C1588850rL6;
import X.C1588990rLK;
import X.C1589280rLn;
import X.C1589400rLz;
import X.C1592380rQn;
import X.C1592390rQo;
import X.C1592560rR5;
import X.InterfaceC1385405Np;
import X.InterfaceC1581150r8g;
import X.InterfaceC1586920rHz;
import X.InterfaceC1587830rJS;
import X.InterfaceC1588860rL7;
import X.InterfaceC1588880rL9;
import X.InterfaceC1589170rLc;
import X.InterfaceC1589290rLo;
import X.RunnableC2254408lf;
import Y.ACListenerS16S0200000_2;
import android.text.Spannable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.ui.NoMoreSpaceTextView;
import com.bytedance.android.livesdk.interactivity.textmessage.viewholder.TextMessageRenderViewHolder;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS445S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public class TextMessageRenderViewHolder extends AbstractC1588890rLA implements C04AJ, InterfaceC1586920rHz {
    public final InterfaceC1588860rL7<AbstractC1587520rIx<?>> b;
    public final boolean c;
    public final InterfaceC1588880rL9 d;
    public final InterfaceC1385405Np e;
    public final TextView f;
    public final View g;
    public final C051M h;
    public final Function2<? super View, ? super InterfaceC1581150r8g, Boolean> i;
    public final Function2<? super View, ? super InterfaceC1581150r8g, Boolean> j;
    public final Function2<? super View, ? super InterfaceC1581150r8g, Boolean> k;
    public final Function2<? super View, ? super InterfaceC1581150r8g, Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final Function2<? super View, ? super InterfaceC1581150r8g, Boolean> f6666m;
    public boolean n;

    @Override // X.InterfaceC1586920rHz
    public final void updateBackground() {
        AbstractC1587520rIx<?> abstractC1587520rIx;
        Object tag = this.f.getTag(R.id._1d__res_0x7f0ab26b);
        if ((tag instanceof AbstractC1587520rIx) && (abstractC1587520rIx = (AbstractC1587520rIx) tag) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isTouch = ");
            sb.append(this.n);
            sb.append(" msg.isSelected = ");
            sb.append(abstractC1587520rIx.LJII);
            ALogger.d("PSAudienceOperatePanel_Log", StringBuilderCache.release(sb));
            if (!this.n && !abstractC1587520rIx.LJII) {
                j2(this.g, abstractC1587520rIx, false);
            } else {
                j2(this.g, abstractC1587520rIx, true);
            }
        }
    }

    public void k2(AbstractC1587520rIx<?> abstractC1587520rIx) {
        if (abstractC1587520rIx != null) {
            abstractC1587520rIx.LJJIIJZLJL = null;
        }
    }

    public final void m2(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isTouch = ");
        sb.append(z);
        ALogger.d("PSAudienceOperatePanel_Log", StringBuilderCache.release(sb));
        this.n = z;
        updateBackground();
    }

    @Override // X.C04AJ
    public void onDispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action != 0) {
            if (action == 3) {
                m2(false);
                return;
            }
            return;
        }
        m2(true);
    }

    public static boolean l2(AbstractC1587520rIx abstractC1587520rIx) {
        InterfaceC1587830rJS interfaceC1587830rJS;
        if (!C1587850rJU.LIZ.getValue().booleanValue()) {
            return false;
        }
        T t2 = abstractC1587520rIx.LIZIZ;
        if (t2 instanceof InterfaceC1587830rJS) {
            interfaceC1587830rJS = (InterfaceC1587830rJS) t2;
        } else {
            interfaceC1587830rJS = null;
        }
        if (interfaceC1587830rJS != null) {
            return !interfaceC1587830rJS.getAgree();
        }
        IPublicAreaCommon iPublicAreaCommonLJJ = abstractC1587520rIx.LJJ();
        if (iPublicAreaCommonLJJ == null || !iPublicAreaCommonLJJ.getHasTailButton() || abstractC1587520rIx.LJJIIZ) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void i2(X.AbstractC1587520rIx<?> r13, X.C1589280rLn r14) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.textmessage.viewholder.TextMessageRenderViewHolder.i2(X.0rIx, X.0rLn):void");
    }

    @Override // X.AbstractC1588890rLA
    public void h2(AbstractC1587520rIx<?> message, int i, final C1588990rLK c1588990rLK) {
        NoMoreSpaceTextView noMoreSpaceTextView;
        NoMoreSpaceTextView noMoreSpaceTextView2;
        Intrinsics.checkNotNullParameter(message, "message");
        this.f.setTag(R.id._1d__res_0x7f0ab26b, message);
        this.f.setAlpha(1.0f);
        TextView textView = this.f;
        if (textView instanceof NoMoreSpaceTextView) {
            noMoreSpaceTextView = (NoMoreSpaceTextView) textView;
        } else {
            noMoreSpaceTextView = null;
        }
        if (noMoreSpaceTextView != null) {
            noMoreSpaceTextView.setAlwaysInvalidate(false);
        }
        C1589280rLn c1589280rLnLIZ = this.b.LIZ(message, new C1589400rLz(false), new InterfaceC1589170rLc<AbstractC1587520rIx<?>>() { // from class: X.0rKw
            @Override // X.InterfaceC1589170rLc
            public final void LIZ(AbstractC1587520rIx<?> abstractC1587520rIx, C1589280rLn rendResult) {
                AbstractC1587520rIx<?> message2 = abstractC1587520rIx;
                Intrinsics.checkNotNullParameter(message2, "message");
                Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                if (Intrinsics.areEqual(this.LIZ.f.getTag(R.id._1d__res_0x7f0ab26b), message2)) {
                    C1592390rQo c1592390rQo = C1592380rQn.LIZ;
                    TextView textView2 = this.LIZ.f;
                    CharSequence charSequence = rendResult.LIZ;
                    if (charSequence == null) {
                        charSequence = "";
                    }
                    C1592380rQn.LIZIZ(textView2, charSequence);
                    if (LiveAccessibilityHelper.LJIIIZ(this.LIZ.itemView.getContext())) {
                        C1592560rR5 c1592560rR5 = C1592560rR5.LIZ;
                        Spannable spannable = rendResult.LIZ;
                        TextView textView3 = this.LIZ.f;
                        c1592560rR5.getClass();
                        C1592560rR5.LIZ(spannable, textView3, message2);
                    }
                    C1588990rLK c1588990rLK2 = c1588990rLK;
                    if (c1588990rLK2 != null) {
                        TextView textView4 = this.LIZ.f;
                        Intrinsics.checkNotNullParameter(textView4, "textView");
                        int paddingLeft = c1588990rLK2.LIZLLL;
                        if (paddingLeft == -1) {
                            paddingLeft = textView4.getPaddingLeft();
                        }
                        int paddingTop = c1588990rLK2.LJ;
                        if (paddingTop == -1) {
                            paddingTop = textView4.getPaddingTop();
                        }
                        int paddingRight = c1588990rLK2.LJFF;
                        if (paddingRight == -1) {
                            paddingRight = textView4.getPaddingRight();
                        }
                        int paddingBottom = c1588990rLK2.LJI;
                        if (paddingBottom == -1) {
                            paddingBottom = textView4.getPaddingBottom();
                        }
                        textView4.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
                    }
                    this.LIZ.getClass();
                    if (TextMessageRenderViewHolder.l2(message2)) {
                        TextView textView5 = this.LIZ.f;
                        TimonTransmit.android_view_View_post(textView5, new RunnableC2254408lf(textView5, message2));
                    }
                }
            }
        });
        C1592390rQo c1592390rQo = C1592380rQn.LIZ;
        TextView textView2 = this.f;
        CharSequence charSequence = c1589280rLnLIZ.LIZ;
        if (charSequence == null) {
            charSequence = "";
        }
        C1592380rQn.LIZIZ(textView2, charSequence);
        if (LiveAccessibilityHelper.LJIIIZ(this.itemView.getContext())) {
            C1592560rR5 c1592560rR5 = C1592560rR5.LIZ;
            Spannable spannable = c1589280rLnLIZ.LIZ;
            TextView textView3 = this.f;
            c1592560rR5.getClass();
            C1592560rR5.LIZ(spannable, textView3, message);
        }
        C1586990rI6 c1586990rI6 = c1589280rLnLIZ.LIZIZ;
        if (c1586990rI6 != null && c1586990rI6.LIZ) {
            TextView textView4 = this.f;
            if ((textView4 instanceof NoMoreSpaceTextView) && (noMoreSpaceTextView2 = (NoMoreSpaceTextView) textView4) != null) {
                noMoreSpaceTextView2.setAlwaysInvalidate(true);
            }
        }
        if (c1588990rLK != null) {
            c1588990rLK.LIZ(this.f, true);
        }
        if (l2(message)) {
            TextView textView5 = this.f;
            TimonTransmit.android_view_View_post(textView5, new RunnableC2254408lf(textView5, message));
        }
        updateBackground();
        this.b.LIZIZ(message);
        i2(message, c1589280rLnLIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j2(final android.view.View r13, X.AbstractC1587520rIx<?> r14, boolean r15) {
        /*
            r12 = this;
            java.lang.String r0 = "message"
            r8 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r10 = r13
            if (r10 != 0) goto La
            return
        La:
            boolean r0 = r8 instanceof X.C1587410rIm
            r7 = r15
            r9 = r12
            if (r0 == 0) goto L59
            T extends com.bytedance.android.live.base.model.message.IBaseLiveMessage r0 = r8.LIZIZ
            com.bytedance.android.live.base.model.message.ICommonChatMessage r0 = (com.bytedance.android.live.base.model.message.ICommonChatMessage) r0
            if (r0 == 0) goto L77
            com.bytedance.android.live.api.IImageModel r5 = r0.getBackground()
        L1a:
            if (r5 == 0) goto L77
            java.util.List r1 = r5.getUrls()
            java.lang.String r0 = "<get-urls>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L77
            kotlin.jvm.internal.ALambdaS45S0310000_32 r6 = new kotlin.jvm.internal.ALambdaS45S0310000_32
            r11 = 1
            r6.<init>(r7, r8, r9, r10, r11)
            T extends com.bytedance.android.live.base.model.message.IBaseLiveMessage r0 = r8.LIZIZ
            if (r0 == 0) goto L56
            long r2 = r0.getMessageId()
        L3b:
            java.lang.Class<com.bytedance.android.live.network.api.IMiddlewareNetworkService> r0 = com.bytedance.android.live.network.api.IMiddlewareNetworkService.class
            com.bytedance.android.live.base.IService r4 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.network.api.IMiddlewareNetworkService r4 = (com.bytedance.android.live.network.api.IMiddlewareNetworkService) r4
            if (r4 == 0) goto L55
            android.content.Context r0 = X.C1621630sBy.LJI()
            boolean r1 = X.C1639130seC.LIZ(r0)
            X.0r49 r0 = new X.0r49
            r0.<init>()
            r4.loadNinePatchDrawable(r5, r10, r1, r0)
        L55:
            return
        L56:
            r2 = 0
            goto L3b
        L59:
            boolean r0 = r8 instanceof X.C1587400rIl
            if (r0 == 0) goto L68
            T extends com.bytedance.android.live.base.model.message.IBaseLiveMessage r0 = r8.LIZIZ
            com.bytedance.android.live.base.model.message.IScreenMessage r0 = (com.bytedance.android.live.base.model.message.IScreenMessage) r0
            if (r0 == 0) goto L77
            com.bytedance.android.live.api.IImageModel r5 = r0.getBackground()
            goto L1a
        L68:
            boolean r0 = r8 instanceof X.C1587630rJ8
            if (r0 == 0) goto L77
            T extends com.bytedance.android.live.base.model.message.IBaseLiveMessage r0 = r8.LIZIZ
            com.bytedance.android.livesdk.message.model.IMemberMessage r0 = (com.bytedance.android.livesdk.message.model.IMemberMessage) r0
            if (r0 == 0) goto L77
            com.bytedance.android.live.api.IImageModel r5 = r0.getBackground()
            goto L1a
        L77:
            X.0rL9 r0 = r9.d
            int r0 = X.C1588470rKU.LIZ(r7, r8, r0)
            X.C1588470rKU.LJFF(r0, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.textmessage.viewholder.TextMessageRenderViewHolder.j2(android.view.View, X.0rIx, boolean):void");
    }

    public /* synthetic */ TextMessageRenderViewHolder(C1588850rL6 c1588850rL6, InterfaceC1588860rL7 interfaceC1588860rL7, boolean z, InterfaceC1588880rL9 interfaceC1588880rL9) {
        this(c1588850rL6, interfaceC1588860rL7, z, interfaceC1588880rL9, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextMessageRenderViewHolder(C1588850rL6 view, InterfaceC1588860rL7<AbstractC1587520rIx<?>> processor, boolean z, InterfaceC1588880rL9 interfaceC1588880rL9, InterfaceC1385405Np interfaceC1385405Np) {
        super(view.LIZ);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.b = processor;
        this.c = z;
        this.d = interfaceC1588880rL9;
        this.e = interfaceC1385405Np;
        TextView textView = view.LIZIZ;
        this.f = textView;
        this.g = view.LIZJ;
        InterfaceC1589290rLo interfaceC1589290rLo = new InterfaceC1589290rLo() { // from class: X.0rJb
            @Override // X.InterfaceC1589290rLo
            public final void onViewClick(View view2) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Object tag = view2.getTag(R.id._1d__res_0x7f0ab26b);
                if (tag instanceof AbstractC1587520rIx) {
                    AbstractC1587520rIx abstractC1587520rIx = (AbstractC1587520rIx) tag;
                    TextMessageRenderViewHolder textMessageRenderViewHolder = this.LIZ;
                    abstractC1587520rIx.LJJIJL(view2, textMessageRenderViewHolder, textMessageRenderViewHolder.e);
                    abstractC1587520rIx.LJJIJIIJIL();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x002d A[PHI: r2
              0x002d: PHI (r2v8 boolean) = (r2v6 boolean), (r2v9 boolean) binds: [B:41:0x00fe, B:9:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
            @Override // X.InterfaceC1589290rLo
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZ(android.view.View r9, X.InterfaceC1581150r8g r10, android.text.style.ClickableSpan r11) {
                /*
                    Method dump skipped, instructions count: 331
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1587920rJb.LIZ(android.view.View, X.0r8g, android.text.style.ClickableSpan):boolean");
            }
        };
        AFLambdaS445S0000000_32.get$arr$(25);
        this.i = AFLambdaS445S0000000_32.get$arr$(26);
        this.l = AFLambdaS445S0000000_32.get$arr$(27);
        this.f6666m = AFLambdaS445S0000000_32.get$arr$(28);
        this.j = AFLambdaS445S0000000_32.get$arr$(29);
        this.k = AFLambdaS445S0000000_32.get$arr$(30);
        this.h = C051M.a;
        textView.setMovementMethod(C1214250hau.LIZ());
        textView.setHighlightColor(0);
        C1592380rQn.LIZ(textView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(this, processor.LIZJ(interfaceC1589290rLo), 143));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(textView, new View.OnLongClickListener() { // from class: X.051L
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view2);
                }
                OperateMonitor.onLongClick(view2, C051L.class.getName());
                return LIZ(this, view2);
            }

            public static boolean LIZ(C051L c051l, View view2) {
                boolean zOnLongClick;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c051l.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.tex6.vie.TextMessageRenderViewHolder$11", "com_bytedance_android_livesdk_interactivity_textmessage_viewholder_TextMessageRenderViewHolder$11_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                C051M c051m = c051l.a.h;
                if (c051m != null) {
                    zOnLongClick = c051m.onLongClick(view2);
                } else {
                    zOnLongClick = false;
                }
                c051l.a.m2(false);
                Boolean boolValueOf = Boolean.valueOf(zOnLongClick);
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }
}
