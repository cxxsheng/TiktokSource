package X;

import com.bytedance.bdp.serviceapi.hostimpl.account.model.BdpUserInfo;

/* renamed from: X.0Iwb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC487020Iwb {
    void onLoginFail(String str);

    void onLoginSuccess(BdpUserInfo bdpUserInfo);

    void onLoginUnSupport();

    void onLoginWhenBackground();

    void onTriggerHostClientLogin(String str);
}
