package Y;

import X.C0GP7;
import X.C0GUD;
import X.C0GUE;
import X.C0XNL;
import X.C1331190kdW;
import X.C419680GQx;
import X.C420180GSv;
import X.C423560GcR;
import X.C676260QXt;
import X.C677850Qbc;
import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionRecommendKeywordExpr;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.MediaSourceButtonStruct;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.keywords.RecommendKeywordUIManager;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.view.LoraHistoryListAdapter;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitSwitchAvatarView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ACListenerS10S0300000_9 implements View.OnClickListener {
    public final int $t;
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

    public static final void onClick$0(ACListenerS10S0300000_9 aCListenerS10S0300000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS10S0300000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0300000_9.class.getName());
            LIZ$0(aCListenerS10S0300000_9, view);
        }
    }

    public static final void onClick$1(ACListenerS10S0300000_9 aCListenerS10S0300000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS10S0300000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0300000_9.class.getName());
            LIZ$1(aCListenerS10S0300000_9, view);
        }
    }

    public static final void onClick$2(ACListenerS10S0300000_9 aCListenerS10S0300000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS10S0300000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0300000_9.class.getName());
            LIZ$2(aCListenerS10S0300000_9, view);
        }
    }

    public static final void onClick$3(ACListenerS10S0300000_9 aCListenerS10S0300000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS10S0300000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0300000_9.class.getName());
            LIZ$3(aCListenerS10S0300000_9, view);
        }
    }

    public static final void onClick$4(ACListenerS10S0300000_9 aCListenerS10S0300000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS10S0300000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS10S0300000_9.class.getName());
            LIZ$4(aCListenerS10S0300000_9, view);
        }
    }

    public static void LIZ$0(ACListenerS10S0300000_9 aCListenerS10S0300000_9, View view) {
        String simpleName;
        aCListenerS10S0300000_9.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            String strLIZ = ((C1331190kdW) aCListenerS10S0300000_9.l0).f3206m.LIZ(Integer.valueOf(((MediaSourceButtonStruct) aCListenerS10S0300000_9.l1).getButtonType()), ((MediaSourceButtonStruct) aCListenerS10S0300000_9.l1).getAid());
            if (strLIZ.length() != 0 || (strLIZ = ((MediaSourceButtonStruct) aCListenerS10S0300000_9.l1).getSchema()) != null) {
                ((C1331190kdW) aCListenerS10S0300000_9.l0).LJJII(((MediaSourceButtonStruct) aCListenerS10S0300000_9.l1).getAid(), Integer.valueOf(((MediaSourceButtonStruct) aCListenerS10S0300000_9.l1).getButtonType()), strLIZ, (Challenge) aCListenerS10S0300000_9.l2);
                if (((MediaSourceButtonStruct) aCListenerS10S0300000_9.l1).isBuy()) {
                    ((C1331190kdW) aCListenerS10S0300000_9.l0).LJJI((Challenge) aCListenerS10S0300000_9.l2, "click_media_ticket", false);
                } else {
                    ((C1331190kdW) aCListenerS10S0300000_9.l0).LJJI((Challenge) aCListenerS10S0300000_9.l2, "click_play_media", true);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S0300000_9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.he.w.PlayableMediaWidget$bindButton$1", "com_ss_android_ugc_aweme_challenge_ui_header_widget_PlayableMediaWidget$bindButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS10S0300000_9 aCListenerS10S0300000_9, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS10S0300000_9.l0)) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((RecyclerView.ViewHolder) aCListenerS10S0300000_9.l1).itemView.getContext(), "//tools/ai_creation/add");
            smartRouteBuildRoute.withParam("force_dark", true);
            smartRouteBuildRoute.withParam("aigc_create_way", "create_page_card");
            smartRouteBuildRoute.withParam("enter_from", ((C423560GcR) aCListenerS10S0300000_9.l2).e);
            smartRouteBuildRoute.withParam("shoot_way", ((C423560GcR) aCListenerS10S0300000_9.l2).d);
            smartRouteBuildRoute.withParam("shoot_enter_from", ((C423560GcR) aCListenerS10S0300000_9.l2).f);
            smartRouteBuildRoute.withParam("shoot_mode", ((C423560GcR) aCListenerS10S0300000_9.l2).g);
            smartRouteBuildRoute.open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S0300000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.AITemplateAdapter$onBindViewHolder$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_gamora_recorder_aicreation_AITemplateAdapter$onBindViewHolder$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS10S0300000_9 aCListenerS10S0300000_9, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS10S0300000_9.l0)) {
            if (((LoraMultiPortraitSwitchAvatarView) aCListenerS10S0300000_9.l1).c) {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((Context) aCListenerS10S0300000_9.l2, "//tools/ai_creation/lora/multi/portrait/switch");
                smartRouteBuildRoute.withParam("enter_from", ((LoraMultiPortraitSwitchAvatarView) aCListenerS10S0300000_9.l1).f);
                smartRouteBuildRoute.withParam("ai_entrance", ((LoraMultiPortraitSwitchAvatarView) aCListenerS10S0300000_9.l1).d);
                smartRouteBuildRoute.withParam("aigc_type", ((LoraMultiPortraitSwitchAvatarView) aCListenerS10S0300000_9.l1).g);
                AiPortraitModelListResponse aiPortraitModelListResponse = ((LoraMultiPortraitSwitchAvatarView) aCListenerS10S0300000_9.l1).b;
                if (!(aiPortraitModelListResponse instanceof Parcelable)) {
                    aiPortraitModelListResponse = null;
                }
                smartRouteBuildRoute.withParam("ai_creation_multi_lora_portrait_data", (Parcelable) aiPortraitModelListResponse);
                smartRouteBuildRoute.withParam("force_dark", true);
                smartRouteBuildRoute.open();
            } else {
                SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute((Context) aCListenerS10S0300000_9.l2, "//tools/ai_creation/portrait");
                smartRouteBuildRoute2.withParam("enter_from", ((LoraMultiPortraitSwitchAvatarView) aCListenerS10S0300000_9.l1).f);
                smartRouteBuildRoute2.withParam("shoot_way", ((LoraMultiPortraitSwitchAvatarView) aCListenerS10S0300000_9.l1).e);
                AiPortraitModelListResponse aiPortraitModelListResponse2 = ((LoraMultiPortraitSwitchAvatarView) aCListenerS10S0300000_9.l1).b;
                if (!(aiPortraitModelListResponse2 instanceof Parcelable)) {
                    aiPortraitModelListResponse2 = null;
                }
                smartRouteBuildRoute2.withParam("ai_creation_multi_lora_portrait_data", (Parcelable) aiPortraitModelListResponse2);
                smartRouteBuildRoute2.open();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S0300000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.multi_portrait.LoraMultiPortraitSwitchAvatarView$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_gamora_recorder_aicreation_multi_portrait_LoraMultiPortraitSwitchAvatarView$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS10S0300000_9 aCListenerS10S0300000_9, View view) {
        int i;
        String simpleName;
        if (((C0GUE) aCListenerS10S0300000_9.l0).a.isChecked()) {
            C0GUD c0gud = (C0GUD) aCListenerS10S0300000_9.l1;
            C0GUE c0gue = (C0GUE) aCListenerS10S0300000_9.l0;
            C419680GQx c419680GQx = (C419680GQx) aCListenerS10S0300000_9.l2;
            c0gud.getClass();
            c419680GQx.LIZLLL = false;
            c0gue.a.setChecked(false);
            c0gud.b.LJFF.invoke(c419680GQx, Integer.valueOf(c0gue.getAdapterPosition()));
        } else {
            C0GUD c0gud2 = (C0GUD) aCListenerS10S0300000_9.l1;
            C0GUE c0gue2 = (C0GUE) aCListenerS10S0300000_9.l0;
            C419680GQx c419680GQx2 = (C419680GQx) aCListenerS10S0300000_9.l2;
            List<C419680GQx> currentList = c0gud2.b.LIZIZ.a.getCurrentList();
            Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
            if ((currentList instanceof Collection) && currentList.isEmpty()) {
                i = 0;
            } else {
                Iterator<T> it = currentList.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((C419680GQx) it.next()).LIZLLL && (i = i + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
            Lazy lazy = AigcUgcFusionRecommendKeywordExpr.LIZIZ;
            if (i >= ((C420180GSv) lazy.getValue()).LIZ()) {
                RecommendKeywordUIManager recommendKeywordUIManager = c0gud2.b;
                Context context = c0gue2.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                String strLIZIZ = ((C420180GSv) lazy.getValue()).LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                recommendKeywordUIManager.getClass();
                C677850Qbc c677850Qbc = new C677850Qbc();
                c677850Qbc.LIZ.LIZ = strLIZIZ;
                c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                CreativeStyleToastFactory.LIZ(context, c677850Qbc).show();
            } else {
                c419680GQx2.LIZLLL = true;
                c0gue2.a.setChecked(true);
                c0gud2.b.LJ.invoke(c419680GQx2, Integer.valueOf(c0gue2.getAdapterPosition()));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS10S0300000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.fus.keywords.RecommendKeywordUIManager$RecommendKeywordAdapter$bindKeywordToViewHolder$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_fusion_keywords_RecommendKeywordUIManager$RecommendKeywordAdapter$bindKeywordToViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0657  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0310  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$2(Y.ACListenerS10S0300000_9 r39, android.view.View r40) {
        /*
            Method dump skipped, instructions count: 1743
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS10S0300000_9.LIZ$2(Y.ACListenerS10S0300000_9, android.view.View):void");
    }

    public ACListenerS10S0300000_9(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS10S0300000_9(C0GP7 c0gp7, C0GP7<AigcGenerationStruct> c0gp72, LoraHistoryListAdapter loraHistoryListAdapter, int i, RecyclerView.ViewHolder viewHolder) {
        this.$t = viewHolder;
        this.l0 = c0gp7;
        this.l1 = c0gp72;
        this.l2 = i;
    }
}
