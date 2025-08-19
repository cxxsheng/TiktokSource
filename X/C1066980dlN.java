package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.ImageCommentStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0dlN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066980dlN {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Aweme aweme) {
        ImageCommentStruct imageComemntStruct;
        String str;
        ImageCommentStruct imageComemntStruct2;
        String str2;
        if (aweme == null || (imageComemntStruct = aweme.getImageComemntStruct()) == null || (str = imageComemntStruct.commentHighlightText) == null || !StringExtKt.isNotNullOrEmpty(str) || (imageComemntStruct2 = aweme.getImageComemntStruct()) == null || (str2 = imageComemntStruct2.commentHighlightText) == null) {
            return "@(?:(?!的作品)[^@\\r\\n])+的作品";
        }
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            r5 = 0
            r3 = 1
            r4 = 0
            if (r6 == 0) goto L5d
            com.ss.ugc.aweme.ImageCommentStruct r0 = r6.getImageComemntStruct()
            if (r0 == 0) goto L5d
            java.lang.String r0 = r0.commentId
            if (r0 == 0) goto L5d
            com.ss.ugc.aweme.ImageCommentStruct r0 = r6.getImageComemntStruct()
            if (r0 == 0) goto L5d
            int r1 = r0.imageCommentVersion
            r0 = 3
            if (r1 != r0) goto L5d
            com.ss.ugc.aweme.ImageCommentStruct r0 = r6.getImageComemntStruct()
            if (r0 == 0) goto L3b
            java.lang.String r1 = r0.commentHighlightText
            if (r1 == 0) goto L3c
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r1)
            if (r0 != r3) goto L3c
            r0 = 1
        L2b:
            r2 = 2
            if (r0 == 0) goto L3e
            java.lang.String r0 = r6.getDesc()
            if (r0 == 0) goto L5d
            boolean r0 = kotlin.text.StringsKt.contains$default(r0, r1, r4, r2, r5)
            if (r0 != r3) goto L5d
            return r3
        L3b:
            r1 = r5
        L3c:
            r0 = 0
            goto L2b
        L3e:
            if (r6 == 0) goto L5d
            java.lang.String r1 = r6.getDesc()
            if (r1 == 0) goto L5d
            java.lang.String r0 = "的作品"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r4, r2, r5)
            if (r0 != r3) goto L5d
            java.lang.String r1 = r6.getDesc()
            if (r1 == 0) goto L5d
            java.lang.String r0 = "@"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r4, r2, r5)
            if (r0 != r3) goto L5d
            return r3
        L5d:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1066980dlN.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public static SpannableString LIZIZ(final Aweme aweme, SpannableStringBuilder spannableStringBuilder, final Context context, final int i, String targetString, final String str) {
        Drawable drawable;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(targetString, "targetString");
        ImageCommentStruct imageComemntStruct = null;
        if (spannableStringBuilder == null) {
            return null;
        }
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableStringBuilder, targetString, 0, false, 6, (Object) null);
        int length = targetString.length() + iIndexOf$default;
        if (iIndexOf$default >= 0 && length >= iIndexOf$default && length <= spannableStringBuilder.length()) {
            if (iIndexOf$default <= spannableStringBuilder.length() && (drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f082d0e)) != null) {
                drawable.setBounds(0, 0, UnitUtils.dp2px(12.0d), UnitUtils.dp2px(12.0d));
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate = drawable.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
                spannableStringBuilder.setSpan(new C2219308g0(drawableMutate), iIndexOf$default, iIndexOf$default + 1, 33);
            }
            if (aweme != null) {
                imageComemntStruct = aweme.getImageComemntStruct();
            }
            final ImageCommentStruct imageCommentStruct = imageComemntStruct;
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0dlO
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
                    ds.setUnderlineText(false);
                }

                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    String aid;
                    String str2;
                    String str3;
                    SmartRoute smartRouteBuildRoute;
                    String str4;
                    String str5;
                    ImageCommentStruct imageComemntStruct2;
                    ImageCommentStruct imageComemntStruct3;
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    String str6 = str;
                    Aweme aweme2 = aweme;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    if (str6 == null) {
                        str6 = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_from", str6);
                    if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                        aid = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("group_id", aid);
                    if (aweme2 == null || (imageComemntStruct3 = aweme2.getImageComemntStruct()) == null || (str2 = imageComemntStruct3.commentId) == null) {
                        str2 = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("comment_id", str2);
                    if (aweme2 != null && (imageComemntStruct2 = aweme2.getImageComemntStruct()) != null && imageComemntStruct2.commentType == 0) {
                        str3 = ProfileManager.VERSION;
                    } else {
                        str3 = "0";
                    }
                    eventMapBuilderNewBuilder.appendParam("incl_picture", str3);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_item_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.helper.CommentPublishHelper", "com.ss.android.ugc.aweme.feed.quick.helper.CommentPublishHelper", "mobCmtItemClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
                    ImageCommentStruct imageCommentStruct2 = imageCommentStruct;
                    String str7 = null;
                    if (imageCommentStruct2 != null && (str5 = imageCommentStruct2.commentHighlightSchema) != null && StringExtKt.isNotNullOrEmpty(str5)) {
                        smartRouteBuildRoute = SmartRouter.buildRoute(context, str5);
                    } else {
                        smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://aweme/detail/");
                        ImageCommentStruct imageCommentStruct3 = imageCommentStruct;
                        if (imageCommentStruct3 != null) {
                            str4 = imageCommentStruct3.itemId;
                        } else {
                            str4 = null;
                        }
                        smartRouteBuildRoute.withParam("id", str4);
                        smartRouteBuildRoute.withParam("refer", "");
                        ImageCommentStruct imageCommentStruct4 = imageCommentStruct;
                        if (imageCommentStruct4 != null) {
                            str7 = imageCommentStruct4.commentId;
                        }
                        smartRouteBuildRoute.withParam("cid", str7);
                        smartRouteBuildRoute.withParam("comment_list_tab", 1);
                        smartRouteBuildRoute.withParam("enter_from", "is_comment_image_publish");
                    }
                    smartRouteBuildRoute.open();
                }
            }, iIndexOf$default, length, 33);
            spannableStringBuilder.setSpan(new StyleSpan(1), iIndexOf$default, length, 33);
            return new SpannableString(spannableStringBuilder);
        }
        return new SpannableString(spannableStringBuilder);
    }
}
