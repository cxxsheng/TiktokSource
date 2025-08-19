package com.bytedance.android.ec.hybrid.service;

import X.C0N0V;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public interface IECEventCenterService {
    void LIZ(ECEvent eCEvent);

    void LIZIZ(List list, boolean z);

    void LIZJ(String str, String str2, Long l, Long l2, Boolean bool);

    void LIZLLL(String str, ECJsEventSubscriber eCJsEventSubscriber);

    void LJ(C0N0V c0n0v, String str, boolean z);

    void LJFF(String str, ECJsEventSubscriber eCJsEventSubscriber, String str2, long j, String str3);

    void LJI(Function1<? super C0N0V, Boolean> function1);

    void LJII(C0N0V c0n0v, String str);
}
