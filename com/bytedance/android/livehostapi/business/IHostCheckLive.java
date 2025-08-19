package com.bytedance.android.livehostapi.business;

import X.C938660aQP;
import X.InterfaceC2257751DIk;
import X.InterfaceC938700aQT;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.depend.message.SubscribeRequest;
import com.ss.ugc.live.sdk.platform.bytelink.data.idl.TenantPublishers;

/* loaded from: classes52.dex */
public interface IHostCheckLive extends IService {
    void LIZLLL(String str, TenantPublishers tenantPublishers, InterfaceC2257751DIk interfaceC2257751DIk);

    void LJIILL(String str, SubscribeRequest subscribeRequest, String str2);

    void LJJII(String str);

    void LLLLILI();

    void V0(String str, C938660aQP c938660aQP);

    void l0(String str, InterfaceC938700aQT interfaceC938700aQT);

    void registerCallback(String str, ICheckLiveCallBack iCheckLiveCallBack);

    void unRegisterCallback(String str);

    /* renamed from: com.bytedance.android.livehostapi.business.IHostCheckLive$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static /* synthetic */ void registerPublisher$default(IHostCheckLive iHostCheckLive, String str, TenantPublishers tenantPublishers, InterfaceC2257751DIk interfaceC2257751DIk, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    interfaceC2257751DIk = null;
                }
                iHostCheckLive.LIZLLL(str, tenantPublishers, interfaceC2257751DIk);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: registerPublisher");
        }

        public static /* synthetic */ void report$default(IHostCheckLive iHostCheckLive, String str, SubscribeRequest subscribeRequest, String str2, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    str2 = "force_http";
                }
                iHostCheckLive.LJIILL(str, subscribeRequest, str2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: report");
        }
    }
}
