package com.bytedance.android.live.broadcast.viewmodel;

import X.C1430760nE7;
import X.C1484800odH;
import X.C1484820odJ;
import X.C1606450rnU;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C189F;
import X.C189G;
import X.C289320BFn;
import X.C289410BFw;
import X.C289420BFx;
import X.C289430BFy;
import X.C945080aal;
import X.C951570alE;
import X.InterfaceC1485280oe3;
import X.InterfaceC1616790s4A;
import Y.AActionS591S0100000_30;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.broadcast.dialog.AnnounceBottomFunctionDialog;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.announcement.AnnouncementApi;
import com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidget;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS56S0100100_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class AnnounceBottomFuncViewModel extends C1627510sLS {
    public static final C1484820odJ s;

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f5655t;
    public static final String u;
    public final Context b;
    public final LifecycleOwner c;
    public final C951570alE d;
    public final C951570alE e;
    public final C951570alE f;
    public final C951570alE g;
    public final C951570alE h;
    public final Map<String, String> i;
    public int j;
    public AnnouncementInfo k;
    public Boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f5656m;
    public Disposable n;
    public final CompositeDisposable o;
    public final String p;
    public final int q;
    public final int r;

    public final InterfaceC1616790s4A<Boolean> Zk1() {
        return (InterfaceC1616790s4A) this.f.LIZ(this, f5655t[2]);
    }

    public final InterfaceC1616790s4A<String> al1() {
        return (InterfaceC1616790s4A) this.d.LIZ(this, f5655t[0]);
    }

    public final InterfaceC1616790s4A<String> bl1() {
        return (InterfaceC1616790s4A) this.g.LIZ(this, f5655t[3]);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0odJ] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AnnounceBottomFuncViewModel.class, "showToast", "getShowToast()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AnnounceBottomFuncViewModel.class, "showSettingDialog", "getShowSettingDialog()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AnnounceBottomFuncViewModel.class, "dismissDialog", "getDismissDialog()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AnnounceBottomFuncViewModel.class, "toastShow", "getToastShow()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AnnounceBottomFuncViewModel.class, "sendAnnounceToFansGroup", "getSendAnnounceToFansGroup()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl5);
        f5655t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
        s = new Object() { // from class: X.0odJ
        };
        u = "TTLIVE_AnnounceBottomFuncViewModel";
    }

    public final void cl1(C289320BFn action) {
        String str;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C289410BFw) {
            int i = 4;
            if (C189G.LIZJ(Integer.valueOf(this.j))) {
                AnnouncementInfo announcementInfo = this.k;
                if (announcementInfo != null) {
                    InterfaceC1616790s4A interfaceC1616790s4A = (InterfaceC1616790s4A) this.h.LIZ(this, f5655t[4]);
                    Long announcementId = announcementInfo.announcementId;
                    Intrinsics.checkNotNullExpressionValue(announcementId, "announcementId");
                    interfaceC1616790s4A.LIZ(announcementId);
                    int i2 = this.j;
                    String string = announcementInfo.announcementId.toString();
                    Boolean isSingle = announcementInfo.isSingle;
                    Intrinsics.checkNotNullExpressionValue(isSingle, "isSingle");
                    C189F.LJII(i2, string, "send_to_group", isSingle.booleanValue(), Boolean.valueOf(announcementInfo.containRedPackage()));
                    return;
                }
                return;
            }
            AnnouncementInfo announcementInfo2 = this.k;
            if (announcementInfo2 == null) {
                return;
            }
            final Long l = announcementInfo2.announcementId;
            final Boolean bool = announcementInfo2.highestPriority;
            int i3 = this.j;
            String string2 = l.toString();
            if (bool.booleanValue()) {
                str = "cancel_pin";
            } else {
                str = "pin_to_top";
            }
            Boolean isSingle2 = announcementInfo2.isSingle;
            Intrinsics.checkNotNullExpressionValue(isSingle2, "isSingle");
            C189F.LJII(i3, string2, str, isSingle2.booleanValue(), Boolean.valueOf(announcementInfo2.containRedPackage()));
            Disposable disposable = this.f5656m;
            if (disposable != null) {
                disposable.dispose();
            }
            AnnouncementApi announcementApi = (AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class);
            if (bool.booleanValue()) {
                i = 5;
            }
            Intrinsics.checkNotNull(l);
            Observable observableSubmitAnnouncementOpt$default = AnnouncementApi.CC.submitAnnouncementOpt$default(announcementApi, 0, 0, "", "", false, "", 0L, 0, false, "", i, l.longValue(), 0L, null, MessageConstant.CommandId.COMMAND_BASE, null);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.f5656m = observableSubmitAnnouncementOpt$default.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new Function1<C1430760nE7<AnnouncementApi.AppointmentActionResponse, Extra>, Unit>() { // from class: com.bytedance.android.live.broadcast.viewmodel.AnnounceBottomFuncViewModel$reduce$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C1430760nE7<AnnouncementApi.AppointmentActionResponse, Extra> c1430760nE7) {
                    InterfaceC1485280oe3 interfaceC1485280oe3User;
                    String currentUserIdStr;
                    InterfaceC1485280oe3 interfaceC1485280oe3User2;
                    String currentUserIdStr2;
                    C1430760nE7<AnnouncementApi.AppointmentActionResponse, Extra> c1430760nE72 = c1430760nE7;
                    int code = c1430760nE72.data.getCode();
                    this.this$0.getClass();
                    if (code == 0) {
                        String str2 = "0";
                        if (bool.booleanValue()) {
                            if (C189G.LIZLLL(Integer.valueOf(this.this$0.j))) {
                                AnnounceBottomFuncViewModel announceBottomFuncViewModel = this.this$0;
                                Long l2 = l;
                                Intrinsics.checkNotNull(l2);
                                long jLongValue = l2.longValue();
                                Disposable disposable2 = announceBottomFuncViewModel.n;
                                if (disposable2 != null) {
                                    disposable2.dispose();
                                }
                                AnnouncementApi announcementApi2 = (AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class);
                                IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                                if (iUserService != null && (interfaceC1485280oe3User2 = iUserService.user()) != null && (currentUserIdStr2 = interfaceC1485280oe3User2.getCurrentUserIdStr()) != null) {
                                    str2 = currentUserIdStr2;
                                }
                                Observable<C1430760nE7<Object, Extra>> observableUnPublishAnnouncementOpt = announcementApi2.unPublishAnnouncementOpt(str2, jLongValue);
                                C1637570sbg c1637570sbg2 = RxUtil.LIZ;
                                announceBottomFuncViewModel.n = observableUnPublishAnnouncementOpt.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(announceBottomFuncViewModel, 284), 163), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(announceBottomFuncViewModel, 285), 163));
                            } else {
                                this.this$0.bl1().LIZ("已取消优先展示该预告");
                                this.this$0.Zk1().LIZ(Boolean.TRUE);
                            }
                        } else if (C189G.LIZLLL(Integer.valueOf(this.this$0.j))) {
                            if (new SettingKey<C1484800odH>() { // from class: X.0odG
                                {
                                    new C1484800odH();
                                    new C1484800odH();
                                }
                            }.getValue().LIZ() && Intrinsics.areEqual(this.this$0.l, Boolean.FALSE)) {
                                this.this$0.bl1().LIZ("已设置在直播间、直播动态等优先展示");
                                this.this$0.Zk1().LIZ(Boolean.TRUE);
                            } else {
                                AnnounceBottomFuncViewModel announceBottomFuncViewModel2 = this.this$0;
                                Long l3 = l;
                                Intrinsics.checkNotNull(l3);
                                long jLongValue2 = l3.longValue();
                                announceBottomFuncViewModel2.getClass();
                                Map<String, Boolean> map = AbsAnnouncementHighlightWidget.s;
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                                    if (((Boolean) entry.getValue()).booleanValue()) {
                                        linkedHashMap.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull(linkedHashMap.keySet());
                                if (objFirstOrNull != null && !Intrinsics.areEqual(objFirstOrNull, "ksong")) {
                                    InterfaceC1616790s4A<String> interfaceC1616790s4AAl1 = announceBottomFuncViewModel2.al1();
                                    String strLJJIII = announceBottomFuncViewModel2.i.get(objFirstOrNull);
                                    if (strLJJIII == null) {
                                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118fe8);
                                    }
                                    Intrinsics.checkNotNull(strLJJIII);
                                    interfaceC1616790s4AAl1.LIZ(strLJJIII);
                                } else {
                                    Disposable disposable3 = announceBottomFuncViewModel2.n;
                                    if (disposable3 != null) {
                                        disposable3.dispose();
                                    }
                                    AnnouncementApi announcementApi3 = (AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class);
                                    IUserService iUserService2 = (IUserService) ServiceManager.getService(IUserService.class);
                                    if (iUserService2 != null && (interfaceC1485280oe3User = iUserService2.user()) != null && (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) != null) {
                                        str2 = currentUserIdStr;
                                    }
                                    Observable<C1430760nE7<Object, Extra>> observablePublishAnnouncementOpt = announcementApi3.publishAnnouncementOpt(str2, jLongValue2);
                                    C1637570sbg c1637570sbg3 = RxUtil.LIZ;
                                    announceBottomFuncViewModel2.n = observablePublishAnnouncementOpt.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS56S0100100_30(announceBottomFuncViewModel2, jLongValue2, 8), 163), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(announceBottomFuncViewModel2, 283), 163));
                                }
                            }
                        } else {
                            this.this$0.bl1().LIZ("已设置在直播间、直播动态等优先展示");
                            this.this$0.Zk1().LIZ(Boolean.TRUE);
                        }
                    } else {
                        this.this$0.bl1().LIZ(String.valueOf(c1430760nE72.data.getMessage()));
                    }
                    return Unit.INSTANCE;
                }
            }, 163));
            return;
        }
        if (action instanceof C289420BFx) {
            ((InterfaceC1616790s4A) this.e.LIZ(this, f5655t[1])).LIZ(Unit.INSTANCE);
        } else {
            if (!(action instanceof C289430BFy)) {
                return;
            }
            Zk1().LIZ(Boolean.FALSE);
        }
    }

    public AnnounceBottomFuncViewModel(Context context, AnnounceBottomFunctionDialog lifeOwner) {
        Intrinsics.checkNotNullParameter(lifeOwner, "lifeOwner");
        this.b = context;
        this.c = lifeOwner;
        this.d = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.e = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.f = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.g = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.h = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.i = MapsKt__MapsKt.mapOf(TuplesKt.to("game_blink", C1621630sBy.LJJIII(R.string.__res_0x7f118fe9)), TuplesKt.to("game_effect", C1621630sBy.LJJIII(R.string.__res_0x7f118fe9)), TuplesKt.to("game_drawer_guess", C1621630sBy.LJJIII(R.string.__res_0x7f118fe9)), TuplesKt.to("ksong", C1621630sBy.LJJIII(R.string.__res_0x7f118fe9)), TuplesKt.to("interaction", C1621630sBy.LJJIII(R.string.__res_0x7f118fea)));
        this.j = -1;
        this.l = Boolean.FALSE;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.o = compositeDisposable;
        this.p = "";
        this.q = 4003109;
        this.r = 4033008;
        RxUtilKt.LIZIZ(Yk1().subscribe(new AActionS591S0100000_30(this, 8)), compositeDisposable);
    }
}
