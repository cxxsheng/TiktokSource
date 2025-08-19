package X;

import com.bytedance.android.livesdkapi.depend.message.SubscribeRequest;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.live.sdk.platform.bytelink.data.idl.TenantPublishers;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0aQZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC938760aQZ {
    void LIZIZ(C938560aQF c938560aQF);

    void LIZJ(C938550aQE c938550aQE);

    void LIZLLL(String str, TenantPublishers tenantPublishers, InterfaceC2257751DIk interfaceC2257751DIk);

    void LJIILL(String str, SubscribeRequest subscribeRequest, String str2);

    void LJJII(String str);

    Disposable LJJIIZI(String str, int i, String str2, String str3, String str4, String str5, Function1 function1, Function1 function12);

    void LJJIJIL(UserLiveStatus userLiveStatus, User user);

    void unRegisterCallback(String str);
}
