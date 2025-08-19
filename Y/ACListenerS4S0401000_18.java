package Y;

import X.C0U9G;
import X.C0U9H;
import X.C0XNL;
import X.C1374850llw;
import X.C772210UAu;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateListScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class ACListenerS4S0401000_18 implements View.OnClickListener {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS4S0401000_18 aCListenerS4S0401000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS4S0401000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0401000_18.class.getName());
            LIZ$0(aCListenerS4S0401000_18, view);
        }
    }

    public static final void onClick$1(ACListenerS4S0401000_18 aCListenerS4S0401000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS4S0401000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0401000_18.class.getName());
            LIZ$1(aCListenerS4S0401000_18, view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$0(ACListenerS4S0401000_18 aCListenerS4S0401000_18, View view) {
        String simpleName;
        Object next;
        RecyclerView.LayoutManager layoutManager;
        LinearLayoutManager linearLayoutManager;
        Iterator it = ((List) aCListenerS4S0401000_18.l0).iterator();
        while (true) {
            simpleName = null;
            if (it.hasNext()) {
                next = it.next();
                if (((C0U9H) next).LJ) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0U9H c0u9h = (C0U9H) next;
        if (c0u9h != null) {
            c0u9h.LJ = false;
        }
        ((C0U9H) ((List) aCListenerS4S0401000_18.l0).get(aCListenerS4S0401000_18.i4)).LJ = true;
        C1374850llw tabAt = ((StyleTabLayout) aCListenerS4S0401000_18.l1).getTabAt(aCListenerS4S0401000_18.i4);
        if (tabAt != null && !tabAt.LIZ()) {
            List<C0U9G> list = ((C0U9H) aCListenerS4S0401000_18.l2).LIZJ;
            if (list != null && !list.isEmpty()) {
                StyleTabLayout styleTabLayout = (StyleTabLayout) aCListenerS4S0401000_18.l1;
                styleTabLayout.selectTab(styleTabLayout.getTabAt(aCListenerS4S0401000_18.i4));
                C772210UAu c772210UAu = ((InfiniTemplateListScene) aCListenerS4S0401000_18.l3).f13404t;
                if (c772210UAu != null) {
                    c772210UAu.b = ((C0U9H) aCListenerS4S0401000_18.l2).LIZJ;
                    c772210UAu.notifyDataSetChanged();
                }
                List<C0U9G> list2 = ((C0U9H) aCListenerS4S0401000_18.l2).LIZJ;
                if (list2 != null) {
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        ((C0U9G) it2.next()).LJI = false;
                    }
                }
                RecyclerView recyclerView = ((InfiniTemplateListScene) aCListenerS4S0401000_18.l3).g;
                if (recyclerView != null) {
                    layoutManager = recyclerView.getLayoutManager();
                } else {
                    layoutManager = null;
                }
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    C0U9H c0u9h2 = (C0U9H) aCListenerS4S0401000_18.l2;
                    linearLayoutManager.scrollToPositionWithOffset(c0u9h2.LJI, c0u9h2.LJFF);
                }
                final InfiniTemplateListScene infiniTemplateListScene = (InfiniTemplateListScene) aCListenerS4S0401000_18.l3;
                infiniTemplateListScene.postDelay(500L, new Runnable() { // from class: X.0U9e
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        infiniTemplateListScene.doTrace();
                    }
                });
            } else {
                StyleTabLayout styleTabLayout2 = (StyleTabLayout) aCListenerS4S0401000_18.l1;
                styleTabLayout2.selectTab(styleTabLayout2.getTabAt(aCListenerS4S0401000_18.i4));
                ((InfiniTemplateListScene) aCListenerS4S0401000_18.l3).getUiActions().LJIIIZ.invoke(((List) aCListenerS4S0401000_18.l0).get(aCListenerS4S0401000_18.i4));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0401000_18.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ima1.ui.InfiniTemplateListScene$addTab$1$1$1", "com_ss_android_ugc_aweme_tools_infini_imagetemplate_ui_InfiniTemplateListScene$addTab$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$1(ACListenerS4S0401000_18 aCListenerS4S0401000_18, View view) {
        String simpleName;
        Object next;
        RecyclerView.LayoutManager layoutManager;
        LinearLayoutManager linearLayoutManager;
        Iterator it = ((List) aCListenerS4S0401000_18.l0).iterator();
        while (true) {
            simpleName = null;
            if (it.hasNext()) {
                next = it.next();
                if (((C0U9H) next).LJ) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0U9H c0u9h = (C0U9H) next;
        if (c0u9h != null) {
            c0u9h.LJ = false;
        }
        ((C0U9H) ((List) aCListenerS4S0401000_18.l0).get(aCListenerS4S0401000_18.i4)).LJ = true;
        C1374850llw tabAt = ((StyleTabLayout) aCListenerS4S0401000_18.l1).getTabAt(aCListenerS4S0401000_18.i4);
        if (tabAt != null && !tabAt.LIZ()) {
            C0U9H c0u9h2 = (C0U9H) aCListenerS4S0401000_18.l2;
            c0u9h2.LJ = true;
            List<C0U9G> list = c0u9h2.LIZJ;
            if (list != null && !list.isEmpty()) {
                StyleTabLayout styleTabLayout = (StyleTabLayout) aCListenerS4S0401000_18.l1;
                styleTabLayout.selectTab(styleTabLayout.getTabAt(aCListenerS4S0401000_18.i4));
                C772210UAu c772210UAu = ((InfiniTemplateListScene) aCListenerS4S0401000_18.l3).f13404t;
                if (c772210UAu != null) {
                    c772210UAu.b = ((C0U9H) aCListenerS4S0401000_18.l2).LIZJ;
                    c772210UAu.notifyDataSetChanged();
                }
                List<C0U9G> list2 = ((C0U9H) aCListenerS4S0401000_18.l2).LIZJ;
                if (list2 != null) {
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        ((C0U9G) it2.next()).LJI = false;
                    }
                }
                RecyclerView recyclerView = ((InfiniTemplateListScene) aCListenerS4S0401000_18.l3).g;
                if (recyclerView != null) {
                    layoutManager = recyclerView.getLayoutManager();
                } else {
                    layoutManager = null;
                }
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    C0U9H c0u9h3 = (C0U9H) aCListenerS4S0401000_18.l2;
                    linearLayoutManager.scrollToPositionWithOffset(c0u9h3.LJI, c0u9h3.LJFF);
                }
                final InfiniTemplateListScene infiniTemplateListScene = (InfiniTemplateListScene) aCListenerS4S0401000_18.l3;
                infiniTemplateListScene.postDelay(500L, new Runnable() { // from class: X.0U9f
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        infiniTemplateListScene.doTrace();
                    }
                });
            } else {
                StyleTabLayout styleTabLayout2 = (StyleTabLayout) aCListenerS4S0401000_18.l1;
                styleTabLayout2.selectTab(styleTabLayout2.getTabAt(aCListenerS4S0401000_18.i4));
                ((InfiniTemplateListScene) aCListenerS4S0401000_18.l3).getUiActions().LJIIIZ.invoke(((List) aCListenerS4S0401000_18.l0).get(aCListenerS4S0401000_18.i4));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0401000_18.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ima1.ui.InfiniTemplateListScene$addTab$1$2$1$1", "com_ss_android_ugc_aweme_tools_infini_imagetemplate_ui_InfiniTemplateListScene$addTab$1$2$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS4S0401000_18(List list, List<C0U9H> list2, int i, StyleTabLayout styleTabLayout, C0U9H c0u9h, InfiniTemplateListScene infiniTemplateListScene) {
        this.$t = infiniTemplateListScene;
        this.l0 = list;
        this.i4 = list2;
        this.l1 = i;
        this.l2 = styleTabLayout;
        this.l3 = c0u9h;
    }
}
