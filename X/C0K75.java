package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K75, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0K75 {
    public static final C0K75 LIZ = new C0K75();

    public final void LIZ() {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("EC_PHOTO_SEARCH_HISTORY_REPO", 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EC_PHOTO_SEARCH_HISTORY_IMAGE_PATH_");
        sb.append((Object) C1740940vIP.LIZJ());
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeStringArray(StringBuilderCache.release(sb), new String[0]);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(FileHelper.LJII());
        sb2.append("/picture/ec_search_photo_history/");
        sb2.append((Object) C1740940vIP.LIZJ());
        FileUtils.LJIJ(StringBuilderCache.release(sb2));
    }

    public final List<String> LIZJ() {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("EC_PHOTO_SEARCH_HISTORY_REPO", 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EC_PHOTO_SEARCH_HISTORY_IMAGE_PATH_");
        sb.append((Object) C1740940vIP.LIZJ());
        String[] stringArray = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getStringArray(StringBuilderCache.release(sb), new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return ArraysKt___ArraysKt.toMutableList(stringArray);
    }

    public final void LIZIZ(Number number) {
        int iIntValue;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("EC_PHOTO_SEARCH_HISTORY_REPO", 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EC_PHOTO_SEARCH_HISTORY_IMAGE_PATH_");
        sb.append((Object) C1740940vIP.LIZJ());
        String[] stringArray = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getStringArray(StringBuilderCache.release(sb), new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        List mutableList = ArraysKt___ArraysKt.toMutableList(stringArray);
        if (number != null && (iIntValue = number.intValue()) >= 0 && iIntValue < mutableList.size()) {
            String str = (String) CollectionsKt___CollectionsKt.getOrNull(mutableList, iIntValue);
            if (str != null) {
                FileUtils.LJIJI(str);
            }
            mutableList.remove(iIntValue);
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("EC_PHOTO_SEARCH_HISTORY_REPO", 1);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("EC_PHOTO_SEARCH_HISTORY_IMAGE_PATH_");
            sb2.append((Object) C1740940vIP.LIZJ());
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2.storeStringArray(StringBuilderCache.release(sb2), (String[]) mutableList.toArray(new String[0]));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(java.lang.String r11) {
        /*
            r6 = r11
            if (r6 != 0) goto L4
            return
        L4:
            java.lang.String r0 = "https"
            r8 = 0
            r3 = 2
            r11 = 0
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r6, r0, r8, r3, r11)
            r2 = 1
            if (r0 != 0) goto L4e
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = com.ss.android.ugc.aweme.video.FileHelper.LJII()
            r1.append(r0)
            java.lang.String r0 = "/picture/ec_search_photo_history/"
            r1.append(r0)
            java.lang.CharSequence r0 = X.C1740940vIP.LIZJ()
            r1.append(r0)
            java.lang.String r7 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r10 = 6
            r9 = r8
            int r1 = kotlin.text.StringsKt.indexOf$default(r6, r7, r8, r9, r10, r11)
            r0 = -1
            if (r1 == r0) goto Lc6
            java.lang.String r1 = "file://"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r6, r1, r8, r3, r11)
            if (r0 == 0) goto L4e
            java.lang.String[] r7 = new java.lang.String[]{r1}
            r10 = 6
            r9 = r8
            java.util.List r0 = kotlin.text.StringsKt.split$default(r6, r7, r8, r9, r10, r11)
            java.lang.Object r6 = kotlin.collections.CollectionsKt.getOrNull(r0, r2)
            java.lang.String r6 = (java.lang.String) r6
        L4c:
            if (r6 == 0) goto L108
        L4e:
            int r0 = r6.length()
            if (r0 == 0) goto L108
            java.lang.String r5 = "EC_PHOTO_SEARCH_HISTORY_REPO"
            com.bytedance.keva.Keva r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(r5, r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r4 = "EC_PHOTO_SEARCH_HISTORY_IMAGE_PATH_"
            r1.append(r4)
            java.lang.CharSequence r0 = X.C1740940vIP.LIZJ()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String[] r0 = new java.lang.String[r8]
            java.lang.String[] r1 = r3.getStringArray(r1, r0)
            java.lang.String r0 = "getStringArray(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.List r3 = kotlin.collections.ArraysKt.toMutableList(r1)
            int r0 = r3.size()
            r1 = 10
            if (r0 != r1) goto Lbc
            boolean r0 = r3.contains(r6)
            if (r0 != 0) goto Lbc
            java.util.List r3 = r3.subList(r2, r1)
            if (r3 == 0) goto L94
        L91:
            r3.add(r6)
        L94:
            com.bytedance.keva.Keva r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(r5, r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            java.lang.CharSequence r0 = X.C1740940vIP.LIZJ()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r3 == 0) goto Lb6
            java.lang.String[] r0 = new java.lang.String[r8]
            java.lang.Object[] r0 = r3.toArray(r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            if (r0 != 0) goto Lb8
        Lb6:
            java.lang.String[] r0 = new java.lang.String[r8]
        Lb8:
            r2.storeStringArray(r1, r0)
            return
        Lbc:
            boolean r0 = r3.contains(r6)
            if (r0 == 0) goto L91
            r3.remove(r6)
            goto L91
        Lc6:
            boolean r0 = com.ss.android.ugc.tools.utils.FileUtils.LIZJ(r7)
            if (r0 != 0) goto Le3
            java.io.File r3 = com.ss.android.ugc.tools.utils.FileUtils.LJII(r7, r8)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "create new path = "
            r1.append(r0)
            java.lang.String r0 = r3.getPath()
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
        Le3:
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            r3.append(r7)
            r0 = 47
            r3.append(r0)
            long r0 = java.lang.System.currentTimeMillis()
            r3.append(r0)
            java.lang.String r0 = ".jpeg"
            r3.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            boolean r0 = com.ss.android.ugc.tools.utils.FileUtils.LJFF(r6, r1)
            if (r0 == 0) goto L108
            r6 = r1
            goto L4c
        L108:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0K75.LIZLLL(java.lang.String):void");
    }
}
