package Y;

import X.C0GNG;
import X.C0GNS;
import X.C0GY6;
import X.C0XNL;
import X.C417400GId;
import X.C417680GJf;
import X.C419060GOn;
import X.C419070GOo;
import X.C419760GRf;
import X.C424270Gda;
import X.InterfaceC419050GOm;
import android.content.Context;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCBusinessMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCCoreMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.inspire.model.RecordInspireKt;
import com.ss.android.ugc.aweme.inspire.model.SearchSugDetail;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS0S5001000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ACListenerS6S0201000_9 implements View.OnClickListener {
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
        }
    }

    public static final void onClick$0(ACListenerS6S0201000_9 aCListenerS6S0201000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS6S0201000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0201000_9.class.getName());
            LIZ$0(aCListenerS6S0201000_9, view);
        }
    }

    public static final void onClick$1(ACListenerS6S0201000_9 aCListenerS6S0201000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS6S0201000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S0201000_9.class.getName());
            LIZ$1(aCListenerS6S0201000_9, view);
        }
    }

    public static void LIZ$1(ACListenerS6S0201000_9 aCListenerS6S0201000_9, View view) {
        String simpleName;
        String name;
        Function1<String, Unit> function1 = ((C0GY6) aCListenerS6S0201000_9.l0).b;
        String str = "";
        if (function1 != null) {
            String word = ((SearchSugDetail) aCListenerS6S0201000_9.l1).getWord();
            if (word == null) {
                word = "";
            }
            function1.invoke(word);
        }
        int i = aCListenerS6S0201000_9.i2;
        String word2 = ((SearchSugDetail) aCListenerS6S0201000_9.l1).getWord();
        if (word2 == null) {
            word2 = "";
        }
        C0GY6 c0gy6 = (C0GY6) aCListenerS6S0201000_9.l0;
        String rawQuery = c0gy6.d;
        String str2 = c0gy6.f;
        String groupId = ((SearchSugDetail) aCListenerS6S0201000_9.l1).getGroupId();
        InspireCategory inspireCategoryT71 = ((C0GY6) aCListenerS6S0201000_9.l0).a.t71();
        if (inspireCategoryT71 != null && (name = inspireCategoryT71.getName()) != null) {
            str = name;
        }
        Intrinsics.checkNotNullParameter(rawQuery, "rawQuery");
        CreativeMonitorExperiment.LJII("trending_words_click", new ALambdaS0S5001000_6(i, word2, rawQuery, str2, groupId, str, 0));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0201000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.ins1.sea.InspireSearchSugListAdapter$onBindViewHolder$1$1", "com_ss_android_ugc_gamora_recorder_inspire_search_InspireSearchSugListAdapter$onBindViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS6S0201000_9 aCListenerS6S0201000_9, View view) {
        String simpleName;
        C0GNS c0gnsAigcPerfMonitorService;
        UrlModel urlModel;
        List<String> urlListImpl;
        AiPortraitModelStruct model;
        UrlStruct coverImpl;
        MaterialDetail materialDetail;
        C419760GRf c419760GRf = (C419760GRf) aCListenerS6S0201000_9.l0;
        int i = aCListenerS6S0201000_9.i2;
        SmartImageView smartImageView = (SmartImageView) aCListenerS6S0201000_9.l1;
        InterfaceC419050GOm interfaceC419050GOm = (InterfaceC419050GOm) CollectionsKt___CollectionsKt.getOrNull(c419760GRf.g, i);
        if (interfaceC419050GOm == null) {
            simpleName = null;
        } else if (interfaceC419050GOm instanceof C419070GOo) {
            MaterialDetail materialDetail2 = ((C419070GOo) interfaceC419050GOm).LIZ;
            Aweme awemeLIZLLL = RecordInspireKt.LIZLLL(materialDetail2);
            if (awemeLIZLLL == null && (awemeLIZLLL = RecordInspireKt.fakeAweme(materialDetail2)) == null) {
                simpleName = null;
            } else {
                Object tag = smartImageView.getTag(R.id.vn__res_0x7f0a8e0b);
                if (tag instanceof UrlModel) {
                    urlModel = (UrlModel) tag;
                } else {
                    urlModel = null;
                }
                List<InterfaceC419050GOm> list = c419760GRf.g;
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    InterfaceC419050GOm interfaceC419050GOm2 = (InterfaceC419050GOm) it.next();
                    if ((interfaceC419050GOm2 instanceof C419070GOo) && (materialDetail = ((C419070GOo) interfaceC419050GOm2).LIZ) != null) {
                        arrayList.add(materialDetail);
                    }
                }
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                Context context = c419760GRf.a;
                InspireCategory inspireCategory = c419760GRf.b;
                AiProfileModelResponse aiProfileModelResponseInvoke = c419760GRf.d.invoke();
                if (aiProfileModelResponseInvoke != null && (model = aiProfileModelResponseInvoke.getModel()) != null && (coverImpl = model.getCoverImpl()) != null) {
                    urlListImpl = coverImpl.getUrlListImpl();
                } else {
                    urlListImpl = null;
                }
                simpleName = null;
                C424270Gda.LIZ(context, inspireCategory, mutableList, i, smartImageView, awemeLIZLLL, urlModel, urlListImpl, "lora_ai_main_page", "lora_ai_main_page", null, c419760GRf.f.invoke(), null, AFLambdaS362S0000000_9.get$arr$(239));
            }
            c419760GRf.c.invoke("operation_role");
        } else {
            simpleName = null;
            if (interfaceC419050GOm instanceof C419060GOn) {
                C0GNG c0gngStartConcurrentReportableProcedure = null;
                AIGCMobParams aIGCMobParams = new AIGCMobParams(new AIGCCoreMobParams("", "", null, null, null, null, null, null), new AIGCBusinessMobParams("", 0, 0, -1, "", 0, null, false, null, 0, false, 0, false, 0, 0L));
                AIGCBusinessMobParams businessMobParams = aIGCMobParams.getBusinessMobParams();
                C419060GOn c419060GOn = (C419060GOn) interfaceC419050GOm;
                String strM807getTaskIdImpl = c419060GOn.LIZ.m807getTaskIdImpl();
                if (strM807getTaskIdImpl == null) {
                    strM807getTaskIdImpl = "";
                }
                businessMobParams.setTaskId(strM807getTaskIdImpl);
                IExternalService orNull = IExternalService.Companion.getOrNull();
                if (orNull != null && (c0gnsAigcPerfMonitorService = orNull.aigcPerfMonitorService()) != null && (c0gngStartConcurrentReportableProcedure = c0gnsAigcPerfMonitorService.startConcurrentReportableProcedure("tools_aigc_core_ai_post_process_all", "resource_fetch", aIGCMobParams, null, null)) != null) {
                    C417680GJf c417680GJfLIZJ = c0gngStartConcurrentReportableProcedure.LIZJ();
                    if (c417680GJfLIZJ != null) {
                        c417680GJfLIZJ.LIZIZ = "lora_page";
                    }
                    c0gngStartConcurrentReportableProcedure.LJFF();
                }
                if (!C417400GId.LIZ(c419760GRf.a, c419060GOn.LIZ, c0gngStartConcurrentReportableProcedure, false)) {
                    C417400GId.LIZIZ(c419760GRf.a, c419060GOn.LIZ, "lora_ai_main_page", c0gngStartConcurrentReportableProcedure, false);
                }
                c419760GRf.c.invoke("my_role");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S0201000_9.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.pr.v.LoraWallPagerAdapter$instantiateItem$1$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_profile_view_LoraWallPagerAdapter$instantiateItem$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS6S0201000_9(Object obj, int i, Object obj2, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i2 = i;
        this.l1 = obj2;
    }
}
