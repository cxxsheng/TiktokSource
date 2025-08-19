package Y;

import X.C04G0;
import X.C0XNL;
import X.C1472205in;
import X.C1DRD;
import X.C2260271DSc;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.ime.ImeServiceImpl;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.DescWidget;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.helper.GenerateCoverDiagnoseWithHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapphost.AppBrandLogger;
import defpackage.v2;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes23.dex */
public class ACListenerS0S0310000_2 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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
        }
    }

    public static final void onClick$0(ACListenerS0S0310000_2 aCListenerS0S0310000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS0S0310000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0310000_2.class.getName());
            LIZ$0(aCListenerS0S0310000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS0S0310000_2 aCListenerS0S0310000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS0S0310000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0310000_2.class.getName());
            LIZ$1(aCListenerS0S0310000_2, view);
        }
    }

    public static final void onClick$2(ACListenerS0S0310000_2 aCListenerS0S0310000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS0S0310000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0310000_2.class.getName());
            LIZ$2(aCListenerS0S0310000_2, view);
        }
    }

    public static final void onClick$3(ACListenerS0S0310000_2 aCListenerS0S0310000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS0S0310000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0310000_2.class.getName());
            LIZ$3(aCListenerS0S0310000_2, view);
        }
    }

    public static void LIZ$0(ACListenerS0S0310000_2 aCListenerS0S0310000_2, View view) {
        String simpleName;
        aCListenerS0S0310000_2.getClass();
        AppBrandLogger.i("ImeServiceImpl", "Keyboard Confirmation Button Clicked");
        ((ImeServiceImpl) aCListenerS0S0310000_2.l2).onKeyboardConfirm((EditText) aCListenerS0S0310000_2.l0);
        if (!aCListenerS0S0310000_2.z3) {
            ((ImeServiceImpl) aCListenerS0S0310000_2.l2).closeKeyboard((EditText) aCListenerS0S0310000_2.l0, (Activity) aCListenerS0S0310000_2.l1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0310000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.ime1.ImeServiceImpl$3", "com_minigame_merge_miniapp_business_ime_ImeServiceImpl$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS0S0310000_2 aCListenerS0S0310000_2, View view) {
        String simpleName;
        if (aCListenerS0S0310000_2.z3) {
            DescWidget descWidget = (DescWidget) aCListenerS0S0310000_2.l0;
            Challenge challenge = (Challenge) aCListenerS0S0310000_2.l1;
            descWidget.getClass();
            DescWidget.LJIJJLI(challenge, false);
            Context context = ((DescWidget) aCListenerS0S0310000_2.l0).LJIIZILJ().getContext();
            if (context != null) {
                C1472205in.LIZ(context, (Challenge) aCListenerS0S0310000_2.l1);
            }
        } else {
            ((ImageView) aCListenerS0S0310000_2.l2).performClick();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0310000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.he.w.DescWidget$compensateDescTvClick$1", "com_ss_android_ugc_aweme_challenge_ui_header_widget_DescWidget$compensateDescTvClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS0S0310000_2 aCListenerS0S0310000_2, View view) {
        String simpleName;
        if (aCListenerS0S0310000_2.z3) {
            Function1 function1 = (Function1) aCListenerS0S0310000_2.l0;
            if (function1 != null) {
                Object obj = ((List) aCListenerS0S0310000_2.l1).get(0);
                Intrinsics.checkNotNull(obj);
                function1.invoke(obj);
            }
        } else {
            Function1 function12 = (Function1) aCListenerS0S0310000_2.l0;
            if (function12 != null) {
                function12.invoke((SearchCommodityAwemeExtra) aCListenerS0S0310000_2.l2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0310000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.SearchMultiCommodityItemViewHolder$bindData$1$2", "com_ss_android_ugc_aweme_discover_mixfeed_viewholder_SearchMultiCommodityItemViewHolder$bindData$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS0S0310000_2 aCListenerS0S0310000_2, View view) {
        String simpleName;
        if (aCListenerS0S0310000_2.z3) {
            DuxBasicPanel duxBasicPanel = CoverDiagnosePanel.LIZ;
            Context context = (Context) aCListenerS0S0310000_2.l0;
            final Long l = (Long) aCListenerS0S0310000_2.l1;
            final Function0 function0 = (Function0) aCListenerS0S0310000_2.l2;
            C1DRD c1drd = new C1DRD();
            C2260271DSc c2260271DSc = c1drd.LIZ;
            c2260271DSc.LIZIZ = "确认关闭吗？";
            c2260271DSc.LIZ = "关闭后封面诊断的结果将不再被保留,\n是否取消?";
            c1drd.LIZ("取消", new DialogInterface.OnClickListener() { // from class: X.05EV
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            c1drd.LIZIZ("确认", new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanel$showDialog$2$2

                @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanel$showDialog$2$2$2", f = "CoverDiagnosePanel.kt", i = {}, l = {215}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanel$showDialog$2$2$2, reason: invalid class name */
                public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public final /* synthetic */ Long $itemId;
                    public int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass2(Long l, Continuation<? super AnonymousClass2> continuation) {
                        super(2, continuation);
                        this.$itemId = l;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass2(this.$itemId, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i != 0) {
                            if (i == 1) {
                                ResultKt.throwOnFailure(obj);
                            } else {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } else {
                            ResultKt.throwOnFailure(obj);
                            Long l = this.$itemId;
                            if (l != null) {
                                long jLongValue = l.longValue();
                                GenerateCoverDiagnoseWithHelper generateCoverDiagnoseWithHelper = CoverDiagnosePanel.LIZJ;
                                this.label = 1;
                                if (generateCoverDiagnoseWithHelper.LIZ(jLongValue, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    Long l2 = l;
                    if (l2 != null) {
                        l2.longValue();
                        Keva keva = C04G0.LIZ;
                        String[] stringArray = keva.getStringArray("diagnose_repo_items", new String[0]);
                        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
                        List mutableList = ArraysKt___ArraysKt.toMutableList(stringArray);
                        mutableList.add(l2.toString());
                        List itemIds = CollectionsKt___CollectionsKt.toList(mutableList);
                        Intrinsics.checkNotNullParameter(itemIds, "itemIds");
                        keva.storeStringArray("diagnose_repo_items", (String[]) itemIds.toArray(new String[0]));
                    }
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass2(l, null), 3, null);
                    DuxBasicPanel duxBasicPanel2 = CoverDiagnosePanel.LIZ;
                    if (duxBasicPanel2 != null) {
                        duxBasicPanel2.dismiss();
                    }
                    function0.invoke();
                }
            });
            CreativeStyleDialogFactory.LIZ(context, 1908, c1drd).show();
        } else {
            DuxBasicPanel duxBasicPanel2 = CoverDiagnosePanel.LIZ;
            if (duxBasicPanel2 != null) {
                duxBasicPanel2.dismiss();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0310000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.dia1.pa.CoverDiagnosePanel$showCoverDiagnosePanel$header$1$1", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_diagnose_panel_CoverDiagnosePanel$showCoverDiagnosePanel$header$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS0S0310000_2(Object obj, Object obj2, boolean z, Object obj3, int i) {
        this.$t = i;
        this.l2 = obj;
        this.l0 = obj2;
        this.z3 = z;
        this.l1 = obj3;
    }
}
