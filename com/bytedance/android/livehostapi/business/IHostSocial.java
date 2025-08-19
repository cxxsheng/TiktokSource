package com.bytedance.android.livehostapi.business;

import X.C0C7V;
import X.C0C7W;
import X.C0C7X;
import X.C0C7Y;
import X.C0C7Z;
import X.InterfaceC312590C7a;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes52.dex */
public interface IHostSocial extends IMiddlewareHostSocial {
    public static final C0C7W Companion = new Object() { // from class: X.0C7W
    };

    /* renamed from: com.bytedance.android.livehostapi.business.IHostSocial$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean $default$canCreateFlsRoom(IHostSocial iHostSocial) {
            return true;
        }
    }

    boolean canCreateFlsRoom();

    void createCustomGroup(Context context, int i, long[] jArr, Map<String, String> map, Function2<? super String, ? super String, Unit> function2, Function0<Unit> function0);

    void detachVideoCommentPanel();

    void handleSyncInfo(String str, Long l);

    void injectSyncInfoListener(C0C7Y c0c7y);

    Observable<Boolean> inviteFriendByCallingPush(Map<String, Object> map);

    void inviteFriendByIm(Context context, String str, Boolean bool, Function1<? super IMiddlewareHostSocial.InviteFriendsConfig, Unit> function1);

    Observable<Boolean> inviteWithCallingPush(Long l, String str);

    void inviteWithIMMsg(String str, boolean z, C0C7V c0c7v);

    C0C7Z loadAtFriends(Context context, long j, long j2, int i, String str, InterfaceC312590C7a interfaceC312590C7a);

    void makeToastWhenNotShow(Context context, Throwable th, String str);

    void showLiveCircleDetailDialog(Activity activity, long j, String str, String str2, String str3, String str4);

    void tryOpenVideoCommentPanel(Fragment fragment, C0C7X c0c7x);

    void updateFriendInviteStatus(Context context, String str);
}
