package com.bytedance.android.live.profile.ui.base;

import com.bytedance.android.live.base.model.user.NewProfileUser;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public /* synthetic */ class BaseUiBehavior$update$2 extends FunctionReferenceImpl implements Function1<NewProfileUser, Boolean> {
    public BaseUiBehavior$update$2(Object obj) {
        super(1, obj, BaseUiBehavior.class, "isConfigShopComponent", "isConfigShopComponent(Lcom/bytedance/android/live/base/model/user/NewProfileUser;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(NewProfileUser p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(((BaseUiBehavior) this.receiver).LJIILJJIL(p0));
    }
}
