package com.bytedance.android.live.user;

import X.InterfaceC808780VhJ;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import io.reactivex.Single;

/* loaded from: classes25.dex */
public interface IMiddlewareUserService extends IService {
    Single<Boolean> ensureVcdAuthorized(FragmentActivity fragmentActivity, VcdAuthorizationSource vcdAuthorizationSource);

    Single<AuthorizeResultWithSource> resumeShowAuthorizeGuideDialogAfterSwitchedToPortrait(FragmentActivity fragmentActivity);

    boolean showAuthorizeGuideDialogAfterSwitchToPortrait(FragmentActivity fragmentActivity, VcdAuthorizationSource vcdAuthorizationSource);

    void showVcdContentGrant(FragmentActivity fragmentActivity, String str, String str2, InterfaceC808780VhJ interfaceC808780VhJ);

    void showVcdRelationshipGrant(FragmentActivity fragmentActivity, String str, String str2, InterfaceC808780VhJ interfaceC808780VhJ);

    IMiddlewareUserCenter user();
}
