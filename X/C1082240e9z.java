package X;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.share.abtest.IMAbSharePanelVerticalExp;
import com.ss.android.ugc.aweme.im.share.sharelist.viewholder.incentive.IncentiveIconAnimation;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0e9z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082240e9z extends AbstractC1081750e9C {
    public SpannableStringBuilder A;
    public CircleImageView g;
    public TextView h;
    public TextView i;
    public View j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public IncentiveIconAnimation f2930m;
    public View n;
    public View o;
    public DuxCheckBox p;
    public View q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public IMContact f2931t;
    public final int u;
    public InterfaceC1861020yQ5 v;
    public boolean w;
    public String x;
    public String y;
    public final C1082270eA2 z;

    public final String j2() {
        IMContact iMContact = this.f2931t;
        if (iMContact instanceof IMUser) {
            return C1754620veT.LIZJ(((IMUser) iMContact).getUid());
        }
        if (iMContact instanceof IMConversation) {
            return ((IMConversation) iMContact).getConversationId();
        }
        return null;
    }

    public final void o2() {
        List<IMContact> listZk1;
        C1034450cuu c1034450cuu = this.b;
        if (c1034450cuu != null && (listZk1 = c1034450cuu.Zk1()) != null && CollectionsKt___CollectionsKt.contains(listZk1, this.f2931t)) {
            k2(true, false);
        } else {
            k2(false, false);
        }
    }

    public final void l2() {
        CharSequence text;
        TextView textView = this.h;
        CharSequence text2 = null;
        if (textView != null) {
            text = textView.getText();
        } else {
            text = null;
        }
        String strValueOf = String.valueOf(text);
        TextView textView2 = this.i;
        if (textView2 != null) {
            text2 = textView2.getText();
        }
        if (text2 != null && text2.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strValueOf);
            sb.append(", ");
            sb.append((Object) text2);
            strValueOf = StringBuilderCache.release(sb);
        }
        DuxCheckBox duxCheckBox = this.p;
        if (duxCheckBox != null && duxCheckBox.isChecked()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strValueOf);
            sb2.append(", 已选中");
            strValueOf = StringBuilderCache.release(sb2);
        }
        CircleImageView circleImageView = this.g;
        if (circleImageView != null) {
            circleImageView.setContentDescription(strValueOf);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m2(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1082240e9z.m2(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x0280  */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0e9w] */
    @Override // X.AbstractC1081750e9C
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2(final com.ss.android.ugc.aweme.im.service.model.IMContact r12) {
        /*
            Method dump skipped, instructions count: 643
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1082240e9z.i2(com.ss.android.ugc.aweme.im.service.model.IMContact):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0276  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k2(boolean r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1082240e9z.k2(boolean, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p2(int r15, android.text.SpannableStringBuilder r16, java.lang.String r17) {
        /*
            r14 = this;
            r7 = r16
            if (r15 != 0) goto L7
            if (r7 != 0) goto L7
            return
        L7:
            r13 = 0
            r5 = 1
            if (r15 == 0) goto L29
            if (r7 == 0) goto L2b
            android.text.SpannableStringBuilder r1 = new android.text.SpannableStringBuilder
            java.lang.String r0 = " "
            r1.<init>(r0)
            android.text.SpannableStringBuilder r7 = r1.append(r7)
        L18:
            android.widget.TextView r0 = r14.i
            if (r0 == 0) goto L1f
            r0.setText(r7)
        L1f:
            r14.r = r5
            android.widget.TextView r0 = r14.i
            if (r0 == 0) goto L28
            r0.setVisibility(r13)
        L28:
            return
        L29:
            if (r7 != 0) goto L18
        L2b:
            boolean r0 = r14.w
            if (r0 == 0) goto L77
            if (r15 == 0) goto L77
            android.text.SpannableStringBuilder r7 = new android.text.SpannableStringBuilder
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " · "
            r1.append(r0)
            r0 = r17
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r7.<init>(r0)
            int r9 = r14.u
            int r9 = r9 - r15
            android.widget.TextView r0 = r14.i
            if (r0 == 0) goto L57
            android.text.TextPaint r8 = r0.getPaint()
        L53:
            if (r9 >= 0) goto L59
            r9 = 0
            goto L59
        L57:
            r8 = 0
            goto L53
        L59:
            android.text.StaticLayout r6 = new android.text.StaticLayout     // Catch: java.lang.Exception -> L6a
            android.text.Layout$Alignment r10 = android.text.Layout.Alignment.ALIGN_NORMAL     // Catch: java.lang.Exception -> L6a
            r11 = 1065353216(0x3f800000, float:1.0)
            r12 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Exception -> L6a
            int r0 = r6.getLineCount()     // Catch: java.lang.Exception -> L6a
            if (r0 != r5) goto L77
            goto L18
        L6a:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.sha.sharelist.vie.IMShareContactViewHolder"
            java.lang.String r2 = "gtelin1cou"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            goto L18
        L77:
            java.lang.String r7 = ""
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1082240e9z.p2(int, android.text.SpannableStringBuilder, java.lang.String):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0eA2] */
    public C1082240e9z(View itemView, C970203k1 c970203k1, C1034450cuu c1034450cuu, C1082370eAC config, InterfaceC1034370cum interfaceC1034370cum) throws Resources.NotFoundException {
        int dimensionPixelSize;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        boolean z;
        super(itemView, c970203k1, c1034450cuu, config, interfaceC1034370cum);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(config, "config");
        C1089980eMT c1089980eMT = IMAbSharePanelVerticalExp.LIZ;
        if (!IMAbSharePanelVerticalExp.LIZJ(config.LJIIL, config.LJJI)) {
            dimensionPixelSize = itemView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0706be);
        } else if (IMAbSharePanelVerticalExp.LIZ(config.LJIIL) == 3) {
            dimensionPixelSize = itemView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0706bf);
        } else {
            dimensionPixelSize = itemView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0706c0);
        }
        this.u = dimensionPixelSize;
        this.z = new InterfaceC1082350eAA() { // from class: X.0eA2
            @Override // X.InterfaceC1082350eAA
            public final void LIZ(int i, String str) {
                if (Intrinsics.areEqual(this.LIZ.j2(), str)) {
                    String str2 = this.LIZ.y;
                    if (str2 == null || str2.length() == 0) {
                        C1082240e9z c1082240e9z = this.LIZ;
                        c1082240e9z.p2(i, c1082240e9z.A, c1082240e9z.x);
                    }
                }
            }
        };
        this.g = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yn4);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yog);
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._33p_res_0x7f0ac30a);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yn3);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.acn);
        this.p = (DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xn__res_0x7f0a9ab3);
        View view = this.itemView;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kzo);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.y0o);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lo__res_0x7f0a4f39);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lo__res_0x7f0a4f38);
        TextView textView = this.i;
        if (textView != null) {
            textView.setImportantForAccessibility(2);
        }
        View view2 = this.n;
        if (view2 != null) {
            view2.setImportantForAccessibility(2);
        }
        View view3 = this.o;
        if (view3 != null) {
            view3.setImportantForAccessibility(2);
        }
        TextView textView2 = this.h;
        if (textView2 != null) {
            textView2.setImportantForAccessibility(2);
        }
        DuxCheckBox duxCheckBox = this.p;
        if (duxCheckBox != null) {
            duxCheckBox.setImportantForAccessibility(2);
        }
        View view4 = this.q;
        if (view4 != null) {
            view4.setImportantForAccessibility(2);
        }
        View view5 = this.k;
        if (view5 != null) {
            view5.setImportantForAccessibility(2);
        }
        C1082370eAC c1082370eAC = this.a;
        if (c1082370eAC.LJI) {
            if (!IMAbSharePanelVerticalExp.LIZJ(c1082370eAC.LJIIL, c1082370eAC.LJJI)) {
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (!ZoomUtils.LJIIIZ(context)) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.bpz);
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    if (platformAbility.getShare().enableElderMode()) {
                        View itemView2 = this.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        C1856690yJ6.LIZJ(itemView2, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 123, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 9);
                        TextView textView3 = this.h;
                        if (textView3 != null) {
                            C1856690yJ6.LIZIZ(textView3, Float.valueOf(18.0f));
                        }
                        CircleImageView circleImageView = this.g;
                        if (circleImageView != null) {
                            C1856690yJ6.LIZJ(circleImageView, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                        }
                        TextView textView4 = this.i;
                        if (textView4 != null) {
                            C1856690yJ6.LIZIZ(textView4, Float.valueOf(13.0f));
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            C1856690yJ6.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                        }
                        View view6 = this.n;
                        if (view6 != null) {
                            C1856690yJ6.LIZJ(view6, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                        }
                        View view7 = this.o;
                        if (view7 != null) {
                            C1856690yJ6.LIZJ(view7, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                        }
                        DuxCheckBox duxCheckBox2 = this.p;
                        if (duxCheckBox2 != null) {
                            duxCheckBox2.setSize(1);
                        }
                        View view8 = this.q;
                        if (view8 != null) {
                            C1856690yJ6.LIZJ(view8, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                        }
                    } else {
                        float bigFontScale = platformAbility.getShare().getBigFontScale();
                        if (bigFontScale == platformAbility.getFont().LIZLLL()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            if (this.a.LJIJ) {
                                View view9 = this.itemView;
                                if (view9 != null) {
                                    C1856690yJ6.LIZJ(view9, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 101, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 11);
                                }
                            } else {
                                View view10 = this.itemView;
                                if (view10 != null) {
                                    C1856690yJ6.LIZJ(view10, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 109, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 9);
                                }
                                CircleImageView circleImageView2 = this.g;
                                if (circleImageView2 != null) {
                                    C1856690yJ6.LIZJ(circleImageView2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                                }
                            }
                            TextView textView5 = this.h;
                            if (textView5 != null) {
                                C1856690yJ6.LIZIZ(textView5, Float.valueOf(14.0f));
                            }
                            TextView textView6 = this.i;
                            if (textView6 != null) {
                                C1856690yJ6.LIZIZ(textView6, Float.valueOf(12.0f));
                            }
                        } else if (bigFontScale == platformAbility.getFont().LJ()) {
                            if (this.a.LJIJ) {
                                TextView textView7 = this.h;
                                if (textView7 != null) {
                                    C1856690yJ6.LIZIZ(textView7, Float.valueOf(14.0f));
                                }
                                TextView textView8 = this.i;
                                if (textView8 != null) {
                                    C1856690yJ6.LIZIZ(textView8, Float.valueOf(12.0f));
                                }
                                View itemView3 = this.itemView;
                                Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
                                C1856690yJ6.LIZJ(itemView3, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 101, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 11);
                            } else {
                                View itemView4 = this.itemView;
                                Intrinsics.checkNotNullExpressionValue(itemView4, "itemView");
                                C1856690yJ6.LIZJ(itemView4, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 111, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 9);
                                CircleImageView circleImageView3 = this.g;
                                if (circleImageView3 != null) {
                                    C1856690yJ6.LIZJ(circleImageView3, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                                }
                                TextView textView9 = this.h;
                                if (textView9 != null) {
                                    C1856690yJ6.LIZIZ(textView9, Float.valueOf(15.0f));
                                }
                                TextView textView10 = this.i;
                                if (textView10 != null) {
                                    C1856690yJ6.LIZIZ(textView10, Float.valueOf(13.0f));
                                }
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                    C1856690yJ6.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                                }
                                View view11 = this.n;
                                if (view11 != null) {
                                    C1856690yJ6.LIZJ(view11, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                                }
                                View view12 = this.o;
                                if (view12 != null) {
                                    C1856690yJ6.LIZJ(view12, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                                }
                                DuxCheckBox duxCheckBox3 = this.p;
                                if (duxCheckBox3 != null) {
                                    duxCheckBox3.setSize(1);
                                }
                                View view13 = this.q;
                                if (view13 != null) {
                                    C1856690yJ6.LIZJ(view13, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                                }
                            }
                        }
                    }
                }
            }
        }
        C1082370eAC c1082370eAC2 = this.a;
        if (c1082370eAC2.LJIILLIIL) {
            View view14 = this.q;
            if (view14 != null) {
                view14.setBackgroundResource(R.drawable.im_share_active_status_circle_bg_const_light);
            }
            View view15 = this.k;
            if (view15 != null) {
                view15.setBackgroundResource(R.drawable.im_share_incentive_task_red_packet_bg_const_light);
            }
            TextView textView11 = this.h;
            if (textView11 != null) {
                textView11.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f0610c9));
            }
            TextView textView12 = this.i;
            if (textView12 != null) {
                textView12.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f0610c9));
                return;
            }
            return;
        }
        if (!c1082370eAC2.LJIIZILJ) {
            return;
        }
        View view16 = this.q;
        if (view16 != null) {
            view16.setBackgroundResource(R.drawable.im_share_active_status_circle_bg_const_nigth);
        }
        View view17 = this.k;
        if (view17 != null) {
            view17.setBackgroundResource(R.drawable.im_share_incentive_task_red_packet_bg_const_night);
        }
        TextView textView13 = this.h;
        if (textView13 != null) {
            textView13.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f0610cf));
        }
        TextView textView14 = this.i;
        if (textView14 == null) {
            return;
        }
        textView14.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f0610cf));
    }
}
