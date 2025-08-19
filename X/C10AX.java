package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.header.ActionType;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.header.MobType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelCardDataType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelSectionHeaderType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType;
import com.ss.android.ugc.aweme.pad_impl.channel.long_video.experiment.PadLongVideoTabExperiment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10AX, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10AX {
    public static Boolean LIZ;
    public static List<? extends Aweme> LIZIZ;
    public static final Keva LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("pad_long_video_tab_history_module", 1);
    public static final C19244910Aq LIZLLL;
    public static final C19244910Aq LJ;

    public static boolean LIZ() {
        String curUserId;
        if (LIZ == null) {
            Keva keva = LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("is_history_module_exist_");
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            if (iAccountUserServiceUserService != null) {
                curUserId = iAccountUserServiceUserService.getCurUserId();
            } else {
                curUserId = null;
            }
            sb.append(curUserId);
            LIZ = Boolean.valueOf(keva.getBoolean(StringBuilderCache.release(sb), false));
        }
        Boolean bool = LIZ;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    static {
        int i;
        PadChannelSectionType padChannelSectionType = PadChannelSectionType.NORMAL;
        int type = padChannelSectionType.getType();
        PadChannelSectionHeaderType padChannelSectionHeaderType = PadChannelSectionHeaderType.BUTTON;
        Integer numValueOf = Integer.valueOf(padChannelSectionHeaderType.getValue());
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.__res_0x7f06016f);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.__res_0x7f060098);
        float f = 12;
        Pair pair = new Pair(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        Integer numValueOf2 = Integer.valueOf(R.drawable.__res_0x7f082aec);
        Integer numValueOf3 = Integer.valueOf(R.color.__res_0x7f060187);
        Integer numValueOf4 = Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        Integer numValueOf5 = Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
        Boolean bool = Boolean.FALSE;
        C19244110Ai c19244110Ai = new C19244110Ai(null, null, null, numValueOf2, null, numValueOf3, "查看全部", numValueOf4, numValueOf5, bool, Boolean.FALSE, null, pair);
        C10AY c10ay = new C10AY();
        c10ay.LIZ(ActionType.SCHEMA);
        c10ay.LIZLLL("aweme://pad_second_page?page_key=pad_long_video_history&enter_from=homepage_pad_kids_tab&page_title=%E6%9C%80%E8%BF%91%E8%A7%82%E7%9C%8B&need_head_bar=1&enable_light=1");
        c10ay.LIZJ(MobType.VIEW_ALL_CLICK);
        C19244510Am c19244510Am = new C19244510Am(numValueOf, new C10AW("最近观看", true, null, CollectionsKt__CollectionsKt.arrayListOf(new C19244210Aj(c19244110Ai, new C19243810Af(c10ay.LIZIZ()))), null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))));
        C19243410Ab c19243410Ab = new C19243410Ab(null, null, new C19243610Ad(0, 12, 12, 12), 0, 0, "最近观看", null);
        Float fValueOf = Float.valueOf(15.0f);
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf);
        Float fValueOf2 = Float.valueOf(13.0f);
        C10AH c10ah = new C10AH(arrayListArrayListOf, CollectionsKt__CollectionsKt.arrayListOf(fValueOf2, fValueOf2, fValueOf2, fValueOf2, fValueOf2, fValueOf2, fValueOf2, fValueOf2), CollectionsKt__CollectionsKt.arrayListOf(3, 4, 3, 3, 3, 3, 2, 2), CollectionsKt__CollectionsKt.arrayListOf(1, 1, 1, 1, 1, 1, 1, 1), null, null, null);
        String strValueOf = String.valueOf(PadChannelCardDataType.AWEME.getValue());
        Float fValueOf3 = Float.valueOf(17.0f);
        ArrayList arrayListArrayListOf2 = CollectionsKt__CollectionsKt.arrayListOf(fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf3, fValueOf3);
        Float fValueOf4 = Float.valueOf(12.0f);
        LIZLLL = new C19244910Aq(type, 0, null, c19244510Am, null, "pad_long_video_history", null, c19243410Ab, false, false, c10ah, 1, MapsKt__MapsKt.hashMapOf(new Pair(strValueOf, new C19244710Ao(1, new C109V(arrayListArrayListOf2, CollectionsKt__CollectionsKt.arrayListOf(fValueOf4, fValueOf4, fValueOf4, fValueOf4, fValueOf4, fValueOf4, fValueOf2, fValueOf2), CollectionsKt__CollectionsKt.arrayListOf(3, 4, 3, 3, 3, 3, 2, 2), null, Float.valueOf(0.75f), 1), 300))));
        int type2 = padChannelSectionType.getType();
        Integer numValueOf6 = Integer.valueOf(padChannelSectionHeaderType.getValue());
        C19244210Aj[] c19244210AjArr = new C19244210Aj[1];
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.__res_0x7f06016f);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.__res_0x7f060098);
        if (PadLongVideoTabExperiment.LIZ()) {
            i = R.color.__res_0x7f060098;
        } else {
            i = R.color.__res_0x7f060187;
        }
        C19244110Ai c19244110Ai2 = new C19244110Ai(null, null, null, Integer.valueOf(R.drawable.__res_0x7f082f23), null, Integer.valueOf(i), "换一换", Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23), Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24), bool, Boolean.TRUE, null, new Pair(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))));
        C10AY c10ay2 = new C10AY();
        c10ay2.LIZ(ActionType.REFRESH);
        c10ay2.LIZJ(MobType.REFRESH_CLICK);
        c19244210AjArr[0] = new C19244210Aj(c19244110Ai2, new C19243810Af(c10ay2.LIZIZ()));
        LJ = new C19244910Aq(type2, 0, null, new C19244510Am(numValueOf6, new C10AW("热门作者", true, null, CollectionsKt__CollectionsKt.arrayListOf(c19244210AjArr), null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))))), null, "pad_long_video_recommend_user", null, new C19243410Ab(null, new C10AI(0, 0, 0, 0), new C19243610Ad(0, 12, 12, 12), 0, 0, "热门作者", null), false, false, null, 1, null);
    }

    public static C19244910Aq LIZIZ() {
        C10AH c10ah;
        char c;
        char c2;
        HashMap mapHashMapOf;
        C19244910Aq c19244910Aq = LJ;
        boolean zLIZ = PadLongVideoTabExperiment.LIZ();
        Float fValueOf = Float.valueOf(13.0f);
        Float fValueOf2 = Float.valueOf(15.0f);
        if (zLIZ) {
            c = 5;
            c2 = 6;
            c10ah = new C10AH(CollectionsKt__CollectionsKt.arrayListOf(fValueOf2, fValueOf2, fValueOf2, fValueOf2, fValueOf2, fValueOf2, fValueOf2, fValueOf2), CollectionsKt__CollectionsKt.arrayListOf(fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf), CollectionsKt__CollectionsKt.arrayListOf(3, 3, 3, 3, 3, 3, 3, 3), CollectionsKt__CollectionsKt.arrayListOf(1, 1, 1, 1, 1, 1, 1, 1), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.__res_0x7f060097)), Integer.valueOf(R.color.__res_0x7f060097), null);
        } else if (Intrinsics.areEqual(LIZ, Boolean.TRUE)) {
            c = 5;
            c2 = 6;
            c10ah = new C10AH(CollectionsKt__CollectionsKt.arrayListOf(fValueOf2, fValueOf2, fValueOf2, fValueOf2, fValueOf2, fValueOf2, fValueOf2, fValueOf2), CollectionsKt__CollectionsKt.arrayListOf(fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf), CollectionsKt__CollectionsKt.arrayListOf(3, 4, 3, 3, 4, 4, 2, 3), CollectionsKt__CollectionsKt.arrayListOf(1, 1, 1, 1, 1, 1, 2, 3), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.__res_0x7f060187)), Integer.valueOf(R.color.__res_0x7f060187), null);
        } else {
            c = 5;
            c2 = 6;
            c10ah = new C10AH(CollectionsKt__CollectionsKt.arrayListOf(fValueOf2, fValueOf2, fValueOf2, fValueOf2, fValueOf2, fValueOf2, fValueOf2, fValueOf2), CollectionsKt__CollectionsKt.arrayListOf(fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf, fValueOf), CollectionsKt__CollectionsKt.arrayListOf(3, 4, 6, 6, 8, 8, 2, 2), CollectionsKt__CollectionsKt.arrayListOf(1, 1, 1, 1, 1, 1, 3, 5), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.__res_0x7f060187)), Integer.valueOf(R.color.__res_0x7f060187), null);
        }
        if (Intrinsics.areEqual(LIZ, Boolean.TRUE)) {
            String strValueOf = String.valueOf(PadChannelCardDataType.USER.getValue());
            Float[] fArr = new Float[8];
            fArr[0] = fValueOf2;
            fArr[1] = fValueOf2;
            fArr[2] = fValueOf2;
            fArr[3] = fValueOf2;
            fArr[4] = fValueOf2;
            fArr[c] = fValueOf2;
            fArr[c2] = Float.valueOf(17.0f);
            fArr[7] = Float.valueOf(17.0f);
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(fArr);
            Float[] fArr2 = new Float[8];
            fArr2[0] = Float.valueOf(12.0f);
            fArr2[1] = Float.valueOf(12.0f);
            fArr2[2] = Float.valueOf(12.0f);
            fArr2[3] = Float.valueOf(12.0f);
            fArr2[4] = Float.valueOf(12.0f);
            fArr2[c] = Float.valueOf(12.0f);
            fArr2[c2] = fValueOf;
            fArr2[7] = fValueOf;
            ArrayList arrayListArrayListOf2 = CollectionsKt__CollectionsKt.arrayListOf(fArr2);
            Integer[] numArr = new Integer[8];
            numArr[0] = 3;
            numArr[1] = 4;
            numArr[2] = 3;
            numArr[3] = 3;
            numArr[4] = 4;
            numArr[c] = 4;
            numArr[c2] = 2;
            numArr[7] = 3;
            ArrayList arrayListArrayListOf3 = CollectionsKt__CollectionsKt.arrayListOf(numArr);
            Integer[] numArr2 = new Integer[8];
            numArr2[0] = 1;
            numArr2[1] = 1;
            numArr2[2] = 1;
            numArr2[3] = 1;
            numArr2[4] = 1;
            numArr2[c] = 1;
            numArr2[c2] = 2;
            numArr2[7] = 3;
            mapHashMapOf = MapsKt__MapsKt.hashMapOf(new Pair(strValueOf, new C19244710Ao(1, new C109V(arrayListArrayListOf, arrayListArrayListOf2, arrayListArrayListOf3, CollectionsKt__CollectionsKt.arrayListOf(numArr2), Float.valueOf(1.0f), 1), 300)));
        } else {
            String strValueOf2 = String.valueOf(PadChannelCardDataType.USER.getValue());
            Float[] fArr3 = new Float[8];
            fArr3[0] = fValueOf2;
            fArr3[1] = fValueOf2;
            fArr3[2] = fValueOf2;
            fArr3[3] = fValueOf2;
            fArr3[4] = fValueOf2;
            fArr3[c] = fValueOf2;
            fArr3[c2] = Float.valueOf(17.0f);
            fArr3[7] = Float.valueOf(17.0f);
            ArrayList arrayListArrayListOf4 = CollectionsKt__CollectionsKt.arrayListOf(fArr3);
            Float[] fArr4 = new Float[8];
            fArr4[0] = Float.valueOf(12.0f);
            fArr4[1] = Float.valueOf(12.0f);
            fArr4[2] = Float.valueOf(12.0f);
            fArr4[3] = Float.valueOf(12.0f);
            fArr4[4] = Float.valueOf(12.0f);
            fArr4[c] = Float.valueOf(12.0f);
            fArr4[c2] = fValueOf;
            fArr4[7] = fValueOf;
            ArrayList arrayListArrayListOf5 = CollectionsKt__CollectionsKt.arrayListOf(fArr4);
            Integer[] numArr3 = new Integer[8];
            numArr3[0] = 3;
            numArr3[1] = 4;
            numArr3[2] = 6;
            numArr3[3] = 6;
            numArr3[4] = 8;
            numArr3[c] = 8;
            numArr3[c2] = 2;
            numArr3[7] = 2;
            ArrayList arrayListArrayListOf6 = CollectionsKt__CollectionsKt.arrayListOf(numArr3);
            Integer[] numArr4 = new Integer[8];
            numArr4[0] = 1;
            numArr4[1] = 1;
            numArr4[2] = 1;
            numArr4[3] = 1;
            numArr4[4] = 1;
            numArr4[c] = 1;
            numArr4[c2] = 3;
            numArr4[7] = 5;
            mapHashMapOf = MapsKt__MapsKt.hashMapOf(new Pair(strValueOf2, new C19244710Ao(1, new C109V(arrayListArrayListOf4, arrayListArrayListOf5, arrayListArrayListOf6, CollectionsKt__CollectionsKt.arrayListOf(numArr4), Float.valueOf(1.0f), 1), 300)));
        }
        return C19244910Aq.LIZ(c19244910Aq, c10ah, mapHashMapOf);
    }
}
