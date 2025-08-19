package X;

import android.graphics.Rect;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.video.channel.card.holder.PlayableVideoCardHolder;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B8v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204301B8v implements C1B94 {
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
        Iterator<T> it = focusableCards.iterator();
        while (true) {
            strLJJIJIIJI = null;
            if (!it.hasNext()) {
                break;
            }
            Object next3 = it.next();
            if (((C2204291B8u) next3).a instanceof C1B78) {
                if (next3 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : focusableCards) {
                        if (((C2204291B8u) obj).a instanceof PlayableVideoCardHolder) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((C2204291B8u) it2.next()).d = false;
                    }
                    return null;
                }
            }
        }
        WeakHashMap weakHashMap = new WeakHashMap();
        Rect rectLIZ = focusParent.LIZ();
        int i = rectLIZ.bottom;
        int i2 = rectLIZ.top;
        for (C2204291B8u c2204291B8u2 : focusableCards) {
            int i3 = c2204291B8u2.LIZ().top;
            float f = i3;
            float f2 = ((r0.right - r0.left) * 9.0f) / 32.0f;
            if (f < i - f2 && f > i2 - f2) {
                weakHashMap.put(c2204291B8u2, Integer.valueOf(i3));
            }
        }
        for (Map.Entry entry : weakHashMap.entrySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("selectNextCard: selected ");
            sb.append(((C2204291B8u) entry.getKey()).a.LJJIJIIJI());
            sb.append(' ');
            sb.append(entry.getValue());
            sb.append("  ");
            sb.append(((C2204291B8u) entry.getKey()).a.LLLLLZ());
            C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        }
        Iterator<T> it3 = focusableCards.iterator();
        while (true) {
            if (it3.hasNext()) {
                next = it3.next();
                C2204291B8u c2204291B8u3 = (C2204291B8u) next;
                if (c2204291B8u3.LLLLLZ()) {
                    Integer num = (Integer) weakHashMap.get(c2204291B8u3);
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = UserPublishActiveness.INVALID_VALUE;
                    }
                    if (iIntValue == rectLIZ.top) {
                        break;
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
        Iterator it4 = weakHashMap.entrySet().iterator();
        if (!it4.hasNext()) {
            next2 = null;
        } else {
            next2 = it4.next();
            if (it4.hasNext()) {
                Integer num2 = (Integer) ((Map.Entry) next2).getValue();
                do {
                    Object next4 = it4.next();
                    Integer num3 = (Integer) ((Map.Entry) next4).getValue();
                    if (num2.compareTo(num3) < 0) {
                        next2 = next4;
                        num2 = num3;
                    }
                } while (it4.hasNext());
            }
        }
        Map.Entry entry2 = (Map.Entry) next2;
        if (entry2 != null) {
            c2204291B8u = (C2204291B8u) entry2.getKey();
        } else {
            c2204291B8u = null;
        }
        StringBuilder sb2 = new StringBuilder("selectNextCard: next card ");
        if (c2204291B8u != null && (c1b93 = c2204291B8u.a) != null) {
            strLJJIJIIJI = c1b93.LJJIJIIJI();
        }
        sb2.append(strLJJIJIIJI);
        C21331418Td.LIZIZ(sb2.toString());
        return c2204291B8u;
    }

    @Override // X.C1B94
    public final C2204291B8u LIZ(OScrollStateHelper oScrollStateHelper, C1B99 c1b99, List<C2204291B8u> list, CardContextState cardContextState) {
        return C1B92.LIZ(this, oScrollStateHelper, c1b99, list, cardContextState);
    }
}
