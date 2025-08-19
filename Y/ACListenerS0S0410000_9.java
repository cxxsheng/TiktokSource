package Y;

import X.C0TGO;
import X.C0XNL;
import X.C746740TAv;
import X.C747100TCf;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment;
import com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment$gotoRecord$1;
import com.ss.android.ugc.aweme.challenge.ui.dialog.NationalTaskDialog;
import com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.cocreate.CoCreateModuleNew;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.CoCreatorEditActivity;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.ICoCreatorEditActivityLauncher$PageParam;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoSettingDataStruct;
import com.ss.android.ugc.aweme.shortvideo.cocreate.util.CoCreateMob;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.creative.PublishModel;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ACListenerS0S0410000_9 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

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

    public static final void onClick$0(ACListenerS0S0410000_9 aCListenerS0S0410000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS0S0410000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0410000_9.class.getName());
            LIZ$0(aCListenerS0S0410000_9, view);
        }
    }

    public static final void onClick$1(ACListenerS0S0410000_9 aCListenerS0S0410000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS0S0410000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0410000_9.class.getName());
            LIZ$1(aCListenerS0S0410000_9, view);
        }
    }

    public static final void onClick$2(ACListenerS0S0410000_9 aCListenerS0S0410000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS0S0410000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0410000_9.class.getName());
            LIZ$2(aCListenerS0S0410000_9, view);
        }
    }

    public static void LIZ$0(ACListenerS0S0410000_9 aCListenerS0S0410000_9, View view) {
        CommerceChallengeTask commerceChallengeTask = (CommerceChallengeTask) aCListenerS0S0410000_9.l0;
        if (commerceChallengeTask != null) {
            commerceChallengeTask.setShouldAddAnchor(false);
        }
        ChallengeDetailFragment challengeDetailFragment = (ChallengeDetailFragment) aCListenerS0S0410000_9.l1;
        IExternalService iExternalService = (IExternalService) aCListenerS0S0410000_9.l2;
        boolean z = aCListenerS0S0410000_9.z4;
        challengeDetailFragment.getClass();
        String simpleName = null;
        CoroutinesUtilsKt.LJIIJJI(new ChallengeDetailFragment$gotoRecord$1(challengeDetailFragment, iExternalService, z, null));
        ((NationalTaskDialog) aCListenerS0S0410000_9.l3).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0410000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.ChallengeDetailFragment$gotoRecordWithCommerceShoppingCartAnchor$1$onSuccess$1", "com_ss_android_ugc_aweme_challenge_ui_ChallengeDetailFragment$gotoRecordWithCommerceShoppingCartAnchor$1$onSuccess$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS0S0410000_9 aCListenerS0S0410000_9, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS0S0410000_9.l0)) {
            CoCreateModuleNew coCreateModuleNew = (CoCreateModuleNew) aCListenerS0S0410000_9.l1;
            List list = (List) aCListenerS0S0410000_9.l2;
            CoSettingDataStruct coSettingDataStruct = (CoSettingDataStruct) aCListenerS0S0410000_9.l3;
            boolean z = aCListenerS0S0410000_9.z4;
            coCreateModuleNew.getClass();
            CoCreatorEditActivity.o.LIZ(coCreateModuleNew.LIZ, new ICoCreatorEditActivityLauncher$PageParam(list, coCreateModuleNew.LIZLLL, z, coSettingDataStruct, coCreateModuleNew.LJ), coCreateModuleNew.LJI);
            CoCreateMob.LJ(((CoCreateModuleNew) aCListenerS0S0410000_9.l1).LJ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0410000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.coc.CoCreateModuleNew$enableItem$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_shortvideo_cocreate_CoCreateModuleNew$enableItem$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS0S0410000_9 aCListenerS0S0410000_9, View view) {
        PublishModel publishModel;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS0S0410000_9.l0)) {
            final HashMap map = (HashMap) aCListenerS0S0410000_9.l3;
            CreativeMonitorExperiment.LJII("allow_play_click", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.PaidToWatchViewHolder$bind$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) map);
                    return Unit.INSTANCE;
                }
            });
            C746740TAv c746740TAv = (C746740TAv) aCListenerS0S0410000_9.l1;
            Function0<Unit> function0 = c746740TAv.LJI;
            if (function0 != null) {
                Intrinsics.checkNotNull(function0);
                function0.invoke();
            } else if (aCListenerS0S0410000_9.z4) {
                BaseShortVideoContext baseShortVideoContext = c746740TAv.LJII;
                if (baseShortVideoContext != null && (publishModel = baseShortVideoContext.getPublishModel()) != null) {
                    publishModel.setChargeInfo(null);
                }
                CreativeStyleToastFactory.LJ(((C747100TCf) aCListenerS0S0410000_9.l2).itemView.getContext(), R.string.__res_0x7f116675, CreativeStyleToastFactory.ToastScene.PUBLISH);
            } else {
                C0TGO c0tgo = ((C747100TCf) aCListenerS0S0410000_9.l2).e;
                BaseShortVideoContext baseShortVideoContext2 = c746740TAv.LJII;
                if (baseShortVideoContext2 != null) {
                    c0tgo.LIZ(baseShortVideoContext2, (HashMap) aCListenerS0S0410000_9.l3);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0410000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.PaidToWatchViewHolder$bind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_shortvideo_ui_PaidToWatchViewHolder$bind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS0S0410000_9(Object obj, Object obj2, boolean z, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.z4 = z;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
