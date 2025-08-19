package Y;

import X.C05Q6;
import X.C0GIK;
import X.C0XNL;
import X.C419900GRt;
import X.C419910GRu;
import X.C430550Gni;
import X.InterfaceC419370GPs;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.CoCreatorEditItemViewHolder;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.CoCreatorRoleSelectPanel;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.CoCreatorRoleSelectPanelV2;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreateMobParam;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreatorRoleStruct;
import com.ss.android.ugc.aweme.shortvideo.cocreate.util.CoCreateMob;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.creative.CoCreatorModel;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS33S0301000_9;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes2.dex */
public class ACListenerS2S0401000_9 implements View.OnClickListener {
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

    public static final void onClick$0(ACListenerS2S0401000_9 aCListenerS2S0401000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS2S0401000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0401000_9.class.getName());
            LIZ$0(aCListenerS2S0401000_9, view);
        }
    }

    public static final void onClick$1(ACListenerS2S0401000_9 aCListenerS2S0401000_9, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS2S0401000_9, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0401000_9.class.getName());
            LIZ$1(aCListenerS2S0401000_9, view);
        }
    }

    public static void LIZ$1(ACListenerS2S0401000_9 aCListenerS2S0401000_9, View view) {
        String modeIdImpl;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS2S0401000_9.l0)) {
            AiPortraitModelStruct aiPortraitModelStruct = (AiPortraitModelStruct) aCListenerS2S0401000_9.l1;
            if (aiPortraitModelStruct != null) {
                modeIdImpl = aiPortraitModelStruct.getModeIdImpl();
            } else {
                modeIdImpl = null;
            }
            if (modeIdImpl == null) {
                ToolsLogUtil.e(C0GIK.LIZIZ, "LoraMultiPortraitManagerUIAdapter", "select default model id is null");
            } else {
                C419900GRt c419900GRt = (C419900GRt) aCListenerS2S0401000_9.l2;
                final int i = c419900GRt.g;
                int i2 = aCListenerS2S0401000_9.i4;
                if (i == i2) {
                    ToolsLogUtil.e(C0GIK.LIZIZ, "LoraMultiPortraitManagerUIAdapter", "selected model");
                } else {
                    if (i == -1) {
                        i = 0;
                    }
                    c419900GRt.g = i2;
                    c419900GRt.f = ((AiPortraitModelStruct) aCListenerS2S0401000_9.l1).getModeIdImpl();
                    C419910GRu c419910GRu = (C419910GRu) aCListenerS2S0401000_9.l3;
                    c419910GRu.h2(c419910GRu.h, true);
                    final C419900GRt c419900GRt2 = (C419900GRt) aCListenerS2S0401000_9.l2;
                    RecyclerView recyclerView = c419900GRt2.h;
                    if (recyclerView != null) {
                        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0GPu
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c419900GRt2.notifyItemChanged(i);
                                C419900GRt c419900GRt3 = c419900GRt2;
                                c419900GRt3.notifyItemChanged(c419900GRt3.g);
                            }
                        });
                    }
                    InterfaceC419370GPs interfaceC419370GPs = ((C419900GRt) aCListenerS2S0401000_9.l2).c;
                    String modeIdImpl2 = ((AiPortraitModelStruct) aCListenerS2S0401000_9.l1).getModeIdImpl();
                    Intrinsics.checkNotNull(modeIdImpl2);
                    interfaceC419370GPs.LIZIZ(modeIdImpl2);
                    C0GIK c0gik = C0GIK.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("select default model index is ");
                    sb.append(aCListenerS2S0401000_9.i4);
                    sb.append(", selectedPosition is ");
                    sb.append(((C419900GRt) aCListenerS2S0401000_9.l2).g);
                    sb.append(", check true");
                    ToolsLogUtil.i(c0gik, "LoraMultiPortraitManagerUIAdapter", StringBuilderCache.release(sb));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS2S0401000_9.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.multi_portrait.LoraMultiPortraitManagerUIAdapter$PortraitViewHolder$bind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_gamora_recorder_aicreation_multi_portrait_LoraMultiPortraitManagerUIAdapter$PortraitViewHolder$bind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS2S0401000_9 aCListenerS2S0401000_9, View view) {
        String simpleName;
        String string;
        if (com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS2S0401000_9.l0)) {
            simpleName = null;
        } else {
            CoCreatorEditItemViewHolder coCreatorEditItemViewHolder = (CoCreatorEditItemViewHolder) aCListenerS2S0401000_9.l1;
            int i = aCListenerS2S0401000_9.i4;
            ALambdaS33S0301000_9 aLambdaS33S0301000_9 = new ALambdaS33S0301000_9((C430550Gni) aCListenerS2S0401000_9.l3, (CoCreatorModel) aCListenerS2S0401000_9.l2, coCreatorEditItemViewHolder, i, 3);
            FragmentActivity fragmentActivityH2 = coCreatorEditItemViewHolder.h2();
            if (fragmentActivityH2 == null) {
                simpleName = null;
            } else if (SettingsManager.getInstance().getBooleanValue("coproduce_search_view_use_full_page", false) && !coCreatorEditItemViewHolder.f) {
                List<CoCreatorRoleStruct> list = coCreatorEditItemViewHolder.c;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                int i2 = 0;
                for (Object obj : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    CoCreatorRoleStruct coCreatorRoleStruct = (CoCreatorRoleStruct) obj;
                    String strLIZLLL = coCreatorRoleStruct.LIZLLL();
                    String strLIZ = coCreatorRoleStruct.LIZ();
                    int iBl1 = ((C430550Gni) ViewModelProviders.of(fragmentActivityH2).get(C430550Gni.class)).bl1(coCreatorRoleStruct.LIZIZ(), coCreatorEditItemViewHolder.c);
                    boolean z = true;
                    if (iBl1 != Integer.MAX_VALUE && iBl1 >= 0) {
                        string = coCreatorEditItemViewHolder.b.getContext().getString(R.string.__res_0x7f118cab, String.valueOf(iBl1));
                    } else {
                        string = null;
                    }
                    if (i2 != i) {
                        z = false;
                    }
                    arrayList.add(new C05Q6(strLIZLLL, strLIZ, string, z));
                    i2 = i3;
                }
                simpleName = null;
                CoCreatorRoleSelectPanelV2 coCreatorRoleSelectPanelV2 = new CoCreatorRoleSelectPanelV2(arrayList, "from_co_select_page");
                coCreatorRoleSelectPanelV2.setItemSelectListener(new ALambdaS939S0100000_2(aLambdaS33S0301000_9, (Function1<? super Boolean, Unit>) 70));
                coCreatorRoleSelectPanelV2.show(fragmentActivityH2.getSupportFragmentManager(), "CCEditItemHolder");
            } else {
                simpleName = null;
                CoCreatorRoleSelectPanel coCreatorRoleSelectPanel = new CoCreatorRoleSelectPanel((List) coCreatorEditItemViewHolder.l.getValue(), i);
                coCreatorRoleSelectPanel.setItemSelectListener(new ALambdaS946S0100000_9(aLambdaS33S0301000_9, (Function1<? super BaseResponse, Unit>) 38));
                coCreatorRoleSelectPanel.show(fragmentActivityH2.getSupportFragmentManager(), "CCEditItemHolder");
            }
            CoCreateMobParam coCreateMobParam = ((CoCreatorEditItemViewHolder) aCListenerS2S0401000_9.l1).d;
            if (coCreateMobParam != null) {
                CoCreateMob.LJIIIIZZ(coCreateMobParam, ((CoCreatorModel) aCListenerS2S0401000_9.l2).getUserId());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0401000_9.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.coc.cre20.CoCreatorEditItemViewHolder$onBind$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_aweme_shortvideo_cocreate_creatoredit_CoCreatorEditItemViewHolder$onBind$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS2S0401000_9(Object obj, Object obj2, Object obj3, int i, Object obj4, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.i4 = i;
        this.l3 = obj4;
    }
}
