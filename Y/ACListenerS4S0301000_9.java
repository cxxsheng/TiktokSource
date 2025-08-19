package Y;

import X.C0GQU;
import X.C0XNL;
import X.C13384055n;
import X.C418540GMn;
import X.C419480GQd;
import X.C423420GcD;
import X.C423560GcR;
import X.C423680Gcd;
import X.InterfaceC419670GQw;
import X.InterfaceC420160GSt;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.servicimpl.aicreation.adapter.AIGCUgcFusionToolsQuickSelectorVerticalRVAdapter;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ACListenerS4S0301000_9 implements View.OnClickListener {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS4S0301000_9 aCListenerS4S0301000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS4S0301000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0301000_9.class.getName());
            LIZ$0(aCListenerS4S0301000_9, view);
        }
    }

    public static final void onClick$1(ACListenerS4S0301000_9 aCListenerS4S0301000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS4S0301000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0301000_9.class.getName());
            LIZ$1(aCListenerS4S0301000_9, view);
        }
    }

    public static final void onClick$2(ACListenerS4S0301000_9 aCListenerS4S0301000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS4S0301000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0301000_9.class.getName());
            LIZ$2(aCListenerS4S0301000_9, view);
        }
    }

    public static final void onClick$3(ACListenerS4S0301000_9 aCListenerS4S0301000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS4S0301000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0301000_9.class.getName());
            LIZ$3(aCListenerS4S0301000_9, view);
        }
    }

    public static final void onClick$4(ACListenerS4S0301000_9 aCListenerS4S0301000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS4S0301000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS4S0301000_9.class.getName());
            LIZ$4(aCListenerS4S0301000_9, view);
        }
    }

    public static void LIZ$0(ACListenerS4S0301000_9 aCListenerS4S0301000_9, View view) {
        String simpleName;
        String str;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0301000_9.l0)) {
            C0GQU c0gqu = ((AIGCUgcFusionToolsQuickSelectorVerticalRVAdapter) aCListenerS4S0301000_9.l1).a;
            String str2 = c0gqu.LIZIZ;
            String str3 = c0gqu.LIZJ;
            if (((InterfaceC419670GQw) aCListenerS4S0301000_9.l2) instanceof C419480GQd) {
                str = "aigc_role";
            } else {
                str = "album_pic";
            }
            AIGCMobUtils.LJJJJJL(aCListenerS4S0301000_9.i3, str2, str3, str);
            ((AIGCUgcFusionToolsQuickSelectorVerticalRVAdapter) aCListenerS4S0301000_9.l1).b.invoke((InterfaceC419670GQw) aCListenerS4S0301000_9.l2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0301000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.ada.AIGCUgcFusionToolsQuickSelectorVerticalRVAdapter$AIGCUgcFusionToolsQuickSelectorViewHolder$bind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_adapter_AIGCUgcFusionToolsQuickSelectorVerticalRVAdapter$AIGCUgcFusionToolsQuickSelectorViewHolder$bind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS4S0301000_9 aCListenerS4S0301000_9, View view) {
        String simpleName;
        if (!com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0301000_9.l0)) {
            C423420GcD c423420GcD = (C423420GcD) aCListenerS4S0301000_9.l1;
            Intrinsics.checkNotNull((Effect) aCListenerS4S0301000_9.l2);
            Effect effect = (Effect) aCListenerS4S0301000_9.l2;
            int i = aCListenerS4S0301000_9.i3;
            if (!C13384055n.LIZ(c423420GcD.l)) {
                C0GQU c0gqu = c423420GcD.b;
                String str = c0gqu.LIZLLL;
                String str2 = c0gqu.LIZIZ;
                String str3 = c0gqu.LJI;
                String name = c423420GcD.c.getName();
                long used_count = effect.getUsed_count();
                int i2 = i + 1;
                String effectId = effect.getEffectId();
                String effect_source_id = effect.getEffect_source_id();
                if (effect_source_id == null) {
                    effect_source_id = effect.getEffectId();
                }
                AIGCMobUtils.LJJIJLIJ(str, str2, str3, name, used_count, i2, effectId, effect_source_id, C418540GMn.LJIIJ(effect), null, null, C418540GMn.LJIJJLI(effect));
                c423420GcD.a.LLLIIIIL(effect, c423420GcD.c.getName());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0301000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.AICreationCreatePanelHistoryEffectAdapter$onBindViewHolder$lambda$3$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_AICreationCreatePanelHistoryEffectAdapter$onBindViewHolder$lambda$3$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS4S0301000_9 aCListenerS4S0301000_9, View view) {
        String simpleName;
        if (!com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0301000_9.l0)) {
            C423420GcD c423420GcD = (C423420GcD) aCListenerS4S0301000_9.l1;
            Intrinsics.checkNotNull((Effect) aCListenerS4S0301000_9.l2);
            Effect effect = (Effect) aCListenerS4S0301000_9.l2;
            int i = aCListenerS4S0301000_9.i3;
            if (!C13384055n.LIZ(c423420GcD.l)) {
                C0GQU c0gqu = c423420GcD.b;
                String str = c0gqu.LIZLLL;
                String str2 = c0gqu.LIZIZ;
                String str3 = c0gqu.LJI;
                String name = c423420GcD.c.getName();
                long used_count = effect.getUsed_count();
                int i2 = i + 1;
                String effectId = effect.getEffectId();
                String effect_source_id = effect.getEffect_source_id();
                if (effect_source_id == null) {
                    effect_source_id = effect.getEffectId();
                }
                AIGCMobUtils.LJJIJLIJ(str, str2, str3, name, used_count, i2, effectId, effect_source_id, C418540GMn.LJIIJ(effect), null, null, C418540GMn.LJIJJLI(effect));
                c423420GcD.a.LJJJJLI(effect, effect.getEffectId(), CollectionsKt__CollectionsKt.emptyList(), null, "aicreation_record_enter_from_tab", c423420GcD.c.getName(), null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0301000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.AICreationCreatePanelHistoryEffectAdapter$onBindViewHolder$lambda$3$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_servicimpl_aicreation_AICreationCreatePanelHistoryEffectAdapter$onBindViewHolder$lambda$3$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS4S0301000_9 aCListenerS4S0301000_9, View view) {
        String simpleName;
        if (!com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0301000_9.l0)) {
            C423560GcR c423560GcR = (C423560GcR) aCListenerS4S0301000_9.l1;
            String str = c423560GcR.f;
            String str2 = c423560GcR.d;
            String str3 = c423560GcR.h;
            String mobName = c423560GcR.a.getMobName();
            long used_count = ((C423680Gcd) aCListenerS4S0301000_9.l2).LIZ.getUsed_count();
            int i = aCListenerS4S0301000_9.i3 + 1;
            String effectId = ((C423680Gcd) aCListenerS4S0301000_9.l2).LIZ.getEffectId();
            String effect_source_id = ((C423680Gcd) aCListenerS4S0301000_9.l2).LIZ.getEffect_source_id();
            if (effect_source_id == null) {
                effect_source_id = ((C423680Gcd) aCListenerS4S0301000_9.l2).LIZ.getEffectId();
            }
            AIGCMobUtils.LJJIJLIJ(str, str2, str3, mobName, used_count, i, effectId, effect_source_id, C418540GMn.LJIIJ(((C423680Gcd) aCListenerS4S0301000_9.l2).LIZ), null, null, C418540GMn.LJIJJLI(((C423680Gcd) aCListenerS4S0301000_9.l2).LIZ));
            InterfaceC420160GSt interfaceC420160GSt = ((C423560GcR) aCListenerS4S0301000_9.l1).b;
            Effect effect = ((C423680Gcd) aCListenerS4S0301000_9.l2).LIZ;
            interfaceC420160GSt.LJJJJLI(effect, effect.getEffectId(), CollectionsKt__CollectionsKt.emptyList(), null, "aicreation_record_enter_from_tab", ((C423560GcR) aCListenerS4S0301000_9.l1).a.getMobName(), null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0301000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.AITemplateAdapter$onBindViewHolder$lambda$14$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_gamora_recorder_aicreation_AITemplateAdapter$onBindViewHolder$lambda$14$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS4S0301000_9 aCListenerS4S0301000_9, View view) {
        String simpleName;
        if (!com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS4S0301000_9.l0)) {
            C423560GcR c423560GcR = (C423560GcR) aCListenerS4S0301000_9.l1;
            String str = c423560GcR.f;
            String str2 = c423560GcR.d;
            String str3 = c423560GcR.h;
            String mobName = c423560GcR.a.getMobName();
            long used_count = ((C423680Gcd) aCListenerS4S0301000_9.l2).LIZ.getUsed_count();
            int i = aCListenerS4S0301000_9.i3 + 1;
            String effectId = ((C423680Gcd) aCListenerS4S0301000_9.l2).LIZ.getEffectId();
            String effect_source_id = ((C423680Gcd) aCListenerS4S0301000_9.l2).LIZ.getEffect_source_id();
            if (effect_source_id == null) {
                effect_source_id = ((C423680Gcd) aCListenerS4S0301000_9.l2).LIZ.getEffectId();
            }
            AIGCMobUtils.LJJIJLIJ(str, str2, str3, mobName, used_count, i, effectId, effect_source_id, C418540GMn.LJIIJ(((C423680Gcd) aCListenerS4S0301000_9.l2).LIZ), null, null, C418540GMn.LJIJJLI(((C423680Gcd) aCListenerS4S0301000_9.l2).LIZ));
            InterfaceC420160GSt interfaceC420160GSt = ((C423560GcR) aCListenerS4S0301000_9.l1).b;
            Effect effect = ((C423680Gcd) aCListenerS4S0301000_9.l2).LIZ;
            interfaceC420160GSt.LJJJJLI(effect, effect.getEffectId(), CollectionsKt__CollectionsKt.emptyList(), null, "aicreation_record_enter_from_tab", ((C423560GcR) aCListenerS4S0301000_9.l1).a.getMobName(), null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS4S0301000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.AITemplateAdapter$onBindViewHolder$lambda$22$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_gamora_recorder_aicreation_AITemplateAdapter$onBindViewHolder$lambda$22$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS4S0301000_9(Object obj, Object obj2, Object obj3, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.i3 = i;
    }
}
