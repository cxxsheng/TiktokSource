package Y;

import X.C0XNL;
import X.C1322650kPk;
import X.C1337370knU;
import X.C1339150kqM;
import X.C1339190kqQ;
import X.C16EO;
import X.InterfaceC1350000l7r;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.v2.BaseHalfPopupStyle23DialogFragment;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartDetailViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.quick.flashmob.FeedButtonFlashMobPresenter;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.StickerVideoConfig;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS110S1200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class ACListenerS18S0400000_28 implements View.OnClickListener {
    public final int $t;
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
        }
    }

    public static final void onClick$0(ACListenerS18S0400000_28 aCListenerS18S0400000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS18S0400000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS18S0400000_28.class.getName());
            LIZ$0(aCListenerS18S0400000_28, view);
        }
    }

    public static final void onClick$1(ACListenerS18S0400000_28 aCListenerS18S0400000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS18S0400000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS18S0400000_28.class.getName());
            LIZ$1(aCListenerS18S0400000_28, view);
        }
    }

    public static final void onClick$2(ACListenerS18S0400000_28 aCListenerS18S0400000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS18S0400000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS18S0400000_28.class.getName());
            LIZ$2(aCListenerS18S0400000_28, view);
        }
    }

    public static final void onClick$3(ACListenerS18S0400000_28 aCListenerS18S0400000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS18S0400000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS18S0400000_28.class.getName());
            LIZ$3(aCListenerS18S0400000_28, view);
        }
    }

    public static final void onClick$4(ACListenerS18S0400000_28 aCListenerS18S0400000_28, View view) {
        InterfaceC1350000l7r interfaceC1350000l7r = (InterfaceC1350000l7r) aCListenerS18S0400000_28.l0;
        Context context = (Context) aCListenerS18S0400000_28.l1;
        Challenge challenge = (Challenge) aCListenerS18S0400000_28.l2;
        Activity activity = (Activity) aCListenerS18S0400000_28.l3;
        interfaceC1350000l7r.LIZIZ(context, challenge);
        interfaceC1350000l7r.LIZ(activity, challenge);
    }

    public static final void onClick$5(ACListenerS18S0400000_28 aCListenerS18S0400000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS18S0400000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS18S0400000_28.class.getName());
            LIZ$4(aCListenerS18S0400000_28, view);
        }
    }

    public static final void onClick$6(ACListenerS18S0400000_28 aCListenerS18S0400000_28, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS18S0400000_28, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS18S0400000_28.class.getName());
            LIZ$5(aCListenerS18S0400000_28, view);
        }
    }

    public static void LIZ$0(ACListenerS18S0400000_28 aCListenerS18S0400000_28, View view) {
        String simpleName;
        ((BaseHalfPopupStyle23DialogFragment) aCListenerS18S0400000_28.l0).updateSelection(0, (C1322650kPk) aCListenerS18S0400000_28.l1, (View) aCListenerS18S0400000_28.l2);
        BaseHalfPopupStyle23DialogFragment baseHalfPopupStyle23DialogFragment = (BaseHalfPopupStyle23DialogFragment) aCListenerS18S0400000_28.l0;
        View view2 = (View) aCListenerS18S0400000_28.l3;
        C1322650kPk c1322650kPk = (C1322650kPk) aCListenerS18S0400000_28.l1;
        baseHalfPopupStyle23DialogFragment.updateTitle(view2, c1322650kPk.LIZJ, c1322650kPk.LIZLLL.LIZ.get(baseHalfPopupStyle23DialogFragment.currentSelectedIndex).intValue());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS18S0400000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.fas4.di.v2.BaseHalfPopupStyle23DialogFragment$initOption$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_fasttimemanager_dialog_v2_BaseHalfPopupStyle23DialogFragment$initOption$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS18S0400000_28 aCListenerS18S0400000_28, View view) {
        String simpleName;
        ((BaseHalfPopupStyle23DialogFragment) aCListenerS18S0400000_28.l0).updateSelection(1, (C1322650kPk) aCListenerS18S0400000_28.l1, (View) aCListenerS18S0400000_28.l2);
        BaseHalfPopupStyle23DialogFragment baseHalfPopupStyle23DialogFragment = (BaseHalfPopupStyle23DialogFragment) aCListenerS18S0400000_28.l0;
        View view2 = (View) aCListenerS18S0400000_28.l3;
        C1322650kPk c1322650kPk = (C1322650kPk) aCListenerS18S0400000_28.l1;
        baseHalfPopupStyle23DialogFragment.updateTitle(view2, c1322650kPk.LIZJ, c1322650kPk.LIZLLL.LIZ.get(baseHalfPopupStyle23DialogFragment.currentSelectedIndex).intValue());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS18S0400000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.fas4.di.v2.BaseHalfPopupStyle23DialogFragment$initOption$2", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_fasttimemanager_dialog_v2_BaseHalfPopupStyle23DialogFragment$initOption$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS18S0400000_28 aCListenerS18S0400000_28, View view) {
        String simpleName;
        ((BaseHalfPopupStyle23DialogFragment) aCListenerS18S0400000_28.l0).updateSelection(2, (C1322650kPk) aCListenerS18S0400000_28.l1, (View) aCListenerS18S0400000_28.l2);
        BaseHalfPopupStyle23DialogFragment baseHalfPopupStyle23DialogFragment = (BaseHalfPopupStyle23DialogFragment) aCListenerS18S0400000_28.l0;
        View view2 = (View) aCListenerS18S0400000_28.l3;
        C1322650kPk c1322650kPk = (C1322650kPk) aCListenerS18S0400000_28.l1;
        baseHalfPopupStyle23DialogFragment.updateTitle(view2, c1322650kPk.LIZJ, c1322650kPk.LIZLLL.LIZ.get(baseHalfPopupStyle23DialogFragment.currentSelectedIndex).intValue());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS18S0400000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.fas4.di.v2.BaseHalfPopupStyle23DialogFragment$initOption$3", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_fasttimemanager_dialog_v2_BaseHalfPopupStyle23DialogFragment$initOption$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$3(ACListenerS18S0400000_28 aCListenerS18S0400000_28, View view) {
        String simpleName;
        C1339150kqM c1339150kqM;
        IDetailFeedContext<DetailFeedParam> iDetailFeedContext;
        int iIntValue;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS18S0400000_28.l0) && (iDetailFeedContext = (c1339150kqM = (C1339150kqM) aCListenerS18S0400000_28.l1).a) != null) {
            C1339190kqQ c1339190kqQ = (C1339190kqQ) aCListenerS18S0400000_28.l2;
            Integer num = (Integer) aCListenerS18S0400000_28.l3;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            MusicChartDetailViewModel musicChartDetailViewModel = (MusicChartDetailViewModel) LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(iDetailFeedContext, 203)).getValue();
            Aweme aweme = (Aweme) musicChartDetailViewModel.j.getValue();
            if (aweme != null) {
                C1337370knU.LIZ(iDetailFeedContext.getActivity(), aweme, c1339190kqQ.LIZ, iDetailFeedContext.LJJIL(), c1339190kqQ.LIZJ, musicChartDetailViewModel.Yk1(), true, Integer.valueOf(c1339150kqM.k), Integer.valueOf(iIntValue));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS18S0400000_28.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.br.mu.cha63.ChartItemViewHolder$bindData$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_dsp_bridge_music_chart_ChartItemViewHolder$bindData$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS18S0400000_28 aCListenerS18S0400000_28, View view) {
        Integer numValueOf;
        InteractStickerStruct interactStickerStruct;
        String str;
        String str2;
        String speakId;
        Boolean isUseMusic;
        String mid;
        String aid;
        Music music;
        FlashMobInfoStruct flashMobInfoStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        FlashMobInfoStruct flashMobInfoStruct3;
        FlashMobInfoStruct flashMobInfoStruct4;
        FlashMobInfoStruct flashMobInfoStruct5;
        List<InteractStickerStruct> interactStickerStructs;
        Object next;
        Boolean boolValueOf;
        String str3;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS18S0400000_28.l0) && ((InteractStickerStruct) aCListenerS18S0400000_28.l1) != null) {
            FeedButtonFlashMobPresenter feedButtonFlashMobPresenter = (FeedButtonFlashMobPresenter) aCListenerS18S0400000_28.l2;
            feedButtonFlashMobPresenter.u.LIZLLL(feedButtonFlashMobPresenter.LJJIZ().getAweme());
            FeedButtonFlashMobPresenter feedButtonFlashMobPresenter2 = (FeedButtonFlashMobPresenter) aCListenerS18S0400000_28.l2;
            LinearLayout linearLayout = (LinearLayout) aCListenerS18S0400000_28.l3;
            feedButtonFlashMobPresenter2.getClass();
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            RecordConfig.Builder builder = new RecordConfig.Builder();
            builder.shootWay("flash_mob_sticker");
            Aweme awemeLJJIJLIJ = feedButtonFlashMobPresenter2.LJJIJLIJ();
            if (awemeLJJIJLIJ != null) {
                numValueOf = Integer.valueOf(awemeLJJIJLIJ.getAwemeType());
            } else {
                numValueOf = null;
            }
            builder.awemeType(numValueOf);
            Aweme awemeLJJIJLIJ2 = feedButtonFlashMobPresenter2.LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null && (interactStickerStructs = awemeLJJIJLIJ2.getInteractStickerStructs()) != null) {
                Iterator<T> it = interactStickerStructs.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((InteractStickerStruct) next).getType() == 24) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                interactStickerStruct = (InteractStickerStruct) next;
                if (interactStickerStruct != null) {
                    FlashMobInfoStruct flashMobInfoStruct6 = interactStickerStruct.flashMobInfo;
                    if (flashMobInfoStruct6 != null) {
                        Aweme awemeLJJIJLIJ3 = feedButtonFlashMobPresenter2.LJJIJLIJ();
                        if (awemeLJJIJLIJ3 != null) {
                            str3 = awemeLJJIJLIJ3.flashMobSpeakId;
                        } else {
                            str3 = null;
                        }
                        flashMobInfoStruct6.setSpeakId(str3);
                    }
                    FlashMobInfoStruct flashMobInfoStruct7 = interactStickerStruct.flashMobInfo;
                    if (flashMobInfoStruct7 != null) {
                        Aweme awemeLJJIJLIJ4 = feedButtonFlashMobPresenter2.LJJIJLIJ();
                        if (awemeLJJIJLIJ4 != null) {
                            boolValueOf = Boolean.valueOf(awemeLJJIJLIJ4.isUseMusic);
                        } else {
                            boolValueOf = null;
                        }
                        flashMobInfoStruct7.setIsUseMusic(boolValueOf);
                    }
                }
            } else {
                interactStickerStruct = null;
            }
            StickerVideoConfig stickerVideoConfig = new StickerVideoConfig();
            stickerVideoConfig.setFlashMobStickerStruct(interactStickerStruct);
            InteractStickerStruct flashMobStickerStruct = stickerVideoConfig.getFlashMobStickerStruct();
            if (flashMobStickerStruct != null) {
                flashMobStickerStruct.setType(24);
            }
            InteractStickerStruct flashMobStickerStruct2 = stickerVideoConfig.getFlashMobStickerStruct();
            if (flashMobStickerStruct2 != null && (flashMobInfoStruct5 = flashMobStickerStruct2.flashMobInfo) != null) {
                flashMobInfoStruct5.isJoinMode = true;
            }
            FlashMobExtraData flashMobExtraData = new FlashMobExtraData(null, null, null, null, null, null, null, null, null);
            flashMobExtraData.setMode(1);
            if (interactStickerStruct != null && (flashMobInfoStruct4 = interactStickerStruct.flashMobInfo) != null) {
                str = flashMobInfoStruct4.text;
            } else {
                str = null;
            }
            flashMobExtraData.setFlashMobTitle(str);
            if (interactStickerStruct != null && (flashMobInfoStruct3 = interactStickerStruct.flashMobInfo) != null) {
                str2 = flashMobInfoStruct3.id;
            } else {
                str2 = null;
            }
            flashMobExtraData.setFlashMobId(str2);
            if (interactStickerStruct != null && (flashMobInfoStruct2 = interactStickerStruct.flashMobInfo) != null) {
                speakId = flashMobInfoStruct2.getSpeakId();
            } else {
                speakId = null;
            }
            flashMobExtraData.setFlashMobSpeakId(speakId);
            if (interactStickerStruct != null && (flashMobInfoStruct = interactStickerStruct.flashMobInfo) != null) {
                isUseMusic = flashMobInfoStruct.getIsUseMusic();
            } else {
                isUseMusic = null;
            }
            flashMobExtraData.setUseMusic(isUseMusic);
            stickerVideoConfig.setFlashMobExtraData(flashMobExtraData);
            builder.stickerVideoConfig(stickerVideoConfig);
            Aweme awemeLJJIJLIJ5 = feedButtonFlashMobPresenter2.LJJIJLIJ();
            if (awemeLJJIJLIJ5 == null || (music = awemeLJJIJLIJ5.getMusic()) == null || (mid = music.getMid()) == null) {
                mid = "";
            }
            String strLJJIJIIJIL = C16EO.LJJIJIIJIL(feedButtonFlashMobPresenter2.LJJIJLIJ());
            builder.musicId(mid);
            builder.sticker(strLJJIJIIJIL);
            Aweme awemeLJJIJLIJ6 = feedButtonFlashMobPresenter2.LJJIJLIJ();
            if (awemeLJJIJLIJ6 != null) {
                aid = awemeLJJIJLIJ6.getAid();
            } else {
                aid = null;
            }
            builder.fromGroupId(aid);
            builder.shootEnterFrom(feedButtonFlashMobPresenter2.h);
            builder.enterFrom(feedButtonFlashMobPresenter2.h);
            try {
                IExternalService.Companion.asyncSpiWithDouyinOS(linearLayout.getContext()).execute(new ALambdaS91S1200000_9(linearLayout, builder, string, 11));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.q.fla1.fee317", "clbutwfla1m", "java/lang/Exception", ProfileManager.VERSION);
            }
            IExternalService.Companion.asyncSpi(null).execute(new ALambdaS110S1200000_28(feedButtonFlashMobPresenter2, string, interactStickerStruct, 6));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS18S0400000_28.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.q.fla1.FeedButtonFlashMobPresenter$onSyncBind$lambda$4$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_quick_flashmob_FeedButtonFlashMobPresenter$onSyncBind$lambda$4$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$5(Y.ACListenerS18S0400000_28 r5, android.view.View r6) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS18S0400000_28.LIZ$5(Y.ACListenerS18S0400000_28, android.view.View):void");
    }

    public ACListenerS18S0400000_28(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
