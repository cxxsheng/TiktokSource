package Y;

import X.C0L89;
import X.C0S0S;
import X.C0S0V;
import X.C0T61;
import X.C0XNL;
import X.C1365670lX8;
import X.C1894240zHf;
import X.C1DRD;
import X.C1FIL;
import X.C1G59;
import X.C2268221DjV;
import X.C418520GMl;
import X.C420420GTt;
import X.C430240GnD;
import X.C696830REw;
import X.C716170RwK;
import X.C735650Sme;
import X.C737340SpN;
import X.C738770Srg;
import X.C738780Srh;
import X.C746740TAv;
import X.C747070TCc;
import X.InterfaceC497690JWy;
import X.InterfaceC717640Ryh;
import X.InterfaceC735680Smh;
import X.InterfaceC742370SxU;
import X.InterfaceC765020Tsv;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.ui.list.MemoriesListScene;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesPublishService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesPublishSettingsKt;
import com.ss.android.ugc.aweme.shortvideo.model.ShortVideoCommonParams;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleMobExtKt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.InfiniSubtitleScene;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance.InfiniSubtitleSceneV2;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.gamora.editor.sticker.read.ReadTextMobHelper;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.FlashMobStickerEditScene;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.flash_mob.text_read.FlashMobReadHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.state.BoundingViewState;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import defpackage.MemoriesBottomUIModule;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS121S0101000_17;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class ACListenerS18S0300000_17 implements View.OnClickListener {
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
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS18S0300000_17 aCListenerS18S0300000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS18S0300000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS18S0300000_17.class.getName());
            LIZ$0(aCListenerS18S0300000_17, view);
        }
    }

    public static final void onClick$1(ACListenerS18S0300000_17 aCListenerS18S0300000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS18S0300000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS18S0300000_17.class.getName());
            LIZ$1(aCListenerS18S0300000_17, view);
        }
    }

    public static final void onClick$2(ACListenerS18S0300000_17 aCListenerS18S0300000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS18S0300000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS18S0300000_17.class.getName());
            LIZ$2(aCListenerS18S0300000_17, view);
        }
    }

    public static final void onClick$3(ACListenerS18S0300000_17 aCListenerS18S0300000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS18S0300000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS18S0300000_17.class.getName());
            LIZ$3(aCListenerS18S0300000_17, view);
        }
    }

    public static final void onClick$4(ACListenerS18S0300000_17 aCListenerS18S0300000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS18S0300000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS18S0300000_17.class.getName());
            LIZ$4(aCListenerS18S0300000_17, view);
        }
    }

    public static final void onClick$5(ACListenerS18S0300000_17 aCListenerS18S0300000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS18S0300000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS18S0300000_17.class.getName());
            LIZ$5(aCListenerS18S0300000_17, view);
        }
    }

    public static final void onClick$6(ACListenerS18S0300000_17 aCListenerS18S0300000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS18S0300000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS18S0300000_17.class.getName());
            LIZ$6(aCListenerS18S0300000_17, view);
        }
    }

    public static final void onClick$7(ACListenerS18S0300000_17 aCListenerS18S0300000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS18S0300000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS18S0300000_17.class.getName());
            LIZ$7(aCListenerS18S0300000_17, view);
        }
    }

    public static void LIZ$7(ACListenerS18S0300000_17 aCListenerS18S0300000_17, View view) {
        String simpleName;
        ((BaseSticker) aCListenerS18S0300000_17.l0).LJLJJL(((InterfaceC735680Smh) aCListenerS18S0300000_17.l1).getItemType());
        ((C735650Sme) aCListenerS18S0300000_17.l2).getBoundingVisibilityState().postValue(BoundingViewState.HIDE_BUBBLE_AND_BOUNDING_BOX);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS18S0300000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.st.bub.StickerBubbleView$createBubbleItem$1", "com_ss_android_ugc_tools_sticker_bubble_StickerBubbleView$createBubbleItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS18S0300000_17 aCListenerS18S0300000_17, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS18S0300000_17.l0)) {
            MemoriesPlayerMob.LJIIJ(((MemoriesBottomUIModule) aCListenerS18S0300000_17.l1).LJIIZILJ().getLaunchConfig());
            int iMax = Math.max(0, MemoriesDataCenter.LJ - 6);
            Intrinsics.checkNotNull((Context) aCListenerS18S0300000_17.l2, "null cannot be cast to non-null type android.app.Activity");
            C0S0S.LIZ((Activity) ((Context) aCListenerS18S0300000_17.l2), C0S0V.LIZ(new ALambdaS121S0101000_17(iMax, (MemoriesBottomUIModule) aCListenerS18S0300000_17.l1, 0)));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS18S0300000_17.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
            }
        } catch (Exception unused) {
        }
    }

    public static void LIZ$2(ACListenerS18S0300000_17 aCListenerS18S0300000_17, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS18S0300000_17.l0)) {
            PrivacyPermissionService.LIZIZ.setWaterMarkChecked(!((C747070TCc) aCListenerS18S0300000_17.l1).c.LJIIIZ(), new ALambdaS491S0200000_18((C747070TCc) aCListenerS18S0300000_17.l1, (C746740TAv) aCListenerS18S0300000_17.l2, 60));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS18S0300000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.WaterMarkViewHolder$bind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_shortvideo_ui_WaterMarkViewHolder$bind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS18S0300000_17 aCListenerS18S0300000_17, View view) {
        String simpleName;
        ((C1FIL) aCListenerS18S0300000_17.l0).endTransition(new C696830REw());
        ((InfiniSubtitleScene) aCListenerS18S0300000_17.l1).getUiActions().LJI.invoke();
        ((InfiniSubtitleScene) aCListenerS18S0300000_17.l1).showLoading(true);
        SubtitleMobExtKt.LIZIZ = "retry";
        SubtitleMobExtKt.LIZ = System.currentTimeMillis();
        ((ArrayList) SubtitleMobExtKt.LJFF).clear();
        SubtitleMobExtKt.LJ = 0;
        ((Function0) aCListenerS18S0300000_17.l2).invoke();
        ((InfiniSubtitleScene) aCListenerS18S0300000_17.l1).getUiActions().LJJIJIIJI.invoke();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS18S0300000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.InfiniSubtitleScene$showRetryUI$2", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_InfiniSubtitleScene$showRetryUI$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS18S0300000_17 aCListenerS18S0300000_17, View view) {
        String simpleName;
        ((C1FIL) aCListenerS18S0300000_17.l0).endTransition(new C696830REw());
        ((InfiniSubtitleSceneV2) aCListenerS18S0300000_17.l1).getUiActions().LJI.invoke();
        ((InfiniSubtitleSceneV2) aCListenerS18S0300000_17.l1).showLoading(true);
        SubtitleMobExtKt.LIZIZ = "retry";
        SubtitleMobExtKt.LIZ = System.currentTimeMillis();
        ((ArrayList) SubtitleMobExtKt.LJFF).clear();
        SubtitleMobExtKt.LJ = 0;
        ((Function0) aCListenerS18S0300000_17.l2).invoke();
        ((InfiniSubtitleSceneV2) aCListenerS18S0300000_17.l1).getUiActions().LJJIJIIJI.invoke();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS18S0300000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.advance.InfiniSubtitleSceneV2$showRetryUI$2", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_advance_InfiniSubtitleSceneV2$showRetryUI$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS18S0300000_17 aCListenerS18S0300000_17, View view) {
        String simpleName;
        IMemoriesService iMemoriesServiceMemoriesService;
        IMemoriesPublishService iMemoriesPublishServicePublishService;
        int i;
        int i2;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS18S0300000_17.l0)) {
            if (!Intrinsics.areEqual(((View) ((MemoriesListScene) aCListenerS18S0300000_17.l1).v.getValue()).getTag(), Float.valueOf(1.0f))) {
                MemoriesPlayerMob.LJIIIZ(MemoriesPlayerMob.MemoriesSubPage.GRIDVIEW, "", CollectionsKt___CollectionsKt.toList(((MemoriesListScene) aCListenerS18S0300000_17.l1).LLJJJ().LLLLL()), ((MemoriesListScene) aCListenerS18S0300000_17.l1).LLJZIJLIL().getPlayerConfig(), false);
                if (((MemoriesListScene) aCListenerS18S0300000_17.l1).LLJJJ().LLLLL().size() > 0) {
                    if (C0L89.LIZIZ(new ArrayList(((MemoriesListScene) aCListenerS18S0300000_17.l1).LLJJJ().LLLLL()))) {
                        i = R.string.__res_0x7f1157a5;
                        i2 = 100;
                    } else {
                        i = R.string.__res_0x7f1157ba;
                        i2 = 35;
                    }
                    Context context = ((TextView) aCListenerS18S0300000_17.l2).getContext();
                    String string = ((TextView) aCListenerS18S0300000_17.l2).getContext().getString(i);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    CreativeStyleToastFactory.LIZJ(context, str);
                } else {
                    CreativeStyleToastFactory.LIZJ(((TextView) aCListenerS18S0300000_17.l2).getContext(), ((TextView) aCListenerS18S0300000_17.l2).getContext().getString(R.string.__res_0x7f1157bb));
                }
            } else {
                ArrayList<Memento> arrayList = new ArrayList<>();
                Iterator<Memento> it = ((MemoriesListScene) aCListenerS18S0300000_17.l1).LLJJJ().LLLLL().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
                MemoriesPlayerMob.MemoriesSubPage memoriesSubPage = MemoriesPlayerMob.MemoriesSubPage.GRIDVIEW;
                String strLIZJ = MemoriesDataCenter.LIZJ();
                Intrinsics.checkNotNull(strLIZJ);
                MemoriesPlayerMob.LJIIIZ(memoriesSubPage, strLIZJ, arrayList, ((MemoriesListScene) aCListenerS18S0300000_17.l1).LLJZIJLIL().getPlayerConfig(), true);
                IExternalService orNull = IExternalService.Companion.getOrNull();
                if (orNull != null && (iMemoriesServiceMemoriesService = orNull.memoriesService()) != null && (iMemoriesPublishServicePublishService = iMemoriesServiceMemoriesService.publishService()) != null) {
                    iMemoriesPublishServicePublishService.toPublishMemories(((MemoriesListScene) aCListenerS18S0300000_17.l1).getActivity(), arrayList, MemoriesPublishSettingsKt.settings(AFLambdaS387S0000000_29.get$arr$(142)));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS18S0300000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.ui.lis.MemoriesListScene$enterSelecting$lambda$17$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_memories_ui_list_MemoriesListScene$enterSelecting$lambda$17$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS18S0300000_17 aCListenerS18S0300000_17, View view) {
        ((InfiniSubtitleSceneV2) aCListenerS18S0300000_17.l0).LLLILZJ((ArrayList) aCListenerS18S0300000_17.l1);
        InfiniSubtitleSceneV2 infiniSubtitleSceneV2 = (InfiniSubtitleSceneV2) aCListenerS18S0300000_17.l0;
        String simpleName = null;
        if (infiniSubtitleSceneV2.I) {
            FragmentActivity fragmentActivity = infiniSubtitleSceneV2.r;
            if (fragmentActivity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                fragmentActivity = null;
            }
            C1DRD c1drd = new C1DRD();
            InfiniSubtitleSceneV2 infiniSubtitleSceneV22 = (InfiniSubtitleSceneV2) aCListenerS18S0300000_17.l0;
            C1FIL c1fil = (C1FIL) aCListenerS18S0300000_17.l2;
            FragmentActivity fragmentActivity2 = infiniSubtitleSceneV22.r;
            if (fragmentActivity2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                fragmentActivity2 = null;
            }
            c1drd.LIZ.LIZ = fragmentActivity2.getString(R.string.__res_0x7f11073d);
            FragmentActivity fragmentActivity3 = infiniSubtitleSceneV22.r;
            if (fragmentActivity3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                fragmentActivity3 = null;
            }
            c1drd.LIZ(fragmentActivity3.getString(R.string.__res_0x7f110cca), null);
            FragmentActivity fragmentActivity4 = infiniSubtitleSceneV22.r;
            if (fragmentActivity4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mActivity");
                fragmentActivity4 = null;
            }
            c1drd.LIZIZ(fragmentActivity4.getString(R.string.__res_0x7f111e60), new ACListenerS250S0200000_17(infiniSubtitleSceneV22, c1fil, 2));
            CreativeStyleDialogFactory.LIZ(fragmentActivity, 1209, c1drd).show();
        } else {
            if (C716170RwK.LIZ()) {
                ((InfiniSubtitleSceneV2) aCListenerS18S0300000_17.l0).getUiActions().LJJJLIIL.invoke();
            }
            InfiniSubtitleSceneV2 infiniSubtitleSceneV23 = (InfiniSubtitleSceneV2) aCListenerS18S0300000_17.l0;
            C1FIL c1fil2 = (C1FIL) aCListenerS18S0300000_17.l2;
            InterfaceC717640Ryh interfaceC717640Ryh = infiniSubtitleSceneV23.a;
            if (interfaceC717640Ryh == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
                interfaceC717640Ryh = null;
            }
            infiniSubtitleSceneV23.LLJLIL(c1fil2, interfaceC717640Ryh.LLLLZLLIL());
        }
        ((InfiniSubtitleSceneV2) aCListenerS18S0300000_17.l0).LLLLJ(true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS18S0300000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.advance.InfiniSubtitleSceneV2$enterEditView$1", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_advance_InfiniSubtitleSceneV2$enterEditView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS18S0300000_17 aCListenerS18S0300000_17, View view) {
        boolean zIsLogin;
        FlashMobInfoStruct flashMobInfoStruct;
        InterfaceC497690JWy accountService;
        FlashMobReadHelper flashMobReadHelper = (FlashMobReadHelper) aCListenerS18S0300000_17.l0;
        ImageView imageView = (ImageView) aCListenerS18S0300000_17.l1;
        C738780Srh c738780SrhLIZ = C738770Srg.LIZ();
        String strValueOf = String.valueOf(((AppCompatEditText) aCListenerS18S0300000_17.l2).getText());
        flashMobReadHelper.getClass();
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ReadText] FlashMobReadHelper.kt initReadTextEffectSceneEnterFromIcon s=");
        sb.append(strValueOf);
        sb.append("，sticker=");
        sb.append(c738780SrhLIZ);
        C1G59.LJIILIIL(c418520GMl, StringBuilderCache.release(sb));
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        int i = 0;
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        String simpleName = null;
        if (!zIsLogin) {
            CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(imageView.getContext(), "video_edit_page", (String) null, 12));
        } else if (strValueOf.length() != 0) {
            if (!C1894240zHf.LIZIZ(strValueOf)) {
                CreativeStyleToastFactory.LIZJ(imageView.getContext(), "文本字数过多，无法朗读");
            } else {
                InterfaceC742370SxU interfaceC742370SxU = (InterfaceC742370SxU) flashMobReadHelper.LIZIZ.getValue();
                if (interfaceC742370SxU != null) {
                    interfaceC742370SxU.u8(((C737340SpN) flashMobReadHelper.LIZLLL.getValue()).LIZ);
                    if (interfaceC742370SxU.aa()) {
                        FlashMobStickerEditScene flashMobStickerEditScene = flashMobReadHelper.LIZ;
                        flashMobStickerEditScene.L = true;
                        C1365670lX8.LIZ(flashMobStickerEditScene.requireSceneContext(), flashMobStickerEditScene.LLLIIL().getTitleEt());
                        C738770Srg.LIZIZ(CollectionsKt__CollectionsKt.arrayListOf(strValueOf));
                        interfaceC742370SxU.Rf(true, c738780SrhLIZ, strValueOf);
                    }
                    String shootWay = flashMobReadHelper.LIZ().LIZLLL().getShortVideoContext().getEditReportModel().getShootWay();
                    String contentSource = flashMobReadHelper.LIZ().LIZLLL().getMobData().getContentSource();
                    String contentType = flashMobReadHelper.LIZ().LIZLLL().getMobData().getContentType();
                    String creationId = flashMobReadHelper.LIZ().LIZLLL().getShortVideoContext().getEditContextModel().getCreationId();
                    String enterFrom = flashMobReadHelper.LIZ().LIZLLL().getShortVideoContext().getEditReportModel().getEnterFrom();
                    InteractStickerStruct flashMobStruct = flashMobReadHelper.LIZ().LIZLLL().getShortVideoContext().getEditReportModel().getFlashMobStruct();
                    if (flashMobStruct != null && (flashMobInfoStruct = flashMobStruct.flashMobInfo) != null && flashMobInfoStruct.isJoinMode()) {
                        i = 1;
                    }
                    ReadTextMobHelper.LIZ(new ShortVideoCommonParams(shootWay, contentSource, contentType, creationId, enterFrom, "text_edit_icon", "flash_mob_mode", null, Integer.valueOf(i ^ 1), null, null, null, null, Boolean.valueOf(C0T61.LJ(flashMobReadHelper.LIZ().LIZLLL()).isSocialCamera()), 7808));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS18S0300000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.bu.st.fla2.text_read.FlashMobReadHelper$onReadIconShown$2", "com_ss_android_ugc_gamora_editor_v2_sticker_interact2_business_sticker_flash_mob_text_read_FlashMobReadHelper$onReadIconShown$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS18S0300000_17(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
