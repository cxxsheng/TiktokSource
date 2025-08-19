package X;

import Y.ACListenerS75S0100000_38;
import Y.AObjectS175S0100000_38;
import Y.AObjectS327S0100000_38;
import Y.AObjectS516S0100000_38;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.dux.popover.menu.DuxPopoverEntranceMenuView;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.contact.adapter.holder.AddMateStateHandler;
import com.ss.android.ugc.aweme.contact.adapter.holder.AddedStateHandler;
import com.ss.android.ugc.aweme.contact.adapter.holder.CheckingStateHandler;
import com.ss.android.ugc.aweme.contact.adapter.holder.FollowStateHandler;
import com.ss.android.ugc.aweme.contact.adapter.holder.NeedCheckStateHandler;
import com.ss.android.ugc.aweme.contact.adapter.holder.NoneStateHandler;
import com.ss.android.ugc.aweme.contact.adapter.holder.UnKnownStateHandler;
import com.ss.android.ugc.aweme.contact.adapter.holder.rightbtn.ContactCellRightBtnModule;
import com.ss.android.ugc.aweme.friends.model.RecommendReasonRevealParams;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.10b7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19317810b7<T extends User> extends RecyclerView.ViewHolder {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f3942m = 0;
    public ViewModelStoreOwner a;
    public final Context b;
    public T c;
    public final AvatarImageWithVerify d;
    public final TextView e;
    public final TextView f;
    public final ViewGroup g;
    public C19317010az<T> h;
    public final String i;
    public final HashMap<String, Boolean> j;
    public final ContactCellRightBtnModule k;
    public final C0ITM l;

    public final void i2() {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "phone_number");
        eventMapBuilderNewBuilder.appendParam("to_user_id", this.c.getUid());
        if (!TextUtils.equals(this.i, "trans_layer_add_friends") && !TextUtils.equals(this.i, "share_add_friends")) {
            str = "find_friends";
        } else {
            str = this.i;
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_remove_friend", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.contact.adapter.ContactsViewHolder", "com.ss.android.ugc.aweme.contact.adapter.ContactsViewHolder", "mobRemoveFriends", "()V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k2() {
        boolean z;
        Object next;
        InterfaceC19318110bA unKnownStateHandler;
        C0ITM c0itm = this.l;
        T user = this.c;
        c0itm.getClass();
        Intrinsics.checkNotNullParameter(user, "user");
        String uid = user.getUid();
        if (uid != null && !StringsKt__StringsKt.isBlank(uid)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            unKnownStateHandler = new UnKnownStateHandler();
        } else {
            Iterator it = ((ArrayList) c0itm.LIZ).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((InterfaceC19318110bA) next).LIZJ(user)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            unKnownStateHandler = (InterfaceC19318110bA) next;
            if (unKnownStateHandler == null) {
                unKnownStateHandler = new UnKnownStateHandler();
            }
        }
        ContactCellRightBtnModule contactCellRightBtnModule = this.k;
        if (contactCellRightBtnModule != null) {
            T t2 = this.c;
            ViewModelStoreOwner viewModelStoreOwner = this.a;
            if (t2 != null) {
                contactCellRightBtnModule.LJ = t2;
                contactCellRightBtnModule.LJFF = unKnownStateHandler;
                String uid2 = t2.getUid();
                if (viewModelStoreOwner != null && uid2 != null) {
                    C0IT7 c0it7 = (C0IT7) new ViewModelProvider(viewModelStoreOwner).get(C0IT7.class);
                    c0it7.getClass();
                    if (!c0it7.a.containsKey(uid2) || !Intrinsics.areEqual(((LinkedHashMap) c0it7.a).get(uid2), unKnownStateHandler.getClass())) {
                        unKnownStateHandler.LIZLLL(new C1918500zun(t2));
                    }
                    c0it7.a.put(uid2, unKnownStateHandler.getClass());
                }
                unKnownStateHandler.LIZIZ(t2);
                C1919840zwx c1919840zwx = unKnownStateHandler.LJ().LIZ;
                ViewExtentionKt.LIZIZ(contactCellRightBtnModule.LIZIZ, c1919840zwx.LIZ);
                if (c1919840zwx.LIZ) {
                    contactCellRightBtnModule.LIZIZ.LJIIIZ(t2.getFollowStatus(), t2.getFollowerStatus());
                }
                C19317910b8 c19317910b8 = unKnownStateHandler.LJ().LIZIZ;
                contactCellRightBtnModule.LIZJ.setClickable(c19317910b8.LJFF);
                ViewExtentionKt.LIZIZ(contactCellRightBtnModule.LIZJ, c19317910b8.LIZ);
                contactCellRightBtnModule.LIZJ.setText(c19317910b8.LIZIZ);
                contactCellRightBtnModule.LIZJ.setGravity(c19317910b8.LIZJ);
                contactCellRightBtnModule.LIZJ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contactCellRightBtnModule.LIZLLL, c19317910b8.LIZLLL));
                Integer num = c19317910b8.LJ;
                if (num == null) {
                    contactCellRightBtnModule.LIZJ.setBackground(null);
                } else {
                    contactCellRightBtnModule.LIZJ.setBackgroundResource(num.intValue());
                }
            }
        }
    }

    public final void h2(User user) {
        if (this.e != null) {
            String strLJIJJLI = C19391710n2.LIZIZ.LJIJJLI(user.recommendTemplate, user.getThirdName(), user.recommendReasonData, new RecommendReasonRevealParams(user));
            if (!TextUtils.isEmpty(user.getRemarkName())) {
                strLJIJJLI = user.getRemarkName();
            }
            this.e.setText(strLJIJJLI);
        }
    }

    public final void j2(String str) {
        T t2 = this.c;
        if (t2 != null && !TextUtils.isEmpty(t2.getUid())) {
            MobClickHelper.onEvent(this.b, str, "phone_number", this.c.getUid(), 0L);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "phone_number");
            eventMapBuilderNewBuilder.appendParam("enter_method", str);
            eventMapBuilderNewBuilder.appendParam("to_user_id", this.c.getUid());
            eventMapBuilderNewBuilder.appendParam("relation_tag", this.c.getFollowStatus());
            eventMapBuilderNewBuilder.appendParam("author_id", "");
            eventMapBuilderNewBuilder.appendParam("group_id", "");
            eventMapBuilderNewBuilder.appendParam("request_id", "");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.contact.adapter.ContactsViewHolder", "com.ss.android.ugc.aweme.contact.adapter.ContactsViewHolder", "onCellClick", "(Ljava/lang/String;)V", "0");
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.b, "aweme://user/profile/");
            smartRouteBuildRoute.withParam("uid", this.c.getUid());
            smartRouteBuildRoute.withParam("sec_user_id", this.c.getSecUid());
            smartRouteBuildRoute.withParam("from_discover", "phone_number");
            smartRouteBuildRoute.withParam("enter_from", "phone_number");
            smartRouteBuildRoute.withParam("extra_follow_from_familiar_path", 2);
            smartRouteBuildRoute.open();
        }
    }

    public C19317810b7(View view, String str, HashMap<String, Boolean> map, InterfaceC19317610b5 interfaceC19317610b5) {
        String str2;
        List listMutableListOf;
        super(view);
        C0ITM c0itm = new C0ITM();
        this.l = c0itm;
        Context context = view.getContext();
        this.b = context;
        this.i = str;
        this.j = map;
        AvatarImageWithVerify avatarImageWithVerify = (AvatarImageWithVerify) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_avatar);
        this.d = avatarImageWithVerify;
        final ViewGroup.LayoutParams layoutParams = avatarImageWithVerify.getLayoutParams();
        layoutParams.width = UnitUtils.dp2px(56.0d);
        layoutParams.height = UnitUtils.dp2px(56.0d);
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.10bB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b.d, layoutParams);
            }
        });
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3pz_res_0x7f0ac0e0);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3o__res_0x7f0ac0c2);
        FollowUserButton followUserButton = (FollowUserButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3o9_res_0x7f0ac0c0);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3ph_res_0x7f0ac0cc);
        if (!TextUtils.equals(str, "trans_layer_add_friends") && !TextUtils.equals(str, "share_add_friends")) {
            str2 = "find_friends";
        } else {
            str2 = str;
        }
        C19318510bE c19318510bE = new C19318510bE(context, followUserButton, textView, str, str2, interfaceC19317610b5);
        C19304110Xk c19304110Xk = new C19304110Xk(c19318510bE);
        int iLIZ = C19317410b3.LIZ();
        if (iLIZ != 1) {
            if (iLIZ != 2) {
                if (iLIZ != 3) {
                    if (RelationService.INSTANCE.abService().LJJIII()) {
                        listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new FollowStateHandler(c19304110Xk));
                    } else {
                        listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new NoneStateHandler());
                    }
                } else {
                    listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new CheckingStateHandler(), new AddMateStateHandler(), new NeedCheckStateHandler(), new AddedStateHandler(), new FollowStateHandler(c19304110Xk));
                }
            } else {
                listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new FollowStateHandler(c19304110Xk));
            }
        } else {
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new CheckingStateHandler(), new AddMateStateHandler(), new NeedCheckStateHandler(), new AddedStateHandler(), new NoneStateHandler());
        }
        ((ArrayList) c0itm.LIZ).addAll(listMutableListOf);
        Iterator it = ((ArrayList) c0itm.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC19318110bA) it.next()).onCreate();
        }
        ContactCellRightBtnModule contactCellRightBtnModule = new ContactCellRightBtnModule(c19318510bE);
        this.k = contactCellRightBtnModule;
        contactCellRightBtnModule.LIZ();
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jmd);
        this.g = viewGroup;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new ACListenerS75S0100000_38(this, 4));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, new ACListenerS75S0100000_38(this, 5));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS75S0100000_38(this, 6));
        C08CQ c08cqLIZ = C08CP.LIZ(new AObjectS327S0100000_38((C19317810b7) this, 3));
        if (this.b instanceof LifecycleOwner) {
            C1DCZ.LIZIZ.LIZIZ().LIZ().LIZ(new C103Q((LifecycleOwner) this.b, "contact_holder"), new AObjectS327S0100000_38((C19317810b7) this, 4));
        }
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJIIZILJ(c08cqLIZ, new AObjectS175S0100000_38(this, 20));
        iUserService.LJJJ(c08cqLIZ, new AObjectS175S0100000_38(this, 21));
        iUserService.LJJIIJ(c08cqLIZ, new AObjectS175S0100000_38(this, 22));
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewGroup, new View.OnLongClickListener() { // from class: X.0hlc
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r7v1, types: [T, com.bytedance.dux.popover.DuxPopover] */
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) throws Throwable {
                    Context context2;
                    Activity activityLIZ;
                    C19317810b7 c19317810b7 = this.a;
                    c19317810b7.getClass();
                    C1220900hld c1220900hld = new Object() { // from class: X.0hld
                    };
                    ViewGroup viewGroup2 = c19317810b7.g;
                    AObjectS516S0100000_38 aObjectS516S0100000_38 = new AObjectS516S0100000_38(c19317810b7, 2);
                    c1220900hld.getClass();
                    if (viewGroup2 != null && (activityLIZ = C0WV9.LIZ((context2 = viewGroup2.getContext()))) != null) {
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        ALambdaS854S0100000_23 aLambdaS854S0100000_23 = new ALambdaS854S0100000_23(objectRef, (Ref.ObjectRef<DuxPopover>) 305);
                        DuxPopover.Builder builder = new DuxPopover.Builder(activityLIZ);
                        builder.setUseDefaultView(false);
                        builder.LIZIZ = true;
                        builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f06012a));
                        builder.LJJIIJZLJL = true;
                        builder.setAutoDismissDelayMillis(Long.MIN_VALUE);
                        Intrinsics.checkNotNull(context2);
                        DuxPopoverEntranceMenuView.Builder builder2 = new DuxPopoverEntranceMenuView.Builder(context2);
                        builder2.LJ = Boolean.TRUE;
                        builder2.LIZ("移除", Integer.valueOf(R.drawable.__res_0x7f082f61), new ALambdaS477S0200000_4(aObjectS516S0100000_38, (Function0<Unit>) aLambdaS854S0100000_23, (Function0<Unit>) 14));
                        DuxPopoverEntranceMenuView duxPopoverEntranceMenuViewLIZJ = builder2.LIZJ();
                        duxPopoverEntranceMenuViewLIZJ.setElevation(100.0f);
                        builder.setView(duxPopoverEntranceMenuViewLIZJ);
                        builder.LIZ(80);
                        ?? Build = builder.build();
                        objectRef.element = Build;
                        PopoverHelper.LIZ.showPopoverSmartly(Build, viewGroup2, 48, true, 0.0f, 0, 0, false);
                    }
                    return true;
                }
            });
        }
    }
}
