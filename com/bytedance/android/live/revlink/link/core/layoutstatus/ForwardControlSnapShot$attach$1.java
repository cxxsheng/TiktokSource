package com.bytedance.android.live.revlink.link.core.layoutstatus;

import X.C785470Uko;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class ForwardControlSnapShot$attach$1 extends FunctionReferenceImpl implements Function1<C785470Uko, Unit> {
    public ForwardControlSnapShot$attach$1(Object obj) {
        super(1, obj, ForwardControlSnapShot.class, "onForwardInfoUpdate", "onForwardInfoUpdate(Lcom/bytedance/android/live/revlink/impl/multianchor/connect/RtcForwardData;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C785470Uko c785470Uko) {
        invoke2(c785470Uko);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C785470Uko c785470Uko) {
        List<Long> listEmptyList;
        Map<Long, String> map;
        Set<Long> setKeySet;
        ForwardControlSnapShot forwardControlSnapShot = (ForwardControlSnapShot) this.receiver;
        forwardControlSnapShot.getClass();
        if (c785470Uko == null || (map = c785470Uko.LIZ) == null || (setKeySet = map.keySet()) == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(setKeySet)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        forwardControlSnapShot.e = listEmptyList;
        forwardControlSnapShot.b.requestLayout();
    }
}
