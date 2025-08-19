package Y;

import X.C078W;
import X.C0A68;
import X.C0AT3;
import X.C0AT4;
import X.C0AT8;
import X.C0AYT;
import X.C0AZT;
import X.C0B26;
import X.C0PK2;
import X.C0PS0;
import X.C0PVZ;
import X.C0PWP;
import X.C0PWW;
import X.C1673506aA;
import X.C20965816uL;
import X.C21248617yr;
import X.C268680AYd;
import X.C268710AYg;
import X.C269700Aar;
import X.C269730Aau;
import X.C269790Ab0;
import X.C269880Ab9;
import X.C270760AcZ;
import X.C271010Acy;
import X.C307620Buv;
import X.C307660Buz;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C311420C2n;
import X.C648360POl;
import X.C648770PQa;
import X.C650330PWa;
import X.C652510Pbq;
import X.C653580PdZ;
import X.C659100PmT;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC270890Acm;
import X.InterfaceC649360PSh;
import android.content.Context;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.karaokestation.model.KtvCommonModel;
import com.bytedance.android.live.ktv.common.model.api.MultiChorusInfo;
import com.bytedance.android.live.ktv.common.model.api.MultiChorusInfoKt;
import com.bytedance.android.live.ktv.common.model.api.WantSingSongListItem;
import com.bytedance.android.live.ktv.common.model.bean.KtvSongWaitingUser;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineWidget;
import com.bytedance.android.live.soloktv.karaokestation.SoloKtvOrderSongDataContext;
import com.bytedance.android.live.soloktv.karaokestation.model.AddSongSourceType;
import com.bytedance.android.live.soloktv.karaokestation.view.SoloKtvHomeFragment;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.ktvapi.model.PanelType;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.viewmodel.KtvComponentOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.firstleveltab.OrderedFirstLevelTabFragment;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.viewmodel.KtvModeOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.chorus.ChorusWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.anchor.KtvComponentAnchorLogicWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.audience.KtvComponentAudienceLogicWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.core.strategey.KtvComponentSingleBroadcastStrategy;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.view.KtvComponentTopBarControlContainer;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.KtvMvSingerInfoView;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.KtvOpusSingerInfoView;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvGroupViewModel;
import com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusViewModel;
import com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusWidget;
import com.bytedance.android.livesdk.link.model.IBattleStatsMeta;
import com.bytedance.android.livesdk.link.model.IMvpListInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.KTVDressType;
import com.bytedance.android.livesdkapi.depend.message.ShowMultiCameraMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes51.dex */
public class AObjectS145S0100000_5 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onChanged$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onChanged$23(this, obj);
                break;
            case 24:
                onChanged$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onChanged$25(this, obj);
                break;
            case 26:
                onChanged$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onChanged$27(this, obj);
                break;
            case 28:
                onChanged$28(this, obj);
                break;
            case 29:
                onChanged$29(this, obj);
                break;
            case 30:
                onChanged$30(this, obj);
                break;
            case 31:
                onChanged$31(this, obj);
                break;
        }
    }

    public AObjectS145S0100000_5(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$18(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        if (!((C269730Aau) obj).LIZ) {
            ((KtvComponentSingleBroadcastStrategy) aObjectS145S0100000_5.l0).c = false;
        }
    }

    public static final void onChanged$21(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        String str = (String) obj;
        if (str != null) {
            ((KtvMvSingerInfoView) aObjectS145S0100000_5.l0).P1(str);
        }
    }

    public static final void onChanged$30(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        ((C0B26) aObjectS145S0100000_5.l0).LJIIIZ("当前直播异常，去直播广场可看更多");
    }

    public static final void onChanged$6(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        if (!((C271010Acy) obj).LJIIIZ) {
            ((KtvComponentOrderSongViewModel) aObjectS145S0100000_5.l0).T = false;
        }
    }

    public static final void onChanged$13(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        DataCenter dataCenter;
        if (obj != null && (dataCenter = ((KtvComponentAnchorLogicWidget) aObjectS145S0100000_5.l0).dataCenter) != null) {
            dataCenter.lambda$put$1("cmd_ktv_component_hide_lyrics_when_subtitle_open_switch_status_change", Boolean.TRUE);
        }
    }

    public static final void onChanged$16(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        DataCenter dataCenter;
        if (obj != null && (dataCenter = ((KtvComponentAudienceLogicWidget) aObjectS145S0100000_5.l0).dataCenter) != null) {
            dataCenter.lambda$put$1("cmd_ktv_component_hide_lyrics_when_subtitle_open_switch_status_change", Boolean.TRUE);
        }
    }

    public static final void onChanged$19(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        KtvComponentTopBarControlContainer ktvComponentTopBarControlContainer = (KtvComponentTopBarControlContainer) aObjectS145S0100000_5.l0;
        KtvContext.L1.getClass();
        ktvComponentTopBarControlContainer.LJIIIIZZ(C0PWP.LJI().Fl1());
    }

    public static final void onChanged$22(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        C0AYT c0ayt = (C0AYT) obj;
        if (c0ayt != null) {
            ((KtvMvSingerInfoView) aObjectS145S0100000_5.l0).I1(Integer.valueOf((int) c0ayt.LIZJ));
            ((KtvMvSingerInfoView) aObjectS145S0100000_5.l0).i = c0ayt.LIZ;
        }
    }

    public static final void onChanged$24(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        C0AYT c0ayt = (C0AYT) obj;
        if (c0ayt != null) {
            ((KtvOpusSingerInfoView) aObjectS145S0100000_5.l0).H1(Integer.valueOf((int) c0ayt.LIZJ));
            ((KtvOpusSingerInfoView) aObjectS145S0100000_5.l0).g = c0ayt.LIZ;
        }
    }

    public static final void onChanged$9(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            num.intValue();
            ((OrderedFirstLevelTabFragment) aObjectS145S0100000_5.l0).processSungCount(num.intValue());
        }
    }

    public static final void onChanged$1(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        MusicPanel musicPanel = (MusicPanel) obj;
        if (musicPanel != null) {
            C653580PdZ.G.getClass();
            C652510Pbq.LIZ().f1964t = false;
            SoloKtvOrderSongDataContext.e.getClass();
            InterfaceC270890Acm interfaceC270890AcmLIZ = SoloKtvOrderSongDataContext.Companion.LIZ();
            if (interfaceC270890AcmLIZ != null) {
                Context contextRequireContext = ((SoloKtvHomeFragment) aObjectS145S0100000_5.l0).requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                interfaceC270890AcmLIZ.TQ(contextRequireContext, musicPanel, null, AddSongSourceType.SCHEME);
            }
        }
    }

    public static final void onChanged$11(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            ChorusWidget chorusWidget = (ChorusWidget) aObjectS145S0100000_5.l0;
            boolean zBooleanValue = bool.booleanValue();
            C307620Buv c307620Buv = chorusWidget.a;
            if (c307620Buv != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c307620Buv.e.LIZ(c307620Buv, C307620Buv.g[3])) != null) {
                interfaceC1162304Zu.setValue(Boolean.valueOf(zBooleanValue));
            }
        }
    }

    public static final void onChanged$14(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        C650330PWa c650330PWa;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<Boolean> mutableLiveData;
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 2 && (c650330PWa = ((KtvComponentAnchorLogicWidget) aObjectS145S0100000_5.l0).g) != null && (interfaceC1162704ZyEl1 = c650330PWa.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value.p) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
        ((KtvComponentAnchorLogicWidget) aObjectS145S0100000_5.l0).dataCenter.lambda$put$1("cmd_current_user_multi_chorus_role_change", Boolean.TRUE);
    }

    public static final void onChanged$17(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        C650330PWa c650330PWa;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<Boolean> mutableLiveData;
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 2 && (c650330PWa = ((KtvComponentAudienceLogicWidget) aObjectS145S0100000_5.l0).g) != null && (interfaceC1162704ZyEl1 = c650330PWa.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value.p) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
        ((KtvComponentAudienceLogicWidget) aObjectS145S0100000_5.l0).dataCenter.lambda$put$1("cmd_current_user_multi_chorus_role_change", Boolean.TRUE);
    }

    public static final void onChanged$29(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        Pair pair = (Pair) obj;
        if (pair != null) {
            if (((Number) pair.getFirst()).intValue() == KTVDressType.KTV_DRESS_TYPE_TAG.getValue()) {
                ((C659100PmT) aObjectS145S0100000_5.l0).c.notifyDataSetChanged();
            } else {
                if (((Number) pair.getFirst()).intValue() != KTVDressType.KTV_DRESS_TYPE_MIDI_SKIN.getValue()) {
                    return;
                }
                ((C659100PmT) aObjectS145S0100000_5.l0).l.notifyDataSetChanged();
            }
        }
    }

    public static final void onChanged$4(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel = (KtvComponentOrderSongViewModel) aObjectS145S0100000_5.l0;
        C0AT4 c0at4 = ktvComponentOrderSongViewModel.U;
        boolean z = c0at4.LIZIZ;
        boolean z2 = c0at4.LJFF;
        FirstLevelTab firstLevelTab = FirstLevelTab.AudienceSingTab;
        List<KtvSongWaitingUser> value = c0at4.LIZLLL.getValue();
        if (value == null) {
            value = new ArrayList<>();
        }
        BaseOrderSongViewModel.pl1(ktvComponentOrderSongViewModel, z, z2, firstLevelTab, "multi_chorus", value, null, 32);
    }

    public static final void onChanged$5(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel = (KtvComponentOrderSongViewModel) aObjectS145S0100000_5.l0;
        C0AT4 c0at4 = ktvComponentOrderSongViewModel.V;
        boolean z = c0at4.LIZIZ;
        boolean z2 = c0at4.LJFF;
        FirstLevelTab firstLevelTab = FirstLevelTab.AudienceSingTab;
        List<KtvSongWaitingUser> value = c0at4.LIZLLL.getValue();
        if (value == null) {
            value = new ArrayList<>();
        }
        BaseOrderSongViewModel.pl1(ktvComponentOrderSongViewModel, z, z2, firstLevelTab, "single_sing", value, null, 32);
    }

    public static final void onChanged$7(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        boolean z;
        KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel = (KtvComponentOrderSongViewModel) aObjectS145S0100000_5.l0;
        C0AT8 c0at8 = ktvComponentOrderSongViewModel.W;
        if (c0at8.LIZJ == 0 && Intrinsics.areEqual(c0at8.LIZLLL, "")) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = c0at8.LJ;
        FirstLevelTab firstLevelTab = FirstLevelTab.WantListenTab;
        List<MusicPanel> value = c0at8.LJFF.getValue();
        if (value == null) {
            value = new ArrayList<>();
        }
        BaseOrderSongViewModel.pl1(ktvComponentOrderSongViewModel, z, z2, firstLevelTab, "want_listen", null, value, 16);
    }

    public static final void onChanged$8(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel = (KtvComponentOrderSongViewModel) aObjectS145S0100000_5.l0;
        C0AT3 c0at3 = ktvComponentOrderSongViewModel.f6689X;
        boolean z = c0at3.LJFF;
        boolean z2 = c0at3.LJ;
        FirstLevelTab firstLevelTab = FirstLevelTab.OrderedSongTab;
        List<WantSingSongListItem> value = c0at3.LIZJ.getValue();
        if (value == null) {
            value = new ArrayList<>();
        }
        BaseOrderSongViewModel.pl1(ktvComponentOrderSongViewModel, z, z2, firstLevelTab, "mine_want_sing", value, null, 32);
    }

    public static final void onChanged$0(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        Object next;
        List list = (List) obj;
        Integer numValueOf = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((ILinkmicSetting) next).getKey() == 76) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ILinkmicSetting iLinkmicSetting = (ILinkmicSetting) next;
            if (iLinkmicSetting != null) {
                numValueOf = Integer.valueOf(iLinkmicSetting.getValue());
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelfDisciplineWidget#settingObserver, self_discipline_setting = ");
        sb.append(numValueOf);
        ALogger.e("ttlive_link", StringBuilderCache.release(sb));
        if (numValueOf != null && C309430Bxq.LJIIL()) {
            SelfDisciplineWidget selfDisciplineWidget = (SelfDisciplineWidget) aObjectS145S0100000_5.l0;
            if (!selfDisciplineWidget.hasCallStartIfNeed) {
                selfDisciplineWidget.hasCallStartIfNeed = true;
                selfDisciplineWidget.startIfNeededForAnchor(numValueOf.intValue(), "first_setting_changed");
            }
        }
    }

    public static final void onChanged$10(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        C0PS0 c0ps0;
        List<MusicPanel> listFl1;
        C0PS0 c0ps02;
        C311420C2n.c.getClass();
        if (C648770PQa.LJIIIIZZ() && (c0ps0 = ((KtvModeOrderSongViewModel) aObjectS145S0100000_5.l0).c) != null && (listFl1 = c0ps0.fl1()) != null) {
            KtvModeOrderSongViewModel ktvModeOrderSongViewModel = (KtvModeOrderSongViewModel) aObjectS145S0100000_5.l0;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFl1, 10));
            for (MusicPanel musicPanel : listFl1) {
                ktvModeOrderSongViewModel.Yk1(musicPanel);
                arrayList.add(musicPanel);
            }
            List<MusicPanel> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            if (mutableList != null && (c0ps02 = ((KtvModeOrderSongViewModel) aObjectS145S0100000_5.l0).c) != null) {
                c0ps02.nl1(mutableList);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$15(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        Boolean boolValueOf;
        C269730Aau c269730Aau;
        if (obj != null) {
            if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                ((KtvComponentAudienceLogicWidget) aObjectS145S0100000_5.l0).Kg("open_video_chorus");
                RxBus.LIZJ().LIZ(new C0PK2(PanelType.ORDER_SONG_PANEL.getValue(), 14));
                return;
            }
            if (!Intrinsics.areEqual(obj, Boolean.FALSE)) {
                return;
            }
            KtvComponentAudienceLogicWidget ktvComponentAudienceLogicWidget = (KtvComponentAudienceLogicWidget) aObjectS145S0100000_5.l0;
            if (!ktvComponentAudienceLogicWidget.i) {
                return;
            }
            C650330PWa.n.getClass();
            MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
            if (mutableLiveDataLIZIZ != null && (c269730Aau = (C269730Aau) mutableLiveDataLIZIZ.getValue()) != null) {
                boolValueOf = Boolean.valueOf(c269730Aau.LIZ);
            } else {
                boolValueOf = null;
            }
            KtvComponentAudienceLogicWidget.Jg(ktvComponentAudienceLogicWidget, boolValueOf);
        }
    }

    public static final void onChanged$23(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        boolean zFl1;
        String strRelease = (String) obj;
        if (strRelease != null) {
            KtvOpusSingerInfoView ktvOpusSingerInfoView = (KtvOpusSingerInfoView) aObjectS145S0100000_5.l0;
            KtvContext ktvContext = ktvOpusSingerInfoView.j;
            if (ktvContext != null) {
                zFl1 = ktvContext.Fl1();
            } else {
                zFl1 = false;
            }
            TextView textView = null;
            if (zFl1) {
                TextView textView2 = ktvOpusSingerInfoView.d;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSingerNicknameTv");
                } else {
                    textView = textView2;
                }
                if (strRelease.length() > 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    String strSubstring = strRelease.substring(0, 3);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    sb.append("...");
                    strRelease = StringBuilderCache.release(sb);
                }
                textView.setText(strRelease);
                return;
            }
            TextView textView3 = ktvOpusSingerInfoView.d;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSingerNicknameTv");
            } else {
                textView = textView3;
            }
            if (strRelease.length() > 5) {
                StringBuilder sb2 = StringBuilderCache.get();
                String strSubstring2 = strRelease.substring(0, 5);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                sb2.append(strSubstring2);
                sb2.append("...");
                strRelease = StringBuilderCache.release(sb2);
            }
            textView.setText(strRelease);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$3(Y.AObjectS145S0100000_5 r6, java.lang.Object r7) {
        /*
            X.0AYd r0 = X.C650330PWa.n
            r0.getClass()
            X.0PWa r0 = X.C268680AYd.LIZ()
            if (r0 == 0) goto L7c
            X.04Zy r0 = r0.el1()
            if (r0 == 0) goto L7c
            java.lang.Object r5 = r0.getValue()
            X.0PWW r5 = (X.C0PWW) r5
        L17:
            r3 = 0
            if (r5 == 0) goto L77
            com.bytedance.ies.sdk.widgets.NextLiveData<java.lang.Long> r0 = r5.b
            if (r0 == 0) goto L77
            java.lang.Object r0 = r0.getValue()
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L77
            long r1 = r0.longValue()
        L2b:
            com.bytedance.ies.sdk.widgets.NextLiveData<java.lang.Long> r0 = r5.c
            if (r0 == 0) goto L3b
            java.lang.Object r0 = r0.getValue()
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L3b
            long r3 = r0.longValue()
        L3b:
            X.0AdD r0 = X.C298690BgW.f
            r0.getClass()
            boolean r0 = X.C271160AdD.LIZLLL()
            if (r0 == 0) goto L47
            long r3 = r3 + r1
        L47:
            java.lang.Object r0 = r6.l0
            com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.viewmodel.KtvComponentOrderSongViewModel r0 = (com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.viewmodel.KtvComponentOrderSongViewModel) r0
            androidx.lifecycle.MutableLiveData<X.0Acy> r0 = r0.r
            if (r0 == 0) goto L64
            java.lang.Object r0 = r0.getValue()
            X.0Acy r0 = (X.C271010Acy) r0
            if (r0 == 0) goto L64
            java.lang.Long r0 = r0.LJFF
            if (r0 == 0) goto L64
            long r1 = r0.longValue()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L64
        L63:
            return
        L64:
            java.lang.Object r0 = r6.l0
            com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.viewmodel.KtvComponentOrderSongViewModel r0 = (com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.viewmodel.KtvComponentOrderSongViewModel) r0
            androidx.lifecycle.MutableLiveData<X.0Acy> r2 = r0.r
            if (r2 == 0) goto L63
            kotlin.jvm.internal.ALambdaS13S0000100_5 r1 = new kotlin.jvm.internal.ALambdaS13S0000100_5
            r0 = 8
            r1.<init>(r3, r0)
            X.C307640Bux.LIZIZ(r2, r1)
            return
        L77:
            r1 = 0
            if (r5 == 0) goto L3b
            goto L2b
        L7c:
            r5 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS145S0100000_5.onChanged$3(Y.AObjectS145S0100000_5, java.lang.Object):void");
    }

    public static final void onChanged$31(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        List<IMvpListInfo> mvpListInfoList;
        List<IMvpListInfo> list;
        String idString;
        IBaseUser owner;
        IBattleStatsMeta iBattleStatsMeta = (IBattleStatsMeta) obj;
        if (iBattleStatsMeta != null && (mvpListInfoList = iBattleStatsMeta.getMvpListInfoList()) != null && (list = CollectionsKt___CollectionsKt.toList(mvpListInfoList)) != null) {
            C20965816uL c20965816uL = (C20965816uL) aObjectS145S0100000_5.l0;
            ArrayList arrayList = new ArrayList();
            FlexModel flexModel = (FlexModel) C21248617yr.LIZLLL(IMvpListInfo.class);
            FlexModel flexModel2 = (FlexModel) C21248617yr.LIZLLL(IMvpListInfo.class);
            for (IMvpListInfo iMvpListInfo : list) {
                String anchorId = iMvpListInfo.getAnchorId();
                IRoom iRoom = c20965816uL.k;
                if (iRoom != null && (owner = iRoom.getOwner()) != null) {
                    idString = owner.getIdString();
                } else {
                    idString = null;
                }
                if (Intrinsics.areEqual(anchorId, idString)) {
                    flexModel = iMvpListInfo;
                } else {
                    flexModel2 = iMvpListInfo;
                }
            }
            arrayList.add(flexModel);
            arrayList.add(flexModel2);
            c20965816uL.cl1(arrayList);
        }
    }

    public static final void onChanged$2(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        boolean z;
        ArrayList arrayList;
        List<VSCameraInfo> list;
        VSCameraInfo vSCameraInfo;
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            VSCameraInfo vSCameraInfo2 = ((RoomSession) aObjectS145S0100000_5.l0).LJLJJL;
            if (vSCameraInfo2 != null && vSCameraInfo2.hasEnd()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                ALogger.i("RoomContextExt", "subCameraCompleteObserver, currentSubCameraInfo has not ended.");
                return;
            }
            IMessageManager value = ((RoomSession) aObjectS145S0100000_5.l0).LJJJJJL().LJIIL().getValue();
            if (value == null) {
                return;
            }
            ALogger.i("RoomContextExt", "subCameraCompleteObserver, return to main camera");
            Room room = ((RoomSession) aObjectS145S0100000_5.l0).LJLLLLLL;
            if (room == null) {
                return;
            }
            RoomSession roomSession = (RoomSession) aObjectS145S0100000_5.l0;
            ShowMultiCameraMessage showMultiCameraMessage = new ShowMultiCameraMessage();
            showMultiCameraMessage.randomTime = 1;
            VSCameraInfo vSCameraInfo3 = roomSession.LJLJJL;
            if (vSCameraInfo3 != null && vSCameraInfo3.isMatchCamera() && ((vSCameraInfo = roomSession.LJLJJL) == null || vSCameraInfo.cameraId != room.getEpisodeComponentData().defaultCameraId)) {
                showMultiCameraMessage.returnMainMessage = "当前节目已结束，自动播放另一场";
            }
            EpisodeExtraInfo episodeComponentData = room.getEpisodeComponentData();
            if (episodeComponentData != null && (list = episodeComponentData.cameraInfos) != null) {
                arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (!((VSCameraInfo) obj2).hasEnd()) {
                        arrayList.add(obj2);
                    }
                }
            } else {
                arrayList = null;
            }
            showMultiCameraMessage.cameraInfos = arrayList;
            value.insertMessage(showMultiCameraMessage, true);
        }
    }

    public static final void onChanged$20(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        boolean zFl1;
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1;
        InterfaceC649360PSh value;
        C0PVZ curState;
        MusicPanel musicPanelLIZIZ;
        KtvMusic music;
        String strRelease = (String) obj;
        if (strRelease != null) {
            KtvMvSingerInfoView ktvMvSingerInfoView = (KtvMvSingerInfoView) aObjectS145S0100000_5.l0;
            KtvContext ktvContext = ktvMvSingerInfoView.l;
            if (ktvContext != null) {
                zFl1 = ktvContext.Fl1();
            } else {
                zFl1 = false;
            }
            String strLJIJJ = null;
            if (zFl1) {
                TextView textView = ktvMvSingerInfoView.d;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSingerNicknameTv");
                    textView = null;
                }
                if (strRelease.length() > 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    String strSubstring = strRelease.substring(0, 3);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    sb.append("...");
                    strRelease = StringBuilderCache.release(sb);
                }
                textView.setText(strRelease);
            } else {
                TextView textView2 = ktvMvSingerInfoView.d;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSingerNicknameTv");
                    textView2 = null;
                }
                if (strRelease.length() > 5) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    String strSubstring2 = strRelease.substring(0, 5);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    sb2.append(strSubstring2);
                    sb2.append("...");
                    strRelease = StringBuilderCache.release(sb2);
                }
                textView2.setText(strRelease);
            }
            KtvContext ktvContext2 = ktvMvSingerInfoView.l;
            if (ktvContext2 != null && (interfaceC1162704ZyOl1 = ktvContext2.ol1()) != null && (value = interfaceC1162704ZyOl1.getValue()) != null && (curState = value.getCurState()) != null && (musicPanelLIZIZ = curState.LIZIZ()) != null && (music = musicPanelLIZIZ.getMusic()) != null) {
                strLJIJJ = music.LJIJJ();
            }
            ktvMvSingerInfoView.P1(strLJIJJ);
        }
    }

    public static final void onChanged$25(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        Object next;
        List list = (List) obj;
        Integer numValueOf = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((ILinkmicSetting) next).getKey() == 56) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ILinkmicSetting iLinkmicSetting = (ILinkmicSetting) next;
            if (iLinkmicSetting != null) {
                numValueOf = Integer.valueOf(iLinkmicSetting.getValue());
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update linkMicSetting： ");
        sb.append(numValueOf);
        sb.append(',');
        sb.append(C270760AcZ.LJIIIIZZ());
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(KtvGroupViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        if ((numValueOf == null || numValueOf.intValue() != 1) && !C270760AcZ.LJIIIIZZ()) {
            C0AZT c0azt = ((KtvGroupViewModel) aObjectS145S0100000_5.l0).i;
            ToolbarButton key = ToolbarButton.KTV_GROUP;
            c0azt.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            C078W c078w = c0azt.b.get(key);
            if (c078w != null) {
                C1673506aA.LIZJ().LJFF(c078w, key);
                return;
            }
            return;
        }
        ((KtvGroupViewModel) aObjectS145S0100000_5.l0).i.LIZ(ToolbarButton.KTV_GROUP);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$28(Y.AObjectS145S0100000_5 r5, java.lang.Object r6) throws org.json.JSONException {
        /*
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r6 == 0) goto La4
            int r0 = r6.intValue()
            r3 = 2
            if (r0 != r3) goto La4
            java.lang.Object r0 = r5.l0
            com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget r0 = (com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget) r0
            X.0PQE r0 = r0.f6785Y
            com.bytedance.qmi.handler.base.QmiHandler.removeMessages2(r0, r3)
            java.lang.Object r0 = r5.l0
            com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget r0 = (com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget) r0
            X.0PQE r2 = r0.f6785Y
            r0 = 600(0x258, double:2.964E-321)
            r2.sendEmptyMessageDelayed(r3, r0)
            java.lang.Object r0 = r5.l0
            com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget r0 = (com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget) r0
            r0.getClass()
            boolean r0 = X.C270760AcZ.LJIIIIZZ()
            if (r0 == 0) goto L83
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            r4 = 0
            if (r0 == 0) goto L9d
            com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter r0 = r0.getLinkUserInfoCenter()
            if (r0 == 0) goto L9d
            java.util.List r0 = r0.getOnlineUserList()
            if (r0 == 0) goto L9d
            java.util.Iterator r3 = r0.iterator()
        L47:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L79
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto L9b
            java.lang.String r1 = r0.getIdString()
        L5e:
            java.lang.Class<com.bytedance.android.live.user.IMiddlewareUserService> r0 = com.bytedance.android.live.user.IMiddlewareUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.user.IMiddlewareUserService r0 = (com.bytedance.android.live.user.IMiddlewareUserService) r0
            if (r0 == 0) goto L99
            com.bytedance.android.livesdk.user.IMiddlewareUserCenter r0 = r0.user()
            if (r0 == 0) goto L99
            java.lang.String r0 = r0.getCurrentUserIdStr()
        L72:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L47
            r4 = r2
        L79:
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r4 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r4
            if (r4 == 0) goto L9d
            int r0 = r4.getSilenceStatus()
            if (r0 != 0) goto L9d
        L83:
            java.lang.Object r0 = r5.l0
            com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget r0 = (com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget) r0
            X.0PSh r0 = r0.h
            if (r0 == 0) goto L98
            X.0PVZ r1 = r0.getCurState()
            if (r1 == 0) goto L98
            java.lang.Object r0 = r5.l0
            com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget r0 = (com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget) r0
            r0.Jh(r1)
        L98:
            return
        L99:
            r0 = r4
            goto L72
        L9b:
            r1 = r4
            goto L5e
        L9d:
            r0 = 2131861166(0x7f119eae, float:1.9356197E38)
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            goto L83
        La4:
            java.lang.Object r1 = r5.l0
            com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget r1 = (com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget) r1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            int r0 = r6.intValue()
            r1.Mh(r0)
            java.lang.Object r1 = r5.l0
            com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget r1 = (com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget) r1
            int r0 = r6.intValue()
            r1.Dh(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS145S0100000_5.onChanged$28(Y.AObjectS145S0100000_5, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$12(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        Boolean boolValueOf;
        C269730Aau c269730Aau;
        long id;
        IRoom value;
        IRoom value2;
        long id2;
        IRoom value3;
        IRoom value4;
        if (obj != null) {
            String str = "";
            long id3 = 0;
            if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                int i = C648360POl.g;
                if (C269790Ab0.LIZ() != null && (!((ArrayList) r1.il1()).isEmpty())) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    KtvCommonModel ktvCommonModel = C268710AYg.LIZ;
                    InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJJI((KtvComponentAnchorLogicWidget) aObjectS145S0100000_5.l0).getRoom();
                    if (room != null && (value4 = room.getValue()) != null) {
                        id2 = value4.getId();
                    } else {
                        id2 = 0;
                    }
                    InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJJI((KtvComponentAnchorLogicWidget) aObjectS145S0100000_5.l0).getRoom();
                    if (room2 != null && (value3 = room2.getValue()) != null) {
                        id3 = value3.getId();
                    }
                    String strLIZJ = C307660Buz.LIZJ();
                    if (strLIZJ != null) {
                        str = strLIZJ;
                    }
                    ktvCommonModel.LJIIIZ(jCurrentTimeMillis, id2, id3, 0L, str, false, 0, 0, AFLambdaS357S0000000_5.get$arr$(90), AFLambdaS357S0000000_5.get$arr$(91));
                }
                ((KtvComponentAnchorLogicWidget) aObjectS145S0100000_5.l0).Dh("open_video_chorus");
                DataCenter dataCenter = ((KtvComponentAnchorLogicWidget) aObjectS145S0100000_5.l0).dataCenter;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("cmd_ktv_component_init_link", new C269700Aar(8, 63, 36));
                }
                RxBus.LIZJ().LIZ(new C0PK2(PanelType.ORDER_SONG_PANEL.getValue(), 14));
                return;
            }
            if (!Intrinsics.areEqual(obj, Boolean.FALSE) || !((KtvComponentAnchorLogicWidget) aObjectS145S0100000_5.l0).e) {
                return;
            }
            int i2 = C648360POl.g;
            if (C269790Ab0.LIZ() != null && (!((ArrayList) r1.il1()).isEmpty())) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                KtvCommonModel ktvCommonModel2 = C268710AYg.LIZ;
                InterfaceC1162204Zt<IRoom> room3 = C309360Bxj.LJIIJJI((KtvComponentAnchorLogicWidget) aObjectS145S0100000_5.l0).getRoom();
                if (room3 != null && (value2 = room3.getValue()) != null) {
                    id = value2.getId();
                } else {
                    id = 0;
                }
                InterfaceC1162204Zt<IRoom> room4 = C309360Bxj.LJIIJJI((KtvComponentAnchorLogicWidget) aObjectS145S0100000_5.l0).getRoom();
                if (room4 != null && (value = room4.getValue()) != null) {
                    id3 = value.getId();
                }
                String strLIZJ2 = C307660Buz.LIZJ();
                if (strLIZJ2 != null) {
                    str = strLIZJ2;
                }
                ktvCommonModel2.LJIIIZ(jCurrentTimeMillis2, id, id3, 0L, str, false, 0, 0, AFLambdaS357S0000000_5.get$arr$(92), AFLambdaS357S0000000_5.get$arr$(93));
            }
            KtvComponentAnchorLogicWidget ktvComponentAnchorLogicWidget = (KtvComponentAnchorLogicWidget) aObjectS145S0100000_5.l0;
            C650330PWa.n.getClass();
            MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
            if (mutableLiveDataLIZIZ != null && (c269730Aau = (C269730Aau) mutableLiveDataLIZIZ.getValue()) != null) {
                boolValueOf = Boolean.valueOf(c269730Aau.LIZ);
            } else {
                boolValueOf = null;
            }
            ktvComponentAnchorLogicWidget.vh("close_video_chorus", boolValueOf, false, null, null, null);
        }
    }

    public static final void onChanged$27(AObjectS145S0100000_5 aObjectS145S0100000_5, Object obj) {
        List arrayList;
        Object leadUserIdString;
        boolean z;
        MultiChorusInfo multiChorusInfo = (MultiChorusInfo) obj;
        MultiChorusWidget multiChorusWidget = (MultiChorusWidget) aObjectS145S0100000_5.l0;
        Object obj2 = multiChorusWidget.dataCenter.get("data_online_changed_list", (String) new ArrayList());
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        List<LinkPlayerInfo> list = (List) obj2;
        if (multiChorusInfo == null || (arrayList = MultiChorusInfoKt.getViceSingerList(multiChorusInfo)) == null) {
            arrayList = new ArrayList();
        }
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        Client clientLJLLLLLL = multiChorusWidget.LJLLLLLL();
        if (multiChorusInfo == null || (leadUserIdString = multiChorusInfo.getLeadUserIdString()) == null) {
            leadUserIdString = 0L;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateMuteStatus client == null : ");
        if (clientLJLLLLLL == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append("  curRole ：");
        MultiChorusViewModel multiChorusViewModel = multiChorusWidget.h;
        if (multiChorusViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            multiChorusViewModel = null;
        }
        sb.append(multiChorusViewModel.al1());
        C0A68.LIZ("MultiChorusWidget", StringBuilderCache.release(sb));
        for (LinkPlayerInfo linkPlayerInfo : list) {
            if (linkPlayerInfo.getUser() != null) {
                IBaseUser user = linkPlayerInfo.getUser();
                Intrinsics.checkNotNull(user);
                if (!Intrinsics.areEqual(currentUserIdStr, user.getIdString())) {
                    IBaseUser user2 = linkPlayerInfo.getUser();
                    Intrinsics.checkNotNull(user2);
                    if (arrayList.contains(user2.getIdString())) {
                        MultiChorusViewModel multiChorusViewModel2 = multiChorusWidget.h;
                        if (multiChorusViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                            multiChorusViewModel2 = null;
                        }
                        if (multiChorusViewModel2.al1() != 2) {
                            MultiChorusViewModel multiChorusViewModel3 = multiChorusWidget.h;
                            if (multiChorusViewModel3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                                multiChorusViewModel3 = null;
                            }
                            if (multiChorusViewModel3.al1() != 1) {
                                MultiChorusViewModel multiChorusViewModel4 = multiChorusWidget.h;
                                if (multiChorusViewModel4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                                    multiChorusViewModel4 = null;
                                }
                                if (multiChorusViewModel4.al1() == 3) {
                                }
                            }
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("updateMuteStatus mute viceSinger : ");
                        IBaseUser user3 = linkPlayerInfo.getUser();
                        Intrinsics.checkNotNull(user3);
                        sb2.append(user3.getNickName());
                        C0A68.LIZ("MultiChorusWidget", StringBuilderCache.release(sb2));
                        if (clientLJLLLLLL != null) {
                            clientLJLLLLLL.setRemoteAudioPlaybackVolume(linkPlayerInfo.getInteractId(), 0);
                        }
                    } else {
                        IBaseUser user4 = linkPlayerInfo.getUser();
                        Intrinsics.checkNotNull(user4);
                        if (Intrinsics.areEqual(user4.getIdString(), leadUserIdString)) {
                            MultiChorusViewModel multiChorusViewModel5 = multiChorusWidget.h;
                            if (multiChorusViewModel5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                                multiChorusViewModel5 = null;
                            }
                            if (multiChorusViewModel5.al1() == 3) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("updateMuteStatus mute LeadSinger : ");
                                IBaseUser user5 = linkPlayerInfo.getUser();
                                Intrinsics.checkNotNull(user5);
                                sb3.append(user5.getNickName());
                                C0A68.LIZ("MultiChorusWidget", StringBuilderCache.release(sb3));
                                if (clientLJLLLLLL != null) {
                                    clientLJLLLLLL.setRemoteAudioPlaybackVolume(linkPlayerInfo.getInteractId(), 0);
                                }
                            }
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("updateMuteStatus unMute online guest : ");
                        IBaseUser user6 = linkPlayerInfo.getUser();
                        Intrinsics.checkNotNull(user6);
                        sb4.append(user6.getNickName());
                        C0A68.LIZ("MultiChorusWidget", StringBuilderCache.release(sb4));
                        if (clientLJLLLLLL != null) {
                            clientLJLLLLLL.setRemoteAudioPlaybackVolume(linkPlayerInfo.getInteractId(), 100);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$26(Y.AObjectS145S0100000_5 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 1008
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS145S0100000_5.onChanged$26(Y.AObjectS145S0100000_5, java.lang.Object):void");
    }
}
