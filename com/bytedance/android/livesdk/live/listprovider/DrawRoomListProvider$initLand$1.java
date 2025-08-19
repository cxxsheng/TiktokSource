package com.bytedance.android.livesdk.live.listprovider;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes52.dex */
public /* synthetic */ class DrawRoomListProvider$initLand$1 extends FunctionReferenceImpl implements Function1<Integer, Boolean> {
    public DrawRoomListProvider$initLand$1(Object obj) {
        super(1, obj, DrawRoomListProvider.class, "isFollowRecommend", "isFollowRecommend(I)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final Boolean invoke(int i) {
        return Boolean.valueOf(((DrawRoomListProvider) this.receiver).LJJJZ(i));
    }
}
