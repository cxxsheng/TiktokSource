package X;

import android.view.View;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sLR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627500sLR {
    public static final Map<Integer, String> LIZ = (Map) new SSettingKey<Map<Integer, ? extends String>>() { // from class: X.0Ojz
        {
            new LinkedHashMap();
            new LinkedHashMap();
        }
    }.getValue();
    public static final Map<Integer, String> LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Integer.valueOf(ShortTermIndicatorConfig.ElementType.Unknown.typeId), "短触"), TuplesKt.to(Integer.valueOf(ShortTermIndicatorConfig.ElementType.CNYALuckyBox.typeId), "红包"), TuplesKt.to(Integer.valueOf(ShortTermIndicatorConfig.ElementType.DTaskLuckyBox.typeId), "红包"), TuplesKt.to(Integer.valueOf(ShortTermIndicatorConfig.ElementType.OfficialInteractiveLuckyBox.typeId), "红包"), TuplesKt.to(Integer.valueOf(ShortTermIndicatorConfig.ElementType.RegularLuckyBox.typeId), "红包"), TuplesKt.to(Integer.valueOf(ShortTermIndicatorConfig.ElementType.GiftVote.typeId), "礼物投票"), TuplesKt.to(Integer.valueOf(ShortTermIndicatorConfig.ElementType.Lottery.typeId), "福袋"), TuplesKt.to(Integer.valueOf(ShortTermIndicatorConfig.ElementType.CommerceRaffleTicket.typeId), "优惠券"), TuplesKt.to(Integer.valueOf(ShortTermIndicatorConfig.ElementType.PopularCard.typeId), "人气卡"), TuplesKt.to(Integer.valueOf(ShortTermIndicatorConfig.ElementType.LiveTC.typeId), "红包"), TuplesKt.to(Integer.valueOf(ShortTermIndicatorConfig.ElementType.CommerceLottery.typeId), "福袋"));

    @JvmStatic
    public static final String LIZIZ(int i) {
        String str = LIZ.get(Integer.valueOf(i));
        if (str == null) {
            String str2 = LIZIZ.get(Integer.valueOf(i));
            if (str2 == null) {
                return "短触";
            }
            return str2;
        }
        return str;
    }

    @JvmStatic
    public static final void LIZ(int i, View view, long j) {
        String strRelease;
        String strRelease2;
        Intrinsics.checkNotNullParameter(view, "view");
        if (ShortTermIndicatorConfig.ElementType.getByTypeId(i) != null) {
            view.setFocusable(true);
            if (j <= 0) {
                strRelease2 = LIZIZ(i);
            } else {
                long j2 = 60;
                long j3 = j / j2;
                long j4 = j % j2;
                if (j3 > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(j3);
                    sb.append((char) 20998);
                    sb.append(j4);
                    sb.append((char) 31186);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(j4);
                    sb2.append((char) 31186);
                    strRelease = StringBuilderCache.release(sb2);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(LIZIZ(i));
                sb3.append((char) 65292);
                sb3.append(strRelease);
                strRelease2 = StringBuilderCache.release(sb3);
            }
            if (i != ShortTermIndicatorConfig.ElementType.CommerceRaffleTicket.typeId) {
                LiveAccessibilityHelper.LIZIZ(view, strRelease2, true);
            }
        }
    }
}
