package X;

import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.impl.service.FeatureManager;
import java.util.Deque;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZtP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC918200ZtP implements InterfaceC912620ZkP {
    public final String a = "LFM-FeatureFilter";

    public abstract void LIZLLL(String str, String str2);

    public static void LJ(String name, Deque deque, long j) {
        Long l;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(deque, "deque");
        LinkedList linkedList = (LinkedList) deque;
        linkedList.offerLast(Long.valueOf(j));
        while ((!linkedList.isEmpty()) && (l = (Long) linkedList.peekFirst()) != null) {
            float fLongValue = j - l.longValue();
            FeatureManager.LIZ.getClass();
            if (fLongValue <= FeatureManager.LJI * 60000) {
                break;
            } else {
                linkedList.pollFirst();
            }
        }
        FeatureManager.LIZ.LJIILL(name, Integer.valueOf(linkedList.size()), FeatureType.DYNAMIC);
    }

    public static void LJFF(String name, Deque deque, int i, long j) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(deque, "deque");
        if (i != 0) {
            LinkedList linkedList = (LinkedList) deque;
            linkedList.pollLast();
            LJ(name, linkedList, j);
        }
    }
}
