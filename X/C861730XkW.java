package X;

import Y.ACListenerS34S0200000_21;
import Y.ACListenerS58S0100000_21;
import android.content.Context;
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
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixItemInteractListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.newfollow.ui.InsHeadLayout;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.common.SearchBtmProvider;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.ugc.aweme.DcmInfo;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XkW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861730XkW extends SearchBasePresenter {
    public LinearLayout i;
    public TextView j;
    public TextView k;
    public InsHeadLayout l;

    /* renamed from: m, reason: collision with root package name */
    public InsHeadLayout f2450m;
    public LinearLayout n;
    public Comment o;

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Z() {
        LinearLayout linearLayout = this.i;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS58S0100000_21(this, 6));
        }
    }

    public final void c0(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.n = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ocl);
        this.i = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kor);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._12h_res_0x7f0ab63c);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_user_name);
        this.l = (InsHeadLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kos);
        this.f2450m = (InsHeadLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.koq);
        TextView textView = this.j;
        if (textView != null) {
            textView.setTextAppearance(view.getContext(), R.style.__res_0x7f120602);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(final SearchCardParams model) {
        boolean z;
        User user;
        CharSequence text;
        CharSequence text2;
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        Comment comment;
        Intrinsics.checkNotNullParameter(model, "model");
        if (!C389501Wo.LIZ) {
            c0(getView());
        }
        List<Comment> list = model.n;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            List<Comment> list2 = model.n;
            if (list2 != null) {
                comment = list2.get(0);
            } else {
                comment = null;
            }
            this.o = comment;
        }
        final Aweme aweme = model.f8617m;
        if (aweme != null) {
            Comment comment2 = this.o;
            if (comment2 != null) {
                LinearLayout linearLayout = this.n;
                if (linearLayout != null) {
                    ViewGroup.LayoutParams layoutParams3 = linearLayout.getLayoutParams();
                    if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams3) != null) {
                        layoutParams2.topMargin = DimensUtilKt.LIZIZ(16);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams2);
                    }
                }
                InsHeadLayout insHeadLayout = this.l;
                if (insHeadLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(insHeadLayout, this.j);
                }
                InsHeadLayout insHeadLayout2 = this.f2450m;
                if (insHeadLayout2 != null) {
                    insHeadLayout2.setVisibility(0);
                    TextView textView = this.j;
                    if (textView != null) {
                        textView.setVisibility(0);
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(insHeadLayout2, R.id._12h_res_0x7f0ab63c) == null) {
                            insHeadLayout2.addView(textView);
                        }
                    }
                }
                TextView textView2 = this.j;
                if (textView2 != null) {
                    Context context = textView2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    textView2.setText(C866400Xs3.LIZ(comment2.getCreateTime() * 1000, context));
                    ViewGroup.LayoutParams layoutParams4 = textView2.getLayoutParams();
                    if ((layoutParams4 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams4) != null) {
                        layoutParams.leftMargin = 0;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams);
                    }
                }
            }
            Comment comment3 = this.o;
            if (comment3 != null && (user = comment3.getUser()) != null) {
                String strLIZLLL = UserNameUtils.LIZLLL(user);
                if (!TextUtils.isEmpty(strLIZLLL)) {
                    TextView textView3 = this.k;
                    if (textView3 != null) {
                        textView3.setText(strLIZLLL);
                    }
                } else {
                    SpannableString spannableStringLIZLLL = C1345890l1E.LIZLLL(getView().getContext(), 0, aweme.getNicknamePosition(), user.getNickname());
                    TextView textView4 = this.k;
                    if (textView4 != null) {
                        textView4.setText(spannableStringLIZLLL);
                    }
                    List<TextExtraStruct> list3 = user.textExtra;
                    if (list3 != null) {
                        int size = list3.size();
                        for (int i = 0; i < size; i++) {
                            TextExtraStruct textExtraStruct = list3.get(i);
                            int start = textExtraStruct.getStart();
                            int end = textExtraStruct.getEnd();
                            String searchText = textExtraStruct.getSearchText();
                            TextView textView5 = this.k;
                            if (textView5 != null) {
                                text = textView5.getText();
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
                                    TextView textView6 = this.k;
                                    if (textView6 != null) {
                                        text2 = textView6.getText();
                                    } else {
                                        text2 = null;
                                    }
                                    spannableStringBuilder.append(text2);
                                    spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getView().getContext().getResources(), R.color.__res_0x7f060976)), start, end, 33);
                                    TextView textView7 = this.k;
                                    if (textView7 != null) {
                                        textView7.setText(spannableStringBuilder);
                                    }
                                }
                            }
                        }
                    }
                }
                C0Z1W.LIZ().initStarBillBoardRank(this.k, user.getStarBillboardRank(), 4, model.getEventType(), new InterfaceC876020YIb() { // from class: X.0XkX
                    @Override // X.InterfaceC876020YIb
                    public final boolean onClick() {
                        DcmInfo dcmInfo;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Aweme aweme2 = aweme;
                        EventTrackingUtils.mergeBtmReportParams(linkedHashMap, SearchBtmProvider.INSTANCE.getCardExposedCommentAvatarBtm(aweme2), this.getView());
                        User user2 = null;
                        if (aweme2 != null) {
                            dcmInfo = aweme2.getDcmInfo();
                        } else {
                            dcmInfo = null;
                        }
                        EventTrackingUtils.mergeSearchParamsFromDcm(linkedHashMap, dcmInfo, Boolean.TRUE);
                        MixItemInteractListener mixItemInteractListenerLJIJJLI = model.a.LJIJJLI();
                        if (mixItemInteractListenerLJIJJLI != null) {
                            Aweme aweme3 = aweme;
                            Comment comment4 = this.o;
                            if (comment4 != null) {
                                user2 = comment4.getUser();
                            }
                            mixItemInteractListenerLJIJJLI.LJJIJIIJI(aweme3, user2, this.o, linkedHashMap);
                            return false;
                        }
                        return false;
                    }
                });
            }
        }
        TextView textView8 = this.k;
        if (textView8 != null) {
            final CharSequence text3 = textView8.getText();
            Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
            ViewCompat.setAccessibilityDelegate(textView8, new AccessibilityDelegateCompat() { // from class: X.093X
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setTooltipText(host.getResources().getString(R.string.__res_0x7f1130e1));
                    host.setContentDescription(text3);
                }
            });
        }
        TextView textView9 = this.k;
        if (textView9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView9, new ACListenerS34S0200000_21(model, this, 6));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, X.InterfaceC862420Xld
    public final void LLLFZ(View view, SearchCardParams searchCardParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        c0(view);
    }
}
