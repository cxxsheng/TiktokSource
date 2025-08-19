package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.UserVirtualEmotionStruct;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ATw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184291ATw {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(boolean z) {
        return z ? "在线" : "";
    }

    public static String LIZLLL(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        UserVirtualEmotionStruct userVirtualEmotionStruct = user.userVirtualEmotion;
        boolean z = false;
        if (userVirtualEmotionStruct != null) {
            String str = userVirtualEmotionStruct.text;
            if (str == null) {
                if (user.onlineStatus == 1) {
                    z = true;
                }
                return LIZJ(z);
            }
            return str;
        }
        if (user.onlineStatus == 1) {
            z = true;
        }
        return LIZJ(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZIZ(com.ss.android.ugc.aweme.profile.model.User r7) {
        /*
            java.lang.String r0 = "user"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            com.ss.android.ugc.aweme.im.service.service.ILightInteractionService r1 = r0.getInteractionService()
            com.ss.android.ugc.aweme.im.service.model.IMUser$Companion r0 = com.ss.android.ugc.aweme.im.service.model.IMUser.Companion
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = r0.fromUser(r7)
            com.ss.android.ugc.aweme.im.service.model.IBusinessData r1 = r1.LJI(r0)
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.service.model.CloneXVirtualImages
            if (r0 == 0) goto Lb6
            com.ss.android.ugc.aweme.im.service.model.CloneXVirtualImages r1 = (com.ss.android.ugc.aweme.im.service.model.CloneXVirtualImages) r1
            java.util.List r0 = r1.LIZ()
            if (r0 == 0) goto L92
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L2c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L49
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.im.service.model.CloneXVirtualImage r0 = (com.ss.android.ugc.aweme.im.service.model.CloneXVirtualImage) r0
            java.lang.String r0 = r0.LIZ()
            if (r0 == 0) goto L2c
            int r0 = r0.length()
            if (r0 == 0) goto L2c
            r3.add(r1)
            goto L2c
        L49:
            java.util.ArrayList r7 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r3, r0)
            r7.<init>(r0)
            java.util.Iterator r6 = r3.iterator()
            r4 = 0
        L59:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L97
            java.lang.Object r5 = r6.next()
            com.ss.android.ugc.aweme.im.service.model.CloneXVirtualImage r5 = (com.ss.android.ugc.aweme.im.service.model.CloneXVirtualImage) r5
            java.lang.String r0 = r5.LIZIZ()
            android.net.Uri r1 = android.net.Uri.parse(r0)
            java.lang.String r0 = "name"
            java.lang.String r3 = r1.getQueryParameter(r0)
            if (r3 != 0) goto L77
            java.lang.String r3 = ""
        L77:
            com.ss.android.ugc.aweme.services.clonex.LightInteractModel r2 = new com.ss.android.ugc.aweme.services.clonex.LightInteractModel
            java.lang.String r1 = r5.LIZ()
            r0 = 0
            r2.<init>(r3, r1, r0)
            java.lang.String r1 = r2.getName()
            java.lang.String r0 = "送爱心"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L8e
            r4 = r2
        L8e:
            r7.add(r2)
            goto L59
        L92:
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
            goto Lb1
        L97:
            java.util.List r2 = kotlin.collections.CollectionsKt.toMutableList(r7)
            if (r2 == 0) goto L92
            if (r4 == 0) goto Lb1
            r2.remove(r4)
            int r0 = r2.size()
            float r1 = (float) r0
            r0 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r0
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r1)
            X.C2184271ATu.LIZ(r0, r4, r2)
        Lb1:
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r2)
            return r0
        Lb6:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2184291ATw.LIZIZ(com.ss.android.ugc.aweme.profile.model.User):java.util.List");
    }

    public static boolean LIZ(UrlModel urlModel, UrlModel urlModel2) {
        List<String> urlList;
        if (Intrinsics.areEqual(urlModel, urlModel2)) {
            return true;
        }
        if (urlModel.getUri() != null && urlModel2.getUri() != null) {
            return Intrinsics.areEqual(urlModel.getUri(), urlModel2.getUri());
        }
        if (urlModel.getUrlList() == null || urlModel2.getUrlList() == null || (urlList = urlModel.getUrlList()) == null) {
            return false;
        }
        List<String> urlList2 = urlModel2.getUrlList();
        if (urlList2 == null) {
            urlList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        if (Intrinsics.areEqual(urlList, urlList2)) {
            return true;
        }
        if (urlList.size() == urlList2.size()) {
            int i = 0;
            for (Object obj : urlList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(urlList2.get(i), obj)) {
                    i = i2;
                }
            }
            return true;
        }
        return false;
    }
}
