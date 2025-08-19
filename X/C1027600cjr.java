package X;

import android.os.SystemClock;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.MetaBox;
import com.ss.android.ugc.aweme.commerce.sdk.promotion.api.PromotionApi;
import com.ss.android.ugc.aweme.commerce.service.models.DetailPromotion;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cjr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027600cjr {
    public static final C1027600cjr LIZ = new C1027600cjr();
    public static final HashMap<String, List<DetailPromotion>> LIZIZ = new HashMap<>();
    public static final HashMap<String, Long> LIZJ = new HashMap<>();

    public static void LIZ(C1027600cjr c1027600cjr, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num, Integer num2, final Function2 callBack, int i) {
        String str9;
        int iIntValue;
        long jElapsedRealtime;
        String str10 = str8;
        String str11 = str7;
        String str12 = str6;
        String str13 = str5;
        String str14 = str4;
        String str15 = str3;
        String str16 = str2;
        String str17 = str;
        if ((i & 1) != 0) {
            str17 = null;
        }
        if ((i & 2) != 0) {
            str16 = null;
        }
        if ((i & 4) != 0) {
            str15 = null;
        }
        if ((i & 8) != 0) {
            str14 = null;
        }
        if ((i & 16) != 0) {
            str13 = null;
        }
        if ((i & 32) != 0) {
            str12 = null;
        }
        if ((i & 64) != 0) {
            str11 = null;
        }
        if ((i & 256) != 0) {
            str10 = null;
        }
        if ((i & 512) != 0) {
            num = null;
        }
        if ((i & 1024) != 0) {
            num2 = null;
        }
        c1027600cjr.getClass();
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str17);
        sb.append('-');
        sb.append(str16);
        sb.append('-');
        sb.append(str14);
        sb.append('-');
        sb.append(str13);
        sb.append('-');
        sb.append(str11);
        sb.append('-');
        if (TextUtils.isEmpty(str12)) {
            str9 = "";
        } else {
            str9 = MetaBox.TYPE;
        }
        sb.append(str9);
        final String strRelease = StringBuilderCache.release(sb);
        List<DetailPromotion> list = LIZIZ.get(strRelease);
        if (list != null) {
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            Long l = LIZJ.get(strRelease);
            if (l != null) {
                jElapsedRealtime = l.longValue();
            } else {
                jElapsedRealtime = SystemClock.elapsedRealtime();
            }
            if (jElapsedRealtime2 - jElapsedRealtime < 120000) {
                callBack.invoke(list, null);
                return;
            }
        }
        PromotionApi promotionApi = C1047050dFE.LIZ;
        if (str12 == null) {
            str12 = "";
        }
        if (str11 == null) {
            str11 = "";
        }
        if (str10 == null) {
            str10 = "";
        }
        int iIntValue2 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        promotionApi.getPromotionsV2(str14, str13, str17, str16, str15, str12, str11, str10, numValueOf, Integer.valueOf(iIntValue2)).continueWith(new Continuation() { // from class: X.0cl8
            /* JADX WARN: Removed duplicated region for block: B:28:0x0084  */
            @Override // bolts.Continuation
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object then(bolts.Task r11) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
                /*
                    Method dump skipped, instructions count: 383
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1028390cl8.then(bolts.Task):java.lang.Object");
            }
        }, Task.UI_THREAD_EXECUTOR);
    }
}
