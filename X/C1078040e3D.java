package X;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.socialnotice.impl.SocialNoticeServiceImpl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0e3D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1078040e3D {
    public final InterfaceC1078110e3K LIZ = SocialNoticeServiceImpl.LJJIJLIJ().LJJIJIIJI();

    public static void LIZJ(DmtTextView dmtTextView) {
        ViewGroup.LayoutParams layoutParams;
        if (dmtTextView != null) {
            layoutParams = dmtTextView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(dmtTextView.getContext(), 0.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, marginLayoutParams);
    }

    public final String LJ(C1078070e3G noticeNewStyleParams) {
        int iLJFF;
        DmtTextView dmtTextView;
        float f;
        boolean z;
        boolean z2;
        int size;
        float textSize;
        Bundle arguments;
        float fAbs;
        String string;
        int i;
        ViewGroup.LayoutParams layoutParams;
        float fMeasureText;
        List<CommentImageStruct> imageList;
        Intrinsics.checkNotNullParameter(noticeNewStyleParams, "noticeNewStyleParams");
        RecyclerView.ViewHolder viewHolder = noticeNewStyleParams.LIZ;
        String strSubstring = noticeNewStyleParams.LIZIZ;
        String strRelease = noticeNewStyleParams.LIZJ;
        TextView textView = noticeNewStyleParams.LIZLLL;
        Comment comment = noticeNewStyleParams.LJ;
        boolean z3 = noticeNewStyleParams.LJFF;
        Boolean bool = noticeNewStyleParams.LJI;
        int i2 = noticeNewStyleParams.LJII;
        String string2 = "";
        if (textView == null) {
            return "";
        }
        View itemView = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        if (viewHolder instanceof C1078060e3F) {
            itemView = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            C1078060e3F c1078060e3F = (C1078060e3F) viewHolder;
            if (!C205139158s.LIZIZ.LIZIZ().LIZJ()) {
                iLJFF = c1078060e3F.f;
            } else {
                iLJFF = C19452010wl.LIZIZ.LIZIZ().LJFF(c1078060e3F.f, LargeFontRule.MAX_130);
            }
            f = c1078060e3F.g;
            dmtTextView = c1078060e3F.d;
        } else if (viewHolder instanceof ViewOnLongClickListenerC1078020e3B) {
            ViewOnLongClickListenerC1078020e3B viewOnLongClickListenerC1078020e3B = (ViewOnLongClickListenerC1078020e3B) viewHolder;
            if (!C205139158s.LIZIZ.LIZIZ().LIZJ()) {
                iLJFF = viewOnLongClickListenerC1078020e3B.f;
            } else {
                iLJFF = C19452010wl.LIZIZ.LIZIZ().LJFF(viewOnLongClickListenerC1078020e3B.f, LargeFontRule.MAX_130);
            }
            f = viewOnLongClickListenerC1078020e3B.g;
            dmtTextView = viewOnLongClickListenerC1078020e3B.d;
        } else if (viewHolder instanceof C1078050e3E) {
            C1078050e3E c1078050e3E = (C1078050e3E) viewHolder;
            if (!C205139158s.LIZIZ.LIZIZ().LIZJ()) {
                iLJFF = c1078050e3E.f;
            } else {
                iLJFF = C19452010wl.LIZIZ.LIZIZ().LJFF(c1078050e3E.f, LargeFontRule.MAX_130);
            }
            f = c1078050e3E.g;
            dmtTextView = c1078050e3E.d;
        } else {
            iLJFF = 12;
            dmtTextView = null;
            f = 0.0f;
        }
        if (comment != null && comment.getEmoji() != null) {
            z = true;
        } else {
            z = false;
        }
        if (comment != null && (imageList = comment.getImageList()) != null && !imageList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean z4 = !z2;
        boolean zLJJJJIZL = C1044620dBJ.LJJJJIZL(comment);
        boolean zLJJI = C1044620dBJ.LJJI(comment);
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(UIUtils.sp2px(itemView.getContext(), iLJFF));
        float fMeasureText2 = textPaint.measureText(strRelease);
        if ((z || z4 || zLJJJJIZL || zLJJI) && !z3 && (!(viewHolder instanceof ViewOnLongClickListenerC1078020e3B) || (arguments = ((ViewOnLongClickListenerC1078020e3B) viewHolder).a.getArguments()) == null || arguments.getInt("comment_notice_type") != 30)) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (z) {
                string2 = itemView.getResources().getString(R.string.__res_0x7f110b3b);
                Intrinsics.checkNotNull(string2);
            } else if (comment != null && C1044620dBJ.LJJIZ(comment)) {
                List<CommentImageStruct> imageList2 = comment.getImageList();
                if (imageList2 != null) {
                    size = imageList2.size();
                } else {
                    size = 0;
                }
                string2 = itemView.getResources().getString(R.string.__res_0x7f110b59, Integer.valueOf(size));
                Intrinsics.checkNotNull(string2);
            } else if (z4) {
                string2 = itemView.getResources().getString(R.string.__res_0x7f110b58);
                Intrinsics.checkNotNull(string2);
            } else if (zLJJJJIZL) {
                string2 = itemView.getResources().getString(R.string.__res_0x7f110bc4);
                Intrinsics.checkNotNull(string2);
            } else if (zLJJI) {
                string2 = itemView.getResources().getString(R.string.__res_0x7f110af7);
                Intrinsics.checkNotNull(string2);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string2);
            sb.append(strRelease);
            strRelease = StringBuilderCache.release(sb);
            TextPaint paint = textView.getPaint();
            if (paint != null) {
                textSize = paint.getTextSize();
            } else {
                textSize = 1.0f;
            }
            fMeasureText2 += textSize * string2.length();
        }
        if (z3) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(' ');
            sb2.append(itemView.getResources().getString(R.string.__res_0x7f1163ae));
            sb2.append(' ');
            String strRelease2 = StringBuilderCache.release(sb2);
            TextPaint paint2 = textView.getPaint();
            if (paint2 != null) {
                fMeasureText = paint2.measureText(strRelease2);
            } else {
                fMeasureText = 0.0f;
            }
            fAbs = Math.abs(fMeasureText - textPaint.measureText(strRelease2)) + 0.0f;
        } else {
            fAbs = 0.0f;
        }
        if (strSubstring.length() > 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strSubstring);
            sb3.append(' ');
            strSubstring = StringBuilderCache.release(sb3);
        }
        String strLJ = this.LIZ.LJ(strSubstring, textView, fAbs + f, fMeasureText2);
        if (strLJ.length() >= strSubstring.length()) {
            String strSubstring2 = strLJ.substring(0, strSubstring.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            if (Intrinsics.areEqual(strSubstring2, strSubstring)) {
                if (dmtTextView != null) {
                    layoutParams = dmtTextView.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(itemView.getContext(), 10.0f));
                if (dmtTextView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, marginLayoutParams);
                }
            }
        }
        String strLIZLLL = this.LIZ.LIZLLL(strSubstring, textView, f, fMeasureText2);
        if (viewHolder instanceof ViewOnLongClickListenerC1078020e3B) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                ImageView imageView = ((ViewOnLongClickListenerC1078020e3B) viewHolder).o;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
            } else {
                ImageView imageView2 = ((ViewOnLongClickListenerC1078020e3B) viewHolder).o;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
            }
        }
        C1078090e3I c1078090e3I = new C1078090e3I(textView, strLIZLLL, strRelease, z3, iLJFF, i2, itemView);
        TextView textView2 = c1078090e3I.LIZ;
        String str = c1078090e3I.LIZIZ;
        String str2 = c1078090e3I.LIZJ;
        boolean z5 = c1078090e3I.LIZLLL;
        int i3 = c1078090e3I.LJ;
        int i4 = c1078090e3I.LJFF;
        View view = c1078090e3I.LJI;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(str);
        sb4.append(str2);
        String strRelease3 = StringBuilderCache.release(sb4);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strRelease3);
        spannableStringBuilder.setSpan(new C04BH(textView2.getContext(), i3, i4), strRelease3.length() - str2.length(), strRelease3.length(), 17);
        if (z5) {
            strRelease3.toString();
            String string3 = view.getResources().getString(R.string.__res_0x7f1163ae);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            if (StringsKt__StringsKt.indexOf$default((CharSequence) strRelease3, string3, 0, false, 6, (Object) null) != -1) {
                string = view.getResources().getString(R.string.__res_0x7f1163ae);
                Intrinsics.checkNotNull(string);
            } else {
                string = view.getResources().getString(R.string.__res_0x7f1163f6);
                Intrinsics.checkNotNull(string);
            }
            strRelease3.toString();
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strRelease3, string, 0, false, 6, (Object) null);
            if (iIndexOf$default != -1 && iIndexOf$default - 1 >= 0) {
                int length = string.length() + iIndexOf$default + 1;
                strRelease3.toString();
                if (length <= strRelease3.length()) {
                    spannableStringBuilder.setSpan(new C04BH(textView2.getContext(), i3, Boolean.TRUE), i, iIndexOf$default + string.length() + 1, 17);
                }
            }
        }
        textView2.setText(spannableStringBuilder);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(strLIZLLL);
        sb5.append(strRelease);
        return StringBuilderCache.release(sb5);
    }

    public static void LIZIZ(DmtTextView dmtTextView, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
                dmtTextView.setText(str);
                return;
            }
            return;
        }
        if (dmtTextView == null) {
            return;
        }
        dmtTextView.setVisibility(8);
    }

    public static void LIZ(Aweme aweme, RemoteImageView remoteImageView) {
        Video video;
        List<ImageInfo> imageInfos;
        ImageInfo imageInfo;
        int i;
        GenericDraweeHierarchy hierarchy;
        RoundingParams roundingParams;
        AwemeStatus status;
        int i2 = R.drawable.__res_0x7f080970;
        if (aweme != null) {
            boolean z = false;
            if (aweme.getStatus() != null && (status = aweme.getStatus()) != null && status.isDelete()) {
                if (!TiktokSkinHelper.isNightMode()) {
                    i2 = R.drawable.__res_0x7f08097a;
                }
                FrescoHelper.bindDrawableResource(remoteImageView, i2);
                z = true;
            } else {
                UrlModel originCover = null;
                if (aweme.getAwemeType() == 2) {
                    if (!CollectionUtils.isEmpty(aweme.getImageInfos()) && (imageInfos = aweme.getImageInfos()) != null && imageInfos.get(0) != null) {
                        List<ImageInfo> imageInfos2 = aweme.getImageInfos();
                        if (imageInfos2 != null && (imageInfo = imageInfos2.get(0)) != null) {
                            originCover = imageInfo.getLabelThumb();
                        }
                        FrescoHelper.LJIIJJI(originCover, remoteImageView);
                    }
                } else {
                    if (remoteImageView == null) {
                        return;
                    }
                    if (aweme.getVideo() != null && (video = aweme.getVideo()) != null && video.getOriginCover() != null) {
                        Video video2 = aweme.getVideo();
                        if (video2 != null) {
                            originCover = video2.getOriginCover();
                        }
                        FrescoHelper.LJIIJJI(originCover, remoteImageView);
                    }
                    i = R.color.__res_0x7f0600f2;
                    hierarchy = remoteImageView.getHierarchy();
                    if (hierarchy == null && (roundingParams = hierarchy.getRoundingParams()) != null) {
                        roundingParams.setBorder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(remoteImageView.getContext(), i), UIUtils.dip2Px(remoteImageView.getContext(), 0.5f));
                        return;
                    }
                    return;
                }
            }
            if (remoteImageView != null) {
                if (z) {
                    i = R.color.transparent;
                } else {
                    i = R.color.__res_0x7f0600f2;
                }
                hierarchy = remoteImageView.getHierarchy();
                if (hierarchy == null) {
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        if (!TiktokSkinHelper.isNightMode()) {
            i2 = R.drawable.__res_0x7f08097a;
        }
        FrescoHelper.bindDrawableResource(remoteImageView, i2);
    }

    public static void LIZLLL(Context context, Comment comment) {
        AwemeStatus status;
        Intrinsics.checkNotNullParameter(context, "context");
        C1078120e3L.LIZ(comment, "click");
        if (comment == null) {
            return;
        }
        Aweme noticeCoverAweme = comment.getNoticeCoverAweme();
        if (noticeCoverAweme == null) {
            DuxToast.showText(context, R.string.__res_0x7f1163e6);
            return;
        }
        if (noticeCoverAweme.getStatus() != null && (status = noticeCoverAweme.getStatus()) != null && status.isDelete()) {
            DuxToast.showText(context, R.string.__res_0x7f1163f6);
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://aweme/detail/");
        smartRouteBuildRoute.withParam("id", noticeCoverAweme.getAid());
        smartRouteBuildRoute.withParam("refer", "message");
        smartRouteBuildRoute.withParam("cid", comment.getCid());
        smartRouteBuildRoute.open();
        if (IMExtensionsKt.isNonNullOrEmpty(comment.getCid()) && !C1044620dBJ.LJJIIZ(noticeCoverAweme)) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(noticeCoverAweme.getAid(), "message", 0, CommentListScene.UNKNOWN);
            videoCommentPageParam.setInsertCids(comment.getCid(), false, false);
            commentServiceLLLL.LLIILZL(null, noticeCoverAweme, videoCommentPageParam);
        }
    }

    public static void LJI(User user, String str, Aweme aweme, Context context) {
        if (aweme == null) {
            return;
        }
        LJFF(context, user, str, aweme.getAid());
    }

    public static void LJFF(Context context, User user, String str, String str2) {
        if (user == null) {
            return;
        }
        String uid = user.getUid();
        String str3 = "";
        if (uid == null) {
            uid = "";
        }
        String secUid = user.getSecUid();
        if (secUid != null) {
            str3 = secUid;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("enter_from", "message");
        eventMapBuilderNewBuilder.appendParam("relation_tag", user.getFollowStatus());
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("account_type", UGCMonitor.EVENT_COMMENT);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.notice.merge.CommentMergeHolderHelper", "com.ss.android.ugc.aweme.notice.merge.CommentMergeHolderHelper", "toProfile", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V", "0");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://user/profile/");
        smartRouteBuildRoute.withParam("enter_from", "message");
        smartRouteBuildRoute.withParam("uid", uid);
        smartRouteBuildRoute.withParam("sec_user_id", str3);
        smartRouteBuildRoute.withParam("profile_enterprise_type", user.getCommerceUserLevel());
        smartRouteBuildRoute.open();
    }
}
