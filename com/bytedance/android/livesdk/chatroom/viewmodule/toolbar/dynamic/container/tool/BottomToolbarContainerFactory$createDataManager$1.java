package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.tool;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ContainerContextEnv;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes34.dex */
public final /* synthetic */ class BottomToolbarContainerFactory$createDataManager$1 extends FunctionReferenceImpl implements Function1<Integer, Boolean> {
    public BottomToolbarContainerFactory$createDataManager$1(Object obj) {
        super(1, obj, ContainerContextEnv.class, "isViewShowing", "isViewShowing(I)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final Boolean invoke(int i) {
        return Boolean.valueOf(((ContainerContextEnv) this.receiver).LJI(i));
    }
}
