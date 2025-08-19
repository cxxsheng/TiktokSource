package com.bytedance.android.live.user;

import X.InterfaceC1485280oe3;
import X.InterfaceC808780VhJ;
import android.content.Context;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Single;

@ServiceLookup("com.bytedance.android.livesdk.module.UserService")
/* loaded from: classes25.dex */
public interface IUserService extends IMiddlewareUserService, IUserServiceForSaas {
    @Override // com.bytedance.android.live.user.IMiddlewareUserService
    Single<Boolean> ensureVcdAuthorized(FragmentActivity fragmentActivity, VcdAuthorizationSource vcdAuthorizationSource);

    @Override // com.bytedance.android.live.user.IMiddlewareUserService
    Single<AuthorizeResultWithSource> resumeShowAuthorizeGuideDialogAfterSwitchedToPortrait(FragmentActivity fragmentActivity);

    @Override // com.bytedance.android.live.user.IMiddlewareUserService
    boolean showAuthorizeGuideDialogAfterSwitchToPortrait(FragmentActivity fragmentActivity, VcdAuthorizationSource vcdAuthorizationSource);

    DialogFragment showLynxProfileDialog(Context context, Room room, String str, UserProfileEvent userProfileEvent, int i, DataCenter dataCenter);

    HybridDialog showLynxProfileDialogNew(Context context, Room room, String str, UserProfileEvent userProfileEvent, int i, DataCenter dataCenter);

    @Override // com.bytedance.android.live.user.IMiddlewareUserService
    void showVcdContentGrant(FragmentActivity fragmentActivity, String str, String str2, InterfaceC808780VhJ interfaceC808780VhJ);

    @Override // com.bytedance.android.live.user.IMiddlewareUserService
    void showVcdRelationshipGrant(FragmentActivity fragmentActivity, String str, String str2, InterfaceC808780VhJ interfaceC808780VhJ);

    @Override // com.bytedance.android.live.user.IMiddlewareUserService
    InterfaceC1485280oe3 user();
}
