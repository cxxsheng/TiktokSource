package com.bytedance.android.livesdk.interactivity.service.textrender.utils;

import X.C1596180rWv;
import X.C937180aO1;
import X.C937190aO2;
import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.base.model.message.ITextPieceTextImage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IDslRule;
import com.bytedance.android.live.base.model.user.PublicAreaBadge;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.interactivity.service.model.ICommunityUser;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS181S1100000_4;
import kotlin.jvm.internal.ALambdaS76S1300000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes27.dex */
public final class UserDslBadgeUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZIZ() {
        if (((IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class)) != null) {
            return r0.appId();
        }
        return 0L;
    }

    public static long LIZJ() {
        String versionCode;
        Long longOrNull;
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext != null && (versionCode = iMiddleWareHostContext.getVersionCode()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(versionCode)) != null) {
            return longOrNull.longValue();
        }
        return 0L;
    }

    public static String LJFF(String str) {
        Gson gson = C937190aO2.LIZ;
        Object objLIZLLL = C937180aO1.LIZLLL(str);
        if (objLIZLLL != null) {
            return objLIZLLL.toString();
        }
        return null;
    }

    @JvmStatic
    public static final List<PublicAreaBadge> LIZLLL(IBaseUser iBaseUser) {
        ICommunityUser iCommunityUser;
        if (iBaseUser != null && (iCommunityUser = (ICommunityUser) iBaseUser.castToOrNull(ICommunityUser.class)) != null) {
            return LJ(iCommunityUser.getPublicAreaBadgeInfo());
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static String LJII(List list) {
        if (list == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, list));
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final List<RenderPiece> LIZ(List<PublicAreaBadge> badgeList) {
        RenderPiece renderPieceLIZJ;
        IImageModel imageModel;
        Intrinsics.checkNotNullParameter(badgeList, "badgeList");
        ArrayList arrayList = new ArrayList();
        for (PublicAreaBadge publicAreaBadge : badgeList) {
            IImageModel badgeImage = publicAreaBadge.getBadgeImage();
            if (IImageModel.IContent.CC.isValid(badgeImage.getImageContent())) {
                renderPieceLIZJ = C1596180rWv.LIZLLL(badgeImage);
                ITextPieceImage imageValue = renderPieceLIZJ.getImageValue();
                if (imageValue != null && (imageModel = imageValue.getImageModel()) != null) {
                    imageModel.setIsResizableImg(true);
                }
                ITextPieceImage imageValue2 = renderPieceLIZJ.getImageValue();
                Intrinsics.checkNotNull(imageValue2, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                ((ITextPieceTextImage) imageValue2).setTextType(5);
                ITextPieceImage imageValue3 = renderPieceLIZJ.getImageValue();
                Intrinsics.checkNotNull(imageValue3, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                ((ITextPieceTextImage) imageValue3).setTextContent(badgeImage.getImageContent().getName());
                ITextPieceImage imageValue4 = renderPieceLIZJ.getImageValue();
                Intrinsics.checkNotNull(imageValue4, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                String fontColor = badgeImage.getImageContent().getFontColor();
                Intrinsics.checkNotNullExpressionValue(fontColor, "getFontColor(...)");
                ((ITextPieceTextImage) imageValue4).setTextColor(C1596180rWv.LJFF(fontColor));
                ITextPieceImage imageValue5 = renderPieceLIZJ.getImageValue();
                Intrinsics.checkNotNull(imageValue5, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.ITextPieceTextImage");
                ((ITextPieceTextImage) imageValue5).setTextSizeRate(0.55f);
            } else {
                renderPieceLIZJ = C1596180rWv.LIZJ(badgeImage);
            }
            renderPieceLIZJ.setBadgePiece(true);
            renderPieceLIZJ.setBadge(publicAreaBadge);
            arrayList.add(renderPieceLIZJ);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00bc  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List LJ(com.bytedance.android.live.base.model.user.PublicAreaBadgeInfo r7) {
        /*
            if (r7 != 0) goto L7
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        L7:
            java.util.List r0 = r7.getPublicAreaBadgeList()
            if (r0 != 0) goto Lcf
            r0 = 355(0x163, float:4.97E-43)
            kotlin.jvm.internal.AFLambdaS330S0000000_32 r0 = kotlin.jvm.internal.AFLambdaS330S0000000_32.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS330S0000000_32 r0 = (kotlin.jvm.internal.AFLambdaS330S0000000_32) r0
            java.util.List r0 = r7.dslBadgeList()
            if (r0 == 0) goto Lc9
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lc9
            r0 = 0
        L22:
            r6 = 0
            if (r0 == 0) goto L66
            kotlin.jvm.internal.ALambdaS863S0100000_32 r1 = new kotlin.jvm.internal.ALambdaS863S0100000_32
            r0 = 345(0x159, float:4.83E-43)
            r1.<init>(r7, r0)
            java.util.List r2 = r7.badgeList()
        L30:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            if (r2 == 0) goto Lcc
            java.util.Iterator r4 = r2.iterator()
        L3b:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lcc
            java.lang.Object r0 = r4.next()
            java.lang.Number r0 = (java.lang.Number) r0
            long r2 = r0.longValue()
            java.util.Map r1 = r7.badgeInfoMap()
            if (r1 == 0) goto L3b
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            java.lang.Object r1 = r1.get(r0)
            com.bytedance.android.live.api.IImageModel r1 = (com.bytedance.android.live.api.IImageModel) r1
            if (r1 == 0) goto L3b
            com.bytedance.android.live.base.model.user.PublicAreaBadge r0 = new com.bytedance.android.live.base.model.user.PublicAreaBadge
            r0.<init>(r2, r1)
            r5.add(r0)
            goto L3b
        L66:
            java.util.List r0 = r7.dslBadgeList()
            if (r0 == 0) goto Lbc
            java.util.Iterator r5 = r0.iterator()
        L70:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lba
            java.lang.Object r4 = r5.next()
            r0 = r4
            com.bytedance.android.live.base.model.user.IDslBadgeList r0 = (com.bytedance.android.live.base.model.user.IDslBadgeList) r0
            com.bytedance.android.live.base.model.user.IDslRule r2 = r0.targetDslRule()
            com.bytedance.android.live.base.model.user.IDslRule r1 = r0.filterDslRule()
            if (r2 == 0) goto Lb8
            java.lang.String r0 = "target"
            boolean r3 = LJI(r0, r2)
        L8d:
            if (r1 == 0) goto Lb6
            java.lang.String r0 = "filter"
            boolean r2 = LJI(r0, r1)
        L95:
            if (r3 == 0) goto Lb4
            if (r2 != 0) goto Lb4
            r1 = 1
        L9a:
            com.bytedance.android.livesdk.interactivity.service.textrender.utils.UserDslBadgeUtils$processDsl$badgeListKey$matchDslBadgeList$1$1 r0 = new com.bytedance.android.livesdk.interactivity.service.textrender.utils.UserDslBadgeUtils$processDsl$badgeListKey$matchDslBadgeList$1$1
            r0.<init>()
            if (r1 == 0) goto L70
        La1:
            com.bytedance.android.live.base.model.user.IDslBadgeList r4 = (com.bytedance.android.live.base.model.user.IDslBadgeList) r4
            if (r4 == 0) goto Lbc
            java.util.List r2 = r4.badgeList()
            if (r2 == 0) goto Lbc
            kotlin.jvm.internal.ALambdaS835S0100000_4 r1 = new kotlin.jvm.internal.ALambdaS835S0100000_4
            r0 = 39
            r1.<init>(r2, r0)
            goto L30
        Lb4:
            r1 = 0
            goto L9a
        Lb6:
            r2 = 0
            goto L95
        Lb8:
            r3 = 1
            goto L8d
        Lba:
            r4 = r6
            goto La1
        Lbc:
            kotlin.jvm.internal.ALambdaS863S0100000_32 r1 = new kotlin.jvm.internal.ALambdaS863S0100000_32
            r0 = 346(0x15a, float:4.85E-43)
            r1.<init>(r7, r0)
            java.util.List r2 = r7.badgeList()
            goto L30
        Lc9:
            r0 = 1
            goto L22
        Lcc:
            r7.setPublicAreaBadgeList(r5)
        Lcf:
            java.util.List r0 = r7.getPublicAreaBadgeList()
            if (r0 != 0) goto Ld9
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        Ld9:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.service.textrender.utils.UserDslBadgeUtils.LJ(com.bytedance.android.live.base.model.user.PublicAreaBadgeInfo):java.util.List");
    }

    public static boolean LJI(String str, IDslRule iDslRule) {
        List<Long> listAppId = iDslRule.appId();
        if (listAppId != null && !listAppId.isEmpty() && !listAppId.contains(Long.valueOf(LIZIZ()))) {
            new ALambdaS181S1100000_4(str, (String) listAppId, (List<Long>) 10);
            return false;
        }
        List<Long> listVersionCode = iDslRule.versionCode();
        if (listVersionCode != null && listVersionCode.size() == 2) {
            long jLongValue = listVersionCode.get(0).longValue();
            long jLongValue2 = listVersionCode.get(1).longValue();
            if (jLongValue2 == 0) {
                jLongValue2 = Long.MAX_VALUE;
            }
            long jLIZJ = LIZJ();
            if (jLongValue > jLIZJ || jLIZJ > jLongValue2) {
                new ALambdaS181S1100000_4(str, (String) listVersionCode, (List<Long>) 11);
                return false;
            }
        }
        Map<String, String> mapAbParams = iDslRule.abParams();
        if (mapAbParams != null && !mapAbParams.isEmpty() && !mapAbParams.isEmpty()) {
            for (Map.Entry<String, String> entry : mapAbParams.entrySet()) {
                if (!Intrinsics.areEqual(entry.getValue(), LJFF(entry.getKey()))) {
                    new ALambdaS181S1100000_4(str, (String) mapAbParams, (Map<String, String>) 12);
                    return false;
                }
            }
        }
        new ALambdaS76S1300000_4(str, (String) listAppId, listVersionCode, (List<Long>) mapAbParams, (Map<String, String>) 0);
        return true;
    }
}
