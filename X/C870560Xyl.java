package X;

import android.app.Activity;
import android.content.Context;
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.j;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.metrics.EnterTagDetailEvent;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.views.MentionTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xyl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C870560Xyl {
    public static final SpannableString LIZ(Context context, Aweme mAweme, String desc) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mAweme, "mAweme");
        Intrinsics.checkNotNullParameter(desc, "desc");
        SpannableString spannableStringLIZLLL = C1345890l1E.LIZLLL(context, 0, mAweme.getPosition(), desc);
        Intrinsics.checkNotNullExpressionValue(spannableStringLIZLLL, "getSearchMatchSpan(...)");
        return spannableStringLIZLLL;
    }

    public static final void LIZIZ(int i, int i2, Aweme aweme, MentionTextView mentionTextView, String str, String str2) {
        Intrinsics.checkNotNullParameter(mentionTextView, "<this>");
        LIZJ(mentionTextView, aweme, str, str2, i, i2, UIUtils.getScreenWidth(mentionTextView.getContext()) * 0.5f, UIUtils.dip2Px(mentionTextView.getContext(), 28.0f), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZJ(final MentionTextView mentionTextView, final Aweme aweme, final String str, final String str2, final int i, final int i2, float f, float f2, int i3) {
        int i4;
        Intrinsics.checkNotNullParameter(mentionTextView, "<this>");
        if (aweme == null) {
            return;
        }
        if (!aweme.isHashTag()) {
            aweme.convertChallengeToHashTag();
        }
        mentionTextView.setMaxSize(55);
        String desc = aweme.getDesc();
        if (desc == null) {
            desc = "";
        }
        if (TextUtils.isEmpty(desc) && aweme.isLive() && AwemeUtilsKt.LIZ(aweme) != null) {
            Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
            Intrinsics.checkNotNull(roomLIZ);
            desc = roomLIZ.getTitle();
            if (desc == null) {
                desc = "";
            }
        }
        int i5 = 0;
        if (!TextUtils.isEmpty(desc)) {
            Context context = mentionTextView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SpannableString spannableStringLIZ = LIZ(context, aweme, desc);
            int i6 = (int) (f - f2);
            TextPaint paint = mentionTextView.getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
            DynamicLayout dynamicLayout = new DynamicLayout(spannableStringLIZ.toString(), paint, i6, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            if (dynamicLayout.getLineCount() > i3) {
                float fMeasureText = paint.measureText("...");
                int lineStart = dynamicLayout.getLineStart(i3 - 1);
                int lineStart2 = dynamicLayout.getLineStart(i3) - 1;
                float fMeasureText2 = paint.measureText(spannableStringLIZ, lineStart, lineStart2);
                float f3 = (int) (i6 - fMeasureText);
                if (fMeasureText2 > f3) {
                    float f4 = fMeasureText2 - f3;
                    i4 = 1;
                    while (paint.measureText(spannableStringLIZ, lineStart2 - i4, lineStart2) <= f4 && (i4 = i4 + 1) < 15) {
                    }
                } else {
                    i4 = 0;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append(spannableStringLIZ.subSequence(0, lineStart2 - ((i4 + i4) - C0XWO.LIZ(spannableStringLIZ.subSequence(lineStart2 - i4, lineStart2).toString()))));
                spannableStringBuilder.append((CharSequence) "...");
                spannableStringLIZ = spannableStringBuilder;
            }
            mentionTextView.setText(spannableStringLIZ);
            mentionTextView.setVisibility(0);
            mentionTextView.setOnSpanClickListener(new InterfaceC1220540hl3() { // from class: X.0dvW
                @Override // X.InterfaceC1220540hl3
                public final void onClick(View view, TextExtraStruct textExtraStruct) {
                    String str3;
                    MentionTextView mentionTextView2 = mentionTextView;
                    Aweme aweme2 = aweme;
                    String str4 = str;
                    if (str4 == null) {
                        str4 = "";
                    }
                    if (view != null && mentionTextView2 != null && textExtraStruct != null) {
                        if (textExtraStruct.getType() == 1) {
                            CommerceChallengeServiceImpl.LJJ().LJIJI(textExtraStruct);
                            if (C1215520hcx.LIZ(null, textExtraStruct)) {
                                str3 = "aweme://topic/detail";
                            } else {
                                str3 = "aweme://challenge/detail/";
                            }
                            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(mentionTextView2.getContext(), str3);
                            smartRouteBuildRoute.withParam("id", textExtraStruct.getHashTagName());
                            smartRouteBuildRoute.withParam("aweme_id", aweme2.getAid());
                            smartRouteBuildRoute.withParam("extra_challenge_from", str4);
                            smartRouteBuildRoute.withParam("com.ss.android.ugc.aweme.intent.extra.EXTRA_CHALLENGE_TYPE", 0);
                            smartRouteBuildRoute.withParam("extra_challenge_is_hashtag", true);
                            smartRouteBuildRoute.open();
                        } else {
                            C2249061Cth.LIZLLL();
                            C2249061Cth c2249061Cth = C2249061Cth.LJFF;
                            Context context2 = mentionTextView2.getContext();
                            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("aweme://user/profile/");
                            sb.append(textExtraStruct.getUserId());
                            C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
                            c1b0h.LIZIZ("sec_user_id", textExtraStruct.getSecUid());
                            c1b0h.LIZIZ("profile_from", "video_at");
                            c1b0h.LIZIZ("video_id", aweme2.getAid());
                            c1b0h.LIZ(aweme2.getEnterpriseType(), "profile_enterprise_type");
                            c2249061Cth.LJI((Activity) context2, c1b0h.LIZJ());
                        }
                        if (textExtraStruct.getType() == 1) {
                            MentionTextView mentionTextView3 = mentionTextView;
                            int i7 = i;
                            String str5 = str2;
                            int i8 = i2;
                            String cid = textExtraStruct.getCid();
                            Aweme aweme3 = aweme;
                            String aid = aweme3.getAid();
                            String aid2 = aweme.getAid();
                            String hashTagName = textExtraStruct.getHashTagName();
                            C1176270gbe.LIZ(i7, cid, mentionTextView3);
                            EnterTagDetailEvent enterTagDetailEvent = new EnterTagDetailEvent();
                            enterTagDetailEvent.LJJJJJ();
                            enterTagDetailEvent.LJJL = cid;
                            enterTagDetailEvent.LIZJ = C0YSV.LIZ(i8);
                            enterTagDetailEvent.LJJJJJL();
                            enterTagDetailEvent.LJJJJLL(aweme3);
                            enterTagDetailEvent.LJJJJZ = str5;
                            Intrinsics.checkNotNull(enterTagDetailEvent, "null cannot be cast to non-null type E of com.ss.android.ugc.aweme.metrics.AbsDetailEnterEvent");
                            enterTagDetailEvent.LJJIL = aweme3.getRequestId();
                            C0Y5X.LIZ.getClass();
                            enterTagDetailEvent.LJJLIIIJLLLLLLLZ = C0YEU.LIZ(i8);
                            enterTagDetailEvent.LJJLL = hashTagName;
                            enterTagDetailEvent.LJJLJLI = C0YSV.LIZ(i8);
                            enterTagDetailEvent.appendExtraParams(C0YR2.LJ(aweme3, "enter_tag_detail", C0YSV.LIZ(i8), C1184410gom.LIZ(mentionTextView3)));
                            C0YSV.LJ(i7, str5, aweme3.getRequestId(), enterTagDetailEvent, i8, "click_search_result_video", aid, aid2);
                            C0YSV.LJIILJJIL(i8, cid, str5);
                            return;
                        }
                        MentionTextView mentionTextView4 = mentionTextView;
                        int i9 = i;
                        String str6 = str2;
                        int i10 = i2;
                        String userId = textExtraStruct.getUserId();
                        Aweme aweme4 = aweme;
                        C0YSV.LJIIJJI(mentionTextView4, i9, str6, i10, userId, aweme4, aweme4.getAid(), aweme.getAid());
                    }
                }
            });
            mentionTextView.LJJIFFI(j.LIZ(aweme), new C861070XjS(true));
            mentionTextView.setMovementMethod(LinkMovementMethod.getInstance());
            mentionTextView.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(mentionTextView.getResources(), R.color.SDQuaternary));
            return;
        }
        mentionTextView.setText("");
        if (!C1699130uCy.LJJIII(aweme)) {
            i5 = 8;
        }
        mentionTextView.setVisibility(i5);
    }
}
