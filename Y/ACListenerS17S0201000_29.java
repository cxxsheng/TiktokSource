package Y;

import X.AbstractC1387130m5k;
import X.AbstractC1387760m6l;
import X.C0S48;
import X.C0XNL;
import X.C1367070lZO;
import X.C1367150lZW;
import X.C1374850llw;
import X.C1387810m6q;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearSmoothScroller;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.importpipeline.ImportProcessor;
import com.ss.android.ugc.aweme.memories.importpipeline.MementoExtKt;
import com.ss.android.ugc.aweme.memories.publish.MemoriesDownloader;
import com.ss.android.ugc.aweme.memories.ui.adaptor.MemoriesAdapter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.jingxuan.preview.video.ExpandableButtonView;
import com.ss.android.ugc.jingxuan.preview.video.VideoPreviewScene;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes24.dex */
public class ACListenerS17S0201000_29 implements View.OnClickListener {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS17S0201000_29 aCListenerS17S0201000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS17S0201000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0201000_29.class.getName());
            LIZ$0(aCListenerS17S0201000_29, view);
        }
    }

    public static final void onClick$1(ACListenerS17S0201000_29 aCListenerS17S0201000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS17S0201000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0201000_29.class.getName());
            LIZ$1(aCListenerS17S0201000_29, view);
        }
    }

    public static final void onClick$2(ACListenerS17S0201000_29 aCListenerS17S0201000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS17S0201000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS17S0201000_29.class.getName());
            LIZ$2(aCListenerS17S0201000_29, view);
        }
    }

    public static void LIZ$2(ACListenerS17S0201000_29 aCListenerS17S0201000_29, View view) {
        String simpleName;
        int i = 0;
        ((C1367150lZW) aCListenerS17S0201000_29.l1).LIZ(false);
        C1367150lZW c1367150lZW = (C1367150lZW) aCListenerS17S0201000_29.l1;
        if (c1367150lZW.f != null) {
            final Context context = c1367150lZW.d.getContext();
            LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0lZZ
                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final int getHorizontalSnapPreference() {
                    return -1;
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final int getVerticalSnapPreference() {
                    return -1;
                }
            };
            C1367070lZO c1367070lZO = ((C1367150lZW) aCListenerS17S0201000_29.l1).g;
            int i2 = aCListenerS17S0201000_29.i2;
            if (c1367070lZO != null) {
                List<T> list = c1367070lZO.f3277m;
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    if (i3 >= list.size()) {
                        break;
                    }
                    if (i2 == i4) {
                        i = i3;
                        break;
                    } else {
                        if (((FilterBean) list.get(i3)).getName().equals("LINE")) {
                            i4++;
                        }
                        i3++;
                    }
                }
            }
            linearSmoothScroller.setTargetPosition(i);
            ((C1367150lZW) aCListenerS17S0201000_29.l1).f.startSmoothScroll(linearSmoothScroller);
        }
        EffectCategoryResponse effectCategoryResponse = (EffectCategoryResponse) ((ArrayList) ((C1367150lZW) aCListenerS17S0201000_29.l1).h).get(((C1374850llw) aCListenerS17S0201000_29.l0).LIZLLL);
        C1367150lZW c1367150lZW2 = (C1367150lZW) aCListenerS17S0201000_29.l1;
        if (c1367150lZW2.j != null && c1367150lZW2.i != null && effectCategoryResponse != null) {
            CreativeMonitorExperiment.LJII("click_filter_tab", new AObjectS197S0200000_29(aCListenerS17S0201000_29, effectCategoryResponse, 3));
        }
        ((C1374850llw) aCListenerS17S0201000_29.l0).LIZIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0201000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fi.FilterScrollerModule$3", "com_ss_android_ugc_aweme_filter_FilterScrollerModule$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS17S0201000_29 aCListenerS17S0201000_29, View view) {
        String simpleName;
        MemoriesAdapter memoriesAdapter = (MemoriesAdapter) aCListenerS17S0201000_29.l0;
        Memento item = (Memento) aCListenerS17S0201000_29.l1;
        memoriesAdapter.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        if (CollectionsKt___CollectionsKt.indexOf(memoriesAdapter.LLLLL(), item) >= 0) {
            MemoriesAdapter memoriesAdapter2 = (MemoriesAdapter) aCListenerS17S0201000_29.l0;
            final Memento item2 = (Memento) aCListenerS17S0201000_29.l1;
            memoriesAdapter2.getClass();
            Intrinsics.checkNotNullParameter(item2, "item");
            int iIndexOf = CollectionsKt___CollectionsKt.indexOf(memoriesAdapter2.LLLLL(), item2);
            memoriesAdapter2.LLLLL().remove(item2);
            memoriesAdapter2.notifyItemChanged(((ArrayList) memoriesAdapter2.f).indexOf(item2), "payload_update_select_status");
            C0S48 c0s48 = ImportProcessor.LJIILLIIL;
            String strLIZJ = MemoriesDataCenter.LIZJ();
            Intrinsics.checkNotNull(strLIZJ);
            c0s48.getClass();
            ImportProcessor importProcessorLIZ = C0S48.LIZ(strLIZJ);
            importProcessorLIZ.getClass();
            if (importProcessorLIZ.LIZIZ) {
                C1387810m6q c1387810m6q = importProcessorLIZ.LJ;
                c1387810m6q.getClass();
                c1387810m6q.LIZ.remove(item2);
                if (MementoExtKt.LIZIZ(item2)) {
                    importProcessorLIZ.LJIILL.setValue(importProcessorLIZ, ImportProcessor.LJIIZILJ[2], Integer.valueOf(importProcessorLIZ.LIZLLL() - 1));
                }
                if (MementoExtKt.LIZ(item2)) {
                    importProcessorLIZ.LJIILJJIL.setValue(importProcessorLIZ, ImportProcessor.LJIIZILJ[1], Integer.valueOf(importProcessorLIZ.LIZIZ() - 1));
                }
                importProcessorLIZ.LJFF(new AbstractC1387760m6l(item2) { // from class: X.0m65
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(item2);
                        Intrinsics.checkNotNullParameter(item2, "item");
                    }
                });
            }
            Iterator<Memento> it = memoriesAdapter2.LLLLL().iterator();
            int i = 0;
            while (it.hasNext()) {
                Memento next = it.next();
                int i2 = i + 1;
                if (i >= iIndexOf) {
                    memoriesAdapter2.notifyItemChanged(((ArrayList) memoriesAdapter2.f).indexOf(next), "payload_update_select_status");
                }
                i = i2;
            }
            memoriesAdapter2.i.LJI(new AbstractC1387130m5k(item2) { // from class: X.0m5l
                {
                    Intrinsics.checkNotNullParameter(item2, "target");
                }
            });
        } else {
            ((MemoriesAdapter) aCListenerS17S0201000_29.l0).LLLLLJLJLL((Memento) aCListenerS17S0201000_29.l1, aCListenerS17S0201000_29.i2);
            ReentrantLock reentrantLock = MemoriesDownloader.LIZJ;
            MemoriesDownloader.Companion.LIZIZ((Memento) aCListenerS17S0201000_29.l1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0201000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.ui.adaptor.MemoriesListViewHolder$initWidgets$1", "com_ss_android_ugc_aweme_memories_ui_adaptor_MemoriesListViewHolder$initWidgets$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS17S0201000_29 aCListenerS17S0201000_29, View view) {
        String simpleName;
        boolean z;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS17S0201000_29.l0)) {
            View view2 = (View) aCListenerS17S0201000_29.l0;
            ExpandableButtonView expandableButtonViewLLJJJ = ((VideoPreviewScene) aCListenerS17S0201000_29.l1).LLJJJ();
            if (expandableButtonViewLLJJJ != null && expandableButtonViewLLJJJ.getSelectedIndex() == aCListenerS17S0201000_29.i2) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                Function1<Float, Unit> function1 = ((VideoPreviewScene) aCListenerS17S0201000_29.l1).getUiActions().LJFF;
                Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.widget.Button");
                TextView textView = (TextView) view2;
                function1.invoke(Float.valueOf(Float.parseFloat(StringsKt__StringsJVMKt.replace$default(textView.getText().toString(), "x", "", false, 4, (Object) null))));
                ((VideoPreviewScene) aCListenerS17S0201000_29.l1).getUiActions().LJ.invoke(Float.valueOf(Float.parseFloat(StringsKt__StringsJVMKt.replace$default(textView.getText().toString(), "x", "", false, 4, (Object) null))));
                Object tag = textView.getTag();
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) tag).intValue();
                ExpandableButtonView expandableButtonViewLLJJJ2 = ((VideoPreviewScene) aCListenerS17S0201000_29.l1).LLJJJ();
                if (expandableButtonViewLLJJJ2 != null) {
                    if (expandableButtonViewLLJJJ2.g == iIntValue) {
                        expandableButtonViewLLJJJ2.LIZIZ();
                    } else {
                        expandableButtonViewLLJJJ2.g = iIntValue;
                        expandableButtonViewLLJJJ2.LIZ();
                        expandableButtonViewLLJJJ2.LIZJ();
                        expandableButtonViewLLJJJ2.LIZIZ();
                    }
                }
                View view3 = (View) ((VideoPreviewScene) aCListenerS17S0201000_29.l1).h.getValue();
                if (view3 != null) {
                    ViewExtensionsKt.makeGone(view3);
                }
            } else {
                Object tag2 = view2.getTag();
                Intrinsics.checkNotNull(tag2, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue2 = ((Integer) tag2).intValue();
                ExpandableButtonView expandableButtonViewLLJJJ3 = ((VideoPreviewScene) aCListenerS17S0201000_29.l1).LLJJJ();
                if (expandableButtonViewLLJJJ3 != null) {
                    if (expandableButtonViewLLJJJ3.g == iIntValue2) {
                        expandableButtonViewLLJJJ3.LIZIZ();
                    } else {
                        expandableButtonViewLLJJJ3.g = iIntValue2;
                        expandableButtonViewLLJJJ3.LIZ();
                        expandableButtonViewLLJJJ3.LIZJ();
                        expandableButtonViewLLJJJ3.LIZIZ();
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS17S0201000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.jin1.pre2.vi.VideoPreviewScene$initView$lambda$5$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_jingxuan_preview_video_VideoPreviewScene$initView$lambda$5$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS17S0201000_29(Object obj, Object obj2, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.i2 = i;
    }
}
