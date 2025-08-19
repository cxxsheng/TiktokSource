package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.following.group.groupDialog.ProfileAddGroupDialog;
import com.ss.android.ugc.aweme.following.ui.moreOption.option.ItemType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10xJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public class C19455410xJ extends AbstractViewOnClickListenerC19455010xF {
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    @Override // X.AbstractViewOnClickListenerC19455010xF
    public int LIZIZ() {
        return this.c;
    }

    @Override // X.AbstractViewOnClickListenerC19455010xF
    public int LIZJ() {
        return this.d;
    }

    @Override // X.AbstractViewOnClickListenerC19455010xF
    public final int LIZLLL() {
        return this.b;
    }

    @Override // X.AbstractViewOnClickListenerC19455010xF
    public final String getTag() {
        return this.e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19455410xJ(C19455710xM param) {
        super(param);
        Intrinsics.checkNotNullParameter(param, "param");
        this.b = R.string.__res_0x7f116f1e;
        this.c = R.drawable.__res_0x7f085020;
        this.d = R.color.TextPrimary;
        this.e = ItemType.EDIT_REMARK_NAME.getItem();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        C19455710xM c19455710xM = this.a;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ProfileAddGroupDialog(c19455710xM.LIZ, c19455710xM.LIZLLL.getUid(), this.a.LIZLLL.getSecUid(), this.a.LIZJ));
        this.a.LJ.invoke();
        Map<Integer, String> map = C19460310y6.LIZ;
        C19455710xM c19455710xM2 = this.a;
        String str = c19455710xM2.LIZJ;
        User user = c19455710xM2.LIZLLL;
        Intrinsics.checkNotNullParameter(user, "user");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
        eventMapBuilderNewBuilder.appendParam("relation_tag", C2245708kG.LIZ(Integer.valueOf(user.getFollowStatus())));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("join_follow_group_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "logSetupGroupOptionClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
    }
}
