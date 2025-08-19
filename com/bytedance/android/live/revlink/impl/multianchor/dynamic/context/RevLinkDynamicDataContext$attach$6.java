package com.bytedance.android.live.revlink.impl.multianchor.dynamic.context;

import X.C20970916vA;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public final /* synthetic */ class RevLinkDynamicDataContext$attach$6 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public RevLinkDynamicDataContext$attach$6(Object obj) {
        super(1, obj, C20970916vA.class, "onMultiLastShowResultChange", "onMultiLastShowResultChange(Ljava/lang/Boolean;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke2(bool);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Boolean bool) {
        String str;
        C20970916vA c20970916vA = (C20970916vA) this.receiver;
        c20970916vA.getClass();
        if (bool != null) {
            bool.booleanValue();
            if (c20970916vA.a.invoke().intValue() != 1) {
                MutableLiveData<String> mutableLiveData = c20970916vA.f4337t;
                if (bool.booleanValue()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                mutableLiveData.setValue(str);
            }
        }
    }
}
