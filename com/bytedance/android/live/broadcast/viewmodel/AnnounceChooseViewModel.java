package com.bytedance.android.live.broadcast.viewmodel;

import X.AbstractC212786188v;
import X.AnonymousClass1897;
import X.AnonymousClass1898;
import X.C09B5;
import X.C1430760nE7;
import X.C1463590o54;
import X.C1484690od6;
import X.C1484700od7;
import X.C1484850odM;
import X.C1606420rnR;
import X.C1606450rnU;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C189F;
import X.C189G;
import X.C212787188w;
import X.C437701gK;
import X.C945080aal;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import X.InterfaceC1616790s4A;
import Y.AActionS602S0100000_43;
import Y.AConsumerS130S0100000_43;
import android.content.Context;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.broadcast.AnnouncementDataSource;
import com.bytedance.android.live.broadcast.dialog.AnnounceChooseDialog;
import com.bytedance.android.live.broadcast.model.AnnouncePage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.announcement.AnnouncementApi;
import com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidget;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceChooseConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS56S0100100_30;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class AnnounceChooseViewModel extends AbstractC212786188v {

    /* renamed from: J, reason: collision with root package name */
    public static final C1484850odM f5657J;
    public static final /* synthetic */ KProperty<Object>[] K;
    public static final String L;
    public final int A;
    public final int B;
    public final Map<String, String> C;
    public AnonymousClass1897 D;
    public Disposable E;
    public Disposable F;
    public String G;
    public OpenAnnounceChooseConfig H;
    public final C09B5<List<AnnouncementInfo>> I;
    public final OpenAnnounceChooseConfig k;
    public final C951570alE l;

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f5658m;
    public final C951570alE n;
    public final C951570alE o;
    public final C951570alE p;
    public final C951570alE q;
    public final C951570alE r;
    public final C951570alE s;

    /* renamed from: t, reason: collision with root package name */
    public final C951570alE f5659t;
    public final C951570alE u;
    public final C951570alE v;
    public final C951570alE w;
    public Long x;
    public boolean y;
    public boolean z;

    @Override // X.AbstractC212786188v
    public final void cl1() {
        Disposable disposable = this.E;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.F;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public final InterfaceC1162204Zt<C212787188w> ml1() {
        return (InterfaceC1162204Zt) this.l.LIZ(this, K[0]);
    }

    public final InterfaceC1616790s4A<Unit> nl1() {
        return (InterfaceC1616790s4A) this.w.LIZ(this, K[11]);
    }

    public final InterfaceC1162204Zt<Boolean> ol1() {
        return (InterfaceC1162204Zt) this.f5658m.LIZ(this, K[1]);
    }

    public final InterfaceC1162204Zt<Boolean> pl1() {
        return (InterfaceC1162204Zt) this.s.LIZ(this, K[7]);
    }

    public final boolean ql1() {
        OpenAnnounceChooseConfig openAnnounceChooseConfig;
        if (C189G.LIZ(Integer.valueOf(this.i)) || ((openAnnounceChooseConfig = this.k) != null && openAnnounceChooseConfig.LIZ())) {
            return true;
        }
        return false;
    }

    public final void ll1() {
        AnnouncementDataSource announcementDataSource = this.h;
        if (announcementDataSource != null) {
            announcementDataSource.Zk1(AnnouncePage.LIST, new ALambdaS927S0100000_43(this, 76), new ALambdaS927S0100000_43(this, 77), new ALambdaS927S0100000_43(this, 78), new ALambdaS874S0100000_43(this, 26), null);
        }
    }

    public final void kl1() {
        if (al1().getValue().LJ == 2) {
            IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
            if (iBaseLiveActionHandler != null) {
                iBaseLiveActionHandler.handle(this.b, al1().getValue().LIZLLL);
                return;
            }
            return;
        }
        int iLIZ = new SSettingKey<C437701gK>() { // from class: X.01j6
            {
                new C437701gK(false, 4);
                new C437701gK(false, 4);
            }
        }.getValue().LIZ();
        if (ml1().getValue().LJI.size() >= iLIZ) {
            InterfaceC1616790s4A<String> interfaceC1616790s4AZk1 = Zk1();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("最多仅可创建");
            sb.append(iLIZ);
            sb.append("个直播预告");
            interfaceC1616790s4AZk1.LIZ(StringBuilderCache.release(sb));
            return;
        }
        ((InterfaceC1616790s4A) this.o.LIZ(this, K[3])).LIZ(new Object() { // from class: X.0odq
        });
    }

    public final void tl1() {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        ALogger.i("ClickStickBtnAction", "unPublishAnnouncement");
        AnnouncementApi announcementApi = (AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class);
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        Observable<C1430760nE7<Object, Extra>> observableUnPublishAnnouncementOpt = announcementApi.unPublishAnnouncementOpt(currentUserIdStr, 0L);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.E = observableUnPublishAnnouncementOpt.compose(new C945080aal()).doOnSubscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 80), 88)).doFinally(new AActionS602S0100000_43(this, 5)).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS914S0100000_30(this, 288), 88), new AConsumerS130S0100000_43((Function1) new ALambdaS914S0100000_30(this, 289), 88));
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [X.0odM] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AnnounceChooseViewModel.class, "announcementDialogState", "getAnnouncementDialogState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AnnounceChooseViewModel.class, "linkBtnEnable", "getLinkBtnEnable()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AnnounceChooseViewModel.class, "onOuterDeleteStickOrExtension", "getOnOuterDeleteStickOrExtension()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AnnounceChooseViewModel.class, "showAnnounceCreateDialog", "getShowAnnounceCreateDialog()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AnnounceChooseViewModel.class, "showBackAlert", "getShowBackAlert()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AnnounceChooseViewModel.class, "showAnnounceSettingDialog", "getShowAnnounceSettingDialog()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AnnounceChooseViewModel.class, "showBottomFunctionDialog", "getShowBottomFunctionDialog()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(AnnounceChooseViewModel.class, "showLoadingView", "getShowLoadingView()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(AnnounceChooseViewModel.class, "openAnnounceSettingDialog", "getOpenAnnounceSettingDialog()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(AnnounceChooseViewModel.class, "showAndSetAnnounceStick", "getShowAndSetAnnounceStick()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(AnnounceChooseViewModel.class, "updateAdapterEvent", "getUpdateAdapterEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(AnnounceChooseViewModel.class, "closeChooseDialog", "getCloseChooseDialog()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl12);
        K = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
        f5657J = new Object() { // from class: X.0odM
        };
        L = "TTLIVE_AnnounceChooseViewModel";
    }

    public final void rl1() {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        ALogger.i("ClickStickBtnAction", "publishAnnouncement");
        Map<String, Boolean> map = AbsAnnouncementHighlightWidget.s;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (((Boolean) entry.getValue()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull(linkedHashMap.keySet());
        if (objFirstOrNull != null) {
            if (AnonymousClass1898.LIZ.getValue().booleanValue()) {
                if (!Intrinsics.areEqual(objFirstOrNull, "ksong")) {
                    InterfaceC1616790s4A<String> interfaceC1616790s4AZk1 = Zk1();
                    String strLJJIII = this.C.get(objFirstOrNull);
                    if (strLJJIII == null) {
                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118fe8);
                    }
                    Intrinsics.checkNotNull(strLJJIII);
                    interfaceC1616790s4AZk1.LIZ(strLJJIII);
                    return;
                }
            } else {
                InterfaceC1616790s4A<String> interfaceC1616790s4AZk12 = Zk1();
                String strLJJIII2 = this.C.get(objFirstOrNull);
                if (strLJJIII2 == null) {
                    strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f118fe8);
                }
                Intrinsics.checkNotNull(strLJJIII2);
                interfaceC1616790s4AZk12.LIZ(strLJJIII2);
                return;
            }
        }
        AnnouncementApi announcementApi = (AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class);
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        Observable<C1430760nE7<Object, Extra>> observablePublishAnnouncementOpt = announcementApi.publishAnnouncementOpt(currentUserIdStr, 0L);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.E = observablePublishAnnouncementOpt.compose(new C945080aal()).doOnSubscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 79), 88)).doFinally(new AActionS602S0100000_43(this, 4)).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS56S0100100_30(this, 0L, 9), 88), new AConsumerS130S0100000_43((Function1) new ALambdaS914S0100000_30(this, 286), 88));
    }

    public final void jl1(C1484690od6 c1484690od6) {
        sl1(c1484690od6.LIZLLL, new ALambdaS503S0200000_30(this, c1484690od6, 35));
        C189F.LJII(this.i, String.valueOf(c1484690od6.LIZLLL), "share", c1484690od6.LIZIZ, Boolean.valueOf(c1484690od6.LJFF));
    }

    /* JADX WARN: Removed duplicated region for block: B:334:0x0654  */
    @Override // X.AbstractC212786188v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void el1(X.C289320BFn r15) {
        /*
            Method dump skipped, instructions count: 1646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.viewmodel.AnnounceChooseViewModel.el1(X.0BFn):void");
    }

    public final void sl1(long j, Function1<? super C1430760nE7<C1484700od7, Extra>, Unit> callback) {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Intrinsics.checkNotNullParameter(callback, "callback");
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        Disposable disposable = this.F;
        if (disposable != null) {
            disposable.dispose();
        }
        this.F = ((AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class)).sendLiveAppointment(j, String.valueOf(currentUserIdStr)).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS914S0100000_30(callback, (Function1<? super C1463590o54, Unit>) 287), 88));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnounceChooseViewModel(Context context, AnnounceChooseDialog lifeOwner, OpenAnnounceChooseConfig openAnnounceChooseConfig) {
        super(context, lifeOwner);
        Intrinsics.checkNotNullParameter(lifeOwner, "lifeOwner");
        this.k = openAnnounceChooseConfig;
        this.l = C1606420rnR.LIZ(this, new C212787188w(0), AFLambdaS390S0000000_32.get$arr$(332));
        Boolean bool = Boolean.FALSE;
        this.f5658m = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.n = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.o = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.p = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.q = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.r = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.s = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.f5659t = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.u = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.v = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.w = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.A = 4003109;
        this.B = 4033008;
        this.C = MapsKt__MapsKt.mapOf(TuplesKt.to("game_blink", C1621630sBy.LJJIII(R.string.__res_0x7f118fe9)), TuplesKt.to("game_effect", C1621630sBy.LJJIII(R.string.__res_0x7f118fe9)), TuplesKt.to("game_drawer_guess", C1621630sBy.LJJIII(R.string.__res_0x7f118fe9)), TuplesKt.to("ksong", C1621630sBy.LJJIII(R.string.__res_0x7f118fe9)), TuplesKt.to("interaction", C1621630sBy.LJJIII(R.string.__res_0x7f118fea)));
        this.G = "";
        this.I = new C09B5<>();
    }
}
