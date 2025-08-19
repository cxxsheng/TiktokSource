package com.bytedance.android.live.profile.mysteriousman;

import X.C05F3;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes16.dex */
public final class MysteriousManViewHolder {
    public final View LIZ;
    public final LiveDialogFragment LIZIZ;
    public final DataCenter LIZJ;
    public final IRoom LIZLLL;
    public final boolean LJ;
    public final UserProfileEvent LJFF;
    public final IBaseUser LJI;
    public final String LJII;
    public final int LJIIIIZZ;
    public final NewProfileUser LJIIIZ;
    public final Function0<Unit> LJIIJ;
    public int LJIIJJI;

    public final boolean LIZIZ() {
        boolean z;
        String str;
        UserProfileEvent userProfileEvent = this.LJFF;
        String str2 = userProfileEvent.mSource;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        String str4 = userProfileEvent.mReportTypeForLog;
        if (str4 != null) {
            str3 = str4;
        }
        if (!TextUtils.equals("personal_profile", str2) && !TextUtils.equals("live_barrage", str2)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            str = "report_message";
        } else if (!StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "anchor", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str3, (CharSequence) "anchor", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str3, (CharSequence) "data_card_linked_audience", false, 2, (Object) null)) {
            str = "report_user";
        } else {
            str = "report_anchor";
        }
        return Intrinsics.areEqual(str, "report_user");
    }

    public final void LIZ(View view, int i, int i2, boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() != i2) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i2);
            }
            if (z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, C05F3.LIZ(500L, new ALambdaS906S0100000_22(this, 99)));
            }
        }
    }

    public MysteriousManViewHolder(View rootView, LiveDialogFragment dialogFragment, DataCenter dataCenter, IRoom iRoom, boolean z, UserProfileEvent userProfileEvent, IBaseUser targetUser, String str, NewProfileUser newProfileUser, Function0 dismiss) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        Intrinsics.checkNotNullParameter(userProfileEvent, "userProfileEvent");
        Intrinsics.checkNotNullParameter(targetUser, "targetUser");
        Intrinsics.checkNotNullParameter(dismiss, "dismiss");
        this.LIZ = rootView;
        this.LIZIZ = dialogFragment;
        this.LIZJ = dataCenter;
        this.LIZLLL = iRoom;
        this.LJ = z;
        this.LJFF = userProfileEvent;
        this.LJI = targetUser;
        this.LJII = str;
        this.LJIIIIZZ = 3;
        this.LJIIIZ = newProfileUser;
        this.LJIIJ = dismiss;
        this.LJIIJJI = 3;
    }
}
