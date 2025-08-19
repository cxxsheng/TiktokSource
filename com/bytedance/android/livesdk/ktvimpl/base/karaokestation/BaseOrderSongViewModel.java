package com.bytedance.android.livesdk.ktvimpl.base.karaokestation;

import X.AbstractC19783912Ly;
import X.AbstractC648660PPp;
import X.C07NN;
import X.C0AT9;
import X.C0BZ7;
import X.C0C58;
import X.C0C7H;
import X.C0PQC;
import X.C0PQD;
import X.C0PRG;
import X.C0PS0;
import X.C0PVZ;
import X.C0PWC;
import X.C0PWP;
import X.C1621630sBy;
import X.C268660AYb;
import X.C268680AYd;
import X.C268710AYg;
import X.C269180Aa1;
import X.C269190Aa2;
import X.C269520AaZ;
import X.C269530Aaa;
import X.C269680Aap;
import X.C269860Ab7;
import X.C269880Ab9;
import X.C270210Abg;
import X.C270240Abj;
import X.C270260Abl;
import X.C270280Abn;
import X.C270330Abs;
import X.C270760AcZ;
import X.C270770Aca;
import X.C270860Acj;
import X.C271010Acy;
import X.C271280AdP;
import X.C274780Aj3;
import X.C307620Buv;
import X.C309360Bxj;
import X.C309490Bxw;
import X.C310600Bzj;
import X.C311420C2n;
import X.C648770PQa;
import X.C648850PQi;
import X.C649390PSk;
import X.C650040PUx;
import X.C650330PWa;
import X.C652340PbZ;
import X.C652410Pbg;
import X.C655520Pgh;
import X.C668970Q5s;
import X.C671030QDq;
import X.C936650aNA;
import X.InterfaceC1162704Zy;
import X.InterfaceC1429805bx;
import X.InterfaceC1591810rPs;
import X.InterfaceC1616790s4A;
import X.InterfaceC1698806eF;
import X.InterfaceC1702406ep;
import X.InterfaceC270250Abk;
import X.InterfaceC270380Abx;
import X.InterfaceC271070Ad4;
import X.InterfaceC271390Ada;
import X.InterfaceC649050PRc;
import X.InterfaceC649360PSh;
import X.InterfaceC649820PUb;
import X.InterfaceC652450Pbk;
import X.InterfaceC655010Pfs;
import X.InterfaceC655600Pgp;
import Y.AConsumerS102S0100000_15;
import Y.AConsumerS93S0100000_5;
import Y.AObjectS145S0100000_5;
import Y.AObjectS153S0100000_15;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.karaokestation.model.KtvCommonModel;
import com.bytedance.android.live.ktv.common.karaokestation.model.UpdateTabType;
import com.bytedance.android.live.ktv.common.model.api.PlaylistLabel;
import com.bytedance.android.live.ktv.common.model.bean.KtvSongWaitingUser;
import com.bytedance.android.live.ktv.common.music.control.IMusicControlNode;
import com.bytedance.android.live.ktv.common.music.control.KtvMusicControlManager;
import com.bytedance.android.live.ktv.common.music.download.KtvMusicManager;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.liveinteract.banner.LabelBannerUrl;
import com.bytedance.android.live.soloktv.model.EnterRtChorusRoomSource;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.controlnode.AddMusicControlNode;
import com.bytedance.android.livesdk.ktvimpl.base.controlnode.CutMusicControlNode;
import com.bytedance.android.livesdk.ktvimpl.base.controlnode.PauseMusicControlNode;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdk.message.model.PersonalSongInfo;
import com.bytedance.android.livesdk.message.model.RTChorusOperateType;
import com.bytedance.android.livesdk.message.model.WantListenInfo;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.ModeType;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS228S0300000_5;
import kotlin.jvm.internal.ALambdaS25S0010000_15;
import kotlin.jvm.internal.ALambdaS478S0200000_5;
import kotlin.jvm.internal.ALambdaS76S0110000_5;
import kotlin.jvm.internal.ALambdaS77S0110000_6;
import kotlin.jvm.internal.ALambdaS7S0300100_5;
import kotlin.jvm.internal.ALambdaS7S1210000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes51.dex */
public abstract class BaseOrderSongViewModel extends ViewModel implements OnMessageListener, InterfaceC655010Pfs, InterfaceC1429805bx {
    public final Lazy A;
    public final CompositeDisposable B;
    public Disposable C;
    public final long D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f6683J;
    public final KSongNodeProcessCallback K;
    public final C269860Ab7 L;
    public final C269680Aap M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public long f6684O;
    public final InterfaceC271390Ada a;
    public final InterfaceC655600Pgp b;
    public final C0PS0 c;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean o;
    public final MutableLiveData<C271010Acy> r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Map<String, LabelBannerUrl>> f6686t;
    public C270770Aca u;
    public final List<MusicPanel> v;
    public final List<MusicPanel> w;
    public WeakReference<Context> x;
    public final Set<Long> y;
    public String z;
    public final LifecycleRegistry d = new LifecycleRegistry(this);
    public final Map<String, String> e = new LinkedHashMap();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(1131));
    public final MutableLiveData<MusicPanel> g = new MutableLiveData<>();
    public final MutableLiveData<MusicPanel> h = new MutableLiveData<>();
    public final List<MusicPanel> i = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public final C0AT9 f6685m = new C0AT9();
    public final C269180Aa1 n = new C269180Aa1();
    public final List<MusicPanel> p = new ArrayList();
    public String q = C655520Pgh.LIZIZ;

    public void A8() {
    }

    @Override // X.InterfaceC655010Pfs
    public void Gc0(KtvMusic ktvMusic) {
    }

    @Override // X.InterfaceC655010Pfs
    public final void Mi() {
        this.N = false;
    }

    public void Pe() {
    }

    @Override // X.InterfaceC655010Pfs
    public void Px0(boolean z) {
    }

    public void U4() {
    }

    public void Xj0() {
    }

    public String ej() {
        return "";
    }

    @Override // X.InterfaceC655010Pfs
    public void kU(Function1 function1, boolean z) {
    }

    @Override // X.InterfaceC655010Pfs
    public boolean kn() {
        return false;
    }

    @Override // X.InterfaceC655010Pfs
    public void lg1(Function1 function1, boolean z) {
    }

    public void onDialogDismiss() {
    }

    @Override // X.InterfaceC655010Pfs
    public void q20(Function1 function1, boolean z) {
    }

    @Override // X.InterfaceC655010Pfs
    public final C270770Aca FC() {
        return this.u;
    }

    @Override // X.InterfaceC655010Pfs
    public final MutableLiveData<C271010Acy> fe1() {
        return this.r;
    }

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return this.d;
    }

    @Override // X.InterfaceC655010Pfs
    public final String hP0() {
        return this.q;
    }

    @Override // X.InterfaceC655010Pfs
    public final C0PS0 ij1() {
        return this.c;
    }

    @Override // X.InterfaceC655010Pfs
    public final boolean pd() {
        return this.N;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // X.InterfaceC655010Pfs
    public final int getWantSingSongThreshold() {
        return (int) this.n.LIZ;
    }

    @Override // X.InterfaceC655010Pfs
    public final Integer Hp() {
        return this.f6685m.LIZJ.getValue();
    }

    @Override // X.InterfaceC655010Pfs
    public final Map<String, LabelBannerUrl> Qb0() {
        return this.f6686t.getValue();
    }

    public int al1() {
        return el1().nr();
    }

    public final IRoom getRoom() {
        return (IRoom) this.s.getValue();
    }

    public final boolean isAnchor() {
        return ((Boolean) this.A.getValue()).booleanValue();
    }

    @Override // X.InterfaceC655010Pfs
    public final void kr() {
        KtvMusicManager ktvMusicManager = KtvMusicManager.LIZ;
        KtvMusicManager.LJIIIIZZ.LJFF();
        KtvMusicManager.LJIIIZ.clear();
    }

    public static InterfaceC270250Abk el1() {
        KtvContext.L1.getClass();
        return C0PWP.LJI().ul1().getValue();
    }

    @Override // X.InterfaceC655010Pfs
    public final boolean X00() {
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyJl1;
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyJl1 = c650330PWaLIZ.jl1()) != null) {
            return Intrinsics.areEqual(interfaceC1162704ZyJl1.getValue(), Boolean.TRUE);
        }
        return false;
    }

    public final IMessageManager fl1() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (interfaceC1702406epLJIIL = interfaceC1591810rPsLJIIJ.LJIIL()) != null) {
            return interfaceC1702406epLJIIL.getValue();
        }
        return null;
    }

    public void Jw() {
        Pair<Integer, UpdateTabType> pairGX;
        C270860Acj c270860AcjTj;
        InterfaceC271390Ada interfaceC271390Ada = this.a;
        if (interfaceC271390Ada != null && (pairGX = interfaceC271390Ada.GX()) != null) {
            int iIntValue = pairGX.getFirst().intValue();
            InterfaceC271390Ada interfaceC271390Ada2 = this.a;
            if (interfaceC271390Ada2 != null && (c270860AcjTj = interfaceC271390Ada2.Tj(iIntValue)) != null) {
                Iterator<T> it = c270860AcjTj.LJFF.iterator();
                while (it.hasNext()) {
                    Vc((MusicPanel) it.next());
                }
                InterfaceC271390Ada interfaceC271390Ada3 = this.a;
                if (interfaceC271390Ada3 != null) {
                    interfaceC271390Ada3.QV0(c270860AcjTj);
                }
            }
        }
    }

    @Override // X.InterfaceC655010Pfs
    public final void eh() {
        KtvContext.L1.getClass();
        if (C0PWP.LJI().Fl1()) {
            InterfaceC649820PUb value = C0PWP.LJI().vl1().getValue();
            if (value != null) {
                value.eh();
                return;
            }
            return;
        }
        MusicPanel musicPanelZk1 = Zk1();
        if (musicPanelZk1 == null) {
            return;
        }
        Lazy<KtvMusicControlManager> lazy = KtvMusicControlManager.LIZLLL;
        C270280Abn.LIZ().LIZLLL(new CutMusicControlNode(musicPanelZk1, false, n41()), this.K);
    }

    @Override // X.InterfaceC655010Pfs
    public final boolean hD0() {
        int size;
        int iAl1 = al1();
        if (((ArrayList) this.w).size() + ((ArrayList) this.v).size() < iAl1) {
            C0PS0 c0ps0 = this.c;
            if (c0ps0 != null) {
                size = ((ArrayList) c0ps0.il1()).size();
            } else {
                size = 0;
            }
            if (size < iAl1) {
                return true;
            }
        }
        ToastUtil.centerToast(cl1(iAl1));
        return false;
    }

    public final MusicPanel Zk1() {
        InterfaceC1162704Zy<List<MusicPanel>> interfaceC1162704ZyAl1;
        List<MusicPanel> value;
        C307620Buv.f.getClass();
        Object obj = null;
        if (C269530Aaa.LIZLLL()) {
            C307620Buv c307620BuvLIZIZ = C269530Aaa.LIZIZ();
            if (c307620BuvLIZIZ == null || (interfaceC1162704ZyAl1 = c307620BuvLIZIZ.al1()) == null || (value = interfaceC1162704ZyAl1.getValue()) == null) {
                return null;
            }
            Iterator<T> it = value.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (!((MusicPanel) next).isSelfSeeing()) {
                    obj = next;
                    break;
                }
            }
            return (MusicPanel) obj;
        }
        C0PS0 c0ps0 = this.c;
        if (c0ps0 == null) {
            return null;
        }
        return c0ps0.cl1();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean hl1() {
        /*
            r5 = this;
            X.0Aca r0 = r5.u
            r2 = 0
            if (r0 == 0) goto L82
            java.lang.ref.WeakReference<android.content.Context> r0 = r0.LIZIZ
            if (r0 == 0) goto L82
            java.lang.Object r3 = r0.get()
            android.content.Context r3 = (android.content.Context) r3
        Lf:
            int r0 = com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt.LIZ
            java.lang.String r1 = "KSongOrderSongDialog"
            androidx.fragment.app.FragmentActivity r0 = X.C1295704vQ.LIZIZ(r3)
            r3 = 1
            if (r0 == 0) goto L80
            androidx.fragment.app.FragmentManager r0 = r0.getSupportFragmentManager()
            if (r0 == 0) goto L80
            androidx.fragment.app.Fragment r1 = r0.findFragmentByTag(r1)
            boolean r0 = r1 instanceof androidx.fragment.app.DialogFragment
            if (r0 == 0) goto L80
            if (r1 == 0) goto L80
            boolean r0 = r1.isVisible()
            if (r0 != r3) goto L80
            r4 = 1
        L31:
            X.0Ada r0 = r5.a
            if (r0 == 0) goto L79
            kotlin.Pair r0 = r0.GX()
            if (r0 == 0) goto L79
            java.lang.Object r0 = r0.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
        L45:
            X.0Ada r0 = r5.a
            if (r0 == 0) goto L51
            X.0Acj r0 = r0.Tj(r1)
            if (r0 == 0) goto L51
            java.lang.String r2 = r0.LIZ
        L51:
            java.lang.String r0 = "play_list"
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "hasSelectedPlayList ;; isDialogOpen == "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = " ;; isSelectedPlayList == "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "BaseOrderSongViewModel"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            if (r4 == 0) goto L84
            if (r2 == 0) goto L84
            return r3
        L79:
            com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab r0 = com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab.Unknown
            int r1 = r0.getValue()
            goto L45
        L80:
            r4 = 0
            goto L31
        L82:
            r3 = r2
            goto Lf
        L84:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel.hl1():boolean");
    }

    public void initData() {
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        Disposable disposableLl1;
        Disposable disposableJl1;
        IWRDSMessageManager iWRDSMessageManager;
        this.d.setCurrentState(Lifecycle.State.CREATED);
        this.d.setCurrentState(Lifecycle.State.STARTED);
        IMessageManager iMessageManagerFl1 = fl1();
        if (iMessageManagerFl1 != null) {
            iMessageManagerFl1.removeMessageListener(MessageType.LINK_MIC_AUDIENCE_KTV_MESSAGE.getIntType(), this);
            iMessageManagerFl1.addMessageListener(MessageType.LINK_MIC_AUDIENCE_KTV_MESSAGE.getIntType(), this);
        }
        if ((iMessageManagerFl1 instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) iMessageManagerFl1) != null) {
            iWRDSMessageManager.addWRDSMessageListener(MessageType.LINK_MIC_AUDIENCE_KTV_MESSAGE.getIntType(), this);
        }
        C0PS0 c0ps0 = this.c;
        if (c0ps0 != null && (disposableJl1 = c0ps0.jl1(null, false, new AConsumerS93S0100000_5(this, 25))) != null) {
            RxUtilKt.LIZIZ(disposableJl1, this.B);
        }
        C0PS0 c0ps02 = this.c;
        if (c0ps02 != null && (disposableLl1 = c0ps02.ll1(null, false, new AConsumerS93S0100000_5(this, 26))) != null) {
            RxUtilKt.LIZIZ(disposableLl1, this.B);
        }
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c650040PUxLIZ.d.LIZ(c650040PUxLIZ, C650040PUx.p[2])) != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 126), 27))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.B);
        }
        C0C7H.LJIIJ().LJI(this.L);
        C0C58.LJIIL().LJI(this.M);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d6  */
    @Override // androidx.lifecycle.ViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCleared() {
        /*
            r5 = this;
            boolean r0 = com.bytedance.android.livesdk.utils.MultiLinkSettingHelper.LIZ()
            r2 = 0
            if (r0 == 0) goto L86
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            r4 = 1
            if (r0 == 0) goto Ld9
            X.04NE r0 = r0.getInteractFloatWindowService()
            if (r0 == 0) goto Ld9
            X.0CAZ r0 = (X.C0CAZ) r0
            boolean r0 = r0.LIZ()
            if (r0 != r4) goto Ld9
            r3 = 1
        L21:
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            if (r0 == 0) goto Ld6
            X.04NE r0 = r0.getInteractFloatWindowService()
            if (r0 == 0) goto Ld6
            X.0CIc r0 = com.bytedance.android.live.liveinteract.floatwindow.applywindow.LinkmicApplyFloatWindowManager.y
            com.bytedance.android.live.liveinteract.floatwindow.applywindow.LinkmicApplyFloatWindowManager r0 = X.C271020Acz.LIZ()
            boolean r0 = r0.floatWindowIsShowing()
            if (r0 != r4) goto Ld6
        L3d:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onCleared ;; isLinkmicFloatWindowShowing == "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = " ;; isLinkmicApplyFloatWindowShowing == "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = " ;; isApplying == "
            r1.append(r0)
            boolean r0 = r5.j
            r1.append(r0)
            java.lang.String r0 = " ;; isOpenLinkmic == "
            r1.append(r0)
            boolean r0 = r5.k
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "BaseOrderSongViewModel"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            boolean r0 = r5.k
            if (r0 == 0) goto L86
            boolean r0 = r5.j
            if (r0 == 0) goto L86
            if (r3 != 0) goto L86
            if (r4 != 0) goto L86
            r5.j = r2
            X.0Abk r1 = el1()
            if (r1 == 0) goto L86
            r0 = 0
            r1.pb(r0)
        L86:
            androidx.lifecycle.LifecycleRegistry r1 = r5.d
            androidx.lifecycle.Lifecycle$State r0 = androidx.lifecycle.Lifecycle.State.DESTROYED
            r1.setCurrentState(r0)
            io.reactivex.disposables.Disposable r1 = r5.C
            if (r1 == 0) goto L9a
            boolean r0 = r1.isDisposed()
            if (r0 != 0) goto L9a
            r1.dispose()
        L9a:
            com.ss.ugc.live.sdk.message.interfaces.IMessageManager r0 = r5.fl1()
            if (r0 == 0) goto La3
            r0.removeMessageListener(r5)
        La3:
            io.reactivex.disposables.CompositeDisposable r0 = r5.B
            r0.clear()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5.ol1(r0)
            java.util.List<com.bytedance.android.livesdk.message.model.MusicPanel> r0 = r5.v
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
            java.util.List<com.bytedance.android.livesdk.message.model.MusicPanel> r0 = r5.w
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
            X.0C7H r1 = X.C0C7H.LJIIJ()
            X.0Ab7 r0 = r5.L
            r1.LJIIIZ(r0)
            X.0C58 r1 = X.C0C58.LJIIL()
            X.0Aap r0 = r5.M
            r1.LJIIIZ(r0)
            r5.l = r2
            super.onCleared()
            return
        Ld6:
            r4 = 0
            goto L3d
        Ld9:
            r3 = 0
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel.onCleared():void");
    }

    public final class KSongNodeProcessCallback implements InterfaceC652450Pbk {
        public KSongNodeProcessCallback() {
        }

        @Override // X.InterfaceC652450Pbk
        public final void LIZIZ(C652410Pbg result) {
            InterfaceC1616790s4A interfaceC1616790s4A;
            Intrinsics.checkNotNullParameter(result, "result");
            if (C270260Abl.LIZ[result.LIZ.ordinal()] == 1) {
                String strLIZIZ = C269880Ab9.LIZIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMusicControlProcessFail");
                sb.append(", invoke class :");
                sb.append(KSongNodeProcessCallback.class.getSimpleName());
                ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
                CollectionsKt__MutableCollectionsKt.removeAll((List) BaseOrderSongViewModel.this.v, (Function1) AFLambdaS357S0000000_5.get$arr$(63));
                BaseOrderSongViewModel.this.Jw();
            }
            C650040PUx.o.getClass();
            C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
            if (c650040PUxLIZ != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c650040PUxLIZ.e.LIZ(c650040PUxLIZ, C650040PUx.p[3])) != null) {
                interfaceC1616790s4A.LIZ(new C270330Abs(result.LIZIZ));
            }
        }

        @Override // X.InterfaceC652450Pbk
        public final void LIZ(C652410Pbg result) {
            HashMap mapHashMapOf;
            Object obj;
            Object obj2;
            Object obj3;
            String str;
            boolean z;
            String strLIZIZ;
            String strLIZ;
            Integer searchIndex;
            Boolean boolValueOf;
            Integer numValueOf;
            Object obj4;
            Object obj5;
            PersonalSongInfo personalSongInfoLJJII;
            String strLJIJJLI;
            boolean z2;
            BaseOrderSongViewModel baseOrderSongViewModel;
            C270770Aca c270770Aca;
            Intrinsics.checkNotNullParameter(result, "result");
            if (C270260Abl.LIZ[result.LIZ.ordinal()] == 1) {
                MusicPanel musicPanel = result.LIZIZ;
                BaseOrderSongViewModel.this.nl1(musicPanel);
                IBaseUser currentUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser();
                BaseOrderSongViewModel baseOrderSongViewModel2 = BaseOrderSongViewModel.this;
                KtvMusic music = musicPanel.getMusic();
                OrderInfo orderInfo = new OrderInfo();
                InteractiveSongUserInfo interactiveSongUserInfo = new InteractiveSongUserInfo();
                interactiveSongUserInfo.setIdString(currentUser.getIdString());
                String nickName = currentUser.getNickName();
                Intrinsics.checkNotNullExpressionValue(nickName, "<get-nickName>(...)");
                interactiveSongUserInfo.setNickNameFlex(nickName);
                interactiveSongUserInfo.setAvatarThumbFlex(currentUser.getAvatarThumb());
                orderInfo.topUser = interactiveSongUserInfo;
                music.LJJJJLL(orderInfo);
                String strLIZIZ2 = musicPanel.getMusic().LIZIZ();
                if (strLIZIZ2 == null || strLIZIZ2.length() == 0) {
                    musicPanel.getMusic().LJJIJLIJ(baseOrderSongViewModel2.bl1(musicPanel));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMusicControlProcessSuccess, panel=");
                sb.append(musicPanel);
                sb.append(", selfDownloadList=");
                sb.append(BaseOrderSongViewModel.this.v);
                String strRelease = StringBuilderCache.release(sb);
                String strLIZIZ3 = C269880Ab9.LIZIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(", invoke class :");
                sb2.append(KSongNodeProcessCallback.class.getSimpleName());
                ALogger.i(strLIZIZ3, StringBuilderCache.release(sb2));
                ((ArrayList) BaseOrderSongViewModel.this.w).add(musicPanel);
                CollectionsKt__MutableCollectionsKt.removeAll((List) BaseOrderSongViewModel.this.v, (Function1) AFLambdaS357S0000000_5.get$arr$(64));
                BaseOrderSongViewModel.this.h.setValue(musicPanel);
                String strLIZIZ4 = C309490Bxw.LIZIZ(musicPanel.getMusic());
                if (strLIZIZ4.length() == 0) {
                    mapHashMapOf = null;
                } else {
                    mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("song_type", strLIZIZ4));
                }
                Map<String, Object> extra = musicPanel.getExtra();
                if (extra != null) {
                    obj = extra.get("to_user_id");
                } else {
                    obj = null;
                }
                if (!(obj instanceof String)) {
                    obj = null;
                }
                Map<String, Object> extra2 = musicPanel.getExtra();
                if (extra2 != null) {
                    obj2 = extra2.get("request_type");
                } else {
                    obj2 = null;
                }
                if (!(obj2 instanceof String)) {
                    obj2 = null;
                }
                Map<String, Object> extra3 = musicPanel.getExtra();
                if (extra3 != null) {
                    obj3 = extra3.get("enter_from");
                } else {
                    obj3 = null;
                }
                if (!(obj3 instanceof String)) {
                    obj3 = null;
                }
                String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                currentUserIdStr.toString();
                currentUserIdStr.toString();
                if (Intrinsics.areEqual(currentUserIdStr, obj)) {
                    str = "oneself";
                } else {
                    str = "others";
                }
                String fromRequestType = musicPanel.getFromRequestType();
                if (obj3 == null && (obj3 = (baseOrderSongViewModel = BaseOrderSongViewModel.this).z) == null && ((c270770Aca = baseOrderSongViewModel.u) == null || (obj3 = c270770Aca.LIZ) == null)) {
                    obj3 = "";
                }
                String userType = C270760AcZ.LJI();
                String strLJIJJ = musicPanel.getMusic().LJIJJ();
                if (strLJIJJ == null) {
                    strLJIJJ = "";
                }
                long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
                boolean zIsKtvModeDuringSinging = musicPanel.isKtvModeDuringSinging();
                String artistId = musicPanel.getArtistIdsString();
                String strLJIIJ = musicPanel.getMusic().LJIIJ();
                if (strLJIIJ == null) {
                    strLJIIJ = "";
                }
                List<String> tags = musicPanel.getMusic().getTags();
                if (tags != null && tags.contains("原唱")) {
                    z = true;
                } else {
                    z = false;
                }
                KtvContext.L1.getClass();
                InterfaceC649050PRc value = C0PWP.LJI().tl1().getValue();
                if (value != null) {
                    strLIZIZ = value.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                InterfaceC649050PRc value2 = C0PWP.LJI().tl1().getValue();
                if (value2 != null) {
                    strLIZ = value2.LIZ();
                } else {
                    strLIZ = null;
                }
                if (Intrinsics.areEqual(musicPanel.getFromRequestType(), "search")) {
                    searchIndex = musicPanel.getSearchIndex();
                } else {
                    searchIndex = null;
                }
                KtvMusic music2 = musicPanel.getMusic();
                if (music2 != null && (strLJIJJLI = music2.LJIJJLI()) != null) {
                    if (strLJIJJLI.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolValueOf = Boolean.valueOf(z2);
                } else {
                    boolValueOf = null;
                }
                PersonalSongInfo personalSongInfoLJJII2 = musicPanel.getMusic().LJJII();
                if (personalSongInfoLJJII2 != null) {
                    numValueOf = Integer.valueOf((int) personalSongInfoLJJII2.getMidiScore());
                } else {
                    numValueOf = null;
                }
                Intrinsics.checkNotNullParameter(fromRequestType, "fromRequestType");
                Intrinsics.checkNotNullParameter(userType, "userType");
                Intrinsics.checkNotNullParameter(artistId, "artistId");
                if (mapHashMapOf == null) {
                    mapHashMapOf = new HashMap();
                }
                mapHashMapOf.put("from_request_type", fromRequestType);
                mapHashMapOf.put("enter_from", obj3);
                mapHashMapOf.put("user_type", userType);
                mapHashMapOf.put("song_name", strLJIJJ);
                mapHashMapOf.put("function_type", KtvLoggerHelper.LJJIJIIJI(C270760AcZ.LIZJ()));
                mapHashMapOf.put("song_id", String.valueOf(jLJIILIIL));
                String str2 = "0";
                mapHashMapOf.put("is_priority_sing", "0");
                if (!zIsKtvModeDuringSinging) {
                    obj4 = "0";
                } else {
                    obj4 = ProfileManager.VERSION;
                }
                mapHashMapOf.put("is_original", obj4);
                if (!z) {
                    obj5 = "0";
                } else {
                    obj5 = ProfileManager.VERSION;
                }
                mapHashMapOf.put("is_original_flag", obj5);
                mapHashMapOf.put("is_play_all", "0");
                mapHashMapOf.put("artist_id", artistId);
                mapHashMapOf.put("artist_name", strLJIIJ);
                mapHashMapOf.put("is_sing_match", "0");
                KtvLoggerHelper.LJJLIIIJL(mapHashMapOf);
                KtvLoggerHelper.LJJLIIIJLLLLLLLZ(mapHashMapOf);
                mapHashMapOf.put("function_type2", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2());
                if (strLIZIZ != null) {
                    mapHashMapOf.put("ksong_element_source", strLIZIZ);
                }
                if (strLIZ != null) {
                    mapHashMapOf.put("element_open_method", strLIZ);
                }
                if (searchIndex != null) {
                    mapHashMapOf.put("song_top_n", String.valueOf(searchIndex.intValue()));
                }
                if (boolValueOf != null) {
                    if (boolValueOf.booleanValue()) {
                        str2 = ProfileManager.VERSION;
                    }
                    mapHashMapOf.put("is_midi", str2);
                }
                if (numValueOf != null) {
                    mapHashMapOf.put("song_score", String.valueOf(numValueOf.intValue()));
                }
                mapHashMapOf.put("to_user_type", str);
                if (obj != null) {
                    mapHashMapOf.put("to_user_id", obj);
                }
                if (obj2 != null) {
                    mapHashMapOf.put("request_type", obj2);
                }
                C269520AaZ.LIZIZ(mapHashMapOf);
                String topUserIdString = musicPanel.getTopUserIdString();
                if (topUserIdString == null) {
                    topUserIdString = "";
                }
                C269520AaZ.LIZJ(topUserIdString, mapHashMapOf);
                mapHashMapOf.put("midi_score", "");
                KtvMusic music3 = musicPanel.getMusic();
                if (music3 != null && (personalSongInfoLJJII = music3.LJJII()) != null) {
                    double midiScore = personalSongInfoLJJII.getMidiScore();
                    if (midiScore > 0.0d) {
                        mapHashMapOf.put("midi_score", String.valueOf(midiScore));
                    }
                }
                KtvLoggerHelper.LJJLIIIJLJLI(musicPanel, mapHashMapOf);
                if (Intrinsics.areEqual(fromRequestType, "recommend") || Intrinsics.areEqual(fromRequestType, "推荐")) {
                    C270210Abg.LIZ(musicPanel, mapHashMapOf, true);
                }
                C648850PQi.LIZIZ(mapHashMapOf);
                mapHashMapOf.put("order_limit", C648850PQi.LJFF(C648850PQi.LIZJ));
                mapHashMapOf.put("join_limit", C648850PQi.LJFF(C648850PQi.LIZLLL));
                MiddlewareLiveLogger.inst().sendLog("livesdk_ksong_request_song_success", mapHashMapOf, IRoom.class, C274780Aj3.class);
            }
        }
    }

    public void BY(String requiredSongInfo) {
        Intrinsics.checkNotNullParameter(requiredSongInfo, "requiredSongInfo");
    }

    @Override // X.InterfaceC655010Pfs
    public void eu(int[] tmpArray) {
        Intrinsics.checkNotNullParameter(tmpArray, "tmpArray");
    }

    @Override // X.InterfaceC655010Pfs
    public final void yY(C270770Aca data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.u = data;
    }

    public String cl1(int i) {
        return C1621630sBy.LJJIIJ(R.string.__res_0x7f119d8d, Integer.valueOf(i));
    }

    @Override // X.InterfaceC655010Pfs
    public final void g4(C271280AdP firstLevelTabData) {
        Intrinsics.checkNotNullParameter(firstLevelTabData, "firstLevelTabData");
        if (firstLevelTabData.LIZLLL == FirstLevelTab.OrderSongTab.getValue()) {
            ll1(firstLevelTabData.LIZLLL);
        }
        ql1(firstLevelTabData);
    }

    @Override // X.InterfaceC655010Pfs
    public final void HJ(String mId) {
        Intrinsics.checkNotNullParameter(mId, "mId");
        Iterator it = ((ArrayList) this.v).iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((MusicPanel) it.next()).getMusic().LJIILJJIL(), mId)) {
                it.remove();
            }
        }
    }

    @Override // X.InterfaceC655010Pfs
    public final boolean ds0(String mId) {
        Intrinsics.checkNotNullParameter(mId, "mId");
        for (MusicPanel musicPanel : this.v) {
            if (Intrinsics.areEqual(musicPanel.getMusic().LJIILJJIL(), mId)) {
                if (musicPanel != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public boolean kl1(MusicPanel musicPanel) {
        String idString;
        InteractiveSongUserInfo interactiveSongUserInfo;
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        OrderInfo orderInfoLJJ = musicPanel.getMusic().LJJ();
        if (orderInfoLJJ != null && (interactiveSongUserInfo = orderInfoLJJ.topUser) != null) {
            idString = interactiveSongUserInfo.getIdString();
        } else {
            idString = null;
        }
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        return Intrinsics.areEqual(idString, currentUserIdStr);
    }

    public final void ol1(List<MusicPanel> list) {
        C0PS0 c0ps0;
        if (list.isEmpty() && (c0ps0 = this.c) != null) {
            c0ps0.ol1(new ArrayList());
        }
        C0PS0 c0ps02 = this.c;
        if (c0ps02 != null) {
            c0ps02.ml1(list);
        }
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.v, (Function1) AFLambdaS357S0000000_5.get$arr$(73));
    }

    @Override // X.InterfaceC655010Pfs
    public final boolean vg1(C270860Acj c270860Acj) {
        List<MusicPanel> list;
        if (c270860Acj != null && (list = c270860Acj.LJFF) != null) {
            for (Object obj : list) {
                PersonalSongInfo personalSongInfoLJJII = ((MusicPanel) obj).getMusic().LJJII();
                if (personalSongInfoLJJII != null && ((int) personalSongInfoLJJII.getMidiScore()) > 0) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public static void gl1(MusicPanel musicPanel) {
        String strLIZIZ = musicPanel.getMusic().LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLIZIZ, new String[]{"_"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() == 2 && Intrinsics.areEqual(listSplit$default.get(1), "multi")) {
            musicPanel.setFromPlayAll(Boolean.TRUE);
            musicPanel.getMusic().LJJIJLIJ((String) listSplit$default.get(0));
        }
    }

    @Override // X.InterfaceC655010Pfs
    public final void Q3(C270860Acj secondLevelTabData) {
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        if (secondLevelTabData.LJIIIIZZ == FirstLevelTab.OrderSongTab.getValue()) {
            ll1(secondLevelTabData.LJIIIIZZ);
        }
        Iterator<T> it = secondLevelTabData.LJFF.iterator();
        while (it.hasNext()) {
            Vc((MusicPanel) it.next());
        }
        if (Intrinsics.areEqual(secondLevelTabData.LIZ, "recently")) {
            ((ArrayList) this.p).clear();
            ((ArrayList) this.p).addAll(secondLevelTabData.LJFF);
            TT0(this.q, secondLevelTabData);
        }
    }

    public final String bl1(MusicPanel musicPanel) {
        String fromRequestType;
        String searchId;
        String str;
        KtvMusic music;
        WantListenInfo wantListenInfoLJJIIZ;
        if (isAnchor() && musicPanel != null && (music = musicPanel.getMusic()) != null && (wantListenInfoLJJIIZ = music.LJJIIZ()) != null && wantListenInfoLJJIIZ.getWantListenCount() > 0) {
            return "permit_want_to_listen";
        }
        String searchRequestId = null;
        if (musicPanel != null) {
            fromRequestType = musicPanel.getFromRequestType();
        } else {
            fromRequestType = null;
        }
        if (Intrinsics.areEqual(fromRequestType, "冷启推荐")) {
            return "冷启推荐";
        }
        if (musicPanel != null) {
            searchId = musicPanel.getSearchId();
        } else {
            searchId = null;
        }
        if (!TextUtils.isEmpty(searchId)) {
            if (musicPanel != null) {
                searchRequestId = musicPanel.getSearchRequestId();
            }
            if (!TextUtils.isEmpty(searchRequestId)) {
                return "search";
            }
        }
        C270860Acj c270860AcjLIZJ = KSongOrderSongUtilKt.LIZJ(this.a);
        if (c270860AcjLIZJ == null || (str = c270860AcjLIZJ.LIZ) == null) {
            return "recommend";
        }
        return str;
    }

    public final String dl1(String str) {
        String strRemoveSuffix;
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "_multi", false, 2, (Object) null)) {
            strRemoveSuffix = StringsKt__StringsKt.removeSuffix(str, (CharSequence) "_multi");
        } else {
            strRemoveSuffix = str;
        }
        if (Intrinsics.areEqual("want_to_listen", strRemoveSuffix)) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119df8);
            Intrinsics.checkNotNull(strLJJIII);
            return strLJJIII;
        }
        if (Intrinsics.areEqual(strRemoveSuffix, "search")) {
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119f1c);
            Intrinsics.checkNotNull(strLJJIII2);
            return strLJJIII2;
        }
        if (Intrinsics.areEqual(str, "冷启推荐")) {
            return "冷启推荐";
        }
        String str2 = (String) ((LinkedHashMap) this.e).get(strRemoveSuffix);
        if (str2 != null) {
            return str2;
        }
        return "推荐";
    }

    @Override // X.InterfaceC655010Pfs
    public final void if0(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0BZ7 c0bz7LIZ = C671030QDq.LIZ();
        if (c0bz7LIZ != null && c0bz7LIZ.LIZJ() && this.o) {
            if (!((Boolean) KtvSettingHelper.LJJJI.getValue()).booleanValue() || !z) {
                return;
            }
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BaseOrderSongViewModel ;; is from room create not return");
            sb.append(", invoke class :");
            sb.append(BaseOrderSongViewModel.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        }
        this.o = true;
        Disposable disposableLIZJ = C268660AYb.LIZ.LIZJ(jCurrentTimeMillis, getRoom().getId(), getRoom().getId(), new ALambdaS76S0110000_5(this, z, 0), new ALambdaS889S0100000_5(this, 125));
        if (disposableLIZJ != null) {
            RxUtilKt.LIZIZ(disposableLIZJ, this.B);
        }
    }

    @Override // X.InterfaceC655010Pfs
    public final void j20(boolean z) {
        String idString;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IBaseUser currentUser;
        long jCurrentTimeMillis = System.currentTimeMillis();
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUser = iMiddlewareUserCenterUser.getCurrentUser()) == null || (idString = currentUser.getIdString()) == null) {
            idString = "";
        }
        Disposable disposableLIZIZ = C268660AYb.LIZ.LIZIZ(jCurrentTimeMillis, getRoom().getId(), idString, new ALambdaS77S0110000_6(z, this, 22), AFLambdaS357S0000000_5.get$arr$(71));
        if (disposableLIZIZ != null) {
            RxUtilKt.LIZIZ(disposableLIZIZ, this.B);
        }
    }

    @Override // X.InterfaceC655010Pfs
    public final void n5(boolean z) {
        if (C310600Bzj.LIZJ()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f6684O < 2000) {
                ToastUtil.centerToast(R.string.__res_0x7f119e91);
                return;
            } else {
                this.f6684O = jCurrentTimeMillis;
                UtilityKotlinExtentionsKt.LIZJ(this, new ALambdaS25S0010000_15(z, 0));
                return;
            }
        }
        KtvContext.L1.getClass();
        if (C0PWP.LJI().Fl1()) {
            InterfaceC649820PUb value = C0PWP.LJI().vl1().getValue();
            if (value != null) {
                value.n5(z);
                return;
            }
            return;
        }
        MusicPanel musicPanelZk1 = Zk1();
        if (musicPanelZk1 == null) {
            return;
        }
        Lazy<KtvMusicControlManager> lazy = KtvMusicControlManager.LIZLLL;
        KtvMusicControlManager ktvMusicControlManagerLIZ = C270280Abn.LIZ();
        PauseMusicControlNode pauseMusicControlNode = new PauseMusicControlNode(musicPanelZk1, z, n41());
        KSongNodeProcessCallback kSongNodeProcessCallback = this.K;
        ktvMusicControlManagerLIZ.getClass();
        if (kSongNodeProcessCallback != null) {
            ktvMusicControlManagerLIZ.LJI(pauseMusicControlNode, kSongNodeProcessCallback);
        }
        ktvMusicControlManagerLIZ.LIZIZ.LIZIZ(pauseMusicControlNode);
        Function1<? super IMusicControlNode, Unit> function1 = ktvMusicControlManagerLIZ.LIZJ;
        if (function1 == null) {
            return;
        }
        function1.invoke(pauseMusicControlNode);
    }

    @Override // X.InterfaceC655010Pfs
    public final void AR(MusicPanel musicPanel) {
        InteractiveSongUserInfo interactiveSongUserInfo;
        String idString;
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        C0PRG.LIZIZ.getClass();
        JSONObject jSONObjectLJJ = C0PQC.LJJ(musicPanel.getMusic().LJIILIIL(), new JSONObject());
        String strLJIJJ = musicPanel.getMusic().LJIJJ();
        String str = "";
        if (strLJIJJ == null) {
            strLJIJJ = "";
        }
        C0PRG.LJJIIZI(LinkMonitorData.BusinessPinSong, C0PQC.LJJI(strLJIJJ, jSONObjectLJJ));
        long jCurrentTimeMillis = System.currentTimeMillis();
        KtvCommonModel ktvCommonModel = C268710AYg.LIZ;
        long id = getRoom().getId();
        long id2 = getRoom().getId();
        long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
        OrderInfo orderInfoLJJ = musicPanel.getMusic().LJJ();
        if (orderInfoLJJ != null && (interactiveSongUserInfo = orderInfoLJJ.topUser) != null && (idString = interactiveSongUserInfo.getIdString()) != null) {
            str = idString;
        }
        Disposable disposableLJIIIIZZ = ktvCommonModel.LJIIIIZZ(musicPanel.getMusic().LJJIIJZLJL(), jCurrentTimeMillis, id, id2, jLJIILIIL, str, new ALambdaS478S0200000_5(this, musicPanel, 22), AFLambdaS357S0000000_5.get$arr$(70));
        if (disposableLJIIIIZZ != null) {
            RxUtilKt.LIZIZ(disposableLJIIIIZZ, this.B);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC655010Pfs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIZ(com.bytedance.android.livesdk.message.model.MusicPanel r13) {
        /*
            r12 = this;
            com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper r3 = com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper.LIZ
            kotlin.Lazy r0 = r12.f
            java.lang.Object r2 = r0.getValue()
            com.bytedance.ies.sdk.widgets.DataCenter r2 = (com.bytedance.ies.sdk.widgets.DataCenter) r2
            java.lang.String r1 = "request_song"
            java.lang.String r0 = "chorus_join"
            r3.LJJJIL(r1, r0, r2, r13)
            boolean r0 = r12.isAnchor()
            java.lang.String r5 = "getString(...)"
            r1 = 0
            if (r0 == 0) goto L44
            java.lang.Class<com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp> r0 = com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp r0 = (com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp) r0
            if (r0 == 0) goto L28
            android.app.Activity r1 = r0.getTopActivity()
        L28:
            r0 = 2131860827(0x7f119d5b, float:1.935551E38)
            java.lang.String r4 = X.C1621630sBy.LJJIII(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            r0 = 1134(0x46e, float:1.589E-42)
            kotlin.jvm.internal.AFLambdaS301S0000000_5 r3 = kotlin.jvm.internal.AFLambdaS301S0000000_5.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS301S0000000_5 r3 = (kotlin.jvm.internal.AFLambdaS301S0000000_5) r3
            kotlin.jvm.internal.ALambdaS530S0200000_5 r2 = new kotlin.jvm.internal.ALambdaS530S0200000_5
            r0 = 1
            r2.<init>(r13, r12, r0)
            com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt.LJIIJ(r1, r4, r3, r2)
        L43:
            return
        L44:
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            r2 = 0
            if (r0 == 0) goto L80
            boolean r3 = r0.isAudienceLinkEngineOn()
            r0 = 1
            if (r3 != r0) goto L80
            java.lang.Class<com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp> r0 = com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp r0 = (com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp) r0
            if (r0 == 0) goto L64
            android.app.Activity r1 = r0.getTopActivity()
        L64:
            r0 = 2131860828(0x7f119d5c, float:1.9355512E38)
            java.lang.String r4 = X.C1621630sBy.LJJIII(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            r0 = 1135(0x46f, float:1.59E-42)
            kotlin.jvm.internal.AFLambdaS301S0000000_5 r3 = kotlin.jvm.internal.AFLambdaS301S0000000_5.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS301S0000000_5 r3 = (kotlin.jvm.internal.AFLambdaS301S0000000_5) r3
            kotlin.jvm.internal.ALambdaS530S0200000_5 r2 = new kotlin.jvm.internal.ALambdaS530S0200000_5
            r0 = 2
            r2.<init>(r13, r12, r0)
            com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt.LJIIJ(r1, r4, r3, r2)
            return
        L80:
            com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.model.KtvModeModel r6 = X.C268660AYb.LIZ
            long r7 = java.lang.System.currentTimeMillis()
            com.bytedance.android.live.soloktv.model.JumpRealTimeChorusRoomParams r9 = new com.bytedance.android.live.soloktv.model.JumpRealTimeChorusRoomParams
            com.bytedance.android.live.soloktv.model.JumpScene r0 = com.bytedance.android.live.soloktv.model.JumpScene.KTV
            int r0 = r0.getValue()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            com.google.gson.Gson r4 = X.C0E5W.LIZJ
            com.bytedance.android.live.soloktv.model.JumpRoomInfo r5 = new com.bytedance.android.live.soloktv.model.JumpRoomInfo
            if (r13 == 0) goto Leb
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r13.getMusic()
            if (r0 == 0) goto Leb
            java.util.List r0 = r0.LJJIIJ()
            if (r0 == 0) goto Leb
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r2)
            X.0A8m r0 = (X.C262010A8m) r0
            if (r0 == 0) goto Leb
            java.lang.Long r0 = r0.b
            if (r0 == 0) goto Leb
            java.lang.String r2 = r0.toString()
        Lb4:
            long r0 = r13.getMusicId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r1 = r0.toString()
        Lc0:
            java.lang.String r0 = ""
            r5.<init>(r2, r1, r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r5)
            java.lang.String r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r4, r0)
            r9.<init>(r3, r0)
            kotlin.jvm.internal.ALambdaS889S0100000_5 r10 = new kotlin.jvm.internal.ALambdaS889S0100000_5
            r0 = 129(0x81, float:1.81E-43)
            r10.<init>(r12, r0)
            r0 = 69
            kotlin.jvm.internal.AFLambdaS357S0000000_5 r11 = kotlin.jvm.internal.AFLambdaS357S0000000_5.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS357S0000000_5 r11 = (kotlin.jvm.internal.AFLambdaS357S0000000_5) r11
            io.reactivex.disposables.Disposable r1 = r6.LJ(r7, r9, r10, r11)
            if (r1 == 0) goto L43
            io.reactivex.disposables.CompositeDisposable r0 = r12.B
            com.bytedance.android.live.core.utils.rxutils.RxUtilKt.LIZIZ(r1, r0)
            return
        Leb:
            r2 = r1
            if (r13 == 0) goto Lc0
            goto Lb4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel.LJJIZ(com.bytedance.android.livesdk.message.model.MusicPanel):void");
    }

    @Override // X.InterfaceC655010Pfs
    public final void Rg0(C270860Acj c270860Acj) {
        if (c270860Acj != null && Intrinsics.areEqual(c270860Acj.LIZ, "room_hot")) {
            List listTake = CollectionsKt___CollectionsKt.take(c270860Acj.LJFF, 5);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listTake) {
                if (!this.y.contains(Long.valueOf(((MusicPanel) obj).getMusic().LJIILIIL()))) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                MusicPanel musicPanel = (MusicPanel) it.next();
                this.y.add(Long.valueOf(musicPanel.getMusic().LJIILIIL()));
                KtvMusicManager.LJ(KtvMusicManager.LIZ, musicPanel, new InterfaceC271070Ad4() { // from class: X.0AZz
                    @Override // X.InterfaceC271070Ad4
                    public final void LIZJ(int i, MusicPanel musicPanel2) {
                    }

                    @Override // X.InterfaceC271070Ad4
                    public final void LIZ(MusicPanel musicPanel2, int i, String errorMsg) {
                        Long lValueOf;
                        KtvMusic music;
                        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("wifiDownloadCallback ;; onFailed ;; musicId == ");
                        if (musicPanel2 != null && (music = musicPanel2.getMusic()) != null) {
                            lValueOf = Long.valueOf(music.LJIILIIL());
                        } else {
                            lValueOf = null;
                        }
                        sb.append(lValueOf);
                        sb.append(" ;; errorCode ;; ");
                        sb.append(i);
                        sb.append(" ;; errorMsg == ");
                        sb.append(errorMsg);
                        ALogger.i("BaseOrderSongViewModel", StringBuilderCache.release(sb));
                    }

                    @Override // X.InterfaceC271070Ad4
                    public final void LIZIZ(MusicPanel musicPanel2, String str, String str2) {
                        Long lValueOf;
                        KtvMusic music;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("wifiDownloadCallback ;; onSuccessed ;; musicId == ");
                        if (musicPanel2 != null && (music = musicPanel2.getMusic()) != null) {
                            lValueOf = Long.valueOf(music.LJIILIIL());
                        } else {
                            lValueOf = null;
                        }
                        sb.append(lValueOf);
                        ALogger.i("BaseOrderSongViewModel", StringBuilderCache.release(sb));
                    }
                }, true, null, false, 24);
                arrayList2.add(Unit.INSTANCE);
            }
        }
    }

    public void ll1(int i) {
        List<C270860Acj> listZi1;
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long id = getRoom().getId();
        ArrayList arrayList = new ArrayList();
        InterfaceC271390Ada interfaceC271390Ada = this.a;
        if (interfaceC271390Ada != null && (listZi1 = interfaceC271390Ada.Zi1(i)) != null) {
            Iterator<T> it = listZi1.iterator();
            while (it.hasNext()) {
                Map<String, String> map = ((C270860Acj) it.next()).LIZJ;
                if (map != null && (str = map.get(PlaylistLabel.Companion.getEXTRA_KEY_ACTIVITY_ID())) != null) {
                    arrayList.add(Long.valueOf(Long.parseLong(str)));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        String string = Arrays.toString(CollectionsKt___CollectionsKt.toLongArray(arrayList));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strSubstring = string.substring(1, string.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        Disposable disposableLIZ = C268660AYb.LIZ.LIZ(jCurrentTimeMillis, id, strSubstring, new ALambdaS889S0100000_5(this, 133), AFLambdaS357S0000000_5.get$arr$(72));
        if (disposableLIZ != null) {
            RxUtilKt.LIZIZ(disposableLIZ, this.B);
        }
    }

    @Override // X.InterfaceC655010Pfs
    public final void moveOrderedSongToOtherRoom(long j) {
        Context context;
        WeakReference<Context> weakReference = this.x;
        if (weakReference != null) {
            context = weakReference.get();
        } else {
            context = null;
        }
        if (context != null && (context instanceof LifecycleOwner)) {
            List<MusicPanel> list = this.w;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) list;
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((MusicPanel) it.next()).getMusic().LJIILIIL()));
            }
            String string = new JSONArray((Collection) arrayList).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("moveOrderedSongToOtherRoom, song list size: ");
            sb.append(arrayList.size());
            String strRelease = StringBuilderCache.release(sb);
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(", invoke class :");
            sb2.append(List.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
            Disposable disposableLIZIZ = C268710AYg.LIZ.LIZIZ(System.currentTimeMillis(), j, j, 0L, 0, "recommend", "", "", string, new ALambdaS478S0200000_5((List) arrayList2, (List<MusicPanel>) this, (BaseOrderSongViewModel) 21), new ALambdaS889S0100000_5(arrayList2, (List<InteractEntranceCell>) 130));
            if (disposableLIZIZ != null) {
                RxUtilKt.LIZIZ(disposableLIZIZ, this.B);
                return;
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("moveOrderedSongToOtherRoom, context: ");
        sb3.append(context);
        String strRelease2 = StringBuilderCache.release(sb3);
        String strLIZIZ2 = C269880Ab9.LIZIZ();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease2);
        sb4.append(", invoke class :");
        sb4.append(BaseOrderSongViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ2, StringBuilderCache.release(sb4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void nl1(MusicPanel panel) {
        InterfaceC649050PRc value;
        Intrinsics.checkNotNullParameter(panel, "panel");
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        if (!isAnchor()) {
            Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
            if ((num == null || num.intValue() != 0) && currentScene != 0) {
                return;
            }
            C311420C2n.c.getClass();
            if (C648770PQa.LJI() || C310600Bzj.LIZJ()) {
                return;
            }
            this.j = true;
            InterfaceC270250Abk interfaceC270250AbkEl1 = el1();
            if (interfaceC270250AbkEl1 != null) {
                interfaceC270250AbkEl1.Hk(panel.getMusic(), panel.getFromRequestType(), LinkApplyType.SONG, null);
            }
            if (isAnchor()) {
                return;
            }
            KtvContext.L1.getClass();
            InterfaceC1162704Zy<InterfaceC649050PRc> interfaceC1162704ZyTl1 = C0PWP.LJI().tl1();
            if (interfaceC1162704ZyTl1 == null || (value = interfaceC1162704ZyTl1.getValue()) == null || !value.LJIIL()) {
                return;
            }
            Disposable disposable = this.C;
            if (disposable != null && !disposable.isDisposed()) {
                disposable.dispose();
            }
            ((ArrayList) this.i).add(panel);
            this.C = Observable.timer(this.D, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 124), 27));
        }
    }

    public final void ql1(C271280AdP firstLevelTabData) {
        Intrinsics.checkNotNullParameter(firstLevelTabData, "firstLevelTabData");
        for (C270860Acj c270860Acj : firstLevelTabData.LIZ.values()) {
            if (Intrinsics.areEqual(c270860Acj.LIZ, "sung")) {
                this.e.put(c270860Acj.LIZ, "已唱");
            } else if (Intrinsics.areEqual(c270860Acj.LIZ, "want_listen")) {
                this.e.put(c270860Acj.LIZ, "听歌");
            } else if (Intrinsics.areEqual(c270860Acj.LIZ, "mine_want_sing")) {
                this.e.put(c270860Acj.LIZ, "我的想唱");
            } else if (Intrinsics.areEqual(c270860Acj.LIZ, "multi_chorus")) {
                this.e.put(c270860Acj.LIZ, "一起唱");
            } else if (Intrinsics.areEqual(c270860Acj.LIZ, "single_sing")) {
                this.e.put(c270860Acj.LIZ, "单人唱");
            } else {
                this.e.put(c270860Acj.LIZ, c270860Acj.LIZIZ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Vc(com.bytedance.android.livesdk.message.model.MusicPanel r18) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel.Vc(com.bytedance.android.livesdk.message.model.MusicPanel):void");
    }

    public final void Yk1(MusicPanel musicPanel) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        if (kl1(musicPanel)) {
            if (musicPanel.getLrcLocalPath().length() == 0 && ((AbstractC648660PPp) this.E.getValue()).LIZLLL(musicPanel.getMusic()).length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(((AbstractC648660PPp) this.E.getValue()).LIZIZ(musicPanel.getMusic()));
                sb.append(((AbstractC648660PPp) this.E.getValue()).LIZ(musicPanel.getMusic()));
                musicPanel.setLrcLocalPath(StringBuilderCache.release(sb));
            }
            if (musicPanel.getFullTrackLocalPath().length() == 0 && ((AbstractC648660PPp) this.G.getValue()).LIZLLL(musicPanel.getMusic()).length() > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(((AbstractC648660PPp) this.G.getValue()).LIZIZ(musicPanel.getMusic()));
                sb2.append(((AbstractC648660PPp) this.G.getValue()).LIZ(musicPanel.getMusic()));
                musicPanel.setFullTrackLocalPath(StringBuilderCache.release(sb2));
            }
            if (musicPanel.getMidiLocalPath().length() == 0 && ((AbstractC648660PPp) this.H.getValue()).LIZLLL(musicPanel.getMusic()).length() > 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(((AbstractC648660PPp) this.H.getValue()).LIZIZ(musicPanel.getMusic()));
                sb3.append(((AbstractC648660PPp) this.H.getValue()).LIZ(musicPanel.getMusic()));
                musicPanel.setMidiLocalPath(StringBuilderCache.release(sb3));
            }
            if (musicPanel.getAccompanimentTrackLocalPath().length() == 0 && ((AbstractC648660PPp) this.F.getValue()).LIZLLL(musicPanel.getMusic()).length() > 0) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(((AbstractC648660PPp) this.F.getValue()).LIZIZ(musicPanel.getMusic()));
                sb4.append(((AbstractC648660PPp) this.F.getValue()).LIZ(musicPanel.getMusic()));
                musicPanel.setAccompanimentTrackLocalPath(StringBuilderCache.release(sb4));
            }
            if (musicPanel.getVideoLocalPath().length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                ((AbstractC648660PPp) this.I.getValue()).LIZLLL(musicPanel.getMusic());
                if ("".length() > 0) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(((AbstractC648660PPp) this.I.getValue()).LIZIZ(musicPanel.getMusic()));
                    ((AbstractC648660PPp) this.I.getValue()).LIZ(musicPanel.getMusic());
                    sb5.append("");
                    musicPanel.setVideoLocalPath(StringBuilderCache.release(sb5));
                }
            }
            if (musicPanel.getMidiLocalPath().length() == 0 && ((AbstractC648660PPp) this.f6683J.getValue()).LIZLLL(musicPanel.getMusic()).length() > 0) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(((AbstractC648660PPp) this.f6683J.getValue()).LIZIZ(musicPanel.getMusic()));
                sb6.append(((AbstractC648660PPp) this.f6683J.getValue()).LIZ(musicPanel.getMusic()));
                musicPanel.setMidiLocalPath(StringBuilderCache.release(sb6));
            }
        }
    }

    public final void il1(MusicPanel musicPanel) {
        InterfaceC649050PRc value;
        String str;
        boolean zContains;
        String strLIZIZ;
        String strLIZ;
        Object obj;
        PersonalSongInfo personalSongInfoLJJII;
        C270770Aca c270770Aca;
        KtvContext.L1.getClass();
        InterfaceC1162704Zy<InterfaceC649050PRc> interfaceC1162704ZyTl1 = C0PWP.LJI().tl1();
        if (interfaceC1162704ZyTl1 != null) {
            value = interfaceC1162704ZyTl1.getValue();
        } else {
            value = null;
        }
        String fromRequestType = musicPanel.getFromRequestType();
        String userType = C270760AcZ.LJI();
        String strLJIJJ = musicPanel.getMusic().LJIJJ();
        String str2 = "";
        if (strLJIJJ == null) {
            strLJIJJ = "";
        }
        long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
        String strLJIIJ = musicPanel.getMusic().LJIIJ();
        if (strLJIIJ == null) {
            strLJIIJ = "";
        }
        String artistId = musicPanel.getArtistIdsString();
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene() == 0) {
            str = LiveAudienceAvatarConfig.DEFAULT;
        } else {
            str = "radio";
        }
        String str3 = this.z;
        if (str3 == null && ((c270770Aca = this.u) == null || (str3 = c270770Aca.LIZ) == null)) {
            str3 = "bottom";
        }
        List<String> tags = musicPanel.getMusic().getTags();
        if (tags != null) {
            zContains = tags.contains("原唱");
        } else {
            zContains = false;
        }
        if (value != null) {
            strLIZIZ = value.LIZIZ();
            strLIZ = value.LIZ();
        } else {
            strLIZIZ = null;
            strLIZ = null;
        }
        Intrinsics.checkNotNullParameter(fromRequestType, "fromRequestType");
        Intrinsics.checkNotNullParameter(userType, "userType");
        Intrinsics.checkNotNullParameter(artistId, "artistId");
        Pair[] pairArr = new Pair[14];
        pairArr[0] = TuplesKt.to("from_request_type", fromRequestType);
        pairArr[1] = TuplesKt.to("artist_id", artistId);
        pairArr[2] = TuplesKt.to("artist_name", strLJIIJ);
        pairArr[3] = TuplesKt.to("function_type", KtvLoggerHelper.LJJIJIIJI(str));
        pairArr[4] = TuplesKt.to("enter_from", "bottom");
        pairArr[5] = TuplesKt.to("is_original", ProfileManager.VERSION);
        if (!zContains) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[6] = TuplesKt.to("is_original_flag", obj);
        pairArr[7] = TuplesKt.to("is_play_all", ProfileManager.VERSION);
        pairArr[8] = TuplesKt.to("user_type", userType);
        pairArr[9] = TuplesKt.to("song_name", strLJIJJ);
        pairArr[10] = TuplesKt.to("song_id", String.valueOf(jLJIILIIL));
        pairArr[11] = TuplesKt.to("is_priority_sing", "0");
        pairArr[12] = TuplesKt.to("live_type", KtvLoggerHelper.LJJIIZI());
        pairArr[13] = TuplesKt.to("enter_from", str3);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        KtvLoggerHelper.LJJLIIIJLLLLLLLZ(mapHashMapOf);
        mapHashMapOf.put("function_type2", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2());
        if (strLIZIZ != null) {
            mapHashMapOf.put("ksong_element_source", strLIZIZ);
        }
        if (strLIZ != null) {
            mapHashMapOf.put("element_open_method", strLIZ);
        }
        KtvLoggerHelper.LJJLIIIJLJLI(musicPanel, mapHashMapOf);
        mapHashMapOf.put("midi_score", "");
        KtvMusic music = musicPanel.getMusic();
        if (music != null && (personalSongInfoLJJII = music.LJJII()) != null) {
            double midiScore = personalSongInfoLJJII.getMidiScore();
            if (midiScore > 0.0d) {
                mapHashMapOf.put("midi_score", String.valueOf(midiScore));
            }
        }
        C269520AaZ.LIZIZ(mapHashMapOf);
        String topUserIdString = musicPanel.getTopUserIdString();
        if (topUserIdString != null) {
            str2 = topUserIdString;
        }
        C269520AaZ.LIZJ(str2, mapHashMapOf);
        if (Intrinsics.areEqual(fromRequestType, "recommend") || Intrinsics.areEqual(fromRequestType, "推荐")) {
            C270210Abg.LIZ(musicPanel, mapHashMapOf, true);
        }
        C648850PQi.LIZIZ(mapHashMapOf);
        MiddlewareLiveLogger.inst().sendLog("livesdk_ksong_request_song_success", mapHashMapOf, IRoom.class, C274780Aj3.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0311  */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r22) {
        /*
            Method dump skipped, instructions count: 847
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }

    @Override // X.InterfaceC655010Pfs
    public void RR(LifecycleOwner lifecycleOwner, AConsumerS102S0100000_15 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // X.InterfaceC655010Pfs
    public final void BG(LifecycleOwner lifecycleOwner, AObjectS153S0100000_15 observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.f6686t.observe(lifecycleOwner, observer);
    }

    @Override // X.InterfaceC655010Pfs
    public void V5(LifecycleOwner owner, AObjectS153S0100000_15 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // X.InterfaceC655010Pfs
    public final void Xq0(LifecycleOwner owner, Observer<MusicPanel> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.h.observe(owner, observer);
    }

    public void jT(Context context, MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
    }

    @Override // X.InterfaceC655010Pfs
    public void kv(KtvSongWaitingUser waitingUser, C270860Acj secondLevelTabData) {
        Intrinsics.checkNotNullParameter(waitingUser, "waitingUser");
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
    }

    @Override // X.InterfaceC655010Pfs
    public final void wD0(LifecycleOwner owner, Observer<MusicPanel> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.g.observe(owner, observer);
    }

    @Override // X.InterfaceC655010Pfs
    public void zX0(KtvSongWaitingUser waitingUser, C270860Acj secondLevelTabData) {
        Intrinsics.checkNotNullParameter(waitingUser, "waitingUser");
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
    }

    @Override // X.InterfaceC655010Pfs
    public final void qq0(LifecycleOwner owner, AObjectS145S0100000_5 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.f6685m.LIZJ.observe(owner, observer);
    }

    public final List ml1(String tabDescription, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(tabDescription, "tabDescription");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            KtvMusic ktvMusic = (KtvMusic) it.next();
            KtvUtilsKt.LIZJ(ktvMusic);
            MusicPanel musicPanel = new MusicPanel(ktvMusic, 1, tabDescription, false, MusicPanel.MusicPanelSource.KTV, null, null, 536870868);
            Vc(musicPanel);
            arrayList.add(musicPanel);
        }
        return arrayList;
    }

    public void LJJIJIL(MusicPanel musicPanel, InterfaceC270380Abx favoriteCallback) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
        C649390PSk.LJ(musicPanel);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
        Disposable disposableLIZ = C268710AYg.LIZ.LIZ(jCurrentTimeMillis, jLJIILIIL, musicPanel.getMusic().LJJIIJZLJL(), new ALambdaS7S0300100_5(jLJIILIIL, musicPanel, favoriteCallback, this, 1), AFLambdaS357S0000000_5.get$arr$(65));
        if (disposableLIZ != null) {
            RxUtilKt.LIZIZ(disposableLIZ, this.B);
        }
    }

    public void LJJJJIZL(MusicPanel musicPanel, InterfaceC270380Abx favoriteCallback) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
        C649390PSk.LJ(musicPanel);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
        Disposable disposableLIZJ = C268710AYg.LIZ.LIZJ(jCurrentTimeMillis, jLJIILIIL, musicPanel.getMusic().LJJIIJZLJL(), new ALambdaS7S0300100_5(jLJIILIIL, musicPanel, favoriteCallback, this, 2), AFLambdaS357S0000000_5.get$arr$(66));
        if (disposableLIZJ != null) {
            RxUtilKt.LIZIZ(disposableLIZJ, this.B);
        }
    }

    @Override // X.InterfaceC655010Pfs
    public final void TT0(String sortType, C270860Acj data) {
        Intrinsics.checkNotNullParameter(sortType, "sortType");
        Intrinsics.checkNotNullParameter(data, "data");
        this.q = sortType;
        if (((ArrayList) this.p).isEmpty() && (!data.LJFF.isEmpty())) {
            ((ArrayList) this.p).addAll(data.LJFF);
        }
        if (Intrinsics.areEqual(sortType, C655520Pgh.LIZ)) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(data.LJFF, new Comparator() { // from class: X.0Aa6
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    Number numberValueOf;
                    MusicPanel musicPanel = (MusicPanel) obj;
                    PersonalSongInfo personalSongInfoLJJII = ((MusicPanel) obj2).getMusic().LJJII();
                    Number numberValueOf2 = Float.valueOf(0.0f);
                    if (personalSongInfoLJJII != null) {
                        numberValueOf = Double.valueOf(personalSongInfoLJJII.getMidiScore());
                    } else {
                        numberValueOf = numberValueOf2;
                    }
                    double dDoubleValue = numberValueOf.doubleValue();
                    PersonalSongInfo personalSongInfoLJJII2 = musicPanel.getMusic().LJJII();
                    if (personalSongInfoLJJII2 != null) {
                        numberValueOf2 = Double.valueOf(personalSongInfoLJJII2.getMidiScore());
                    }
                    double dDoubleValue2 = dDoubleValue - numberValueOf2.doubleValue();
                    if (dDoubleValue2 > 0.0d) {
                        return 1;
                    }
                    if (dDoubleValue2 < 0.0d) {
                        return -1;
                    }
                    return 0;
                }
            });
            InterfaceC271390Ada interfaceC271390Ada = this.a;
            if (interfaceC271390Ada != null) {
                interfaceC271390Ada.QV0(data);
                return;
            }
            return;
        }
        List<MusicPanel> list = this.p;
        if (!(!list.isEmpty())) {
            return;
        }
        data.LJFF.clear();
        data.LJFF.addAll(list);
        InterfaceC271390Ada interfaceC271390Ada2 = this.a;
        if (interfaceC271390Ada2 == null) {
            return;
        }
        interfaceC271390Ada2.QV0(data);
    }

    @Override // X.InterfaceC655010Pfs
    public final void fL0(Function1 function1, boolean z) {
        C0AT9 c0at9 = this.f6685m;
        if (c0at9.LIZ) {
            return;
        }
        c0at9.LIZ = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long id = getRoom().getId();
        if (!z) {
            this.f6685m.LIZIZ = null;
        }
        String str = this.f6685m.LIZIZ;
        Disposable disposableLIZLLL = C268660AYb.LIZ.LIZLLL(jCurrentTimeMillis, id, str, new ALambdaS7S1210000_5(this, (BaseOrderSongViewModel) z, (boolean) str, (String) function1, (Function1<? super Boolean, Unit>) 1), new ALambdaS478S0200000_5(this, (BaseOrderSongViewModel) function1, (Function1<? super Boolean, Unit>) 23));
        if (disposableLIZLLL != null) {
            RxUtilKt.LIZIZ(disposableLIZLLL, this.B);
        }
    }

    @Override // X.InterfaceC655010Pfs
    public final void mU0(List<MusicPanel> unSelectedMusicList, C270860Acj c270860Acj) throws JSONException {
        C0PVZ curState;
        String str;
        Intrinsics.checkNotNullParameter(unSelectedMusicList, "unSelectedMusicList");
        KtvContext.L1.getClass();
        InterfaceC649360PSh value = C0PWP.LJI().ol1().getValue();
        if (value != null) {
            curState = value.getCurState();
        } else {
            curState = null;
        }
        if (curState instanceof C0PWC) {
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("orderPlayAllSong, ktv has closed!");
            sb.append(", invoke class :");
            sb.append(BaseOrderSongViewModel.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = unSelectedMusicList.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((MusicPanel) it.next()).getMusic().LJIILIIL()));
        }
        String string = new JSONArray((Collection) arrayList).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("orderPlayAllSong, song list size: ");
        sb2.append(arrayList.size());
        String strRelease = StringBuilderCache.release(sb2);
        String strLIZIZ2 = C269880Ab9.LIZIZ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(", invoke class :");
        sb3.append(BaseOrderSongViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ2, StringBuilderCache.release(sb3));
        int size = arrayList.size();
        if (c270860Acj != null) {
            str = c270860Acj.LIZ;
        } else {
            str = null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("size", size);
        if (str != null) {
            jSONObject.put("source", str);
        }
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.AddSongChain, "addSongAll", 0, null, jSONObject, 88);
        long jCurrentTimeMillis = System.currentTimeMillis();
        KtvCommonModel ktvCommonModel = C268710AYg.LIZ;
        long id = getRoom().getId();
        long id2 = getRoom().getId();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(bl1(null));
        sb4.append("_multi");
        Disposable disposableLIZIZ = ktvCommonModel.LIZIZ(jCurrentTimeMillis, id, id2, 0L, 0, StringBuilderCache.release(sb4), "", "", string, new ALambdaS228S0300000_5((List) unSelectedMusicList, (List<MusicPanel>) c270860Acj, (C270860Acj) this, (BaseOrderSongViewModel) 2), new ALambdaS889S0100000_5(this, 131));
        if (disposableLIZIZ != null) {
            RxUtilKt.LIZIZ(disposableLIZIZ, this.B);
        }
    }

    @Override // X.InterfaceC655010Pfs
    public void hl0(Context context, MusicPanel musicPanel, RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
    }

    public final void jl1(long j, List list, boolean z) {
        Activity topActivity;
        IMiddlewareLiveService liveService;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://webcast_room?room_id=");
        sb.append(j);
        sb.append("&enter_from_merge=");
        EnterRtChorusRoomSource enterRtChorusRoomSource = EnterRtChorusRoomSource.ANCHOR_KSONG;
        sb.append(enterRtChorusRoomSource.getPair().getFirst());
        sb.append("&enter_method=");
        sb.append(enterRtChorusRoomSource.getPair().getSecond());
        String strRelease = StringBuilderCache.release(sb);
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("&auto_link_mic=");
            sb2.append(z);
            sb2.append("&action=join_chorus");
            strRelease = StringBuilderCache.release(sb2);
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(j);
        if (Lists.notEmpty(list) && list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(((Number) it.next()).longValue());
            }
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append("&enable_feed_drawer=1&room_id_list=");
        sb3.append(string);
        String strRelease2 = StringBuilderCache.release(sb3);
        IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
        if (iMiddlewareHostApp != null && (topActivity = iMiddlewareHostApp.getTopActivity()) != null && (liveService = TTLiveServiceMiddleware.getLiveService()) != null) {
            liveService.handleSchema(topActivity, Uri.parse(strRelease2));
        }
    }

    @Override // X.InterfaceC655010Pfs
    public final void yY0(final MusicPanel musicPanel, final boolean z, final Boolean bool) {
        final boolean zLJJIJIIJIL;
        String idString;
        InteractiveSongUserInfo interactiveSongUserInfo;
        MusicPanel musicPanelCl1;
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        C0PS0 c0ps0 = this.c;
        if (c0ps0 != null && (musicPanelCl1 = c0ps0.cl1()) != null) {
            zLJJIJIIJIL = musicPanel.getMusic().LJJIJIIJIL(musicPanelCl1.getMusic());
        } else {
            zLJJIJIIJIL = false;
        }
        C0PRG.LJJIJIIJI(musicPanel.getMusic().LJIILIIL(), "start_cut");
        long jCurrentTimeMillis = System.currentTimeMillis();
        KtvCommonModel ktvCommonModel = C268710AYg.LIZ;
        long id = getRoom().getId();
        long id2 = getRoom().getId();
        long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
        OrderInfo orderInfoLJJ = musicPanel.getMusic().LJJ();
        if (orderInfoLJJ == null || (interactiveSongUserInfo = orderInfoLJJ.topUser) == null || (idString = interactiveSongUserInfo.getIdString()) == null) {
            idString = "";
        }
        Disposable disposableLJIIIZ = ktvCommonModel.LJIIIZ(jCurrentTimeMillis, id, id2, jLJIILIIL, idString, false, musicPanel.getMusic().LJJIIJZLJL(), KtvUtilsKt.LJIIIIZZ(musicPanel), new Function1<AbstractC19783912Ly, Unit>() { // from class: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel$removeMusic$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC19783912Ly abstractC19783912Ly) {
                List<MusicPanel> arrayList;
                Object next;
                Integer num;
                AbstractC19783912Ly it = abstractC19783912Ly;
                Intrinsics.checkNotNullParameter(it, "it");
                C0PRG.LJJIJIIJI(musicPanel.getMusic().LJIILIIL(), "cut_api_success");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeMusic:");
                sb.append(musicPanel.getMusic().LJIJJ());
                String strRelease = StringBuilderCache.release(sb);
                String strLIZIZ = C269880Ab9.LIZIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(", invoke class :");
                sb2.append(BaseOrderSongViewModel.class.getSimpleName());
                ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
                C0PS0 c0ps02 = this.c;
                if (c0ps02 == null || (arrayList = c0ps02.al1()) == null) {
                    arrayList = new ArrayList<>();
                }
                List<MusicPanel> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                MusicPanel musicPanel2 = musicPanel;
                BaseOrderSongViewModel baseOrderSongViewModel = this;
                mutableList.remove(musicPanel2);
                C0PRG.LJJIJIIJI(musicPanel2.getMusic().LJIILIIL(), "cut_music_list_change");
                Iterator<T> it2 = mutableList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (KtvUtilsKt.LJJI(((MusicPanel) next).getMusic())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next == null && (num = (Integer) C0C7H.LJIIJ().LIZIZ) != null && num.intValue() == 1) {
                    baseOrderSongViewModel.getClass();
                    InterfaceC270250Abk interfaceC270250AbkEl1 = BaseOrderSongViewModel.el1();
                    if (interfaceC270250AbkEl1 != null) {
                        interfaceC270250AbkEl1.pb(null);
                    }
                }
                baseOrderSongViewModel.ol1(mutableList);
                if (z) {
                    KtvContext.L1.getClass();
                    boolean zFl1 = C0PWP.LJI().Fl1();
                    if (zLJJIJIIJIL && (zFl1 || Intrinsics.areEqual(bool, Boolean.TRUE))) {
                        ToastUtil.centerToast(R.string.__res_0x7f119e1c);
                    } else {
                        ToastUtil.centerToast(R.string.__res_0x7f119eb6);
                    }
                }
                return Unit.INSTANCE;
            }
        }, new ALambdaS889S0100000_5(musicPanel, 132));
        if (disposableLJIIIZ != null) {
            RxUtilKt.LIZIZ(disposableLJIIIZ, this.B);
        }
    }

    /* JADX WARN: Type inference failed for: r0v57, types: [X.0Ab7] */
    /* JADX WARN: Type inference failed for: r0v58, types: [X.0Aap] */
    public BaseOrderSongViewModel(InterfaceC271390Ada interfaceC271390Ada, InterfaceC655600Pgp interfaceC655600Pgp, C0PS0 c0ps0) {
        this.a = interfaceC271390Ada;
        this.b = interfaceC655600Pgp;
        this.c = c0ps0;
        MutableLiveData<C271010Acy> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(new C271010Acy(0));
        this.r = mutableLiveData;
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(84));
        this.f6686t = new MutableLiveData<>();
        this.v = new ArrayList();
        this.w = new ArrayList();
        this.y = new LinkedHashSet();
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(1133));
        this.B = new CompositeDisposable();
        this.D = ((Number) C668970Q5s.LJLJJLL.getValue(null, C668970Q5s.LIZ[83])).longValue();
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(1136));
        this.F = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(1130));
        this.G = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(1132));
        this.H = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(1137));
        this.I = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(1139));
        this.f6683J = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(1138));
        this.K = new KSongNodeProcessCallback();
        this.L = new InterfaceC1698806eF() { // from class: X.0Ab7
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                Integer num = (Integer) obj;
                if (num != null && (num.intValue() == 2 || num.intValue() == 0)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("linkState change. state=");
                    sb.append(num);
                    ALogger.i("BaseOrderSongViewModel", StringBuilderCache.release(sb));
                    if (((Boolean) C668970Q5s.LJLJLJ.getValue(null, C668970Q5s.LIZ[85])).booleanValue()) {
                        BaseOrderSongViewModel baseOrderSongViewModel = this.a;
                        baseOrderSongViewModel.N = true;
                        baseOrderSongViewModel.ll1(FirstLevelTab.OrderSongTab.getValue());
                    }
                    BaseOrderSongViewModel baseOrderSongViewModel2 = this.a;
                    if (baseOrderSongViewModel2.k) {
                        baseOrderSongViewModel2.k = false;
                        return;
                    } else {
                        baseOrderSongViewModel2.j = false;
                        return;
                    }
                }
                this.a.j = true;
            }
        };
        this.M = new InterfaceC1698806eF() { // from class: X.0Aap
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("link in room change, state == ");
                sb.append(obj);
                ALogger.i("BaseOrderSongViewModel", StringBuilderCache.release(sb));
                this.a.k = Intrinsics.areEqual(obj, Boolean.TRUE);
            }
        };
    }

    @Override // X.InterfaceC655010Pfs
    public void Oa0(Context context, MusicPanel musicPanel, RecyclerView.ViewHolder viewHolder, C652340PbZ c652340PbZ) {
        Long lValueOf;
        String strLJIJJ;
        long jLJIILIIL;
        List<String> listLJIILLIIL;
        String str;
        KtvMusic music;
        KtvMusic music2;
        KtvMusic music3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        if (c652340PbZ != null) {
            ModeType modeTypeN41 = n41();
            Intrinsics.checkNotNullParameter(modeTypeN41, "<set-?>");
            c652340PbZ.LIZIZ = modeTypeN41;
        } else {
            c652340PbZ = new AddMusicControlNode(musicPanel, viewHolder, n41());
        }
        if (C07NN.LIZLLL((DataCenter) this.f.getValue()).ch() && !C07NN.LIZLLL((DataCenter) this.f.getValue()).Hg(PaidSceneEnum.PAID_ROOM)) {
            C0PRG.LIZIZ.getClass();
            C0PRG.LJJIII(musicPanel, C0PRG.LJII);
            ToastUtil.centerToast(R.string.__res_0x7f11a98c);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addSong ;; songId: ");
        MusicPanel musicPanel2 = c652340PbZ.LIZ;
        Long lValueOf2 = null;
        if (musicPanel2 != null && (music3 = musicPanel2.getMusic()) != null) {
            lValueOf = Long.valueOf(music3.LJIILIIL());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", title: ");
        MusicPanel musicPanel3 = c652340PbZ.LIZ;
        if (musicPanel3 != null && (music2 = musicPanel3.getMusic()) != null) {
            strLJIJJ = music2.LJIJJ();
        } else {
            strLJIJJ = null;
        }
        sb.append(strLJIJJ);
        ALogger.i("BaseOrderSongViewModel", StringBuilderCache.release(sb));
        String strBl1 = bl1(c652340PbZ.LIZ);
        JSONObject jSONObject = new JSONObject();
        C0PQD.LIZIZ(musicPanel, jSONObject);
        jSONObject.put("source", strBl1);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.AddSongChain, "addSongAction", 0, null, jSONObject, 88);
        InterfaceC270250Abk interfaceC270250AbkEl1 = el1();
        if (interfaceC270250AbkEl1 != null) {
            MusicPanel musicPanel4 = c652340PbZ.LIZ;
            if (musicPanel4 != null && (music = musicPanel4.getMusic()) != null) {
                lValueOf2 = Long.valueOf(music.LJIILIIL());
            }
            interfaceC270250AbkEl1.W01(lValueOf2, new C270240Abj(this, c652340PbZ, musicPanel, context));
        }
        C0PRG c0prg = C0PRG.LIZIZ;
        MusicPanel musicPanel5 = c652340PbZ.LIZ;
        c0prg.getClass();
        if (musicPanel5 != null) {
            JSONObject jSONObject2 = new JSONObject();
            KtvMusic music4 = musicPanel5.getMusic();
            if (music4 != null) {
                jLJIILIIL = music4.LJIILIIL();
            } else {
                jLJIILIIL = 0;
            }
            JSONObject jSONObjectLJIJJLI = C0PQC.LJIJJLI(musicPanel5.getMusic().LJIILL(), C0PQC.LJJ(jLJIILIIL, jSONObject2));
            String strLJIJJ2 = musicPanel5.getMusic().LJIJJ();
            String str2 = "";
            if (strLJIJJ2 == null) {
                strLJIJJ2 = "";
            }
            JSONObject jSONObjectLJJI = C0PQC.LJJI(strLJIJJ2, jSONObjectLJIJJLI);
            C0PQC.LJIIZILJ(musicPanel5, jSONObjectLJJI);
            KtvMusic music5 = musicPanel5.getMusic();
            if (music5 != null && (listLJIILLIIL = music5.LJIILLIIL()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIILLIIL)) != null) {
                str2 = str;
            }
            C0PRG.LJJIIZI(LinkMonitorData.BusinessOrderSongAction, C0PQC.LJIL(str2, jSONObjectLJJI));
        }
    }

    @Override // X.InterfaceC655010Pfs
    public void Qz(Throwable th, int i, RTChorusOperateType type, MusicPanel musicPanel, String str, String str2) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    public static void pl1(BaseOrderSongViewModel baseOrderSongViewModel, boolean z, boolean z2, FirstLevelTab firstLevelTab, String tabName, List businessList, List musicList, int i) {
        C270860Acj c270860AcjRa0;
        C271280AdP c271280AdPOq;
        if ((i & 16) != 0) {
            businessList = new ArrayList();
        }
        if ((i & 32) != 0) {
            musicList = new ArrayList();
        }
        baseOrderSongViewModel.getClass();
        Intrinsics.checkNotNullParameter(firstLevelTab, "firstLevelTab");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(businessList, "businessList");
        Intrinsics.checkNotNullParameter(musicList, "musicList");
        InterfaceC271390Ada interfaceC271390Ada = baseOrderSongViewModel.a;
        if (interfaceC271390Ada != null && (c270860AcjRa0 = interfaceC271390Ada.ra0(firstLevelTab.getValue(), tabName)) != null) {
            c270860AcjRa0.LJIIIZ = z;
            if (!z2) {
                c270860AcjRa0.LJI.clear();
                c270860AcjRa0.LJFF.clear();
            }
            c270860AcjRa0.LJI.addAll(businessList);
            c270860AcjRa0.LJFF.addAll(musicList);
            InterfaceC271390Ada interfaceC271390Ada2 = baseOrderSongViewModel.a;
            if (interfaceC271390Ada2 != null) {
                interfaceC271390Ada2.QV0(c270860AcjRa0);
            }
            InterfaceC271390Ada interfaceC271390Ada3 = baseOrderSongViewModel.a;
            if (interfaceC271390Ada3 != null && (c271280AdPOq = interfaceC271390Ada3.Oq(firstLevelTab.getValue())) != null) {
                baseOrderSongViewModel.ql1(c271280AdPOq);
            }
        }
    }
}
