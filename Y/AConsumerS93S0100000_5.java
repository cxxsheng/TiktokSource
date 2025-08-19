package Y;

import X.C0A68;
import X.C0AZG;
import X.C0C07;
import X.C0PSX;
import X.C0PVZ;
import X.C2278991E2c;
import X.C269530Aaa;
import X.C270760AcZ;
import X.C271160AdD;
import X.C289910BHu;
import X.C298690BgW;
import X.C307620Buv;
import X.C307660Buz;
import X.InterfaceC649360PSh;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.music.download.KtvMusicManager;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.data.GalileoResponse;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.multilink.ktv.SongUniqueInfo;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.core.strategey.KtvComponentSingleBroadcastStrategy;
import com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusViewModel;
import com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusBusinessWidget;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.wgamex.gameinvite.AnchorInviteViewModel;
import com.bytedance.android.livesdk.wgamex.gameinvite.GameStatusResponse;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public class AConsumerS93S0100000_5 implements Consumer {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ void accept$1(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$10(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$11(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$12(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$13(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$14(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$15(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$16(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$17(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$18(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$19(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$2(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$20(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$21(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$22(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$23(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$24(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$27(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$28(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$29(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$3(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$30(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$31(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$32(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$33(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$34(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$35(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$36(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$37(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$39(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$4(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$40(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$41(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$42(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$43(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$44(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$48(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$49(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$5(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$50(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$54(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$55(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$6(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$7(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$8(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$9(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        ((Function1) aConsumerS93S0100000_5.l0).invoke(obj);
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                accept$5(this, obj);
                break;
            case 6:
                accept$6(this, obj);
                break;
            case 7:
                accept$7(this, obj);
                break;
            case 8:
                accept$8(this, obj);
                break;
            case 9:
                accept$9(this, obj);
                break;
            case 10:
                accept$10(this, obj);
                break;
            case 11:
                accept$11(this, obj);
                break;
            case 12:
                accept$12(this, obj);
                break;
            case 13:
                accept$13(this, obj);
                break;
            case 14:
                accept$14(this, obj);
                break;
            case 15:
                accept$15(this, obj);
                break;
            case 16:
                accept$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                accept$17(this, obj);
                break;
            case 18:
                accept$18(this, obj);
                break;
            case 19:
                accept$19(this, obj);
                break;
            case 20:
                accept$20(this, obj);
                break;
            case 21:
                accept$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                accept$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                accept$23(this, obj);
                break;
            case 24:
                accept$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                accept$25(this, obj);
                break;
            case 26:
                accept$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                accept$27(this, obj);
                break;
            case 28:
                accept$28(this, obj);
                break;
            case 29:
                accept$29(this, obj);
                break;
            case 30:
                accept$30(this, obj);
                break;
            case 31:
                accept$31(this, obj);
                break;
            case 32:
                accept$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                accept$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                accept$34(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                accept$35(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                accept$36(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                accept$37(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                accept$38(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                accept$39(this, obj);
                break;
            case 40:
                accept$40(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                accept$41(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                accept$42(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                accept$43(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                accept$44(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                accept$45(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                accept$46(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                accept$47(this, obj);
                break;
            case 48:
                accept$48(this, obj);
                break;
            case 49:
                accept$49(this, obj);
                break;
            case 50:
                accept$50(this, obj);
                break;
            case 51:
                accept$51(this, obj);
                break;
            case 52:
                accept$52(this, obj);
                break;
            case 53:
                accept$53(this, obj);
                break;
            case 54:
                accept$54(this, obj);
                break;
            case 55:
                accept$55(this, obj);
                break;
            case 56:
                accept$56(this, obj);
                break;
        }
    }

    public AConsumerS93S0100000_5(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public AConsumerS93S0100000_5(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void accept$47(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        C298690BgW.f.getClass();
        if (C271160AdD.LJ()) {
            C0PSX.LJI(((MultiChorusWidget) aConsumerS93S0100000_5.l0).context, false, 6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$52(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        GameStatusResponse gameStatusResponse;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        if (extraResponse != null && (gameStatusResponse = (GameStatusResponse) extraResponse.LIZJ) != null) {
            ((AnchorInviteViewModel) aConsumerS93S0100000_5.l0).al1(gameStatusResponse.a, gameStatusResponse.c);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$53(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        GameStatusResponse gameStatusResponse;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        if (extraResponse != null && (gameStatusResponse = (GameStatusResponse) extraResponse.LIZJ) != null) {
            ((Function2) aConsumerS93S0100000_5.l0).invoke(gameStatusResponse.a, gameStatusResponse.c);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$56(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        DATA data;
        Function1 function1 = (Function1) aConsumerS93S0100000_5.l0;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        if (function1 != null && (data = extraResponse.LIZJ) != 0 && ((Room) data).getId() > 0 && !TextUtils.isEmpty(((Room) extraResponse.LIZJ).getIdStr())) {
            ((Room) extraResponse.LIZJ).setEnterLogId(extraResponse.logId);
            function1.invoke(extraResponse.LIZJ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$0(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        C2278991E2c c2278991E2c = (C2278991E2c) aConsumerS93S0100000_5.l0;
        c2278991E2c.getClass();
        GalileoResponse galileoResponse = (GalileoResponse) ((ExtraResponse) obj).LIZJ;
        HashMap map = new HashMap();
        map.put("speed_shake_millisecond", Double.valueOf(galileoResponse.getSpeedShakeMillSecond()));
        map.put("min_shake_interval", Double.valueOf(galileoResponse.getMinShakeInterval()));
        map.put("shake_interval_millisecond", Double.valueOf(galileoResponse.getShakeIntervalMillSecond()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update galileo data: ");
        sb.append(map.toString());
        ALogger.d("ShakeUtils", StringBuilderCache.release(sb));
        c2278991E2c.LIZLLL(map);
        PluginProperty<Map<String, Double>> pluginProperty = C0C07.LLILLIZIL;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, map);
        PluginProperty<Long> pluginProperty2 = C0C07.LLJJJJ;
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, lValueOf);
    }

    public static final void accept$25(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        String idString;
        InteractiveSongUserInfo interactiveSongUserInfo;
        Collection<MusicPanel> arrayList = (List) obj;
        BaseOrderSongViewModel baseOrderSongViewModel = (BaseOrderSongViewModel) aConsumerS93S0100000_5.l0;
        if (arrayList == null) {
            baseOrderSongViewModel.getClass();
            arrayList = new ArrayList();
        }
        ((ArrayList) baseOrderSongViewModel.w).clear();
        if (!arrayList.isEmpty()) {
            for (MusicPanel musicPanel : arrayList) {
                OrderInfo orderInfoLJJ = musicPanel.getMusic().LJJ();
                if (orderInfoLJJ != null && (interactiveSongUserInfo = orderInfoLJJ.topUser) != null) {
                    idString = interactiveSongUserInfo.getIdString();
                } else {
                    idString = null;
                }
                String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                currentUserIdStr.toString();
                if (Intrinsics.areEqual(idString, currentUserIdStr)) {
                    musicPanel.setState(4);
                    ((ArrayList) baseOrderSongViewModel.w).add(musicPanel);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004e, code lost:
    
        r9.remove();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void accept$26(Y.AConsumerS93S0100000_5 r10, java.lang.Object r11) {
        /*
            java.util.List r11 = (java.util.List) r11
            java.lang.Object r0 = r10.l0
            com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel r0 = (com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel) r0
            java.util.List<com.bytedance.android.livesdk.message.model.MusicPanel> r0 = r0.w
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r9 = r0.iterator()
        Le:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L52
            java.lang.Object r0 = r9.next()
            com.bytedance.android.livesdk.message.model.MusicPanel r0 = (com.bytedance.android.livesdk.message.model.MusicPanel) r0
            com.bytedance.android.livesdk.message.model.KtvMusic r8 = r0.getMusic()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11)
            java.util.Iterator r7 = r11.iterator()
        L25:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L4e
            java.lang.Object r6 = r7.next()
            r5 = r6
            com.bytedance.android.live.multilink.ktv.SongUniqueInfo r5 = (com.bytedance.android.live.multilink.ktv.SongUniqueInfo) r5
            long r3 = r8.LJIILIIL()
            long r1 = r5.getSongId()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L25
            java.lang.String r1 = r8.LJJIFFI()
            java.lang.String r0 = r5.getUserId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L25
            if (r6 != 0) goto Le
        L4e:
            r9.remove()
            goto Le
        L52:
            java.lang.Object r0 = r10.l0
            com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel r0 = (com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel) r0
            r0.Jw()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AConsumerS93S0100000_5.accept$26(Y.AConsumerS93S0100000_5, java.lang.Object):void");
    }

    public static final void accept$38(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        List list = (List) obj;
        Object obj2 = null;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : list) {
                if (!((SongUniqueInfo) obj3).isPublic()) {
                    arrayList.add(obj3);
                }
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String userId = ((SongUniqueInfo) next).getUserId();
                userId.toString();
                if (Intrinsics.areEqual(userId, C307660Buz.LIZJ())) {
                    obj2 = next;
                    break;
                }
            }
        }
        if (obj2 == null) {
            ((KtvComponentSingleBroadcastStrategy) aConsumerS93S0100000_5.l0).c = false;
        }
    }

    public static final void accept$46(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        int size;
        Integer value;
        List list = (List) obj;
        C307620Buv.f.getClass();
        if (!C269530Aaa.LIZLLL()) {
            MultiChorusViewModel multiChorusViewModel = ((MultiChorusWidget) aConsumerS93S0100000_5.l0).h;
            if (multiChorusViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                multiChorusViewModel = null;
            }
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            multiChorusViewModel.getClass();
            C0A68.LIZ("MultiChorusViewModel", "onSongListChanged");
            C298690BgW.f.getClass();
            if (C271160AdD.LIZLLL() && ((((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isAudienceLinkEngineOn() || C270760AcZ.LJIIIIZZ()) && (value = multiChorusViewModel.f6774t.getValue()) != null && value.intValue() == 2 && multiChorusViewModel.w > size)) {
                QmiHandler.removeMessages2(multiChorusViewModel.d, 2);
                multiChorusViewModel.d.sendEmptyMessageDelayed(2, 500L);
            }
            multiChorusViewModel.w = size;
            if (size <= 0) {
                multiChorusViewModel.p = new Pair<>("", 0L);
                multiChorusViewModel.Yk1();
            }
            if (list == null || list.isEmpty()) {
                MultiChorusWidget multiChorusWidget = (MultiChorusWidget) aConsumerS93S0100000_5.l0;
                multiChorusWidget.vh(multiChorusWidget.LJLLLLLL(), false);
            }
        }
    }

    public static final void accept$51(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        List list = (List) obj;
        if (((RealTimeChorusBusinessWidget) aConsumerS93S0100000_5.l0).isEngineOn() && ((RealTimeChorusBusinessWidget) aConsumerS93S0100000_5.l0).B6()) {
            RealTimeChorusBusinessWidget realTimeChorusBusinessWidget = (RealTimeChorusBusinessWidget) aConsumerS93S0100000_5.l0;
            Intrinsics.checkNotNull(list);
            realTimeChorusBusinessWidget.getClass();
            ArrayList arrayList = new ArrayList();
            int size = list.size();
            Lazy lazy = KtvSettingHelper.LJJIJ;
            if (size >= ((Number) lazy.getValue()).intValue()) {
                int iIntValue = ((Number) lazy.getValue()).intValue() - 1;
                if (iIntValue >= 0) {
                    int i = 0;
                    while (true) {
                        arrayList.add(list.get(i));
                        if (i == iIntValue) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            } else {
                arrayList.addAll(list);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("needDownloadList count: ");
            sb.append(arrayList.size());
            C0AZG.LIZ("RealTimeChorusBusinessWidget", StringBuilderCache.release(sb));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                KtvMusicManager.LJ(KtvMusicManager.LIZ, (MusicPanel) it.next(), realTimeChorusBusinessWidget.L0, false, null, false, 24);
            }
        }
    }

    public static final void accept$45(AConsumerS93S0100000_5 aConsumerS93S0100000_5, Object obj) {
        Client clientLJLLLLLL;
        C0PVZ curState;
        MusicPanel musicPanelLIZIZ;
        String idString;
        Client clientLJLLLLLL2;
        String str = "";
        long jLJIILIIL = 0;
        boolean z = true;
        if (!((Boolean) obj).booleanValue()) {
            C0A68.LIZ("MultiChorusWidget", "MultiChorus closed");
            MultiChorusViewModel multiChorusViewModel = ((MultiChorusWidget) aConsumerS93S0100000_5.l0).h;
            if (multiChorusViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                multiChorusViewModel = null;
            }
            multiChorusViewModel.getClass();
            multiChorusViewModel.p = new Pair<>("", 0L);
            multiChorusViewModel.Yk1();
            ((MultiChorusWidget) aConsumerS93S0100000_5.l0).getClass();
            if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isAudienceLinkEngineOn() || C270760AcZ.LJIIIIZZ()) {
                MultiChorusViewModel multiChorusViewModel2 = ((MultiChorusWidget) aConsumerS93S0100000_5.l0).h;
                if (multiChorusViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    multiChorusViewModel2 = null;
                }
                multiChorusViewModel2.f6774t.setValue(4);
                MultiChorusWidget multiChorusWidget = (MultiChorusWidget) aConsumerS93S0100000_5.l0;
                Object obj2 = multiChorusWidget.dataCenter.get("data_online_changed_list", (String) new ArrayList());
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                List<LinkPlayerInfo> list = (List) obj2;
                Client clientLJLLLLLL3 = multiChorusWidget.LJLLLLLL();
                String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                currentUserIdStr.toString();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unMuteAllByClose client == null : ");
                if (clientLJLLLLLL3 != null) {
                    z = false;
                }
                sb.append(z);
                sb.append("  curRole ：");
                MultiChorusViewModel multiChorusViewModel3 = multiChorusWidget.h;
                if (multiChorusViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                    multiChorusViewModel3 = null;
                }
                sb.append(multiChorusViewModel3.al1());
                C0A68.LIZ("MultiChorusWidget", StringBuilderCache.release(sb));
                for (LinkPlayerInfo linkPlayerInfo : list) {
                    if (linkPlayerInfo.getUser() != null) {
                        IBaseUser user = linkPlayerInfo.getUser();
                        if (user != null) {
                            idString = user.getIdString();
                        } else {
                            idString = null;
                        }
                        if (!Intrinsics.areEqual(currentUserIdStr, idString)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("unMuteAllByClose unMute online guest : ");
                            IBaseUser user2 = linkPlayerInfo.getUser();
                            Intrinsics.checkNotNull(user2);
                            sb2.append(user2.getNickName());
                            C0A68.LIZ("MultiChorusWidget", StringBuilderCache.release(sb2));
                            if (clientLJLLLLLL3 != null) {
                                clientLJLLLLLL3.setRemoteAudioPlaybackVolume(linkPlayerInfo.getInteractId(), 100);
                            }
                        }
                    }
                }
            }
            if (((Boolean) KtvSettingHelper.LJJLIIIJL.getValue()).booleanValue() && (clientLJLLLLLL2 = ((MultiChorusWidget) aConsumerS93S0100000_5.l0).LJLLLLLL()) != null) {
                clientLJLLLLLL2.LLFF(false);
                return;
            }
            return;
        }
        C0A68.LIZ("MultiChorusWidget", "MultiChorus opened");
        MultiChorusViewModel multiChorusViewModel4 = ((MultiChorusWidget) aConsumerS93S0100000_5.l0).h;
        if (multiChorusViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            multiChorusViewModel4 = null;
        }
        InterfaceC649360PSh interfaceC649360PSh = multiChorusViewModel4.f6773m;
        if (interfaceC649360PSh != null && (curState = interfaceC649360PSh.getCurState()) != null && (musicPanelLIZIZ = curState.LIZIZ()) != null) {
            KtvMusic music = musicPanelLIZIZ.getMusic();
            if (music != null) {
                jLJIILIIL = music.LJIILIIL();
            }
            String topUserIdString = musicPanelLIZIZ.getTopUserIdString();
            if (topUserIdString != null) {
                str = topUserIdString;
            }
        }
        multiChorusViewModel4.p = new Pair<>(str, Long.valueOf(jLJIILIIL));
        if (((Boolean) KtvSettingHelper.LJJLIIIJL.getValue()).booleanValue() && (clientLJLLLLLL = ((MultiChorusWidget) aConsumerS93S0100000_5.l0).LJLLLLLL()) != null) {
            clientLJLLLLLL.LLFF(true);
        }
    }
}
