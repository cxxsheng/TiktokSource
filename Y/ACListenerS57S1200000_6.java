package Y;

import X.C0CN9;
import X.InterfaceC1485280oe3;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel;
import com.bytedance.android.live.liveinteract.voicechat.emoji.panel.InteractEmojiPanelPresenter;
import com.bytedance.android.live.livepkaudience.emoji.BaseInteractEmojiPanel;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdk.user.UnFollowParams;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class ACListenerS57S1200000_6 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$2(ACListenerS57S1200000_6 aCListenerS57S1200000_6, DialogInterface dialogInterface, int i) {
        Set setMutableSetOf = SetsKt__SetsKt.mutableSetOf(aCListenerS57S1200000_6.s0);
        Set set = (Set) aCListenerS57S1200000_6.l2;
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                setMutableSetOf.add(it.next());
            }
        }
        Context context = (Context) aCListenerS57S1200000_6.l1;
        if (context != null) {
            KevaSpAopHook.getSharedPreferences(context, "pop_view_report_repo", 0).edit().putStringSet("custom_task_dismiss_check_key", setMutableSetOf).apply();
        }
    }

    public static final void onClick$0(ACListenerS57S1200000_6 aCListenerS57S1200000_6, DialogInterface dialogInterface, int i) {
        long followStatus;
        dialogInterface.dismiss();
        if (((IBaseUser) aCListenerS57S1200000_6.l1).getFollowInfo() == null) {
            return;
        }
        InteractEmojiPanelPresenter presenter = ((InteractEmojiPanel) aCListenerS57S1200000_6.l2).getPresenter();
        Context mContext = ((InteractEmojiPanel) aCListenerS57S1200000_6.l2).getMContext();
        Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) mContext;
        IFollowInfo followInfo = ((IBaseUser) aCListenerS57S1200000_6.l1).getFollowInfo();
        if (followInfo != null) {
            followStatus = followInfo.getFollowStatus();
        } else {
            followStatus = 0;
        }
        presenter.LJJJLZIJ(activity, (int) followStatus, ((IBaseUser) aCListenerS57S1200000_6.l1).getIdString(), aCListenerS57S1200000_6.s0, ((InteractEmojiPanel) aCListenerS57S1200000_6.l2).getRoom().getId());
        InteractEmojiPanelPresenter presenter2 = ((InteractEmojiPanel) aCListenerS57S1200000_6.l2).getPresenter();
        IRoom room = ((InteractEmojiPanel) aCListenerS57S1200000_6.l2).getRoom();
        String idString = ((IBaseUser) aCListenerS57S1200000_6.l1).getIdString();
        boolean zIsAnchor = ((InteractEmojiPanel) aCListenerS57S1200000_6.l2).isAnchor();
        presenter2.getClass();
        InteractEmojiPanelPresenter.LJJJJZI(room, false, idString, zIsAnchor);
    }

    public static final void onClick$1(ACListenerS57S1200000_6 aCListenerS57S1200000_6, DialogInterface dialogInterface, int i) {
        long j;
        dialogInterface.dismiss();
        if (((User) aCListenerS57S1200000_6.l1).getFollowInfo() == null) {
            return;
        }
        C0CN9 presenter = ((BaseInteractEmojiPanel) aCListenerS57S1200000_6.l2).getPresenter();
        Context mContext = ((BaseInteractEmojiPanel) aCListenerS57S1200000_6.l2).getMContext();
        Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) mContext;
        FollowInfo followInfo = ((User) aCListenerS57S1200000_6.l1).getFollowInfo();
        if (followInfo != null) {
            j = followInfo.followStatus;
        } else {
            j = 0;
        }
        int i2 = (int) j;
        String idStr = ((User) aCListenerS57S1200000_6.l1).getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
        String str = aCListenerS57S1200000_6.s0;
        long id = ((BaseInteractEmojiPanel) aCListenerS57S1200000_6.l2).getRoom().getId();
        presenter.getClass();
        if (!presenter.c) {
            InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
            UnFollowParams.BuilderForKt builderForKt = new UnFollowParams.BuilderForKt();
            builderForKt.setActivity(activity);
            builderForKt.setUserId(idStr);
            UnFollowParams.BuilderForKt builderForKt2 = builderForKt;
            builderForKt2.setFollowStatus(i2);
            builderForKt2.setFromLabel(str);
            builderForKt2.setExtraParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.PK_GUEST_INTERACT_PANEL));
            builderForKt2.setRoomId(id);
            interfaceC1485280oe3User.unFollow(builderForKt2.build()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(presenter, 486), 235), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(presenter, 487), 235));
        }
        C0CN9 presenter2 = ((BaseInteractEmojiPanel) aCListenerS57S1200000_6.l2).getPresenter();
        Room room = ((BaseInteractEmojiPanel) aCListenerS57S1200000_6.l2).getRoom();
        String idStr2 = ((User) aCListenerS57S1200000_6.l1).getIdStr();
        boolean zIsAnchor = ((BaseInteractEmojiPanel) aCListenerS57S1200000_6.l2).isAnchor();
        presenter2.getClass();
        C0CN9.LJJJJL(room, idStr2, false, zIsAnchor);
    }

    public ACListenerS57S1200000_6(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = obj;
        this.l2 = obj2;
    }
}
