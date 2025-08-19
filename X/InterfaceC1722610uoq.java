package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper;
import com.ss.android.ugc.aweme.im.sdk.group.CallingInviteFiendBottomSheetFragmentV2;
import com.ss.android.ugc.aweme.im.sdk.group.CallingInviteFiendLandScapeFragmentV2;
import com.ss.android.ugc.aweme.im.sdk.group.adapter.CallingInviteFriendAdapterV2;
import com.ss.android.ugc.aweme.im.sdk.group.xr.CallingInviteFiendPureFragment;
import com.ss.android.ugc.aweme.im.service.model.JumpRingToneParams;
import com.ss.android.ugc.aweme.im.service.model.StartIMGroupFeedShareParams;
import com.ss.android.ugc.aweme.im.service.model.StartIMSingleCallParams;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0uoq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1722610uoq {
    boolean LIZ();

    int LIZIZ();

    boolean LJI();

    boolean LJII();

    boolean LJIIIIZZ();

    boolean LJIIIZ();

    void LJIIJ(HashMap<String, String> map, Function1<Object, Unit> function1);

    boolean LJIIJJI();

    int LJIIL();

    boolean LJIILIIL();

    void LJIILL(int i, boolean z);

    void LJIILLIIL(String str, Long l, boolean z);

    void LJJIIZI(Long l, long j, StartIMGroupFeedShareParams startIMGroupFeedShareParams, String str, Function1 function1);

    CallingInviteFiendBottomSheetFragmentV2 LJJIJ();

    boolean LJJIJIIJI(String str, String str2, String str3);

    void LJJIJIIJIL(InterfaceC1705040uMV interfaceC1705040uMV, int i, Function1<? super Boolean, Unit> function1);

    void LJJIJIL();

    void LJJIJL(Context context, JumpRingToneParams jumpRingToneParams);

    boolean LJJIJLIJ(Fragment fragment);

    C1726120uuV LJJIL(String str, FragmentActivity fragmentActivity, LifecycleOwner lifecycleOwner);

    void LJJIZ();

    boolean LJJJ();

    boolean LJJJI(String str, String str2, String str3);

    void LJJJIL();

    boolean LJJJJ(String str);

    void LJJJJI(Context context, JumpRingToneParams jumpRingToneParams);

    CallingInviteFriendAdapterV2 LJJJJIZL(LifecycleOwner lifecycleOwner, InterfaceC396580Fa1 interfaceC396580Fa1);

    void LJJJJJ();

    boolean LJJJJJL(String str, String str2, String str3);

    void LJJJJL();

    void LJJJJLI(long j, List list);

    C1716430ues LJJJJLL();

    C396920FaZ LJJJJZ();

    void LJJJJZI(StartIMSingleCallParams startIMSingleCallParams, InterfaceC1722510uog interfaceC1722510uog, Function2 function2);

    void LJJJLIIL();

    CallingInviteFiendPureFragment LJJJLL();

    void LJJJLZIJ(long j);

    CallingInviteFiendLandScapeFragmentV2 LJJJZ();

    RtcChatCallHelper.CallingCheckParams LJJL(SessionInfo sessionInfo);

    void handleVoipCmd(long j, long j2, long j3, long j4, int i, boolean z, long j5, JsonElement jsonElement, JsonElement jsonElement2, JsonElement jsonElement3);

    boolean isInAvCall();
}
