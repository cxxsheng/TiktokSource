package com.bytedance.android.live.revlink.impl.multianchor.dynamic.context;

import X.C20971016vB;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public final /* synthetic */ class RevLinkOldDynamicDataContext$attach$5 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public RevLinkOldDynamicDataContext$attach$5(Object obj) {
        super(1, obj, C20971016vB.class, "onMultiLastShowResultChange", "onMultiLastShowResultChange(Ljava/lang/Boolean;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke2(bool);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Boolean bool) {
        String str;
        C20971016vB c20971016vB = (C20971016vB) this.receiver;
        c20971016vB.getClass();
        if (bool != null) {
            bool.booleanValue();
            if (c20971016vB.a.invoke().intValue() != 1) {
                MutableLiveData<String> mutableLiveData = c20971016vB.w;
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
