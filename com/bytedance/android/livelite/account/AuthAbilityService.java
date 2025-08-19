package com.bytedance.android.livelite.account;

import X.C0HON;
import X.C0HOO;
import X.C0HOP;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class AuthAbilityService implements C0HOO {
    public final C0HON realImpl;

    @Override // X.C0HON
    public String getAccessToken() {
        return this.realImpl.getAccessToken();
    }

    @Override // X.C0HON
    public String getOpenId() {
        return this.realImpl.getOpenId();
    }

    @Override // X.C0HON
    public boolean shouldTreatAsLoggedIn() {
        return this.realImpl.shouldTreatAsLoggedIn();
    }

    @Override // X.C0HOO
    public C0HOP getTokenInfo() {
        C0HON c0hon = this.realImpl;
        if (c0hon instanceof C0HOO) {
            ((C0HOO) c0hon).getTokenInfo();
        }
        return null;
    }

    public AuthAbilityService(C0HON realImpl) {
        Intrinsics.checkNotNullParameter(realImpl, "realImpl");
        this.realImpl = realImpl;
    }
}
