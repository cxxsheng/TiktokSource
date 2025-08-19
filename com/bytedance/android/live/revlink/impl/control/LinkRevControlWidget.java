package com.bytedance.android.live.revlink.impl.control;

import X.AbstractC15871063e;
import X.AbstractC20894516iq;
import X.AbstractC20930516oe;
import X.AbstractC20956016sl;
import X.AbstractC20975316vs;
import X.C04YE;
import X.C0BZR;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486680ogJ;
import X.C1486800ogV;
import X.C15979067i;
import X.C1598940rbN;
import X.C1615780s2X;
import X.C1621630sBy;
import X.C1639270seQ;
import X.C170U;
import X.C17A0;
import X.C17F4;
import X.C17G4;
import X.C20862316de;
import X.C20862916dk;
import X.C20863416dp;
import X.C20863816dt;
import X.C20864316dy;
import X.C20864816e3;
import X.C20865416e9;
import X.C20866316eI;
import X.C20866516eK;
import X.C20867916eY;
import X.C20868016eZ;
import X.C20868116ea;
import X.C20868716eg;
import X.C20868816eh;
import X.C20869016ej;
import X.C20869816er;
import X.C20870016et;
import X.C20870216ev;
import X.C20870416ex;
import X.C20870816f1;
import X.C20871716fA;
import X.C20873616fT;
import X.C20875616fn;
import X.C20875916fq;
import X.C20877716g8;
import X.C20878916gK;
import X.C20880216gX;
import X.C20881816gn;
import X.C20884716hG;
import X.C20887916hm;
import X.C20891416iL;
import X.C20894316io;
import X.C20900016jj;
import X.C20900116jk;
import X.C20901916k2;
import X.C20903316kG;
import X.C20903816kL;
import X.C20905416kb;
import X.C20906116ki;
import X.C20914216m1;
import X.C20921316nA;
import X.C20924116nc;
import X.C20924516ng;
import X.C20925116nm;
import X.C20930716og;
import X.C20936016pX;
import X.C20937916pq;
import X.C20939316q4;
import X.C20941616qR;
import X.C20943216qh;
import X.C20951916s6;
import X.C20955616sh;
import X.C20956516sq;
import X.C20961716tg;
import X.C20964716uA;
import X.C20974616vl;
import X.C20974716vm;
import X.C20974816vn;
import X.C20982016wx;
import X.C20982316x0;
import X.C20991216yR;
import X.C20994716z0;
import X.C20995016z3;
import X.C20995116z4;
import X.C21000716zy;
import X.C210074172n;
import X.C210137174y;
import X.C210166176b;
import X.C210174176j;
import X.C210226178j;
import X.C21041417Fp;
import X.C21041517Fq;
import X.C21198317qk;
import X.C21223317um;
import X.C21234017wV;
import X.C270180Abd;
import X.C317130COm;
import X.C405730Fom;
import X.C658270Pl8;
import X.C961270b0s;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1487320ohL;
import X.InterfaceC15980067j;
import X.InterfaceC1636030sZC;
import X.InterfaceC1640520sgR;
import X.InterfaceC1644100smD;
import X.InterfaceC1644580smz;
import X.InterfaceC1702406ep;
import X.InterfaceC20862416df;
import X.InterfaceC20862516dg;
import X.InterfaceC20862716di;
import X.InterfaceC20862816dj;
import X.InterfaceC20864216dx;
import X.InterfaceC20864716e2;
import X.InterfaceC20867216eR;
import X.InterfaceC20878716gI;
import X.InterfaceC20887716hk;
import X.InterfaceC20888916hw;
import X.InterfaceC20894716is;
import X.InterfaceC20896516jA;
import X.InterfaceC20897816jN;
import X.InterfaceC20901816k1;
import X.InterfaceC20902416k7;
import X.InterfaceC20905216kZ;
import X.InterfaceC20906416kl;
import X.InterfaceC20907116ks;
import X.InterfaceC20912116lg;
import X.InterfaceC20920216mz;
import X.InterfaceC20938116ps;
import X.InterfaceC20941316qO;
import X.InterfaceC20945216r1;
import X.InterfaceC20946916rI;
import X.InterfaceC20964616u9;
import X.InterfaceC20983416xB;
import X.InterfaceC210069172i;
import X.InterfaceC21058917Mi;
import X.InterfaceC312150C5i;
import Y.AConsumerS130S0100000_43;
import Y.ADListenerS438S0200000_43;
import Y.ADListenerS723S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS332S0100000_43;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.model.extension.IRoomLinkExt;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.revlink.api.scope.LinkScope;
import com.bytedance.android.live.revlink.impl.audience.EnterRoomFirstSeiChecker;
import com.bytedance.android.live.revlink.impl.audience.EnterRoomLinkInfoChecker;
import com.bytedance.android.live.revlink.impl.audience.LinkCheckLoadUtils;
import com.bytedance.android.live.revlink.impl.control.dialog.RevLinkDialog;
import com.bytedance.android.live.revlink.impl.multianchor.utils.MultiEnterRoomTracer;
import com.bytedance.android.live.revlink.impl.multianchor.widget.RevLinkAnchorWidget;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkCancelMatchDialog;
import com.bytedance.android.live.revlink.impl.pk.dialog.fragment.InteractPkRecordFragmentNew;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.pk.utils.AutoMatchSource;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchManager;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.live.revlink.impl.preload.RevLinkAnchorPreloadWidget;
import com.bytedance.android.live.revlink.link.infra.RevLinkInfraAnchorScope;
import com.bytedance.android.live.revlink.link.infra.RevLinkInfraAudienceScope;
import com.bytedance.android.live.revlink.link.infra.rtcbiz.RTCBizManagerService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IProfitInteractionScoreMessage;
import com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarButton;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class LinkRevControlWidget extends AbstractC15871063e implements Observer<KVData>, InterfaceC20864716e2, InterfaceC20887716hk, InterfaceC20862816dj, InterfaceC20864216dx, InterfaceC20878716gI {
    public static final /* synthetic */ int P = 0;
    public boolean A;
    public C20869016ej B;
    public final InterfaceC21058917Mi C;
    public final AObjectS180S0100000_43 D;
    public C20937916pq E;
    public IRoom F;
    public LiveMode G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final CompositeDisposable f6066J;
    public long K;
    public boolean L;
    public final String M;
    public RevLinkInfraAnchorScope N;

    /* renamed from: O, reason: collision with root package name */
    public RevLinkInfraAudienceScope f6067O;
    public InterfaceC20862416df a;
    public final ViewGroup b;
    public final boolean c;
    public AnchorLinkUserCenterV2 d;
    public RevLinkAnchorPreloadWidget f;
    public C20869816er g;
    public C20925116nm h;
    public C20871716fA i;
    public RevLinkLiveFeedViewModel j;
    public RevLinkAnchorWidget k;
    public C20994716z0 l;

    /* renamed from: m, reason: collision with root package name */
    public PkCancelMatchDialog f6068m;
    public int o;
    public C20862916dk p;
    public View q;
    public LinkCheckLoadUtils r;
    public C210074172n s;

    /* renamed from: t, reason: collision with root package name */
    public String f6069t;
    public RevLinkDialog v;
    public C20862316de w;
    public C20868016eZ x;
    public C20863816dt y;
    public final EnterRoomLinkInfoChecker e = new EnterRoomLinkInfoChecker(C20868716eg.LIZ(), C20901916k2.LJIIJ());
    public final C17A0 n = new C17A0(this, this);
    public final C20873616fT u = new C20873616fT(C20901916k2.LJIIJ(), this);
    public final EnterRoomFirstSeiChecker z = new EnterRoomFirstSeiChecker(C20868716eg.LIZ(), C20901916k2.LJIIJ());

    @Override // X.InterfaceC1525205rL
    public final boolean o9(Runnable runnable, boolean z) {
        return false;
    }

    @Override // X.AbstractC15871063e, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC20924916nk
    public final int LIZJ() {
        return this.o;
    }

    @Override // X.InterfaceC20924916nk
    public final void LJIILL() {
        Jg();
    }

    @Override // X.InterfaceC20924916nk
    public final boolean ka() {
        return this.L;
    }

    @Override // X.InterfaceC20887716hk
    public final View rd() {
        return this.q;
    }

    /* JADX WARN: Code restructure failed: missing block: B:414:0x0b5b, code lost:
    
        if (((int) r1.getFinished()) == 0) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x0b7d, code lost:
    
        if (r6.contains(3L) == true) goto L101;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0707  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x070d  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0b25  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0b41  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x046c  */
    /* JADX WARN: Type inference failed for: r0v237, types: [android.os.MessageQueue] */
    /* JADX WARN: Type inference failed for: r0v55, types: [X.16dt] */
    /* JADX WARN: Type inference failed for: r1v76, types: [X.16pq, android.os.MessageQueue$IdleHandler] */
    /* JADX WARN: Type inference failed for: r23v0, types: [T, androidx.lifecycle.LifecycleOwner, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.live.revlink.impl.control.LinkRevControlWidget, com.bytedance.ies.sdk.widgets.Widget, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v8, types: [X.16xZ] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 3114
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.control.LinkRevControlWidget.onCreate():void");
    }

    @Override // X.InterfaceC20887716hk
    public final boolean LJLILLLLZI() {
        if (this.q != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20862816dj
    public final void Y9() {
        o4(4, false, false);
    }

    @Override // X.InterfaceC20878716gI
    public final long Za() {
        C20943216qh c20943216qh;
        C20925116nm c20925116nm = this.h;
        if (c20925116nm != null && (c20943216qh = c20925116nm.r) != null) {
            return c20943216qh.LIZIZ;
        }
        return 0L;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        this.L = true;
        C21223317um.LJ("LinkRevControlWidget", "onPause", null);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        this.L = false;
        C21223317um.LJ("LinkRevControlWidget", "onResume", null);
    }

    @Override // X.InterfaceC20924916nk
    public final void Dc() {
        InterfaceC20983416xB interfaceC20983416xBLJJL;
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
        if ((interfaceC20887716hkLJIILIIL == null || interfaceC20887716hkLJIILIIL.rd() == null) && (interfaceC20983416xBLJJL = C20901916k2.LJJL()) != null) {
            interfaceC20983416xBLJJL.LJJI(2);
        }
    }

    @Override // X.InterfaceC20887716hk
    public final boolean LJIIZILJ() {
        View view = this.q;
        if (view != null && view.getParent() == this.b) {
            C21198317qk.LIZ(R.string.__res_0x7f11a1e6, 0);
            return false;
        }
        return true;
    }

    public final String Lg() {
        NextLiveData<String> nextLiveDataCt0;
        String value;
        if (this.n.y) {
            return "game_link";
        }
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ == null || (nextLiveDataCt0 = interfaceC20896516jALIZ.Ct0()) == null || (value = nextLiveDataCt0.getValue()) == null) {
            return "";
        }
        return value;
    }

    @Override // X.InterfaceC20924916nk
    public final int j7() {
        NextLiveData<Integer> memberCount;
        Integer value;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (memberCount = interfaceC20896516jALIZ.getMemberCount()) != null && (value = memberCount.getValue()) != null) {
            return value.intValue();
        }
        return 0;
    }

    public final void wh() {
        if (this.s == null) {
            this.s = new C210074172n();
            enableSubWidgetManager();
            this.subWidgetManager.load(this.s);
        }
    }

    public final void Jg() {
        RevLinkDialog revLinkDialog;
        try {
            RevLinkDialog revLinkDialog2 = this.v;
            if (revLinkDialog2 != null && revLinkDialog2.isVisible() && (revLinkDialog = this.v) != null) {
                revLinkDialog.dismiss();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.con7.lin5", "disancint4di", "java/lang/Throwable", ProfileManager.VERSION);
            C21223317um.LIZJ(4, "LinkRevControlWidget", "dismissAnchorInteractDialog error", null);
        }
    }

    @Override // X.InterfaceC20887716hk
    public final String LJJL() {
        C20994716z0 c20994716z0;
        C20995016z3 c20995016z3;
        C20974816vn c20974816vn;
        NextLiveData<AbstractC20975316vs> uiLayout;
        AbstractC20975316vs value;
        RevLinkAnchorWidget revLinkAnchorWidget;
        C20995116z4 c20995116z4;
        C20974716vm c20974716vm;
        NextLiveData<AbstractC20975316vs> uiLayout2;
        if (!this.I ? !((c20994716z0 = this.l) == null || (c20995016z3 = c20994716z0.h) == null || (c20974816vn = c20995016z3.LJIILJJIL) == null || (uiLayout = c20974816vn.getUiLayout()) == null || (value = uiLayout.getValue()) == null) : !((revLinkAnchorWidget = this.k) == null || (c20995116z4 = revLinkAnchorWidget.j) == null || (c20974716vm = c20995116z4.LJIJI) == null || (uiLayout2 = c20974716vm.getUiLayout()) == null || (value = uiLayout2.getValue()) == null)) {
            String str = value.LIZIZ;
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    @Override // X.InterfaceC20887716hk
    public final int getMixStreamType() {
        Boolean boolValueOf;
        C20991216yR c20991216yRLJLJLJ;
        if (!C270180Abd.LIZ(this.o, 4) && !C270180Abd.LIZ(this.o, 64)) {
            return 0;
        }
        InterfaceC20862716di interfaceC20862716diLIZLLL = C20901916k2.LIZLLL();
        if (interfaceC20862716diLIZLLL != null && (c20991216yRLJLJLJ = interfaceC20862716diLIZLLL.LJLJLJ()) != null) {
            boolValueOf = Boolean.valueOf(c20991216yRLJLJLJ.LJJLL());
        } else {
            boolValueOf = null;
        }
        if (!this.I || boolValueOf == null) {
            return 0;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return 1;
        }
        return 2;
    }

    public final String Kg() {
        NextLiveData<Integer> nextLiveDataMV;
        Integer value;
        if (this.n.y) {
            return "cohost_game";
        }
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataMV = interfaceC20896516jALIZ.MV()) != null && (value = nextLiveDataMV.getValue()) != null) {
            if (value.intValue() != 2 && value.intValue() != 3) {
                if (value.intValue() == 1 || value.intValue() == 4) {
                    return "anchor_link";
                }
                return "";
            }
            return "pk";
        }
        return "";
    }

    @Override // X.InterfaceC20887716hk
    public final void LJJLIIIJ() {
        int iLIZ;
        C20867916eY c20867916eYLJIJ = C20901916k2.LJIJ();
        if (c20867916eYLJIJ == null || (iLIZ = c20867916eYLJIJ.LIZ()) == 0 || iLIZ == 2) {
            C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
            long id = 0;
            if (c20903816kLLJIIIZ != null && c20903816kLLJIIIZ.LIZJ() == 0) {
                InterfaceC20946916rI interfaceC20946916rILJJIL = C20901916k2.LJJIL();
                if (interfaceC20946916rILJJIL != null) {
                    IRoom iRoom = this.F;
                    if (iRoom != null) {
                        id = iRoom.getId();
                    }
                    interfaceC20946916rILJJIL.LJFF(id, null, PkAutoMatchManager.AutoMatchRequestSource.FromJsb, new AObjectS134S0000000_43(284));
                    return;
                }
                return;
            }
        }
        C21198317qk.LIZ(R.string.__res_0x7f119c84, 0);
    }

    @Override // X.InterfaceC20924916nk
    public final void W0() {
        RevLinkDialog revLinkDialog = this.v;
        if (revLinkDialog == null || !revLinkDialog.isVisible()) {
            RevLinkDialog revLinkDialogLIZ = RevLinkDialog.builder(this.dataCenter, this).LIZ();
            this.v = revLinkDialogLIZ;
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            InteractPkRecordFragmentNew interactPkRecordFragmentNewLIZ = C210226178j.LIZ(revLinkDialogLIZ, dataCenter, 0, 0, false, true);
            RevLinkDialog revLinkDialog2 = this.v;
            if (revLinkDialog2 != null) {
                revLinkDialog2.setInitFragment(interactPkRecordFragmentNewLIZ);
            }
            Bh(null);
            RevLinkDialog revLinkDialog3 = this.v;
            if (revLinkDialog3 != null) {
                Context context = this.context;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                revLinkDialog3.show(supportFragmentManager, "LinkDialog");
            }
        }
    }

    public final void uh() {
        C20991216yR c20991216yRLJLJLJ;
        C20961716tg c20961716tgLi1;
        if (this.I) {
            InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
            if (interfaceC20896516jALIZ == null) {
                xh("linkInternalDataSet");
                return;
            }
            LinkScope linkScopeLJIILJJIL = C20901916k2.LJIILJJIL();
            if (linkScopeLJIILJJIL == null) {
                xh("linkScope");
                return;
            }
            InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
            if (interfaceC20901816k1LJIIJ == null) {
                xh("linkInstanceService");
                return;
            }
            InterfaceC20862716di interfaceC20862716diLIZLLL = C20901916k2.LIZLLL();
            if (interfaceC20862716diLIZLLL != null && (c20991216yRLJLJLJ = interfaceC20862716diLIZLLL.LJLJLJ()) != null) {
                InterfaceC20920216mz interfaceC20920216mzLIZ = C20901916k2.LIZ();
                if (interfaceC20920216mzLIZ != null && (c20961716tgLi1 = interfaceC20920216mzLIZ.li1()) != null) {
                    C17F4 dynamicLayoutClient = (C17F4) C20868116ea.LIZ.getValue();
                    Intrinsics.checkNotNullParameter(dynamicLayoutClient, "dynamicLayoutClient");
                    RevLinkInfraAnchorScope.__ScopeImpl __scopeimpl = new RevLinkInfraAnchorScope.__ScopeImpl(linkScopeLJIILJJIL);
                    __scopeimpl.setDynamicLayoutClient(dynamicLayoutClient);
                    __scopeimpl.setLinkInternalDataSet(interfaceC20896516jALIZ);
                    __scopeimpl.setLinkInstanceService(interfaceC20901816k1LJIIJ);
                    __scopeimpl.setAnchorRtcManager(c20991216yRLJLJLJ);
                    __scopeimpl.setLinkOutManager(c20961716tgLi1);
                    __scopeimpl.setRevLinkHostService(this);
                    __scopeimpl.__buildScope();
                    this.N = __scopeimpl;
                    C21234017wV.LIZ(__scopeimpl);
                    return;
                }
                xh("linkOutManager");
                return;
            }
            xh("anchorRtcManager");
            return;
        }
        InterfaceC20896516jA interfaceC20896516jALIZ2 = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ2 == null) {
            xh("linkInternalDataSet");
            return;
        }
        LinkScope linkScopeLJIILJJIL2 = C20901916k2.LJIILJJIL();
        if (linkScopeLJIILJJIL2 == null) {
            xh("linkScope");
            return;
        }
        C17F4 dynamicLayoutClient2 = (C17F4) C20868116ea.LIZ.getValue();
        Intrinsics.checkNotNullParameter(dynamicLayoutClient2, "dynamicLayoutClient");
        RevLinkInfraAudienceScope.__ScopeImpl __scopeimpl2 = new RevLinkInfraAudienceScope.__ScopeImpl(linkScopeLJIILJJIL2);
        __scopeimpl2.setLinkInternalDataSet(interfaceC20896516jALIZ2);
        __scopeimpl2.setDynamicLayoutClient(dynamicLayoutClient2);
        __scopeimpl2.__buildScope();
        this.f6067O = __scopeimpl2;
        C21234017wV.LIZ(__scopeimpl2);
    }

    public final void zh() {
        InterfaceC1702406ep<C210174176j> interfaceC1702406epBl1;
        C210174176j value;
        if (!C270180Abd.LIZ(this.o, 4) && !C270180Abd.LIZ(this.o, 64)) {
            C210074172n c210074172n = this.s;
            if (c210074172n != null) {
                c210074172n.W1();
            }
            RevLinkAnchorPreloadWidget revLinkAnchorPreloadWidget = this.f;
            if (revLinkAnchorPreloadWidget != null) {
                C20955616sh c20955616shLJJJLIIL = C20901916k2.LJJJLIIL();
                int iLIZJ = 0;
                if (c20955616shLJJJLIIL != null) {
                    c20955616shLJJJLIIL.LJFF(1, false);
                }
                if (revLinkAnchorPreloadWidget.f && revLinkAnchorPreloadWidget.e == LiveMode.VIDEO) {
                    C20982316x0 c20982316x0LJI = C20901916k2.LJI();
                    if (c20982316x0LJI != null && c20982316x0LJI.LJI) {
                        return;
                    }
                    InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
                    if (interfaceC20887716hkLJIILIIL != null) {
                        iLIZJ = interfaceC20887716hkLJIILIIL.LIZJ();
                    }
                    if (C270180Abd.LIZ(iLIZJ, 4) || C270180Abd.LIZ(iLIZJ, 64)) {
                        return;
                    }
                    revLinkAnchorPreloadWidget.Kg("link_exit");
                    C20877716g8 c20877716g8 = C210166176b.s;
                    c20877716g8.getClass();
                    C210166176b c210166176bLIZIZ = C20877716g8.LIZIZ();
                    if (c210166176bLIZIZ != null && (interfaceC1702406epBl1 = c210166176bLIZIZ.bl1()) != null && (value = interfaceC1702406epBl1.getValue()) != null) {
                        value.LJIIJJI("link_end");
                    }
                    c20877716g8.getClass();
                    C210166176b c210166176bLIZIZ2 = C20877716g8.LIZIZ();
                    if (c210166176bLIZIZ2 != null) {
                        c210166176bLIZIZ2.Zk1(revLinkAnchorPreloadWidget.context);
                    }
                    revLinkAnchorPreloadWidget.Ig();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x0304  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            Method dump skipped, instructions count: 807
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.control.LinkRevControlWidget.onDestroy():void");
    }

    @Override // X.InterfaceC20924916nk
    public final boolean LJLJJLL(int i) {
        return C270180Abd.LIZ(this.o, i);
    }

    @Override // X.InterfaceC20924916nk
    public final void onMultiAnchorStateChange(int i) {
        this.n.onMultiAnchorStateChange(i);
    }

    public final void Bh(DialogInterface.OnDismissListener onDismissListener) {
        RevLinkDialog revLinkDialog = this.v;
        if (revLinkDialog != null) {
            revLinkDialog.setOnDismissListener(new ADListenerS438S0200000_43((ADListenerS723S0100000_43) onDismissListener, this, 1));
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (isViewValid() && kVData != null) {
            kVData.getData();
        }
    }

    @Override // X.InterfaceC20924916nk
    public final void p(C20914216m1 c20914216m1) {
        InterfaceC20902416k7 interfaceC20902416k7LJJ = C20901916k2.LJJ();
        if (interfaceC20902416k7LJJ != null) {
            interfaceC20902416k7LJJ.p(c20914216m1);
        }
    }

    public final <T> void Ah(Class<T> cls) {
        this.f6066J.add(RxBus.LIZJ().LIZIZ(cls).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 550), 934)));
    }

    @Override // X.InterfaceC20924916nk
    public final void Fc(String str) {
        RevLinkDialog revLinkDialog;
        RevLinkDialog revLinkDialog2 = this.v;
        if (revLinkDialog2 != null && revLinkDialog2.isShowing() && str != null && (revLinkDialog = this.v) != null) {
            revLinkDialog.updateTitle(str);
        }
    }

    @Override // X.InterfaceC20864216dx
    public final void x(int i) {
        C20903316kG c20903316kGLJJJJIZL;
        InterfaceC20894716is interfaceC20894716isLJIIJ;
        C20863416dp c20863416dp = new AbstractC20894516iq() { // from class: X.16dp
        };
        if (i == 4 && (c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL()) != null && (interfaceC20894716isLJIIJ = c20903316kGLJJJJIZL.LJIIJ()) != null) {
            interfaceC20894716isLJIIJ.S81(c20863416dp);
        }
        o4(i, true, false);
    }

    public static void xh(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key component null with name: ");
        sb.append(str);
        sb.append(" and source: ");
        sb.append("launchAnchorRevLinkScope");
        C21223317um.LIZJ(4, "LinkRevControlWidget", StringBuilderCache.release(sb), null);
        C20939316q4 c20939316q4LJJIIJZLJL = C20901916k2.LJJIIJZLJL();
        if (c20939316q4LJJIIJZLJL != null) {
            Error error = new Error();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, error.toString());
            c20939316q4LJJIIJZLJL.LJJJJIZL("rev_scope_load_exception", linkedHashMap);
        }
    }

    public static void Ig(InterfaceC20897816jN interfaceC20897816jN) {
        C20864316dy c20864316dyV;
        C20866516eK c20866516eKK1;
        C20924116nc c20924116ncL2;
        C20900116jk c20900116jkLJIIL = C20901916k2.LJIIL();
        if (c20900116jkLJIIL != null) {
            c20900116jkLJIIL.LIZJ = interfaceC20897816jN;
        }
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ != null && (c20924116ncL2 = interfaceC20901816k1LJIIJ.L2()) != null) {
            c20924116ncL2.LIZJ = interfaceC20897816jN;
        }
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ2 = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ2 != null && (c20866516eKK1 = interfaceC20901816k1LJIIJ2.k1()) != null) {
            c20866516eKK1.LIZIZ = interfaceC20897816jN;
        }
        C20867916eY c20867916eYLJIJ = C20901916k2.LJIJ();
        if (c20867916eYLJIJ != null) {
            c20867916eYLJIJ.LIZIZ = interfaceC20897816jN;
        }
        C20921316nA c20921316nALJIL = C20901916k2.LJIL();
        if (c20921316nALJIL != null) {
            c20921316nALJIL.LIZLLL = interfaceC20897816jN;
        }
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI != null) {
            c20900016jjLJJJJZI.LIZJ = interfaceC20897816jN;
        }
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ3 = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ3 != null && (c20864316dyV = interfaceC20901816k1LJIIJ3.v()) != null) {
            c20864316dyV.LIZ = interfaceC20897816jN;
        }
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null) {
            c20903816kLLJIIIZ.LIZIZ = interfaceC20897816jN;
        }
    }

    @Override // X.InterfaceC20887716hk
    public final void unLoadOtherWidget(int i) {
        if (i != 2) {
            if (i == 32) {
                InterfaceC15980067j.LJJLIL.getClass();
                InterfaceC1644100smD interfaceC1644100smD = (InterfaceC1644100smD) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1644100smD.class);
                if (interfaceC1644100smD != null && !interfaceC1644100smD.ch()) {
                    this.n.LJIJI(1.0f);
                    return;
                }
                return;
            }
            return;
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1644100smD interfaceC1644100smD2 = (InterfaceC1644100smD) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1644100smD.class);
        if (interfaceC1644100smD2 == null || !interfaceC1644100smD2.ch()) {
            return;
        }
        this.n.LJIJI(0.34f);
    }

    @Override // X.InterfaceC20887716hk
    public final void LJIIL(int i) {
        IRoom iRoom;
        boolean z;
        NextLiveData<C21041517Fq> nextLiveDataCm0;
        this.u.LIZ(this.o, i);
        if (this.I && this.q != null) {
            if (C20894316io.LIZ(this.F) && i == 4) {
                z = true;
            } else {
                z = false;
            }
            IPKLinkBizDataService iPKLinkBizDataServiceLJJJI = C20901916k2.LJJJI();
            if (iPKLinkBizDataServiceLJJJI != null) {
                iPKLinkBizDataServiceLJJJI.sS(false);
            }
            if (!z) {
                C21041517Fq c21041517FqLIZ = C21041417Fp.LIZ(1, Boolean.FALSE, false, false, false, false, 0, false, false, null, 2044);
                InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
                if (interfaceC20896516jALIZ != null && (nextLiveDataCm0 = interfaceC20896516jALIZ.cm0()) != null) {
                    nextLiveDataCm0.setValue(c21041517FqLIZ);
                }
                InterfaceC20888916hw interfaceC20888916hwLIZ = C20868816eh.LIZ();
                if (interfaceC20888916hwLIZ != null) {
                    interfaceC20888916hwLIZ.Lo(c21041517FqLIZ);
                }
            }
        }
        if (i != 8) {
            if (i == 32) {
                this.n.LJIJI(0.34f);
            }
        } else {
            if (!this.I || (iRoom = this.F) == null || !iRoom.isLiveTypeAudio()) {
                return;
            }
            ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).zt0().LJFF(RevToolbarButton.PK);
        }
    }

    public final void vh(C20870016et c20870016et) {
        InterfaceC1702406ep<C210174176j> interfaceC1702406epBl1;
        C210174176j value;
        IRoom iRoom;
        th(c20870016et);
        C20866316eI.LIZ("pk", this.I, false);
        if (this.I) {
            ((InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class)).tryLoadPkAudienceWidget();
            if (this.I && (iRoom = this.F) != null && iRoom.isLiveTypeAudio()) {
                C21223317um.LIZLLL("ttlive_link", "loadCrossRoomWidget, useVoiceSceneToolbar, don't show interaction");
                return;
            }
            ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).zt0().LJ(RevToolbarButton.INTERACTION);
        } else {
            ((InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class)).tryLoadPkAudienceWidget();
        }
        InterfaceC1644580smz interfaceC1644580smz = (InterfaceC1644580smz) C658270Pl8.LIZ(InterfaceC1644580smz.class);
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        interfaceC1644580smz.Q60(dataCenter);
        InterfaceC20888916hw interfaceC20888916hwLIZ = C20868816eh.LIZ();
        if (interfaceC20888916hwLIZ != null) {
            interfaceC20888916hwLIZ.Lf1();
        }
        if (this.f != null) {
            C210166176b.s.getClass();
            C210166176b c210166176bLIZIZ = C20877716g8.LIZIZ();
            if (c210166176bLIZIZ != null && (interfaceC1702406epBl1 = c210166176bLIZIZ.bl1()) != null && (value = interfaceC1702406epBl1.getValue()) != null) {
                value.LJIIL();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0BZR, X.0BZX, java.lang.Object] */
    @Override // X.InterfaceC20887716hk
    public final void w1(C0BZR callback) {
        ?? EmptyList;
        InterfaceC20941316qO interfaceC20941316qOLJ;
        List<IAnchorLinkUser> onlineUserList;
        String idString;
        String idString2;
        IBaseUser owner;
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(callback, "callback");
        C20868016eZ c20868016eZ = this.x;
        if (c20868016eZ != null && ((Boolean) c20868016eZ.d.getValue()).booleanValue()) {
            c20868016eZ.b = callback;
            if (C20982016wx.LIZLLL()) {
                C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
                if (c20903316kGLJJJJIZL == null || (strLIZLLL = c20903316kGLJJJJIZL.LIZLLL()) == null || (EmptyList = CollectionsKt__CollectionsJVMKt.listOf(strLIZLLL)) == 0) {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
            } else if (C20982016wx.LIZJ() && (interfaceC20941316qOLJ = C20901916k2.LJ()) != null && (onlineUserList = interfaceC20941316qOLJ.getOnlineUserList()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : onlineUserList) {
                    IPkLinkUserInfo iPkLinkUserInfo = (IPkLinkUserInfo) obj;
                    IBaseUser user = iPkLinkUserInfo.getUser();
                    String idString3 = null;
                    if (user != null && user.getIdString() != null) {
                        IBaseUser user2 = iPkLinkUserInfo.getUser();
                        if (user2 != null) {
                            idString2 = user2.getIdString();
                        } else {
                            idString2 = null;
                        }
                        IRoom iRoom = c20868016eZ.a;
                        if (iRoom != null && (owner = iRoom.getOwner()) != null) {
                            idString3 = owner.getIdString();
                        }
                        if (Intrinsics.areEqual(idString2, idString3)) {
                        }
                    }
                    arrayList.add(obj);
                }
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    IBaseUser user3 = ((IPkLinkUserInfo) it.next()).getUser();
                    if (user3 == null || (idString = user3.getIdString()) == null) {
                        idString = "";
                    }
                    EmptyList.add(idString);
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            callback.LIZ(EmptyList);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.api.ILinkControlWidget, X.InterfaceC1562005xH
    public final void onSei(String sei) throws JSONException {
        String string;
        String strSubstring;
        LinkCheckLoadUtils linkCheckLoadUtils;
        int i;
        C20994716z0 c20994716z0;
        C20994716z0 c20994716z02;
        Intrinsics.checkNotNullParameter(sei, "sei");
        try {
            if (this.I) {
                return;
            }
            if (C270180Abd.LIZ(this.o, 4) && C20951916s6.LIZ.LIZJ() && (c20994716z02 = this.l) != null) {
                c20994716z02.Ig();
            }
            if (C270180Abd.LIZ(this.o, 64) && C20951916s6.LIZ.LIZJ() && (c20994716z0 = this.l) != null) {
                c20994716z0.Ig();
            }
            C20951916s6 c20951916s6 = C20951916s6.LIZ;
            c20951916s6.getClass();
            if (((Boolean) C20951916s6.LJIIL.getValue(c20951916s6, C20951916s6.LIZIZ[10])).booleanValue() && C1615780s2X.LIZLLL.getSeiOpt()) {
                int i2 = 0;
                if (StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "TTLiveSDK_", false, 2, (Object) null)) {
                    strSubstring = sei;
                } else {
                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) sei, "app_data", 0, false, 6, (Object) null);
                    if (iIndexOf$default != -1) {
                        int length = sei.length();
                        while (iIndexOf$default < length && sei.charAt(iIndexOf$default) != '{') {
                            iIndexOf$default++;
                        }
                        if (iIndexOf$default >= length || sei.charAt(iIndexOf$default) != '{' || (i = iIndexOf$default) == -1) {
                            return;
                        }
                        while (true) {
                            if (iIndexOf$default < length) {
                                if (sei.charAt(iIndexOf$default) != '{') {
                                    if (sei.charAt(iIndexOf$default) == '}') {
                                        i2--;
                                    }
                                } else {
                                    i2++;
                                }
                                if (i2 == 0) {
                                    break;
                                } else {
                                    iIndexOf$default++;
                                }
                            } else if (i2 != 0) {
                                return;
                            }
                        }
                        strSubstring = sei.substring(i, iIndexOf$default + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    } else {
                        return;
                    }
                }
            } else {
                strSubstring = sei;
            }
            if (TextUtils.equals(strSubstring, this.f6069t)) {
                C20951916s6 c20951916s62 = C20951916s6.LIZ;
                c20951916s62.getClass();
                if (((Boolean) C20951916s6.LJIIIZ.getValue(c20951916s62, C20951916s6.LIZIZ[7])).booleanValue()) {
                    return;
                }
            }
            C20878916gK.LJ("LinkRevControlWidget", "onSei mode=" + this.o + ' ' + sei);
            if (C270180Abd.LIZ(this.o, 4)) {
                this.f6069t = strSubstring;
                C20994716z0 c20994716z03 = this.l;
                if (c20994716z03 != null) {
                    c20994716z03.onSei(sei);
                }
            }
            if (C270180Abd.LIZ(this.o, 64)) {
                this.f6069t = strSubstring;
                C20994716z0 c20994716z04 = this.l;
                if (c20994716z04 != null) {
                    c20994716z04.onSei(sei);
                }
            }
            if (this.r != null && C20887916hm.LIZ.LIZ() && (linkCheckLoadUtils = this.r) != null) {
                linkCheckLoadUtils.LIZJ(sei);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.con7.lin5", "osei", "java/lang/Exception", ProfileManager.VERSION);
            JSONObject jSONObject = new JSONObject();
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            jSONObject.put("message", message);
            StringBuilder sb = new StringBuilder();
            Iterator it = ArrayIteratorKt.iterator(e.getStackTrace());
            while (it.hasNext()) {
                StackTraceElement stackTraceElement = (StackTraceElement) it.next();
                if (stackTraceElement == null || (string = stackTraceElement.toString()) == null) {
                    string = "";
                }
                sb.append(string);
                sb.append("\n");
            }
            jSONObject.put("trace", sb.toString());
            InterfaceC20945216r1 interfaceC20945216r1LJJJLZIJ = C20901916k2.LJJJLZIJ();
            if (interfaceC20945216r1LJJJLZIJ != null) {
                interfaceC20945216r1LJJJLZIJ.LJFF(LiveTracingMonitorKt.EventModule.PK, "on_sei_error", jSONObject);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20924916nk
    public final JSONObject qf(List<String> list) throws JSONException {
        boolean z;
        C20881816gn c20881816gnBf;
        C961270b0s c961270b0sBf;
        AbstractC20956016sl abstractC20956016sl;
        boolean z2;
        String string;
        String string2;
        IProfitInteractionScoreMessage value;
        InterfaceC1162704Zy<IProfitInteractionScoreMessage> interfaceC1162704ZyBl1;
        boolean z3;
        List<IAnchorLinkUser> listEB0;
        C20875916fq c20875916fqJ2;
        InterfaceC1702406ep<AnchorLinkUserCenterV2> interfaceC1702406epAl1;
        AnchorLinkUserCenterV2 value2;
        List<IAnchorLinkUser> listLLILZIL;
        boolean z4;
        boolean z5;
        String string3;
        String string4;
        MutableLiveData mutableLiveDataCg;
        JSONObject jSONObject = new JSONObject();
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return jSONObject;
        }
        IPKLinkBizDataService iPKLinkBizDataServiceLJJJI = C20901916k2.LJJJI();
        if (iPKLinkBizDataServiceLJJJI != null) {
            c20881816gnBf = iPKLinkBizDataServiceLJJJI.Bf();
        } else {
            c20881816gnBf = null;
        }
        InterfaceC20907116ks interfaceC20907116ksLJIJI = C20901916k2.LJIJI();
        if (interfaceC20907116ksLJIJI != null) {
            c961270b0sBf = interfaceC20907116ksLJIJI.Bf();
        } else {
            c961270b0sBf = null;
        }
        InterfaceC20920216mz interfaceC20920216mzLIZ = C20901916k2.LIZ();
        if (interfaceC20920216mzLIZ != null && (mutableLiveDataCg = interfaceC20920216mzLIZ.Cg()) != null) {
            abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue();
        } else {
            abstractC20956016sl = null;
        }
        for (String str : list) {
            Intrinsics.checkNotNullExpressionValue(str, "next(...)");
            String str2 = str;
            int iHashCode = str2.hashCode();
            String str3 = ProfileManager.VERSION;
            switch (iHashCode) {
                case -1503652176:
                    if (str2.equals("invite_type")) {
                        if (abstractC20956016sl != null && abstractC20956016sl.LIZIZ == 7) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            if (c961270b0sBf != null) {
                                string = Integer.valueOf(c961270b0sBf.LIZIZ).toString();
                            } else {
                                string = null;
                            }
                            jSONObject.put(str2, string);
                            break;
                        } else {
                            if (c20881816gnBf != null) {
                                string2 = Integer.valueOf(c20881816gnBf.LIZIZ).toString();
                            } else {
                                string2 = null;
                            }
                            jSONObject.put(str2, string2);
                            break;
                        }
                    } else {
                        break;
                    }
                case -1237196832:
                    if (str2.equals("linkmic_score")) {
                        try {
                            Gson gson = GsonHelper.get();
                            C20875616fn c20875616fnLJJJJLI = C20901916k2.LJJJJLI();
                            if (c20875616fnLJJJJLI != null && (interfaceC1162704ZyBl1 = c20875616fnLJJJJLI.bl1()) != null) {
                                value = interfaceC1162704ZyBl1.getValue();
                            } else {
                                value = null;
                            }
                            Result.m1866constructorimpl(jSONObject.put(str2, gson.toJson(value)));
                            break;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.con7.lin5", "glinibjsb", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                            break;
                        }
                    } else {
                        break;
                    }
                case -594301552:
                    if (str2.equals("linkmic_list")) {
                        ArrayList arrayList = new ArrayList();
                        if (abstractC20956016sl != null && abstractC20956016sl.LIZIZ == 7) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
                            if (interfaceC20901816k1LJIIJ != null) {
                                c20875916fqJ2 = interfaceC20901816k1LJIIJ.j2();
                            } else {
                                c20875916fqJ2 = null;
                            }
                            if (c20875916fqJ2 != null && (interfaceC1702406epAl1 = c20875916fqJ2.al1()) != null && (value2 = interfaceC1702406epAl1.getValue()) != null && (listLLILZIL = value2.LLILZIL()) != null) {
                                arrayList.addAll(listLLILZIL);
                            }
                        } else {
                            InterfaceC210069172i interfaceC210069172iLJJIZ = C20901916k2.LJJIZ();
                            if (interfaceC210069172iLJJIZ != null && (listEB0 = interfaceC210069172iLJJIZ.eB0()) != null) {
                                arrayList.addAll(listEB0);
                            }
                        }
                        jSONObject.put(str2, GsonProtectorUtils.toJson(GsonHelper.get(), arrayList));
                        break;
                    } else {
                        break;
                    }
                    break;
                case -438108302:
                    if (str2.equals("is_matching")) {
                        C20982316x0 c20982316x0LJI = C20901916k2.LJI();
                        if (c20982316x0LJI != null && c20982316x0LJI.LJI) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (!z4) {
                            str3 = "0";
                        }
                        jSONObject.put(str2, str3);
                        break;
                    } else {
                        break;
                    }
                case 1865269620:
                    if (str2.equals("match_type")) {
                        if (abstractC20956016sl != null && abstractC20956016sl.LIZIZ == 7) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            if (c961270b0sBf != null) {
                                string3 = Integer.valueOf(c961270b0sBf.LIZ).toString();
                            } else {
                                string3 = null;
                            }
                            jSONObject.put(str2, string3);
                            break;
                        } else {
                            if (c20881816gnBf != null) {
                                string4 = Integer.valueOf(c20881816gnBf.LIZ).toString();
                            } else {
                                string4 = null;
                            }
                            jSONObject.put(str2, string4);
                            break;
                        }
                    } else {
                        break;
                    }
            }
        }
        return jSONObject;
    }

    public final void th(C20870016et c20870016et) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        C20870216ev c20870216ev;
        C20995016z3 c20995016z3;
        C20974616vl c20974616vlLIZ;
        PublishSubject<C405730Fom> publishSubjectLJJIII;
        C20974616vl c20974616vlLIZ2;
        C20974616vl c20974616vlLIZ3;
        C20870216ev c20870216ev2;
        C20870416ex c20870416ex;
        C20974616vl c20974616vlLIZ4;
        PublishSubject<C405730Fom> publishSubjectLJJIII2;
        C20974616vl c20974616vlLIZ5;
        C20974616vl c20974616vlLIZ6;
        C20870416ex c20870416ex2;
        C20870416ex c20870416ex3;
        C20891416iL c20891416iL;
        C20941616qR c20941616qR;
        C20870416ex c20870416ex4;
        C20870216ev c20870216ev3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("launchOrSwitchRevLinkService with audience scene: ");
        C20994716z0 c20994716z0 = null;
        InterfaceC20897816jN interfaceC20897816jN = null;
        revLinkAnchorWidget = null;
        revLinkAnchorWidget = null;
        revLinkAnchorWidget = null;
        RevLinkAnchorWidget revLinkAnchorWidget = null;
        InterfaceC20897816jN interfaceC20897816jN2 = null;
        c20994716z0 = null;
        c20994716z0 = null;
        if (c20870016et != null && (c20870216ev3 = c20870016et.LJFF) != null) {
            numValueOf = Integer.valueOf(c20870216ev3.LIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" and anchor scene: ");
        if (c20870016et != null && (c20870416ex4 = c20870016et.LJ) != null) {
            numValueOf2 = Integer.valueOf(c20870416ex4.LIZ);
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        sb.append(" and toBizType: ");
        if (c20870016et != null && (c20870416ex3 = c20870016et.LJ) != null && (c20891416iL = c20870416ex3.LJIIJ) != null && (c20941616qR = c20891416iL.LIZ) != null) {
            numValueOf3 = Integer.valueOf(c20941616qR.LJIIIIZZ);
        } else {
            numValueOf3 = null;
        }
        sb.append(numValueOf3);
        sb.append(" witch stack: ");
        sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(new Error()));
        C21223317um.LIZJ(4, "SwitchSceneCompactComponent", StringBuilderCache.release(sb), null);
        if (this.I) {
            RevLinkAnchorWidget revLinkAnchorWidget2 = this.k;
            if (revLinkAnchorWidget2 == null) {
                if (c20870016et != null) {
                    c20870416ex2 = c20870016et.LJ;
                } else {
                    c20870416ex2 = null;
                }
                RevLinkInfraAnchorScope revLinkInfraAnchorScope = this.N;
                InterfaceC20888916hw interfaceC20888916hwLIZ = C20868816eh.LIZ();
                if (c20870416ex2 != null && revLinkInfraAnchorScope != null && interfaceC20888916hwLIZ != null && this.a != null) {
                    LinkScope linkScopeLJIILJJIL = C20901916k2.LJIILJJIL();
                    if (linkScopeLJIILJJIL != null) {
                        InterfaceC15980067j.LJJLIL.getClass();
                        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
                        if (interfaceC1487320ohL != null) {
                            InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
                            LinkScope linkScopeLJIILJJIL2 = C20901916k2.LJIILJJIL();
                            if (linkScopeLJIILJJIL2 != null) {
                                ScopeManager.LIZ.getClass();
                                interfaceC20897816jN = (InterfaceC20897816jN) ScopeManager.LJFF(linkScopeLJIILJJIL2, InterfaceC20897816jN.class);
                            }
                            InterfaceC20862416df interfaceC20862416df = this.a;
                            Intrinsics.checkNotNull(interfaceC20862416df);
                            revLinkAnchorWidget = new RevLinkAnchorWidget(c20870416ex2, revLinkInfraAnchorScope, linkScopeLJIILJJIL, interfaceC1487320ohL, interfaceC20888916hwLIZ, interfaceC20896516jALIZ, interfaceC20897816jN, new LinkRevControlWidget$launchOrSwitchRevLinkService$1$revLinkAnchorWidget$2(interfaceC20862416df));
                            InterfaceC20862416df interfaceC20862416df2 = this.a;
                            if (interfaceC20862416df2 != null) {
                                interfaceC20862416df2.LIZIZ(revLinkAnchorWidget);
                            }
                        } else {
                            throw new Error("no rev room service");
                        }
                    } else {
                        throw new Error("no linkScope");
                    }
                }
                this.k = revLinkAnchorWidget;
                return;
            }
            if (c20870016et == null || (c20870416ex = c20870016et.LJ) == null) {
                return;
            }
            C20995116z4 c20995116z4 = revLinkAnchorWidget2.j;
            if (c20995116z4 != null) {
                C20974716vm c20974716vm = c20995116z4.LJIJI;
                if (c20974716vm != null && (c20974616vlLIZ6 = c20974716vm.LIZ()) != null) {
                    c20974616vlLIZ6.LJIILLIIL(c20870416ex.LIZ);
                }
                C20974716vm c20974716vm2 = c20995116z4.LJIJI;
                if (c20974716vm2 != null && (c20974616vlLIZ5 = c20974716vm2.LIZ()) != null) {
                    c20974616vlLIZ5.LJIIZILJ(c20870416ex.LIZJ);
                }
                if (!c20870416ex.LJIILJJIL) {
                    C20974716vm c20974716vm3 = c20995116z4.LJIJI;
                    if (c20974716vm3 != null) {
                        c20974716vm3.LJFF(false);
                    }
                    C20974716vm c20974716vm4 = c20995116z4.LJIJI;
                    if (c20974716vm4 != null) {
                        c20974716vm4.LIZJ(true);
                    }
                    C20974716vm c20974716vm5 = c20995116z4.LJIJI;
                    if (c20974716vm5 != null) {
                        c20974716vm5.LJII(c20870416ex.LJIIJJI);
                    }
                    C20974716vm c20974716vm6 = c20995116z4.LJIJI;
                    if (c20974716vm6 != null) {
                        c20974716vm6.LIZLLL(c20870416ex.LJIIJ);
                    }
                }
                C20974716vm c20974716vm7 = c20995116z4.LJIJI;
                if (c20974716vm7 != null && (c20974616vlLIZ4 = c20974716vm7.LIZ()) != null && (publishSubjectLJJIII2 = c20974616vlLIZ4.LJJIII()) != null) {
                    publishSubjectLJJIII2.onNext(new C405730Fom(c20870416ex.LJIILL));
                }
            }
            if (c20870416ex.LJIILJJIL) {
                return;
            }
            revLinkAnchorWidget2.o = c20870416ex;
            RTCBizManagerService rTCBizManagerService = (RTCBizManagerService) revLinkAnchorWidget2.i.getValue();
            if (rTCBizManagerService == null) {
                return;
            }
            rTCBizManagerService.LJIILL(c20870416ex);
            return;
        }
        C20994716z0 c20994716z02 = this.l;
        if (c20994716z02 == null) {
            if (c20870016et != null) {
                c20870216ev2 = c20870016et.LJFF;
            } else {
                c20870216ev2 = null;
            }
            RevLinkInfraAudienceScope revLinkInfraAudienceScope = this.f6067O;
            InterfaceC20888916hw interfaceC20888916hwLIZ2 = C20868816eh.LIZ();
            if (c20870216ev2 != null && revLinkInfraAudienceScope != null && interfaceC20888916hwLIZ2 != null) {
                LinkScope linkScopeLJIILJJIL3 = C20901916k2.LJIILJJIL();
                if (linkScopeLJIILJJIL3 != null) {
                    InterfaceC15980067j.LJJLIL.getClass();
                    InterfaceC1487320ohL interfaceC1487320ohL2 = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
                    if (interfaceC1487320ohL2 != null) {
                        InterfaceC20896516jA interfaceC20896516jALIZ2 = C20868716eg.LIZ();
                        LinkScope linkScopeLJIILJJIL4 = C20901916k2.LJIILJJIL();
                        if (linkScopeLJIILJJIL4 != null) {
                            ScopeManager.LIZ.getClass();
                            interfaceC20897816jN2 = (InterfaceC20897816jN) ScopeManager.LJFF(linkScopeLJIILJJIL4, InterfaceC20897816jN.class);
                        }
                        c20994716z0 = new C20994716z0(c20870216ev2, revLinkInfraAudienceScope, linkScopeLJIILJJIL3, interfaceC1487320ohL2, interfaceC20888916hwLIZ2, interfaceC20896516jALIZ2, interfaceC20897816jN2);
                        InterfaceC20862416df interfaceC20862416df3 = this.a;
                        if (interfaceC20862416df3 != null) {
                            interfaceC20862416df3.LIZIZ(c20994716z0);
                        }
                    } else {
                        throw new Error("no rev room service");
                    }
                } else {
                    throw new Error("no linkScope");
                }
            }
            this.l = c20994716z0;
            return;
        }
        if (c20870016et == null || (c20870216ev = c20870016et.LJFF) == null || (c20995016z3 = c20994716z02.h) == null) {
            return;
        }
        C20974816vn c20974816vn = c20995016z3.LJIILJJIL;
        if (c20974816vn != null && (c20974616vlLIZ3 = c20974816vn.LIZ()) != null) {
            c20974616vlLIZ3.LJIILLIIL(c20870216ev.LIZ);
        }
        C20974816vn c20974816vn2 = c20995016z3.LJIILJJIL;
        if (c20974816vn2 != null && (c20974616vlLIZ2 = c20974816vn2.LIZ()) != null) {
            c20974616vlLIZ2.LJIIZILJ(c20870216ev.LIZIZ);
        }
        C20974816vn c20974816vn3 = c20995016z3.LJIILJJIL;
        if (c20974816vn3 == null || (c20974616vlLIZ = c20974816vn3.LIZ()) == null || (publishSubjectLJJIII = c20974616vlLIZ.LJJIII()) == null) {
            return;
        }
        publishSubjectLJJIII.onNext(new C405730Fom(true));
    }

    @Override // X.AbstractC15871063e
    public void onRoomRootViewTouchEvent(View view, MotionEvent motionEvent) {
        super.onRoomRootViewTouchEvent(view, motionEvent);
        RevLinkAnchorWidget revLinkAnchorWidget = this.k;
        if (revLinkAnchorWidget != null) {
            revLinkAnchorWidget.onRoomRootViewTouchEvent(view, motionEvent);
        }
    }

    public final void Dh(int i, boolean z) {
        int i2;
        C20995016z3 c20995016z3;
        C20974816vn c20974816vn;
        C20974616vl c20974616vlLIZ;
        PublishSubject<Integer> publishSubjectM5;
        C20995116z4 c20995116z4;
        C20974716vm c20974716vm;
        C20974616vl c20974616vlLIZ2;
        PublishSubject<Integer> publishSubjectM52;
        if (!z) {
            ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).SV(this.o);
            C20956516sq c20956516sq = C20956516sq.LIZ;
            c20956516sq.getClass();
            if (((Boolean) C20956516sq.LJIILL.getValue(c20956516sq, C20956516sq.LIZIZ[13])).booleanValue()) {
                InterfaceC20862416df interfaceC20862416df = this.a;
                if (interfaceC20862416df != null) {
                    interfaceC20862416df.LIZ(this.k);
                }
                InterfaceC20862416df interfaceC20862416df2 = this.a;
                if (interfaceC20862416df2 != null) {
                    interfaceC20862416df2.LIZ(this.l);
                }
            } else {
                this.subWidgetManager.unload(this.k);
                this.subWidgetManager.unload(this.l);
            }
            this.k = null;
            this.l = null;
            C20925116nm c20925116nm = this.h;
            if (c20925116nm != null) {
                c20925116nm.u = null;
                return;
            }
            return;
        }
        if (i != 4) {
            if (i != 64) {
                return;
            } else {
                i2 = 7;
            }
        } else {
            i2 = 1;
        }
        RevLinkAnchorWidget revLinkAnchorWidget = this.k;
        if (revLinkAnchorWidget != null && (c20995116z4 = revLinkAnchorWidget.j) != null && (c20974716vm = c20995116z4.LJIJI) != null && (c20974616vlLIZ2 = c20974716vm.LIZ()) != null && (publishSubjectM52 = c20974616vlLIZ2.m5()) != null) {
            publishSubjectM52.onNext(Integer.valueOf(i2));
        }
        C20994716z0 c20994716z0 = this.l;
        if (c20994716z0 != null && (c20995016z3 = c20994716z0.h) != null && (c20974816vn = c20995016z3.LJIILJJIL) != null && (c20974616vlLIZ = c20974816vn.LIZ()) != null && (publishSubjectM5 = c20974616vlLIZ.m5()) != null) {
            publishSubjectM5.onNext(Integer.valueOf(i2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x01c1  */
    @Override // X.InterfaceC20924916nk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Od(int r23, X.C20870016et r24) {
        /*
            Method dump skipped, instructions count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.control.LinkRevControlWidget.Od(int, X.16et):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0256  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ch(final int r13, final X.InterfaceC20863716ds r14) {
        /*
            Method dump skipped, instructions count: 1141
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.control.LinkRevControlWidget.Ch(int, X.16ds):void");
    }

    @Override // X.InterfaceC20924916nk
    public final void l4(String reqSrc, Function0 function0, boolean z) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        InterfaceC20902416k7 interfaceC20902416k7LJJ = C20901916k2.LJJ();
        if (interfaceC20902416k7LJJ != null) {
            interfaceC20902416k7LJJ.oz(reqSrc, function0, z);
        }
    }

    public LinkRevControlWidget(C20865416e9 c20865416e9, ViewGroup viewGroup, boolean z) {
        MultiEnterRoomTracer multiEnterRoomTracerB0;
        this.a = c20865416e9;
        this.b = viewGroup;
        this.c = z;
        InterfaceC21058917Mi revLinkControlService = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getRevLinkControlService();
        this.C = revLinkControlService;
        this.D = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 157);
        this.f6066J = new CompositeDisposable();
        this.M = "settings";
        C20884716hG c20884716hGLJJJJI = C20901916k2.LJJJJI();
        if (c20884716hGLJJJJI != null) {
            c20884716hGLJJJJI.LJFF = System.currentTimeMillis();
        }
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ != null && (multiEnterRoomTracerB0 = interfaceC20901816k1LJIIJ.B0()) != null) {
            multiEnterRoomTracerB0.LJI = System.currentTimeMillis();
        }
        revLinkControlService.LJI(0);
    }

    @Override // X.InterfaceC20924916nk
    public final void o4(int i, boolean z, boolean z2) {
        Function3 linkRevControlWidget$unLoadWidget$preHandleFunc$2;
        NextLiveData<Boolean> nextLiveDataQK0;
        String string;
        String strLIZ;
        Long lValueOf;
        Long lValueOf2;
        String strLIZLLL;
        IBaseUser owner;
        String strLIZ2;
        String str;
        String str2;
        Long lValueOf3;
        Integer numValueOf;
        String strLIZLLL2;
        IBaseUser owner2;
        String strLIZ3;
        IBaseUser owner3;
        C20906116ki c20906116ki;
        C20924516ng c20924516ngQ1;
        NextLiveData<Boolean> nextLiveDataQy0;
        InterfaceC20896516jA interfaceC20896516jALIZ;
        NextLiveData<Boolean> nextLiveDataQK02;
        if (C20864816e3.LIZ()) {
            linkRevControlWidget$unLoadWidget$preHandleFunc$2 = new LinkRevControlWidget$unLoadWidget$preHandleFunc$1(this);
        } else {
            linkRevControlWidget$unLoadWidget$preHandleFunc$2 = new LinkRevControlWidget$unLoadWidget$preHandleFunc$2(this);
        }
        Pair pair = (Pair) linkRevControlWidget$unLoadWidget$preHandleFunc$2.invoke(Integer.valueOf(i), Boolean.valueOf(z), Boolean.valueOf(z2));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        if (!((Boolean) pair.getSecond()).booleanValue()) {
            return;
        }
        Long lValueOf4 = null;
        boolean z3 = true;
        if (iIntValue != 4) {
            if (iIntValue == 64) {
                if (!this.I && (interfaceC20896516jALIZ = C20868716eg.LIZ()) != null && (nextLiveDataQK02 = interfaceC20896516jALIZ.qK0()) != null) {
                    nextLiveDataQK02.setValue(Boolean.FALSE);
                }
                Dh(iIntValue, z);
                InterfaceC20896516jA interfaceC20896516jALIZ2 = C20868716eg.LIZ();
                if (interfaceC20896516jALIZ2 != null && (nextLiveDataQy0 = interfaceC20896516jALIZ2.qy0()) != null) {
                    nextLiveDataQy0.setValue(Boolean.FALSE);
                }
                InterfaceC20888916hw interfaceC20888916hwLIZ = C20868816eh.LIZ();
                if (interfaceC20888916hwLIZ != null) {
                    interfaceC20888916hwLIZ.xk(false);
                }
                C20925116nm c20925116nm = this.h;
                if (c20925116nm != null) {
                    InterfaceC20901816k1 interfaceC20901816k1Th = c20925116nm.th();
                    if (interfaceC20901816k1Th != null && (c20924516ngQ1 = interfaceC20901816k1Th.q1()) != null) {
                        c20906116ki = new C20906116ki(c20924516ngQ1.LIZ, null, 0, false, null, false, false, false, false, false, false, 0, null, null, null, null, null, null, 0L, null, 2097150);
                    } else {
                        c20906116ki = new C20906116ki(c20925116nm.th(), null, 0, false, null, false, false, false, false, false, false, 0, null, null, null, null, null, null, 0L, null, 2097150);
                    }
                    c20925116nm.w = c20906116ki;
                }
                onMultiAnchorStateChange(0);
                this.n.reset();
                IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class);
                iPerformanceManager.onModuleStop("link_mic");
                iPerformanceManager.onModuleStop("revlink_gift_hide");
                zh();
            }
        } else {
            if (this.I) {
                HashMap map = new HashMap();
                map.put("event_page", "live_detail");
                IRoom iRoom = this.F;
                String str3 = "";
                if (iRoom == null || (string = Long.valueOf(iRoom.getId()).toString()) == null) {
                    string = "";
                }
                map.put("room_id", string);
                IRoom iRoom2 = this.F;
                if (iRoom2 == null || (owner3 = iRoom2.getOwner()) == null || (strLIZ = C1639270seQ.LIZ(owner3)) == null) {
                    strLIZ = "";
                }
                map.put("anchor_id", strLIZ);
                IRoom iRoom3 = this.F;
                if (iRoom3 != null) {
                    lValueOf = Long.valueOf(iRoom3.getId());
                } else {
                    lValueOf = null;
                }
                C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
                if (c20903816kLLJIIIZ != null) {
                    lValueOf2 = Long.valueOf(c20903816kLLJIIIZ.LIZJ());
                } else {
                    lValueOf2 = null;
                }
                if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
                    IRoom iRoom4 = this.F;
                    if (iRoom4 != null && (owner2 = iRoom4.getOwner()) != null && (strLIZ3 = C1639270seQ.LIZ(owner2)) != null) {
                        str3 = strLIZ3;
                    }
                    map.put("inviter_id", str3);
                    C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
                    if (c20903316kGLJJJJIZL != null) {
                        strLIZLLL2 = c20903316kGLJJJJIZL.LIZLLL();
                    } else {
                        strLIZLLL2 = null;
                    }
                    map.put("invitee_id", String.valueOf(strLIZLLL2));
                } else {
                    C20903316kG c20903316kGLJJJJIZL2 = C20901916k2.LJJJJIZL();
                    if (c20903316kGLJJJJIZL2 != null) {
                        strLIZLLL = c20903316kGLJJJJIZL2.LIZLLL();
                    } else {
                        strLIZLLL = null;
                    }
                    map.put("inviter_id", String.valueOf(strLIZLLL));
                    IRoom iRoom5 = this.F;
                    if (iRoom5 != null && (owner = iRoom5.getOwner()) != null && (strLIZ2 = C1639270seQ.LIZ(owner)) != null) {
                        str3 = strLIZ2;
                    }
                    map.put("invitee_id", str3);
                }
                C20903816kL c20903816kLLJIIIZ2 = C20901916k2.LJIIIZ();
                if (c20903816kLLJIIIZ2 != null && c20903816kLLJIIIZ2.LJIIIIZZ() == 1) {
                    str = "random";
                } else {
                    str = "manual";
                }
                map.put("match_type", str);
                C20903316kG c20903316kGLJJJJIZL3 = C20901916k2.LJJJJIZL();
                if (c20903316kGLJJJJIZL3 != null && c20903316kGLJJJJIZL3.LIZ() > 0) {
                    C20903316kG c20903316kGLJJJJIZL4 = C20901916k2.LJJJJIZL();
                    if (c20903316kGLJJJJIZL4 != null) {
                        numValueOf = Integer.valueOf(c20903316kGLJJJJIZL4.LIZ());
                    } else {
                        numValueOf = null;
                    }
                    map.put("pk_time", String.valueOf(numValueOf));
                }
                C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
                if (c20905416kbLJJJJL != null && c20905416kbLJJJJL.LJFF()) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                map.put("is_oncemore", str2);
                C20903816kL c20903816kLLJIIIZ3 = C20901916k2.LJIIIZ();
                if (c20903816kLLJIIIZ3 != null) {
                    lValueOf3 = Long.valueOf(c20903816kLLJIIIZ3.LIZJ());
                } else {
                    lValueOf3 = null;
                }
                map.put("channel_id", String.valueOf(lValueOf3));
                C20903316kG c20903316kGLJJJJIZL5 = C20901916k2.LJJJJIZL();
                if (c20903316kGLJJJJIZL5 != null) {
                    lValueOf4 = Long.valueOf(c20903316kGLJJJJIZL5.LJIIJJI());
                }
                map.put("pk_id", String.valueOf(lValueOf4));
                map.put("connection_time", String.valueOf((System.currentTimeMillis() - this.K) / 1000));
            } else {
                InterfaceC20896516jA interfaceC20896516jALIZ3 = C20868716eg.LIZ();
                if (interfaceC20896516jALIZ3 != null && (nextLiveDataQK0 = interfaceC20896516jALIZ3.qK0()) != null) {
                    nextLiveDataQK0.setValue(Boolean.FALSE);
                }
            }
            Dh(iIntValue, z);
            ((InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class)).tryUnLoadPkAudienceWidget();
            IPerformanceManager iPerformanceManager2 = (IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class);
            iPerformanceManager2.onModuleStop("link_mic");
            iPerformanceManager2.onModuleStop("revlink_gift_hide");
            zh();
        }
        C20887916hm c20887916hm = C20887916hm.LIZ;
        c20887916hm.getClass();
        ReadOnlyProperty readOnlyProperty = C20887916hm.LIZLLL;
        KProperty<?>[] kPropertyArr = C20887916hm.LIZIZ;
        if (((Boolean) readOnlyProperty.getValue(c20887916hm, kPropertyArr[1])).booleanValue() && this.I && iIntValue == 4 && this.q != null) {
            return;
        }
        if (!((Boolean) C20887916hm.LJIIJ.getValue(c20887916hm, kPropertyArr[8])).booleanValue() || !z2) {
            z3 = false;
        }
        ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).bc(iIntValue, z3);
    }

    @Override // X.InterfaceC20864716e2
    public final void lf(int i, C20880216gX c20880216gX, boolean z) {
        Integer value;
        AbstractC20930516oe abstractC20930516oeOv0;
        Integer numValueOf;
        int iLJIIJJI;
        Map<String, String> mapEmptyMap;
        Long lValueOf;
        Long lValueOf2;
        LiveMode streamType;
        String str;
        C170U c170u;
        NextLiveData<Unit> nextLiveData;
        C210137174y c210137174yNj;
        C170U c170u2;
        NextLiveData<Unit> nextLiveData2;
        IRoomLinkExt iRoomLinkExt;
        NextLiveData<C21041517Fq> nextLiveDataCm0;
        NextLiveData<Integer> nextLiveDataON;
        C17G4 roomContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIsCasting;
        InterfaceC312150C5i interfaceC312150C5i;
        InterfaceC20862516dg interfaceC20862516dg;
        this.A = z;
        InterfaceC312150C5i interfaceC312150C5i2 = (InterfaceC312150C5i) ServiceManager.getService(InterfaceC312150C5i.class);
        if (interfaceC312150C5i2 != null && interfaceC312150C5i2.LLFZ()) {
            C21198317qk.LIZIZ("相机连接过程中暂不支持该功能", 0);
            return;
        }
        InterfaceC20862516dg interfaceC20862516dg2 = (InterfaceC20862516dg) ServiceManager.getService(InterfaceC20862516dg.class);
        if (interfaceC20862516dg2 != null && interfaceC20862516dg2.j1() && (interfaceC312150C5i = (InterfaceC312150C5i) ServiceManager.getService(InterfaceC312150C5i.class)) != null && !interfaceC312150C5i.isConnected() && (interfaceC20862516dg = (InterfaceC20862516dg) ServiceManager.getService(InterfaceC20862516dg.class)) != null && interfaceC20862516dg.LJJIIJ("pk")) {
            C21198317qk.LIZIZ("正在使用外接手机摄像头，暂不支持该功能", 0);
            return;
        }
        if (((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).pD(new C04YE() { // from class: X.16dm
            @Override // X.C04YE, io.reactivex.functions.Consumer
            public final void accept(Object obj) {
            }
        })) {
            return;
        }
        if (this.I) {
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
            if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && (interfaceC1162204ZtIsCasting = roomContext.isCasting()) != null && interfaceC1162204ZtIsCasting.getValue().booleanValue()) {
                C21198317qk.LIZIZ(C1621630sBy.LJJIII(R.string.__res_0x7f11ae01), 0);
                return;
            }
        }
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        List<C20870816f1> listLJIIIIZZ = null;
        if (interfaceC20896516jALIZ != null && (nextLiveDataON = interfaceC20896516jALIZ.ON()) != null) {
            value = nextLiveDataON.getValue();
        } else {
            value = null;
        }
        if (value != null && (value.intValue() == 1 || value.intValue() == 2)) {
            C21198317qk.LIZ(R.string.__res_0x7f11ae03, 0);
            return;
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1644100smD interfaceC1644100smD = (InterfaceC1644100smD) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1644100smD.class);
        if (interfaceC1644100smD != null && interfaceC1644100smD.ch()) {
            C21198317qk.LIZIZ(C1621630sBy.LJJIII(R.string.__res_0x7f11ae04), 0);
            return;
        }
        InterfaceC20912116lg interfaceC20912116lgLJJJJ = C20901916k2.LJJJJ();
        if (interfaceC20912116lgLJJJJ != null) {
            abstractC20930516oeOv0 = interfaceC20912116lgLJJJJ.Ov0();
        } else {
            abstractC20930516oeOv0 = null;
        }
        int multiInteractMode = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getMultiInteractMode();
        HashMap map = new HashMap();
        C20867916eY c20867916eYLJIJ = C20901916k2.LJIJ();
        if (c20867916eYLJIJ != null) {
            numValueOf = Integer.valueOf(c20867916eYLJIJ.LIZ());
        } else {
            numValueOf = null;
        }
        map.put("current_mode", String.valueOf(numValueOf));
        if (abstractC20930516oeOv0 != null) {
            map.put("pk_state", abstractC20930516oeOv0.LIZJ);
        }
        C20878916gK.LJFF("ttlive_pk", map);
        C1598940rbN c1598940rbNSH0 = ((InterfaceC1636030sZC) C658270Pl8.LIZ(InterfaceC1636030sZC.class)).SH0();
        if (c1598940rbNSH0 != null && c1598940rbNSH0.LIZ()) {
            c1598940rbNSH0.LIZIZ();
            return;
        }
        View view = this.q;
        if (view != null && view.getParent() == this.b) {
            C20982316x0 c20982316x0LJI = C20901916k2.LJI();
            if (c20982316x0LJI != null) {
                c20982316x0LJI.LIZIZ(AutoMatchSource.Manual);
            }
            IPKLinkBizDataService iPKLinkBizDataServiceLJJJI = C20901916k2.LJJJI();
            if (iPKLinkBizDataServiceLJJJI != null) {
                iPKLinkBizDataServiceLJJJI.sS(false);
            }
            C21041517Fq c21041517FqLIZ = C21041417Fp.LIZ(1, Boolean.FALSE, false, false, false, false, 0, false, false, null, 2044);
            InterfaceC20896516jA interfaceC20896516jALIZ2 = C20868716eg.LIZ();
            if (interfaceC20896516jALIZ2 != null && (nextLiveDataCm0 = interfaceC20896516jALIZ2.cm0()) != null) {
                nextLiveDataCm0.setValue(c21041517FqLIZ);
            }
            InterfaceC20888916hw interfaceC20888916hwLIZ = C20868816eh.LIZ();
            if (interfaceC20888916hwLIZ != null) {
                interfaceC20888916hwLIZ.Lo(c21041517FqLIZ);
                return;
            }
            return;
        }
        C21000716zy c21000716zy = C21000716zy.LIZ;
        if (!c21000716zy.LJIIJ()) {
            C21198317qk.LIZIZ((String) C21000716zy.LJ.getValue(c21000716zy, C21000716zy.LIZIZ[2]), 0);
            return;
        }
        IRoom iRoom = this.F;
        if (iRoom != null && (iRoomLinkExt = (IRoomLinkExt) iRoom.castTo(IRoomLinkExt.class)) != null && iRoomLinkExt.getMosaicStatus() == 1) {
            C21198317qk.LIZ(R.string.__res_0x7f11a37b, 0);
            return;
        }
        C20867916eY c20867916eYLJIJ2 = C20901916k2.LJIJ();
        if (c20867916eYLJIJ2 != null && c20867916eYLJIJ2.LIZ() == 0) {
            Ch(i, c20880216gX);
            return;
        }
        if (C270180Abd.LIZ(this.o, 64)) {
            RevLinkAnchorWidget revLinkAnchorWidget = this.k;
            if (revLinkAnchorWidget != null && (c170u2 = revLinkAnchorWidget.l) != null && (nextLiveData2 = c170u2.LJIIL) != null) {
                nextLiveData2.setValue(Unit.INSTANCE);
                return;
            }
            return;
        }
        if (C270180Abd.LIZ(this.o, 4)) {
            HashMap map2 = new HashMap();
            if (C20901916k2.LJJJJZI() != null && (c210137174yNj = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).nj()) != null) {
                iLJIIJJI = c210137174yNj.LJIIJJI();
            } else {
                iLJIIJJI = 0;
            }
            C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
            if (c20903316kGLJJJJIZL != null) {
                mapEmptyMap = c20903316kGLJJJJIZL.LJI();
            } else {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            map2.putAll(mapEmptyMap);
            map2.put("room_status", "2pk");
            if (C20964716uA.LIZ(C20901916k2.LJJIJIL())) {
                map2.put("room_status", "random_npk_matching");
            } else {
                InterfaceC20912116lg interfaceC20912116lgLJJJJ2 = C20901916k2.LJJJJ();
                if (interfaceC20912116lgLJJJJ2 != null && interfaceC20912116lgLJJJJ2.LJJLI()) {
                    map2.put("room_status", "pve");
                } else if (iLJIIJJI > 0) {
                    map2.put("room_status", "audience_connection");
                }
            }
            C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
            if (c20903816kLLJIIIZ != null) {
                lValueOf = Long.valueOf(c20903816kLLJIIIZ.LIZJ());
            } else {
                lValueOf = null;
            }
            map2.put("channel_id", String.valueOf(lValueOf));
            map2.put("anchor_cnt", "2");
            map2.put("audience_connect_cnt", String.valueOf(((InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class)).LLILLIZIL()));
            C20903316kG c20903316kGLJJJJIZL2 = C20901916k2.LJJJJIZL();
            if (c20903316kGLJJJJIZL2 != null) {
                lValueOf2 = Long.valueOf(c20903316kGLJJJJIZL2.LJIIJJI());
            } else {
                lValueOf2 = null;
            }
            map2.put("pk_id", String.valueOf(lValueOf2));
            map2.put("icon_type", Kg());
            map2.put("words_type", Lg());
            IRoom iRoom2 = this.F;
            if (iRoom2 != null) {
                streamType = iRoom2.getStreamType();
            } else {
                streamType = null;
            }
            if (streamType == LiveMode.SCREEN_RECORD) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            map2.put("is_game", str);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map2);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_interact_icon_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                InterfaceC20941316qO interfaceC20941316qOLJ = C20901916k2.LJ();
                if (interfaceC20941316qOLJ != null) {
                    listLJIIIIZZ = interfaceC20941316qOLJ.LJIIIIZZ();
                }
                if (C20964716uA.LIZ(C20901916k2.LJJIJIL())) {
                    InterfaceC20964616u9 interfaceC20964616u9LJJIJIL = C20901916k2.LJJIJIL();
                    if (interfaceC20964616u9LJJIJIL != null && interfaceC20964616u9LJJIJIL.be()) {
                        InterfaceC20906416kl interfaceC20906416klLJJIFFI = C20901916k2.LJJIFFI();
                        if (interfaceC20906416klLJJIFFI != null) {
                            interfaceC20906416klLJJIFFI.aa();
                            return;
                        }
                        return;
                    }
                    InterfaceC20906416kl interfaceC20906416klLJJIFFI2 = C20901916k2.LJJIFFI();
                    if (interfaceC20906416klLJJIFFI2 == null) {
                        return;
                    }
                    interfaceC20906416klLJJIFFI2.I1();
                    return;
                }
                if (listLJIIIIZZ != null && !listLJIIIIZZ.isEmpty()) {
                    Iterator<T> it = listLJIIIIZZ.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((C20870816f1) next).LIZIZ, "team_pk_invite")) {
                            if (next != null) {
                                InterfaceC20906416kl interfaceC20906416klLJJIFFI3 = C20901916k2.LJJIFFI();
                                if (interfaceC20906416klLJJIFFI3 != null) {
                                    interfaceC20906416klLJJIFFI3.H7();
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    InterfaceC20906416kl interfaceC20906416klLJJIFFI4 = C20901916k2.LJJIFFI();
                    if (interfaceC20906416klLJJIFFI4 == null) {
                        return;
                    }
                    interfaceC20906416klLJJIFFI4.I1();
                    return;
                }
                if ((abstractC20930516oeOv0 == null || (abstractC20930516oeOv0 instanceof C20930716og)) && !C20864816e3.LIZ()) {
                    C21198317qk.LIZ(R.string.__res_0x7f11aaea, 0);
                    return;
                }
                RevLinkAnchorWidget revLinkAnchorWidget2 = this.k;
                if (revLinkAnchorWidget2 == null || (c170u = revLinkAnchorWidget2.l) == null || (nextLiveData = c170u.LJIIL) == null) {
                    return;
                }
                nextLiveData.setValue(Unit.INSTANCE);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
        if (C270180Abd.LIZ(multiInteractMode, 32)) {
            C317130COm c317130COmUQ0 = ((InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class)).UQ0();
            if (c317130COmUQ0 != null && !c317130COmUQ0.LIZIZ()) {
                C317130COm c317130COmUQ02 = ((InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class)).UQ0();
                if (c317130COmUQ02 != null && c317130COmUQ02.LIZJ()) {
                    C21198317qk.LIZ(R.string.__res_0x7f11b013, 0);
                    return;
                } else {
                    C21198317qk.LIZ(R.string.__res_0x7f11b012, 0);
                    return;
                }
            }
            C210137174y c210137174yNj2 = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).nj();
            if (c210137174yNj2 == null || !c210137174yNj2.LJIIJ()) {
                return;
            }
            Ch(i, c20880216gX);
            return;
        }
        if (!C270180Abd.LIZ(multiInteractMode, 8)) {
            return;
        }
        if (((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).xI0() == 29) {
            C21198317qk.LIZ(R.string.__res_0x7f11b011, 0);
        } else {
            C21198317qk.LIZ(R.string.__res_0x7f11b00f, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01c4  */
    @Override // X.InterfaceC20887716hk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean ob(java.lang.Integer r11, java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 609
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.control.LinkRevControlWidget.ob(java.lang.Integer, java.lang.String, java.lang.String, java.lang.String):boolean");
    }
}
