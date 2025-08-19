package X;

import X.C0XNL;
import Y.ACListenerS48S0100000_11;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostFlavorUIService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.titlemenu.MenuDialogService;
import com.minigame.merge.miniapp.titlemenu.MenuItemEventType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS115S0101000_11;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J8q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C491370J8q extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final BdpAppContext a;
    public final List<Object> b;
    public final Set<Integer> c;
    public final Function2<Integer, Boolean, Unit> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i >= this.b.size()) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2546, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "from(parent.context)\n   …hare_more, parent, false)");
            return new RecyclerView.ViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0J0a
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS48S0100000_11(this, 26));
                    C482310Ip0.LJJIIZ(this.a, "mp_more_selected_btn_show", MenuItemEventType.QUICK_SHARE_MORE.getTypeName(), ((MenuDialogService) this.a.getService(MenuDialogService.class)).getMenuDialog().getShowAllBtn());
                }
            };
        }
        return new C491380J8r(this, ((BdpHostFlavorUIService) BdpManager.getInst().getService(BdpHostFlavorUIService.class)).createContactView(parent));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof C491380J8r) {
            final C491380J8r c491380J8r = (C491380J8r) viewHolder;
            View view = c491380J8r.itemView;
            final C491370J8q c491370J8q = c491380J8r.b;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: com.minigame.merge.miniapp.titlemenu.view.ContactListAdapter$ContactViewHolder$bindData$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ContactListAdapter$ContactViewHolder$bindData$1.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ContactListAdapter$ContactViewHolder$bindData$1 contactListAdapter$ContactViewHolder$bindData$1, View view2) {
                    String simpleName;
                    c491380J8r.a.onClick(new ALambdaS115S0101000_11(c491370J8q, i, 1));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(contactListAdapter$ContactViewHolder$bindData$1.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.v.ContactListAdapter$ContactViewHolder$bindData$1", "com_minigame_merge_miniapp_titlemenu_view_ContactListAdapter$ContactViewHolder$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            if (c491380J8r.itemView.getResources().getConfiguration().orientation == 2) {
                c491380J8r.a.setMaxContactNameLines(1);
            }
            c491380J8r.a.updateData(c491380J8r.b.b.get(i));
            c491380J8r.a.updateSelectedStatus(c491380J8r.b.c.contains(Integer.valueOf(i)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C491370J8q(BdpAppContext appContext, List<Object> mContactList, Set<Integer> mSelectedContactIndex, Function2<? super Integer, ? super Boolean, Unit> selectContactListener) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(mContactList, "mContactList");
        Intrinsics.checkNotNullParameter(mSelectedContactIndex, "mSelectedContactIndex");
        Intrinsics.checkNotNullParameter(selectContactListener, "selectContactListener");
        this.a = appContext;
        this.b = mContactList;
        this.c = mSelectedContactIndex;
        this.d = selectContactListener;
    }
}
