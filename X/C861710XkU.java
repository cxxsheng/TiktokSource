package X;

import Y.ACListenerS58S0100000_21;
import Y.AConsumerS142S0300000_19;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixCardCommentOptimize;
import com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityNativeCardExperiment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixItemInteractListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.newfollow.ui.InsHeadLayout;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XkU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861710XkU extends SearchBasePresenter {
    public LinearLayout i;
    public TextView j;
    public TextView k;
    public InsHeadLayout l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f2449m;
    public InsHeadLayout n;
    public TextView o;
    public TextView p;
    public AConsumerS142S0300000_19 q;

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Z() {
        LinearLayout linearLayout = this.i;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS58S0100000_21(this, 122));
        }
    }

    public final boolean k0(Integer num) {
        if (num != null && num.intValue() == 4) {
            if (C21629519e6.LJJJIL(getAweme()) || C21629519e6.LJJLIIJ(getAweme())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void i0(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.i = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kor);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._12h_res_0x7f0ab63c);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_user_name);
        this.l = (InsHeadLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kos);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._24a_res_0x7f0abcd2);
        this.f2449m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3de_res_0x7f0abee2);
        this.n = (InsHeadLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.koq);
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._12__res_0x7f0ab659);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a5  */
    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y(com.ss.android.ugc.aweme.base.SearchCardParams r12) {
        /*
            r11 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            boolean r0 = X.C389501Wo.LIZ
            if (r0 != 0) goto L10
            android.view.View r0 = r11.getView()
            r11.i0(r0)
        L10:
            boolean r0 = X.C861410Xk0.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r11.getAweme()
            boolean r0 = X.C861410Xk0.LIZ(r0)
            if (r0 == 0) goto Le6
            com.ss.android.ugc.aweme.base.SearchCardParams r0 = r11.h
            if (r0 == 0) goto L90
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r0.f8617m
            if (r4 == 0) goto L90
            com.ss.android.ugc.aweme.profile.model.User r0 = r4.getAuthor()
            if (r0 == 0) goto L90
            com.ss.android.ugc.aweme.profile.model.User r0 = r4.getAuthor()
            if (r0 != 0) goto Ld9
            java.lang.String r1 = ""
        L32:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto Laa
            android.widget.TextView r0 = r11.k
            if (r0 == 0) goto L3f
            r0.setText(r1)
        L3f:
            boolean r4 = X.C0YRM.LJI()
            com.ss.android.ugc.aweme.base.SearchCardParams r0 = r11.h
            r9 = 0
            if (r0 == 0) goto La7
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r1 = r0.LIZJ()
            if (r1 == 0) goto La8
            java.lang.String r2 = r1.LJIIL
        L50:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r11.getAweme()
            if (r0 == 0) goto La5
            java.lang.String r3 = r0.getAid()
        L5a:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r11.getAweme()
            if (r0 == 0) goto La3
            java.lang.String r5 = r0.getXiguaAuthorUid()
        L64:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r11.getAweme()
            if (r0 == 0) goto La1
            java.lang.String r6 = r0.getAuthorUid()
        L6e:
            if (r1 == 0) goto L9e
            java.lang.String r7 = r1.LJFF
            java.lang.String r8 = r1.LJII
        L74:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r11.getAweme()
            if (r0 == 0) goto L7e
            java.lang.String r9 = r0.getAid()
        L7e:
            r10 = 0
            java.lang.String r3 = X.C0YRM.LIZIZ(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            android.widget.TextView r2 = r11.k
            if (r2 == 0) goto L90
            Y.ACListenerS3S1110000_21 r1 = new Y.ACListenerS3S1110000_21
            r0 = 1
            r1.<init>(r11, r3, r4, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L90:
            java.lang.String r0 = "fix_xigua_componentization_ui_abnormal"
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings.LIZIZ(r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L9d
            r11.c0(r12)
        L9d:
            return
        L9e:
            r7 = r9
            r8 = r9
            goto L74
        La1:
            r6 = r9
            goto L6e
        La3:
            r5 = r9
            goto L64
        La5:
            r3 = r9
            goto L5a
        La7:
            r1 = r9
        La8:
            r2 = r9
            goto L50
        Laa:
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r11.getQContext()
            android.content.Context r3 = r0.context()
            com.ss.android.ugc.aweme.profile.model.User r0 = r4.getAuthor()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r2 = r0.getNickname()
            java.util.List r1 = r4.getNicknamePosition()
            r0 = 0
            android.text.SpannableString r1 = X.C1345890l1E.LIZLLL(r3, r0, r1, r2)
            android.widget.TextView r0 = r11.k
            if (r0 == 0) goto Lcd
            r0.setText(r1)
        Lcd:
            com.ss.android.ugc.aweme.profile.model.User r0 = r4.getAuthor()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r11.f0(r0)
            goto L3f
        Ld9:
            com.ss.android.ugc.aweme.profile.model.User r0 = r4.getAuthor()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r1 = com.ss.android.ugc.aweme.userservice.api.UserNameUtils.LIZLLL(r0)
            goto L32
        Le6:
            r11.e0(r12)
            android.widget.TextView r2 = r11.k
            if (r2 == 0) goto L9d
            Y.ACListenerS34S0200000_21 r1 = new Y.ACListenerS34S0200000_21
            r0 = 51
            r1.<init>(r12, r11, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C861710XkU.Y(com.ss.android.ugc.aweme.base.SearchCardParams):void");
    }

    public final void e0(final SearchCardParams model) {
        final User author;
        Intrinsics.checkNotNullParameter(model, "model");
        final Aweme aweme = model.f8617m;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            if (this.q == null) {
                this.q = new AConsumerS142S0300000_19(author, this, model, 2);
            }
            String strLIZLLL = UserNameUtils.LIZLLL(author);
            if (!TextUtils.isEmpty(strLIZLLL)) {
                TextView textView = this.k;
                if (textView != null) {
                    textView.setText(strLIZLLL);
                }
            } else {
                SpannableString spannableStringLIZLLL = C1345890l1E.LIZLLL(getView().getContext(), 0, aweme.getNicknamePosition(), author.getNickname());
                TextView textView2 = this.k;
                if (textView2 != null) {
                    textView2.setText(spannableStringLIZLLL);
                }
                f0(author);
            }
            C0Z1W.LIZ().initStarBillBoardRank(this.k, author.getStarBillboardRank(), 4, model.getEventType(), new InterfaceC876020YIb() { // from class: X.0XkV
                @Override // X.InterfaceC876020YIb
                public final boolean onClick() {
                    MixItemInteractListener mixItemInteractListenerLJIJJLI = model.a.LJIJJLI();
                    if (mixItemInteractListenerLJIJJLI != null) {
                        C861710XkU c861710XkU = this;
                        mixItemInteractListenerLJIJJLI.LJIILIIL(c861710XkU.k, c861710XkU.getView(), aweme, author);
                        return false;
                    }
                    return false;
                }
            });
        }
        TextView textView3 = this.k;
        if (textView3 != null) {
            final CharSequence text = textView3.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            ViewCompat.setAccessibilityDelegate(textView3, new AccessibilityDelegateCompat() { // from class: X.093Y
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setTooltipText(host.getResources().getString(R.string.__res_0x7f1130e1));
                    host.setContentDescription(text);
                }
            });
        }
        if (SearchUiQualityNativeCardExperiment.LIZ()) {
            SearchMixCardCommentOptimize.INSTANCE.getClass();
            if (((Boolean) SearchMixCardCommentOptimize.LJII.getValue()).booleanValue()) {
                d0(this.k, this.j, R.style.__res_0x7f1207c8, R.style.__res_0x7f120602);
            } else {
                d0(this.k, this.j, R.style.__res_0x7f120602, R.style.__res_0x7f1207c7);
            }
        } else if (model.F) {
            d0(this.k, this.j, R.style.__res_0x7f120606, R.style.__res_0x7f120602);
        } else {
            d0(this.k, this.j, R.style.__res_0x7f120606, R.style.__res_0x7f1207c7);
        }
        c0(model);
    }

    public final void f0(User author) {
        CharSequence text;
        Intrinsics.checkNotNullParameter(author, "author");
        List<TextExtraStruct> list = author.textExtra;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                TextExtraStruct textExtraStruct = list.get(i);
                int start = textExtraStruct.getStart();
                int end = textExtraStruct.getEnd();
                String searchText = textExtraStruct.getSearchText();
                TextView textView = this.k;
                CharSequence text2 = null;
                if (textView != null) {
                    text = textView.getText();
                } else {
                    text = null;
                }
                String strValueOf = String.valueOf(text);
                int length = strValueOf.length();
                if (textExtraStruct.getType() == 11 && start < end && start >= 0 && start <= length && end <= length) {
                    String strSubstring = strValueOf.substring(start, end);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    if (TextUtils.equals(searchText, strSubstring)) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        TextView textView2 = this.k;
                        if (textView2 != null) {
                            text2 = textView2.getText();
                        }
                        spannableStringBuilder.append(text2);
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getView().getContext().getResources(), R.color.__res_0x7f060976)), start, end, 33);
                        TextView textView3 = this.k;
                        if (textView3 != null) {
                            textView3.setText(spannableStringBuilder);
                        }
                    }
                }
            }
        }
    }

    public final void n0(String str) {
        Aweme aweme;
        User author;
        String relationLabel;
        Aweme aweme2;
        User author2;
        Drawable background;
        GradientDrawable gradientDrawable;
        TextView textView;
        LinearLayout.LayoutParams layoutParams;
        InsHeadLayout insHeadLayout = this.n;
        if (insHeadLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(insHeadLayout, this.j);
            insHeadLayout.setVisibility(8);
        }
        InsHeadLayout insHeadLayout2 = this.l;
        String relationLabel2 = null;
        if (insHeadLayout2 != null && (textView = this.j) != null) {
            textView.setVisibility(0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("· ");
            sb.append(str);
            textView.setText(StringBuilderCache.release(sb));
            ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
            if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.leftMargin = (int) UIUtils.dip2Px(getView().getContext(), 4.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(insHeadLayout2, R.id._12h_res_0x7f0ab63c) == null) {
                insHeadLayout2.addView(textView);
            }
        }
        Context context = getView().getContext();
        if (context != null) {
            TextView textView2 = this.f2449m;
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
            }
            TextView textView3 = this.f2449m;
            if (textView3 != null) {
                background = textView3.getBackground();
            } else {
                background = null;
            }
            if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060040));
            }
        }
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null && (author = aweme.getAuthor()) != null && (relationLabel = author.getRelationLabel()) != null && relationLabel.length() != 0) {
            TextView textView4 = this.f2449m;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            TextView textView5 = this.f2449m;
            if (textView5 != null) {
                SearchCardParams searchCardParams2 = this.h;
                if (searchCardParams2 != null && (aweme2 = searchCardParams2.f8617m) != null && (author2 = aweme2.getAuthor()) != null) {
                    relationLabel2 = author2.getRelationLabel();
                }
                textView5.setText(relationLabel2);
                return;
            }
            return;
        }
        TextView textView6 = this.f2449m;
        if (textView6 == null) {
            return;
        }
        textView6.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:279:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c0(com.ss.android.ugc.aweme.base.SearchCardParams r23) {
        /*
            Method dump skipped, instructions count: 1035
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C861710XkU.c0(com.ss.android.ugc.aweme.base.SearchCardParams):void");
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, X.InterfaceC862420Xld
    public final void LLLFZ(View view, SearchCardParams searchCardParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        i0(view);
    }

    public final void m0(TextView textView, Integer num) {
        boolean z;
        GradientDrawable gradientDrawable;
        GradientDrawable gradientDrawable2;
        GradientDrawable gradientDrawable3;
        if (!k0(num)) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.white));
        }
        if (num != null && num.intValue() == 3) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C866530XsG.LIZ(textView, true);
            Drawable background = textView.getBackground();
            if ((background instanceof GradientDrawable) && (gradientDrawable3 = (GradientDrawable) background) != null) {
                gradientDrawable3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f0618ac));
                gradientDrawable3.setCornerRadius(C850710XIs.LIZIZ(3));
                return;
            }
            return;
        }
        if (k0(num)) {
            C866530XsG.LIZ(textView, true);
            Drawable background2 = textView.getBackground();
            if (!(background2 instanceof GradientDrawable) || (gradientDrawable2 = (GradientDrawable) background2) == null) {
                return;
            }
            gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f0618ad));
            gradientDrawable2.setCornerRadius(C850710XIs.LIZIZ(3));
            return;
        }
        Drawable background3 = textView.getBackground();
        if (!(background3 instanceof GradientDrawable) || (gradientDrawable = (GradientDrawable) background3) == null) {
            return;
        }
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f0618ab));
    }

    public final void d0(TextView textView, TextView textView2, int i, int i2) {
        Context context = getView().getContext();
        if (context != null) {
            if (textView != null) {
                textView.setTextAppearance(context, i);
            }
            if (textView2 != null) {
                textView2.setTextAppearance(context, i2);
            }
        }
    }
}
