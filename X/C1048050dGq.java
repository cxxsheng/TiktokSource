package X;

import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dGq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048050dGq {
    public static String LIZ;
    public static Task<CommentItemList> LIZIZ;
    public static Task<ChunkDataStream<CommentItemList>> LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static final Map<Integer, String> LJFF = new LinkedHashMap();

    public static boolean LJII(Aweme aweme) {
        C19452010wl c19452010wl = C19452010wl.LIZIZ;
        if (c19452010wl.LJ().LIZJ(new C1973707hU(aweme)) && !c19452010wl.LJFF().LJIILL(aweme)) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(String str) {
        if (C01AX.LIZ) {
            if ((LIZIZ != null || LIZJ != null) && LIZLLL) {
                C1053000dOp.LJFF("CommentEarlyRequest onTouch request loss, type=".concat(str));
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("type", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_touch_req_loss", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.helper.EarlyRequestHelper", "com.ss.android.ugc.aweme.comment.helper.EarlyRequestHelper", "checkTouchReqLossMob", "(Ljava/lang/String;)Z", "0");
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LJI(FragmentActivity fragmentActivity) {
        int iHashCode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentEarlyRequest reset, activity=");
        sb.append(fragmentActivity);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        Map<Integer, String> map = LJFF;
        if (fragmentActivity != null) {
            iHashCode = fragmentActivity.hashCode();
        } else {
            iHashCode = 0;
        }
        map.remove(Integer.valueOf(iHashCode));
        LIZ = null;
        LIZLLL = false;
        LIZIZ = null;
        LIZJ = null;
    }

    public static Long LIZJ(Aweme aweme, String str) {
        if ((aweme != null || (aweme = AwemeService.LJIJI().LJI(str)) != null) && AwemeRawAdExtensions.LIZIZ(aweme) != null && !CommonAdDataBaseUtils.LJJJJL(aweme)) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            Intrinsics.checkNotNull(awemeRawAdLIZIZ);
            return awemeRawAdLIZIZ.getCreativeId();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL(android.app.Activity r5, com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            r4 = 0
            if (r6 != 0) goto L4
            return r4
        L4:
            java.lang.String r2 = r6.getAid()
            r3 = 1
            if (r2 == 0) goto L27
            java.util.Map<java.lang.Integer, java.lang.String> r1 = X.C1048050dGq.LJFF
            if (r5 == 0) goto L25
            int r0 = r5.hashCode()
        L13:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            boolean r0 = r2.equals(r0)
            if (r0 != r3) goto L27
        L23:
            r4 = 1
        L24:
            return r4
        L25:
            r0 = 0
            goto L13
        L27:
            java.lang.String r2 = r6.getAid()
            if (r2 == 0) goto L24
            java.util.Map<java.lang.Integer, java.lang.String> r1 = X.C1048050dGq.LJFF
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            boolean r0 = r2.equals(r0)
            if (r0 != r3) goto L24
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1048050dGq.LIZLLL(android.app.Activity, com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
    
        if (r1 == null) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b8  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJFF(final android.app.Activity r17, final X.C1048080dGt r18) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1048050dGq.LJFF(android.app.Activity, X.0dGt):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1048090dGu LIZIZ(android.app.Activity r9, X.C1048080dGt r10, boolean r11) {
        /*
            X.0dGu r3 = new X.0dGu
            r6 = 0
            r3.<init>(r6)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.LIZ
            java.lang.String r5 = r10.LJFF
            r2 = 0
            if (r0 == 0) goto Lc1
            java.lang.String r7 = r0.getAid()
        L11:
            java.lang.String r8 = ""
            if (r5 != 0) goto L16
            r5 = r8
        L16:
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 == 0) goto L4f
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r7)
            if (r0 == 0) goto L4f
            boolean r0 = r9 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L4f
            androidx.fragment.app.FragmentActivity r9 = (androidx.fragment.app.FragmentActivity) r9
            if (r9 == 0) goto L4f
            X.0dKc r0 = X.C1063240dfL.LIZ(r9)
            kotlin.Pair<? extends com.ss.android.ugc.aweme.comment.model.Comment, java.lang.Integer> r0 = r0.j
            if (r0 == 0) goto Lbd
            java.lang.Object r4 = r0.getFirst()
            com.ss.android.ugc.aweme.comment.model.Comment r4 = (com.ss.android.ugc.aweme.comment.model.Comment) r4
            if (r4 == 0) goto Lbe
            java.lang.String r1 = r4.getAwemeId()
        L3e:
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.equals$default(r7, r1, r6, r0, r2)
            if (r0 == 0) goto L4f
            if (r4 == 0) goto L4e
            java.lang.String r0 = r4.getCid()
            if (r0 == 0) goto L4e
            r8 = r0
        L4e:
            r5 = r8
        L4f:
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L70
            kotlin.text.Regex r1 = new kotlin.text.Regex
            java.lang.String r0 = ","
            r1.<init>(r0)
            java.util.List r1 = r1.split(r5, r6)
            java.lang.String[] r0 = new java.lang.String[r6]
            java.lang.Object[] r4 = r1.toArray(r0)
            java.lang.String[] r4 = (java.lang.String[]) r4
            int r0 = r4.length
            r1 = 1
            if (r0 <= r1) goto L70
            int r0 = r4.length
            int r0 = r0 - r1
            r5 = r4[r0]
        L70:
            r3.LIZLLL = r5
            boolean r0 = com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentMerge.LIZ()
            if (r0 == 0) goto Lbc
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.LIZ
            com.ss.android.ugc.aweme.comment.root.CommentRoot r4 = X.C1050820dLJ.LIZ(r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager.LIZ
            X.0cr0 r1 = new X.0cr0
            java.lang.String r0 = r10.LIZJ
            r1.<init>(r4, r0, r11)
            X.0cxB r0 = com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager.LIZ(r1)
            if (r0 == 0) goto Lbc
            r0.LJ()
            java.lang.String r0 = "1201"
            r3.LIZ = r0
            java.lang.String r0 = r10.LJI
            r3.LIZIZ = r0
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto Laa
            java.lang.String r0 = r10.LJII
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto Laa
            java.lang.String r0 = r10.LJII
            r3.LIZLLL = r0
        Laa:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1052020dNF.LIZIZ(r4)
            if (r0 == 0) goto Lba
            com.ss.android.ugc.aweme.commerce.model.SimplePromotion r0 = r0.getPromotion()
            if (r0 == 0) goto Lba
            java.lang.String r2 = r0.getProductId()
        Lba:
            r3.LIZJ = r2
        Lbc:
            return r3
        Lbd:
            r4 = r2
        Lbe:
            r1 = r2
            goto L3e
        Lc1:
            r7 = r2
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1048050dGq.LIZIZ(android.app.Activity, X.0dGt, boolean):X.0dGu");
    }

    public static void LJ(String str, String str2, String str3, String str4, String str5) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("item_id", str);
        eventMapBuilderNewBuilder.appendParam("stage", str2);
        eventMapBuilderNewBuilder.appendParam("result", str3);
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, str4);
        eventMapBuilderNewBuilder.appendParam("error_params", str5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_list_preload", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.helper.EarlyRequestHelper", "com.ss.android.ugc.aweme.comment.helper.EarlyRequestHelper", "mobNoticeEarlyReq", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
