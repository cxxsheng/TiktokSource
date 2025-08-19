package X;

import android.graphics.Rect;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLVChannelHistoryEntranceExp;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1B8w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204311B8w implements C1B94 {
    public final WeakHashMap<C2204291B8u, Integer> LIZ = new WeakHashMap<>();

    @Override // X.C1B94
    public final C2204291B8u LIZIZ(OScrollStateHelper recyclerViewScrollStateHelper, C1B99 focusParent, List<C2204291B8u> focusableCards) {
        String strLJJIJIIJI;
        Object next;
        Object next2;
        C2204291B8u c2204291B8u;
        C1B93 c1b93;
        int iIntValue;
        Intrinsics.checkNotNullParameter(recyclerViewScrollStateHelper, "recyclerViewScrollStateHelper");
        Intrinsics.checkNotNullParameter(focusParent, "focusParent");
        Intrinsics.checkNotNullParameter(focusableCards, "focusableCards");
        this.LIZ.clear();
        Rect rectLIZ = focusParent.LIZ();
        float f = (rectLIZ.right - rectLIZ.left) * 9.0f;
        float fRoundToInt = (rectLIZ.bottom - (f / 16.0f)) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f2 = f / 32.0f;
        float f3 = rectLIZ.bottom - f2;
        float f4 = rectLIZ.top - f2;
        for (C2204291B8u c2204291B8u2 : focusableCards) {
            Rect rectLIZ2 = c2204291B8u2.LIZ();
            int i = rectLIZ2.top;
            int i2 = rectLIZ2.bottom;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("selectNextCard: child top = ");
            sb.append(i);
            sb.append(" bottom = ");
            sb.append(i2);
            C21331418Td.LIZIZ(StringBuilderCache.release(sb));
            float f5 = i;
            if (f5 < fRoundToInt && i2 <= rectLIZ.bottom && f5 > f4 && f5 < f3) {
                this.LIZ.put(c2204291B8u2, Integer.valueOf(i));
            }
        }
        for (Map.Entry<C2204291B8u, Integer> entry : this.LIZ.entrySet()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("selectNextCard: selected ");
            sb2.append(entry.getKey().a.LJJIJIIJI());
            sb2.append(' ');
            sb2.append(entry.getValue());
            sb2.append("  ");
            sb2.append(entry.getKey().a.LLLLLZ());
            C21331418Td.LIZIZ(StringBuilderCache.release(sb2));
        }
        Iterator<T> it = focusableCards.iterator();
        while (true) {
            strLJJIJIIJI = null;
            if (it.hasNext()) {
                next = it.next();
                C2204291B8u c2204291B8u3 = (C2204291B8u) next;
                if (c2204291B8u3.LLLLLZ()) {
                    Integer num = this.LIZ.get(c2204291B8u3);
                    int iIntValue2 = UserPublishActiveness.INVALID_VALUE;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = UserPublishActiveness.INVALID_VALUE;
                    }
                    if (iIntValue == rectLIZ.top) {
                        break;
                    }
                    if (((Boolean) MLVChannelHistoryEntranceExp.LIZ.getValue()).booleanValue() && !IPadCommonServiceDelegate.INSTANCE.isPad() && AccountProxyService.userService().isLogin() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
                        Integer num2 = this.LIZ.get(c2204291B8u3);
                        if (num2 != null) {
                            iIntValue2 = num2.intValue();
                        }
                        if (iIntValue2 == rectLIZ.top + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                            break;
                        }
                    }
                }
            } else {
                next = null;
                break;
            }
        }
        C2204291B8u c2204291B8u4 = (C2204291B8u) next;
        if (c2204291B8u4 != null) {
            return c2204291B8u4;
        }
        Iterator<T> it2 = this.LIZ.entrySet().iterator();
        if (!it2.hasNext()) {
            next2 = null;
        } else {
            next2 = it2.next();
            if (it2.hasNext()) {
                Integer num3 = (Integer) ((Map.Entry) next2).getValue();
                do {
                    Object next3 = it2.next();
                    Integer num4 = (Integer) ((Map.Entry) next3).getValue();
                    if (num3.compareTo(num4) < 0) {
                        next2 = next3;
                        num3 = num4;
                    }
                } while (it2.hasNext());
            }
        }
        Map.Entry entry2 = (Map.Entry) next2;
        if (entry2 != null) {
            c2204291B8u = (C2204291B8u) entry2.getKey();
        } else {
            c2204291B8u = null;
        }
        StringBuilder sb3 = new StringBuilder("selectNextCard: next card ");
        if (c2204291B8u != null && (c1b93 = c2204291B8u.a) != null) {
            strLJJIJIIJI = c1b93.LJJIJIIJI();
        }
        sb3.append(strLJJIJIIJI);
        C21331418Td.LIZIZ(sb3.toString());
        return c2204291B8u;
    }

    @Override // X.C1B94
    public final C2204291B8u LIZ(OScrollStateHelper oScrollStateHelper, C1B99 c1b99, List<C2204291B8u> list, CardContextState cardContextState) {
        return C1B92.LIZ(this, oScrollStateHelper, c1b99, list, cardContextState);
    }
}
