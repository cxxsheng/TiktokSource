package X;

import android.content.Context;
import android.graphics.Paint;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.comment.depend.AdCommentDependImpl;
import com.ss.android.ugc.aweme.ad.comment.depend.IAdCommentDepend;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentMergeNegativeImageSpanSettings;
import com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentTranslateParam;
import com.ss.android.ugc.aweme.comment.model.CommentViewHolderParam;
import com.ss.android.ugc.aweme.comment.model.TranslateStatus;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentMerge;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeControl;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex;

/* renamed from: X.0d7J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042140d7J {
    public static final double LIZ = C1038500d1R.LIZIZ(13.0f);
    public static final /* synthetic */ int LIZIZ = 0;

    public static final TranslateStatus LJIILLIIL(CommentItemViewState commentItemViewState) {
        CommentTranslateParam commentTranslateParamLIZIZ;
        if (commentItemViewState != null && (commentTranslateParamLIZIZ = commentItemViewState.LIZIZ()) != null) {
            return commentTranslateParamLIZIZ.LJFF();
        }
        return null;
    }

    public static final void LJIJI(Comment comment) {
        AbstractC1049810dJg abstractC1049810dJgLIZLLL = C1047160dFP.LIZLLL(comment);
        if (abstractC1049810dJgLIZLLL instanceof C1047490dFw) {
            abstractC1049810dJgLIZLLL.getClass();
        }
    }

    public static final String LIZLLL(User user) {
        if (user != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("评论@");
            sb.append(UserNameUtils.LIZIZ(user, ""));
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public static final String LJ(Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "<this>");
        if (StringUtilsKt.isNonNullOrEmpty(comment.getCid())) {
            String cid = comment.getCid();
            if (cid == null) {
                return "";
            }
            return cid;
        }
        return comment.getFakeId();
    }

    public static final String LJIIL(Comment comment) {
        String replyId;
        if (comment != null) {
            if (Intrinsics.areEqual(comment.getReplyId(), "0")) {
                replyId = comment.getCid();
                if (replyId == null) {
                }
            } else {
                replyId = comment.getReplyId();
                if (replyId == null) {
                    return "";
                }
            }
            return replyId;
        }
        return "";
    }

    public static final boolean LJIJ(Comment comment) {
        if (comment == null) {
            return false;
        }
        if (comment.getCommentType() != 1 && comment.getCommentType() != 224 && comment.getCommentType() != 304) {
            return false;
        }
        return true;
    }

    public static final String LJJ(String str) {
        if (str == null) {
            return "";
        }
        if (new Regex("^(\\[[^\\[\\]\\s]+])+$").matches(str)) {
            return "emoji";
        }
        return "notemoji";
    }

    public static final boolean LIZ(CommentRoot<?> commentRoot) {
        Aweme awemeLIZIZ;
        AwemeControl awemeControl;
        if ((C1052020dNF.LJIILJJIL(commentRoot) && ((awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) == null || (awemeControl = awemeLIZIZ.getAwemeControl()) == null || awemeControl.canComment())) || !C1052020dNF.LJIILJJIL(commentRoot)) {
            return true;
        }
        return false;
    }

    public static final String LJIILIIL(Comment comment) {
        String cid;
        if (comment != null && !LJIJ(comment)) {
            if (LJIJJLI(comment)) {
                if (Intrinsics.areEqual(comment.getReplyToReplyId(), "0")) {
                    cid = comment.getReplyId();
                    if (cid == null) {
                    }
                } else {
                    cid = comment.getReplyToReplyId();
                    if (cid == null) {
                        return "";
                    }
                }
            } else {
                cid = comment.getCid();
                if (cid == null) {
                    return "";
                }
            }
            return cid;
        }
        return "";
    }

    public static final boolean LJIJJLI(Comment comment) {
        if (comment == null) {
            return false;
        }
        if (comment.getCommentType() != 2 && comment.getCommentType() != 225 && comment.getCommentType() != 305 && comment.getCommentType() != 306) {
            return false;
        }
        return true;
    }

    public static final void LIZJ(List<TextExtraStruct> list) {
        int iLJFF = FeedDescExternalKt.LJFF(C901003Xh.LIZ(LargeFontModeService.LIZ().getSpecialFontScale(UGCMonitor.EVENT_COMMENT) * 13.0f));
        ArrayList arrayList = new ArrayList();
        for (TextExtraStruct textExtraStruct : list) {
            TextExtraStruct textExtraStruct2 = textExtraStruct;
            if (textExtraStruct2.getType() == 9 || textExtraStruct2.getType() == 10) {
                arrayList.add(textExtraStruct);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((TextExtraStruct) it.next()).setCustomSpanSize(iLJFF);
        }
    }

    public static final String LJFF(Comment comment) {
        int size;
        if (comment == null) {
            return null;
        }
        if (comment.getEmoji() != null) {
            return C1044620dBJ.LJJJJZ(R.string.__res_0x7f112ad3);
        }
        if (C1044620dBJ.LJJJJ(comment)) {
            if (C1044620dBJ.LJJIZ(comment)) {
                List<CommentImageStruct> imageList = comment.getImageList();
                if (imageList != null) {
                    size = imageList.size();
                } else {
                    size = 0;
                }
                return AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f114dda, Integer.valueOf(size));
            }
            return C1044620dBJ.LJJJJZ(R.string.__res_0x7f114dab);
        }
        if (C1044620dBJ.LJJJJIZL(comment)) {
            return C1044620dBJ.LJJJJZ(R.string.__res_0x7f11b6e5);
        }
        if (!C1044620dBJ.LJJI(comment)) {
            return null;
        }
        return C1044620dBJ.LJJJJZ(R.string.__res_0x7f1109ca);
    }

    public static final boolean LJIJJ(Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "<this>");
        if (TextUtils.isEmpty(comment.getReplyToUserName())) {
            return false;
        }
        String replyToReplyId = comment.getReplyToReplyId();
        if ((TextUtils.isEmpty(replyToReplyId) || TextUtils.equals(replyToReplyId, "0")) && (!CommentFeatureSettingsForCommentMerge.LIZ() || !CommentListMergeManager.LJFF(comment) || !StringExtKt.isNotNullOrEmpty(comment.getReplyId()) || Intrinsics.areEqual(comment.getReplyId(), "0"))) {
            return false;
        }
        return true;
    }

    public static final String LJIILL(Comment comment) {
        String str;
        String str2;
        String strRelease;
        Intrinsics.checkNotNullParameter(comment, "<this>");
        Context context = AppMonitor.INSTANCE.getCurrentActivity();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        long createTime = comment.getCreateTime() * 1000;
        Intrinsics.checkNotNullParameter(context, "context");
        long timeInMillis = Calendar.getInstance().getTimeInMillis() - createTime;
        if (timeInMillis < 60000) {
            String string = context.getString(R.string.just_now);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (timeInMillis < 3600000) {
            String string2 = context.getString(R.string.minutes_ago, Long.valueOf(timeInMillis / 60000));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        if (createTime >= calendar.getTimeInMillis()) {
            String string3 = context.getString(R.string.hours_ago, Long.valueOf(timeInMillis / 3600000));
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        calendar.add(6, -1);
        long timeInMillis2 = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(createTime);
        if (createTime >= timeInMillis2) {
            SimpleDateFormat simpleDateFormat = C1042150d7K.LIZJ;
            synchronized (simpleDateFormat) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(context.getString(R.string.__res_0x7f11bbd3));
                sb.append(simpleDateFormat.format(calendar2.getTime()));
                strRelease = StringBuilderCache.release(sb);
            }
            return strRelease;
        }
        if (timeInMillis < 345600000) {
            String string4 = context.getString(R.string.__res_0x7f1122b9, Long.valueOf(timeInMillis / 86400000));
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return string4;
        }
        Calendar calendar3 = Calendar.getInstance();
        calendar3.set(6, 1);
        calendar3.set(11, 0);
        calendar3.set(12, 0);
        calendar3.set(13, 0);
        if (createTime >= calendar3.getTimeInMillis()) {
            SimpleDateFormat simpleDateFormat2 = C1042150d7K.LIZIZ;
            synchronized (simpleDateFormat2) {
                str2 = simpleDateFormat2.format(calendar2.getTime());
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            }
            return str2;
        }
        SimpleDateFormat simpleDateFormat3 = C1042150d7K.LIZ;
        synchronized (simpleDateFormat3) {
            str = simpleDateFormat3.format(calendar2.getTime());
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        return str;
    }

    public static final List<TextExtraStruct> LJIIIIZZ(Comment comment, CommentColorMode colorMode) {
        Intrinsics.checkNotNullParameter(comment, "<this>");
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        return LJIIIZ(comment, false, true, colorMode, false, null, true, LIZ);
    }

    public static final boolean LJIL(CommentItemViewState commentItemViewState, TranslateStatus translateStatus) {
        CommentTranslateParam commentTranslateParamLIZIZ;
        Intrinsics.checkNotNullParameter(translateStatus, "translateStatus");
        if (commentItemViewState != null && (commentTranslateParamLIZIZ = commentItemViewState.LIZIZ()) != null && commentTranslateParamLIZIZ.LJFF() == translateStatus) {
            return true;
        }
        return false;
    }

    public static final void LJJI(CommentItemViewState commentItemViewState, TranslateStatus translateStatus) {
        CommentTranslateParam commentTranslateParamLIZIZ;
        Intrinsics.checkNotNullParameter(translateStatus, "translateStatus");
        if (commentItemViewState != null && (commentTranslateParamLIZIZ = commentItemViewState.LIZIZ()) != null) {
            commentTranslateParamLIZIZ.LJIILL(translateStatus);
        }
    }

    public static final String LJIILJJIL(Comment comment, String displayText) {
        List<CommentImageStruct> imageList;
        List<CommentImageStruct> imageList2;
        Intrinsics.checkNotNullParameter(comment, "<this>");
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        if (((Boolean) CommentMergeNegativeImageSpanSettings.LIZ.getValue()).booleanValue() && (imageList2 = comment.getImageList()) != null && !imageList2.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(' ');
            sb.append(displayText);
            sb.append(' ');
            return StringBuilderCache.release(sb);
        }
        if (comment.getEmoji() == null && (((imageList = comment.getImageList()) == null || imageList.isEmpty()) && !C1044620dBJ.LJJJJIZL(comment) && !C1044620dBJ.LJJI(comment))) {
            return displayText;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(displayText);
        sb2.append(' ');
        return StringBuilderCache.release(sb2);
    }

    public static final String LJIIJJI(CommentItemViewState commentItemViewState, String foldText) {
        String strLIZLLL;
        String strLIZ;
        String strRelease;
        Intrinsics.checkNotNullParameter(commentItemViewState, "<this>");
        Intrinsics.checkNotNullParameter(foldText, "foldText");
        Boolean boolLJII = commentItemViewState.LIZIZ().LJII();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolLJII, bool) || commentItemViewState.LIZIZ().LJI() == null ? (strLIZLLL = commentItemViewState.LIZIZ().LIZLLL()) == null : (strLIZLLL = commentItemViewState.LIZIZ().LJI()) == null) {
            strLIZLLL = "";
        }
        StringBuilder sb = new StringBuilder(strLIZLLL);
        if (Intrinsics.areEqual(commentItemViewState.LIZIZ().LJII(), Boolean.FALSE)) {
            if (Intrinsics.areEqual(commentItemViewState.LIZIZ().LIZJ(), bool)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('\n');
                sb2.append(foldText);
                strRelease = StringBuilderCache.release(sb2);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(' ');
                sb3.append(foldText);
                strRelease = StringBuilderCache.release(sb3);
            }
            sb.append(strRelease);
        }
        IAdCommentDepend iAdCommentDependLJIIJJI = AdCommentDependImpl.LJIIJJI();
        if (iAdCommentDependLJIIJJI != null && (strLIZ = iAdCommentDependLJIIJJI.LIZ(commentItemViewState.getComment())) != null) {
            sb.append(strLIZ);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String LIZIZ(Comment comment, Paint paint, int i) {
        String strLIZIZ;
        float fMeasureText;
        List<Comment> replyComments;
        if (comment.getUser() != null && TextUtils.isEmpty(comment.getMUserNamePrefix())) {
            User user = comment.getUser();
            Intrinsics.checkNotNull(user);
            String strLIZIZ2 = UserNameUtils.LIZIZ(user, "");
            String str = "";
            Integer numValueOf = null;
            if (CollectionUtils.isEmpty(comment.getReplyComments()) || (replyComments = comment.getReplyComments()) == null || CollectionsKt___CollectionsKt.first((List) replyComments) == null) {
                strLIZIZ = "";
            } else {
                List<Comment> replyComments2 = comment.getReplyComments();
                Intrinsics.checkNotNull(replyComments2);
                User user2 = ((Comment) CollectionsKt___CollectionsKt.first((List) replyComments2)).getUser();
                if (user2 != null) {
                    strLIZIZ = UserNameUtils.LIZIZ(user2, "");
                } else {
                    strLIZIZ = null;
                }
            }
            if (TextUtils.isEmpty(strLIZIZ)) {
                String replyToUserName = comment.getReplyToUserName();
                if (replyToUserName != null) {
                    str = replyToUserName;
                }
                strLIZIZ = str;
            }
            if (paint != null && i > 0 && comment.getLabelType() >= 1 && !TextUtils.isEmpty(comment.getLabelText())) {
                if (TextUtils.isEmpty(strLIZIZ)) {
                    fMeasureText = paint.measureText("：");
                } else {
                    fMeasureText = 0.0f;
                }
                SpannableString spannableString = new SpannableString(comment.getLabelText());
                C2269508o6 c2269508o6 = new C2269508o6(comment.getLabelType());
                String labelText = comment.getLabelText();
                if (labelText != null) {
                    numValueOf = Integer.valueOf(labelText.length());
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c2269508o6, 0, C0G0D.LJI(numValueOf) - 1, 33);
                float lineWidth = new StaticLayout(spannableString, c2269508o6.LIZ(paint), 10000, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getLineWidth(0);
                float f = i;
                if (paint.measureText(strLIZIZ2) + lineWidth + fMeasureText > f) {
                    float fMeasureText2 = paint.measureText("...");
                    do {
                        strLIZIZ2 = strLIZIZ2.substring(0, strLIZIZ2.length() - 1);
                        Intrinsics.checkNotNullExpressionValue(strLIZIZ2, "substring(...)");
                    } while (paint.measureText(strLIZIZ2) + lineWidth + fMeasureText2 + fMeasureText > f);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLIZIZ2);
                    sb.append("...");
                    strLIZIZ2 = StringBuilderCache.release(sb);
                    User user3 = comment.getUser();
                    Intrinsics.checkNotNull(user3);
                    comment.setOffset(UserNameUtils.LIZIZ(user3, "").length() - strLIZIZ2.length());
                }
            }
            StringBuilder sb2 = new StringBuilder(strLIZIZ2);
            if (comment.getLabelType() >= 1) {
                sb2.append(comment.getLabelText());
            }
            if (!TextUtils.isEmpty(strLIZIZ)) {
                sb2.append(" ");
                sb2.append(AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f1175f1));
                sb2.append(" ");
                sb2.append(strLIZIZ);
            }
            sb2.append("：");
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            comment.setMUserNamePrefix(string);
        }
        return comment.getMUserNamePrefix();
    }

    public static final List LJIIZILJ(String str, String str2, Boolean bool, String str3, List list) {
        String strRelease;
        Integer numValueOf;
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            if (str3 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("... ");
                sb.append(str3);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "... 展开 ";
            }
            if (str2 != null) {
                numValueOf = Integer.valueOf(str2.length() - strRelease.length());
            } else {
                numValueOf = null;
            }
            int iLJI = C0G0D.LJI(numValueOf);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TextExtraStruct textExtraStruct = (TextExtraStruct) it.next();
                if (textExtraStruct.getStart() < iLJI) {
                    if (textExtraStruct.extraParams == null) {
                        textExtraStruct.extraParams = new HashMap<>();
                    }
                    HashMap<String, Object> map = textExtraStruct.extraParams;
                    Intrinsics.checkNotNull(map);
                    map.put("local_comment_id_to_profile", str);
                    TextExtraStruct textExtraStructM943clone = textExtraStruct.m943clone();
                    textExtraStructM943clone.setEnd(RangesKt___RangesKt.coerceAtMost(textExtraStructM943clone.getEnd(), iLJI));
                    arrayList.add(textExtraStructM943clone);
                }
            }
        } else {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                TextExtraStruct textExtraStruct2 = (TextExtraStruct) it2.next();
                if (textExtraStruct2.extraParams == null) {
                    textExtraStruct2.extraParams = new HashMap<>();
                }
                HashMap<String, Object> map2 = textExtraStruct2.extraParams;
                Intrinsics.checkNotNull(map2);
                map2.put("local_comment_id_to_profile", str);
                TextExtraStruct textExtraStructM943clone2 = textExtraStruct2.m943clone();
                Intrinsics.checkNotNullExpressionValue(textExtraStructM943clone2, "clone(...)");
                arrayList.add(textExtraStructM943clone2);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJI(com.ss.android.ugc.aweme.comment.model.Comment r13, boolean r14, boolean r15, boolean r16, boolean r17) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1042140d7J.LJI(com.ss.android.ugc.aweme.comment.model.Comment, boolean, boolean, boolean, boolean):java.lang.String");
    }

    public static final List<TextExtraStruct> LJIIIZ(Comment comment, boolean z, boolean z2, CommentColorMode colorMode, boolean z3, String str, boolean z4, double d) {
        Boolean boolIsFolded;
        String strLJFF;
        int iIntValue;
        Intrinsics.checkNotNullParameter(comment, "<this>");
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        CommentViewHolderParam commentViewHolderParam = comment.getCommentViewHolderParam();
        Integer numValueOf = null;
        if (commentViewHolderParam != null) {
            boolIsFolded = commentViewHolderParam.isFolded();
        } else {
            boolIsFolded = null;
        }
        CommentViewHolderParam commentViewHolderParam2 = comment.getCommentViewHolderParam();
        if (commentViewHolderParam2 != null) {
            strLJFF = commentViewHolderParam2.LJFF();
        } else {
            strLJFF = null;
        }
        List<TextExtraStruct> textExtraStructs = LJIIZILJ(comment.getCid(), strLJFF, boolIsFolded, null, comment.getTextExtra());
        if (Intrinsics.areEqual(boolIsFolded, Boolean.TRUE)) {
            if (strLJFF != null) {
                numValueOf = Integer.valueOf(strLJFF.length());
            }
        } else {
            String text = comment.getText();
            if (text != null) {
                numValueOf = Integer.valueOf(text.length());
            }
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 0;
        }
        C1041030d5W c1041030d5W = new C1041030d5W(comment, z, z2, z4, z3, textExtraStructs, iIntValue, colorMode, d);
        Iterator<AbstractC1041000d5T> it = c1041030d5W.LIZLLL.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            AbstractC1041000d5T next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            AbstractC1041000d5T abstractC1041000d5T = next;
            if (abstractC1041000d5T.LIZIZ(c1041030d5W.LIZ)) {
                c1041030d5W.LJ = abstractC1041000d5T.LIZ(c1041030d5W.LIZ, c1041030d5W.LIZIZ, c1041030d5W.LJ, c1041030d5W.LIZJ, null);
            }
        }
        int i = c1041030d5W.LJ;
        Intrinsics.checkNotNullParameter(textExtraStructs, "textExtraStructs");
        IAdCommentDepend iAdCommentDependLJIIJJI = AdCommentDependImpl.LJIIJJI();
        if (iAdCommentDependLJIIJJI != null) {
            iAdCommentDependLJIIJJI.LIZLLL(i, textExtraStructs, comment, str);
        }
        String forwardId = comment.getForwardId();
        String text2 = comment.getText();
        if (!TextUtils.isEmpty(forwardId)) {
            String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1132fd);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (text2 != null && text2.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(string);
                sb.append(" • ");
                string = StringBuilderCache.release(sb);
            }
            int length = string.length();
            Iterator it2 = ((ArrayList) textExtraStructs).iterator();
            while (it2.hasNext()) {
                TextExtraStruct textExtraStruct = (TextExtraStruct) it2.next();
                textExtraStruct.setStart(textExtraStruct.getStart() + length);
                textExtraStruct.setEnd(textExtraStruct.getEnd() + length);
                textExtraStruct.setUserId(textExtraStruct.getUserId());
            }
        }
        LIZJ(textExtraStructs);
        return textExtraStructs;
    }
}
