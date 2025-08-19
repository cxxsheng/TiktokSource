package com.bytedance.android.live.broadcast.viewmodel;

import X.AbstractC212786188v;
import X.AnonymousClass1893;
import X.C09B5;
import X.C1263404qD;
import X.C1408670meU;
import X.C1430760nE7;
import X.C1461190o1C;
import X.C1487900oiH;
import X.C1488400oj5;
import X.C1606420rnR;
import X.C1606450rnU;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C182W;
import X.C182Z;
import X.C1872707Fa;
import X.C189C;
import X.C189F;
import X.C189H;
import X.C189O;
import X.C189Q;
import X.C189R;
import X.C189V;
import X.C18A0;
import X.C18A1;
import X.C18A3;
import X.C18A4;
import X.C18A5;
import X.C18A6;
import X.C18A7;
import X.C18A8;
import X.C18A9;
import X.C18AA;
import X.C19899712mm;
import X.C20299914Ok;
import X.C212791189a;
import X.C212794189d;
import X.C212803189m;
import X.C212804189n;
import X.C212805189o;
import X.C212812189v;
import X.C212813189w;
import X.C212814189x;
import X.C212815189y;
import X.C212816189z;
import X.C274870AjC;
import X.C289320BFn;
import X.C303360Bo3;
import X.C405950Fp8;
import X.C945080aal;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1485280oe3;
import X.InterfaceC1616790s4A;
import X.InterfaceC1818706xa;
import Y.AActionS591S0100000_30;
import Y.AActionS602S0100000_43;
import Y.AConsumerS130S0100000_43;
import android.content.Context;
import android.text.Editable;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.broadcast.AnnouncementDataSource;
import com.bytedance.android.live.broadcast.dialog.AnnounceExpireDateSettingDialog;
import com.bytedance.android.live.broadcast.dialog.AnnounceRedPackageLinkDialog;
import com.bytedance.android.live.broadcast.dialog.AnnounceSettingDialog;
import com.bytedance.android.live.broadcast.model.AnnouncePage;
import com.bytedance.android.live.broadcast.utils.ActionHandler;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceSettingViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.announce.AnnouncementAnchorGetResponseV2;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.announce.RedPacket;
import com.bytedance.android.livesdk.announcement.AnnouncementApi;
import com.bytedance.android.livesdk.announcement.entities.AnnouncementRandomContent;
import com.bytedance.android.livesdk.calendar.CalendarManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceSettingConfig;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.ALambdaS56S0100100_30;
import kotlin.jvm.internal.ALambdaS66S0100100_43;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class AnnounceSettingViewModel extends AbstractC212786188v {
    public static final C212812189v L;
    public static final /* synthetic */ KProperty<Object>[] M;
    public static final String N;
    public C189V A;
    public final C189O B;
    public boolean C;
    public final int D;
    public Disposable E;
    public Disposable F;
    public Disposable G;
    public final int H;
    public final int I;

    /* renamed from: J, reason: collision with root package name */
    public final int f5661J;
    public final int K;
    public final OpenAnnounceSettingConfig k;
    public final C951570alE l;

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f5662m;
    public final C951570alE n;
    public final C951570alE o;
    public final C951570alE p;
    public final C951570alE q;
    public final C951570alE r;
    public final C951570alE s;

    /* renamed from: t, reason: collision with root package name */
    public final C951570alE f5663t;
    public final C951570alE u;
    public final C951570alE v;
    public final C951570alE w;
    public final C951570alE x;
    public final C951570alE y;
    public final C951570alE z;

    public final InterfaceC1616790s4A<IAnnouncementService.CloseAction> kl1() {
        return (InterfaceC1616790s4A) this.q.LIZ(this, M[5]);
    }

    public final InterfaceC1162204Zt<C1488400oj5> ll1() {
        return (InterfaceC1162204Zt) this.u.LIZ(this, M[9]);
    }

    public final InterfaceC1162204Zt<C19899712mm> ml1() {
        return (InterfaceC1162204Zt) this.v.LIZ(this, M[10]);
    }

    public final InterfaceC1162204Zt<C405950Fp8> nl1() {
        return (InterfaceC1162204Zt) this.x.LIZ(this, M[12]);
    }

    public final InterfaceC1162204Zt<Boolean> ol1() {
        return (InterfaceC1162204Zt) this.f5663t.LIZ(this, M[8]);
    }

    public final InterfaceC1162204Zt<C189V> pl1() {
        return (InterfaceC1162204Zt) this.z.LIZ(this, M[14]);
    }

    public final InterfaceC1162204Zt<C20299914Ok> ql1() {
        return (InterfaceC1162204Zt) this.y.LIZ(this, M[13]);
    }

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
        Disposable disposable3 = this.G;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        EventCenter.unregisterJsEventSubscriber("live.luckyMoneyDidCreateMessage", this.B);
    }

    /* JADX WARN: Type inference failed for: r0v30, types: [X.189v] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AnnounceSettingViewModel.class, "showStartLiveTimeSettingDialogEvent", "getShowStartLiveTimeSettingDialogEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AnnounceSettingViewModel.class, "showRepeatDetailDialogEvent", "getShowRepeatDetailDialogEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AnnounceSettingViewModel.class, "showMoreSettingDialogEvent", "getShowMoreSettingDialogEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AnnounceSettingViewModel.class, "showDeleteConfirmAlert", "getShowDeleteConfirmAlert()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AnnounceSettingViewModel.class, "closeAndShowCreateSuccessDialogEvent", "getCloseAndShowCreateSuccessDialogEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AnnounceSettingViewModel.class, "closeSettingDialog", "getCloseSettingDialog()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AnnounceSettingViewModel.class, "showBackAlert", "getShowBackAlert()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(AnnounceSettingViewModel.class, "dismissEvent", "getDismissEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(AnnounceSettingViewModel.class, "loadingViewEvent", "getLoadingViewEvent()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(AnnounceSettingViewModel.class, "editContent", "getEditContent()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(AnnounceSettingViewModel.class, "editContentTip", "getEditContentTip()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(AnnounceSettingViewModel.class, "dateAreaUiState", "getDateAreaUiState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(AnnounceSettingViewModel.class, "expireLayoutUiState", "getExpireLayoutUiState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(AnnounceSettingViewModel.class, "submitAreaUiState", "getSubmitAreaUiState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(AnnounceSettingViewModel.class, "redPackageState", "getRedPackageState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl15);
        M = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15};
        L = new Object() { // from class: X.189v
        };
        N = "ttlivesdk_AnnounceSettingOpt";
    }

    public final void jl1(long j) {
        Observable observableSubmitAnnouncementOpt$default = AnnouncementApi.CC.submitAnnouncementOpt$default((AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class), 0, 0, "", "", false, "", 0L, 0, true, "", this.f5661J, j, 0L, null, MessageConstant.CommandId.COMMAND_BASE, null);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.F = observableSubmitAnnouncementOpt$default.compose(new C945080aal()).doOnSubscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS914S0100000_30(this, 290), 90)).doFinally(new AActionS591S0100000_30(this, 6)).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS66S0100100_43(this, j, 0), 90), new AConsumerS130S0100000_43((Function1) new ALambdaS914S0100000_30(this, 291), 90));
    }

    public final void tl1(String str) {
        C09B5<AnnouncementInfo> c09b5;
        boolean z;
        AnnouncementAnchorGetResponseV2 announcementAnchorGetResponseV2;
        AnonymousClass1893 anonymousClass1893;
        AnnouncementInfo value;
        AnnouncementDataSource announcementDataSource = this.h;
        String str2 = null;
        if (announcementDataSource != null) {
            c09b5 = announcementDataSource.b;
            AnnouncementInfo announcementInfo = announcementDataSource.c;
            if (announcementInfo != null) {
                str2 = announcementInfo.content;
            }
        } else {
            c09b5 = null;
        }
        if (Intrinsics.areEqual(str, str2)) {
            ALogger.d("addTextChangedListener11", "updateContent with same content !");
            return;
        }
        boolean z2 = true;
        if (c09b5 != null && (value = c09b5.getValue()) != null) {
            value.editContent = !Intrinsics.areEqual(str2, str);
            value.content = str;
        }
        AnnouncementDataSource announcementDataSource2 = this.h;
        if (announcementDataSource2 == null || (announcementAnchorGetResponseV2 = announcementDataSource2.g) == null || ((anonymousClass1893 = announcementAnchorGetResponseV2.LJIIIIZZ) != null && anonymousClass1893.LIZLLL == 2)) {
            z = false;
        } else {
            z = true;
        }
        InterfaceC1162204Zt<C20299914Ok> interfaceC1162204ZtQl1 = ql1();
        C20299914Ok value2 = ql1().getValue();
        if (!z || Intrinsics.areEqual(str, str2)) {
            z2 = false;
        }
        interfaceC1162204ZtQl1.setValue(new C20299914Ok(z2, value2.LIZIZ, value2.LIZJ));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void vl1(com.bytedance.android.livesdk.announce.AnnouncementInfo r6) {
        /*
            r5 = this;
            com.bytedance.android.live.broadcast.AnnouncementDataSource r3 = r5.h
            r4 = 1
            if (r3 == 0) goto L12
            com.bytedance.android.livesdk.announce.AnnouncementAnchorGetResponseV2 r0 = r3.g
            if (r0 == 0) goto L12
            X.1893 r0 = r0.LJIIIIZZ
            if (r0 == 0) goto L5e
            int r1 = r0.LIZLLL
            r0 = 2
            if (r1 != r0) goto L5e
        L12:
            r2 = 0
        L13:
            boolean r1 = r5.C
            r0 = 0
            if (r1 == 0) goto L4b
            if (r2 == 0) goto L5c
            if (r3 == 0) goto L5c
            X.09B5<com.bytedance.android.livesdk.announce.AnnouncementInfo> r0 = r3.b
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdk.announce.AnnouncementInfo r0 = (com.bytedance.android.livesdk.announce.AnnouncementInfo) r0
            if (r0 == 0) goto L5c
            X.182W r0 = r0.dateInfo
            if (r0 == 0) goto L5c
            java.util.Date r0 = r0.LIZ
            if (r0 == 0) goto L5c
        L30:
            X.04Zt r3 = r5.ql1()
            X.04Zt r0 = r5.ql1()
            java.lang.Object r0 = r0.getValue()
            X.14Ok r0 = (X.C20299914Ok) r0
            int r2 = r0.LIZIZ
            int r1 = r0.LIZJ
            X.14Ok r0 = new X.14Ok
            r0.<init>(r4, r2, r1)
            r3.setValue(r0)
            return
        L4b:
            if (r6 == 0) goto L5a
            if (r3 == 0) goto L51
            com.bytedance.android.livesdk.announce.AnnouncementInfo r0 = r3.c
        L51:
            boolean r0 = com.bytedance.android.live.broadcast.AnnouncementDataSource.Companion.LIZ(r6, r0)
        L55:
            if (r2 == 0) goto L5c
            if (r0 == 0) goto L5c
            goto L30
        L5a:
            r0 = 0
            goto L55
        L5c:
            r4 = 0
            goto L30
        L5e:
            r2 = 1
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.viewmodel.AnnounceSettingViewModel.vl1(com.bytedance.android.livesdk.announce.AnnouncementInfo):void");
    }

    public final void ul1(AnnouncementInfo announcementInfo) {
        String startLiveText;
        Long l;
        sl1(announcementInfo, false);
        if (announcementInfo != null) {
            String str = announcementInfo.content;
            if (str != null) {
                InterfaceC1162204Zt<C1488400oj5> interfaceC1162204ZtLl1 = ll1();
                ll1().getValue().getClass();
                interfaceC1162204ZtLl1.setValue(new C1488400oj5(str));
            }
            C182W c182w = announcementInfo.dateInfo;
            if (c182w != null) {
                String repeatWeekText = c182w.LIZJ(true);
                ArrayList<C182Z> arrayList = c182w.LIZIZ;
                if (arrayList != null && !arrayList.isEmpty()) {
                    startLiveText = c182w.LIZLLL(false);
                } else {
                    startLiveText = c182w.LIZLLL(true);
                }
                C951570alE c951570alE = this.w;
                KProperty<?>[] kPropertyArr = M;
                InterfaceC1162304Zu interfaceC1162304Zu = (InterfaceC1162304Zu) c951570alE.LIZ(this, kPropertyArr[11]);
                ((InterfaceC1162304Zu) this.w.LIZ(this, kPropertyArr[11])).getValue().getClass();
                Intrinsics.checkNotNullParameter(startLiveText, "startLiveText");
                Intrinsics.checkNotNullParameter(repeatWeekText, "repeatWeekText");
                interfaceC1162304Zu.setValue(new C212794189d(startLiveText, repeatWeekText));
                if (C1408670meU.LIZ.getValue().booleanValue()) {
                    if (this.C) {
                        ArrayList<C182Z> arrayList2 = c182w.LIZIZ;
                        if (arrayList2 != null && !arrayList2.isEmpty() && c182w.LIZ != null && (l = announcementInfo.expireTime) != null && AnnouncementDataSource.Companion.LIZIZ(l)) {
                            announcementInfo.expireTime = Long.valueOf(C303360Bo3.LIZ(new Date()));
                            InterfaceC1162204Zt<C405950Fp8> interfaceC1162204ZtNl1 = nl1();
                            C405950Fp8 value = nl1().getValue();
                            String strLIZIZ = C303360Bo3.LIZIZ(announcementInfo.expireTime);
                            value.getClass();
                            interfaceC1162204ZtNl1.setValue(C405950Fp8.LIZ(0, strLIZIZ));
                        } else {
                            ArrayList<C182Z> arrayList3 = c182w.LIZIZ;
                            if ((arrayList3 == null || arrayList3.isEmpty() || c182w.LIZ == null) && !AnnouncementDataSource.Companion.LIZIZ(announcementInfo.expireTime)) {
                                announcementInfo.expireTime = 0L;
                                nl1().setValue(C405950Fp8.LIZ(8, nl1().getValue().LIZIZ));
                            } else {
                                ArrayList<C182Z> arrayList4 = c182w.LIZIZ;
                                if (arrayList4 != null && !arrayList4.isEmpty() && c182w.LIZ != null && !AnnouncementDataSource.Companion.LIZIZ(announcementInfo.expireTime)) {
                                    InterfaceC1162204Zt<C405950Fp8> interfaceC1162204ZtNl12 = nl1();
                                    C405950Fp8 value2 = nl1().getValue();
                                    String strLIZIZ2 = C303360Bo3.LIZIZ(announcementInfo.expireTime);
                                    value2.getClass();
                                    interfaceC1162204ZtNl12.setValue(C405950Fp8.LIZ(0, strLIZIZ2));
                                }
                            }
                        }
                    } else {
                        List<Integer> list = announcementInfo.scheduledWeekDays;
                        if (list != null && !list.isEmpty()) {
                            Long l2 = announcementInfo.expireTime;
                            if (l2 != null && l2.longValue() != 0) {
                                InterfaceC1162204Zt<C405950Fp8> interfaceC1162204ZtNl13 = nl1();
                                C405950Fp8 value3 = nl1().getValue();
                                String strLIZIZ3 = C303360Bo3.LIZIZ(announcementInfo.expireTime);
                                value3.getClass();
                                interfaceC1162204ZtNl13.setValue(C405950Fp8.LIZ(0, strLIZIZ3));
                            } else {
                                InterfaceC1162204Zt<C405950Fp8> interfaceC1162204ZtNl14 = nl1();
                                nl1().getValue().getClass();
                                interfaceC1162204ZtNl14.setValue(C405950Fp8.LIZ(0, ""));
                            }
                        }
                    }
                }
            }
        }
        vl1(announcementInfo);
    }

    @Override // X.AbstractC212786188v
    public final void el1(C289320BFn action) {
        C09B5<AnnouncementInfo> c09b5;
        AnnouncementInfo value;
        Long l;
        C09B5<AnnouncementInfo> c09b52;
        AnnouncementInfo value2;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String currentUserIdStr;
        C09B5<AnnouncementInfo> c09b53;
        AnnouncementInfo value3;
        Long l2;
        C09B5<AnnouncementInfo> c09b54;
        AnnouncementInfo value4;
        String str;
        C09B5<AnnouncementInfo> c09b55;
        AnnouncementInfo value5;
        C09B5<AnnouncementInfo> c09b56;
        AnnouncementInfo value6;
        Long l3;
        InterfaceC1485280oe3 interfaceC1485280oe3User2;
        String currentUserIdStr2;
        C09B5<AnnouncementInfo> c09b57;
        AnnouncementInfo value7;
        final AnnouncementAnchorGetResponseV2 announcementAnchorGetResponseV2;
        C09B5<AnnouncementInfo> c09b58;
        AnnouncementInfo value8;
        C09B5<AnnouncementInfo> c09b59;
        AnnouncementInfo value9;
        C09B5<AnnouncementInfo> c09b510;
        AnnouncementInfo value10;
        Intrinsics.checkNotNullParameter(action, "action");
        int i = 1;
        if ((action instanceof C212816189z) && ol1().getValue().booleanValue()) {
            return;
        }
        if (action instanceof C18A1) {
            C189C c189c = this.k.LJIJI;
            if (c189c != null) {
                c189c.LIZ(C1461190o1C.LIZ);
            }
            kl1().LIZ(IAnnouncementService.CloseAction.f3default);
            return;
        }
        if (action instanceof C18A5) {
            Context context = this.b;
            if (context != null) {
                C1263404qD c1263404qD = new C1263404qD();
                c1263404qD.LIZIZ = "我知道了";
                c1263404qD.LIZJ = new InterfaceC1818706xa() { // from class: X.189W
                    @Override // X.InterfaceC1818706xa
                    public final void LIZ(CommonAlertDialog commonAlertDialog) {
                        int i2 = this.LIZIZ.i;
                        HashMap map = new HashMap();
                        map.put("panel_type", "red_envelope_info");
                        map.put("show_type", "know");
                        C189F.LIZJ(i2, map);
                        C189F.LJIIJ("livesdk_live_announce_setting_panel_click", map);
                    }
                };
                C1872707Fa c1872707Fa = new C1872707Fa(context);
                c1872707Fa.LIZIZ = "预告宠粉红包";
                c1872707Fa.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f118f8c);
                c1872707Fa.LJFF = CollectionsKt__CollectionsJVMKt.listOf(c1263404qD);
                c1872707Fa.LJIIJ = false;
                c1872707Fa.LJIIJJI = Integer.valueOf(R.drawable.__res_0x7f085fbb);
                c1872707Fa.LIZ();
            }
            int i2 = this.i;
            HashMap map = new HashMap();
            map.put("panel_type", "red_envelope_info");
            map.put("show_type", "know");
            C189F.LIZJ(i2, map);
            C189F.LJIIJ("livesdk_live_announce_setting_panel_show", map);
            return;
        }
        Long l4 = null;
        if (action instanceof C18A4) {
            Context context2 = this.b;
            if (context2 != null) {
                SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(context2);
                sharedPrefHelperLIZIZ.LJIIIZ(Boolean.TRUE, "live.pref.PREF_ANNOUNCEMENT_RED_PACKET_CLICK_LOG");
                sharedPrefHelperLIZIZ.LIZ();
            }
            int i3 = pl1().getValue().LIZLLL;
            AnnouncementDataSource announcementDataSource = this.h;
            if (announcementDataSource != null) {
                announcementAnchorGetResponseV2 = announcementDataSource.g;
            } else {
                announcementAnchorGetResponseV2 = null;
            }
            if (i3 == 0) {
                if (announcementAnchorGetResponseV2 != null && announcementAnchorGetResponseV2.LIZ()) {
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("envelope_order_no", String.valueOf(announcementAnchorGetResponseV2.LJ()));
                    AnnouncementDataSource announcementDataSource2 = this.h;
                    if (announcementDataSource2 != null && (c09b510 = announcementDataSource2.b) != null && (value10 = c09b510.getValue()) != null) {
                        l4 = value10.announcementId;
                    }
                    pairArr[1] = TuplesKt.to("appointment_id", String.valueOf(l4));
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    C189R c189r = AnnounceRedPackageLinkDialog.Companion;
                    C212791189a c212791189a = new C212791189a(this.i, this.b, true, new C189C() { // from class: X.189P
                        @Override // X.C189C
                        public final void LIZ(InterfaceC1461210o1E command) {
                            AnnouncementInfo value11;
                            C09B5<AnnouncementInfo> c09b511;
                            C09B5<AnnouncementInfo> c09b512;
                            AnnouncementInfo value12;
                            List<RedPacket> list;
                            Intrinsics.checkNotNullParameter(command, "command");
                            if (command instanceof C212809189s) {
                                InterfaceC1162204Zt<C189V> interfaceC1162204ZtPl1 = this.LIZ.pl1();
                                String strLJFF = announcementAnchorGetResponseV2.LJFF();
                                Intrinsics.checkNotNullExpressionValue(strLJFF, "getRedPacketPrompt(...)");
                                String strLJ = announcementAnchorGetResponseV2.LJ();
                                if (strLJ == null) {
                                    strLJ = "";
                                }
                                interfaceC1162204ZtPl1.setValue(C212802189l.LIZ(strLJFF, strLJ));
                                AnnouncementDataSource announcementDataSource3 = this.LIZ.h;
                                if (announcementDataSource3 != null && (c09b512 = announcementDataSource3.b) != null && (value12 = c09b512.getValue()) != null && (list = value12.redPackets) != null) {
                                    RedPacket redPacket = new RedPacket();
                                    redPacket.orderNo = announcementAnchorGetResponseV2.LJ();
                                    list.add(redPacket);
                                }
                                AnnounceSettingViewModel announceSettingViewModel = this.LIZ;
                                AnnouncementDataSource announcementDataSource4 = announceSettingViewModel.h;
                                if (announcementDataSource4 != null && (c09b511 = announcementDataSource4.b) != null) {
                                    value11 = c09b511.getValue();
                                } else {
                                    value11 = null;
                                }
                                announceSettingViewModel.vl1(value11);
                            }
                        }
                    }, mapMutableMapOf);
                    c189r.getClass();
                    C189R.LIZ(c212791189a);
                } else if (C274870AjC.LIZJ(this.A.LIZ)) {
                    Pair[] pairArr2 = new Pair[2];
                    pairArr2[0] = TuplesKt.to("envelope_order_no", this.A.LIZ);
                    AnnouncementDataSource announcementDataSource3 = this.h;
                    if (announcementDataSource3 != null && (c09b59 = announcementDataSource3.b) != null && (value9 = c09b59.getValue()) != null) {
                        l4 = value9.announcementId;
                    }
                    pairArr2[1] = TuplesKt.to("appointment_id", String.valueOf(l4));
                    Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(pairArr2);
                    C189R c189r2 = AnnounceRedPackageLinkDialog.Companion;
                    C212791189a c212791189a2 = new C212791189a(this.i, this.b, true, new C189C() { // from class: X.189S
                        @Override // X.C189C
                        public final void LIZ(InterfaceC1461210o1E command) {
                            AnnouncementInfo value11;
                            C09B5<AnnouncementInfo> c09b511;
                            C09B5<AnnouncementInfo> c09b512;
                            AnnouncementInfo value12;
                            List<RedPacket> list;
                            Intrinsics.checkNotNullParameter(command, "command");
                            if (command instanceof C212809189s) {
                                this.LIZ.pl1().setValue(this.LIZ.A);
                                AnnouncementDataSource announcementDataSource4 = this.LIZ.h;
                                if (announcementDataSource4 != null && (c09b512 = announcementDataSource4.b) != null && (value12 = c09b512.getValue()) != null && (list = value12.redPackets) != null) {
                                    RedPacket redPacket = new RedPacket();
                                    redPacket.orderNo = this.LIZ.A.LIZ;
                                    list.add(redPacket);
                                }
                                AnnounceSettingViewModel announceSettingViewModel = this.LIZ;
                                AnnouncementDataSource announcementDataSource5 = announceSettingViewModel.h;
                                if (announcementDataSource5 != null && (c09b511 = announcementDataSource5.b) != null) {
                                    value11 = c09b511.getValue();
                                } else {
                                    value11 = null;
                                }
                                announceSettingViewModel.vl1(value11);
                            }
                        }
                    }, mapMutableMapOf2);
                    c189r2.getClass();
                    C189R.LIZ(c212791189a2);
                } else {
                    IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
                    if (iBaseLiveActionHandler != null) {
                        Context context3 = this.b;
                        String value11 = new SettingKey<String>() { // from class: X.0r2a
                        }.getValue();
                        Intrinsics.checkNotNullExpressionValue(value11, "getValue(...)");
                        iBaseLiveActionHandler.handle(context3, value11);
                    }
                    EventCenter.registerJsEventSubscriber("live.luckyMoneyDidCreateMessage", this.B);
                }
            } else if (i3 == 1) {
                Pair[] pairArr3 = new Pair[2];
                pairArr3[0] = TuplesKt.to("envelope_order_no", pl1().getValue().LIZ);
                AnnouncementDataSource announcementDataSource4 = this.h;
                if (announcementDataSource4 != null && (c09b58 = announcementDataSource4.b) != null && (value8 = c09b58.getValue()) != null) {
                    l4 = value8.announcementId;
                }
                pairArr3[1] = TuplesKt.to("appointment_id", String.valueOf(l4));
                Map mapMutableMapOf3 = MapsKt__MapsKt.mutableMapOf(pairArr3);
                C189R c189r3 = AnnounceRedPackageLinkDialog.Companion;
                C212791189a c212791189a3 = new C212791189a(this.i, this.b, false, new C189C() { // from class: X.189T
                    @Override // X.C189C
                    public final void LIZ(InterfaceC1461210o1E command) {
                        AnnouncementInfo value12;
                        C09B5<AnnouncementInfo> c09b511;
                        C09B5<AnnouncementInfo> c09b512;
                        AnnouncementInfo value13;
                        Intrinsics.checkNotNullParameter(command, "command");
                        if (command instanceof C212810189t) {
                            this.LIZ.pl1().setValue(new C189V("", 0, "发红包提升预告效果", 0));
                            AnnouncementDataSource announcementDataSource5 = this.LIZ.h;
                            if (announcementDataSource5 != null && (c09b512 = announcementDataSource5.b) != null && (value13 = c09b512.getValue()) != null) {
                                value13.redPackets = new ArrayList();
                            }
                            AnnounceSettingViewModel announceSettingViewModel = this.LIZ;
                            AnnouncementDataSource announcementDataSource6 = announceSettingViewModel.h;
                            if (announcementDataSource6 != null && (c09b511 = announcementDataSource6.b) != null) {
                                value12 = c09b511.getValue();
                            } else {
                                value12 = null;
                            }
                            announceSettingViewModel.vl1(value12);
                        }
                    }
                }, mapMutableMapOf3);
                c189r3.getClass();
                C189R.LIZ(c212791189a3);
            } else if (i3 == 2) {
                ToastUtil.centerToast("红包已关联，不可修改");
            } else {
                return;
            }
            int i4 = pl1().getValue().LIZLLL;
            if (i4 != 1 && i4 != 2) {
                i = i4 == -1 ? -1 : 0;
            }
            HashMap map2 = new HashMap();
            map2.put("click_type", "red_envelope");
            map2.put("enter_from_merge", C189H.LIZ(Integer.valueOf(this.i)));
            if (i != -1) {
                map2.put("red_envelope_status", String.valueOf(i));
            }
            C189F.LIZLLL(this.i, map2);
            C189F.LIZ(map2, al1().getValue());
            C189F.LIZIZ(map2, this.C);
            C189F.LJFF(this.i, map2);
            C189F.LJI("livesdk_live_announce_setting_click", map2);
            return;
        }
        if (action instanceof C18A0) {
            AnnouncementDataSource announcementDataSource5 = this.h;
            if (announcementDataSource5 != null && (c09b57 = announcementDataSource5.b) != null && (value7 = c09b57.getValue()) != null) {
                if (AnnouncementDataSource.Companion.LIZ(value7, this.h.c)) {
                    ((InterfaceC1616790s4A) this.r.LIZ(this, M[6])).LIZ(Unit.INSTANCE);
                    return;
                }
                kl1().LIZ(IAnnouncementService.CloseAction.f3default);
                C189C c189c2 = this.k.LJIJI;
                if (c189c2 == null) {
                    return;
                }
                c189c2.LIZ(C1461190o1C.LIZ);
                return;
            }
            return;
        }
        String strValueOf = "0";
        if (action instanceof C212805189o) {
            long j = ((C212805189o) action).LIZ;
            AnnouncementApi announcementApi = (AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class);
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService != null && (interfaceC1485280oe3User2 = iUserService.user()) != null && (currentUserIdStr2 = interfaceC1485280oe3User2.getCurrentUserIdStr()) != null) {
                strValueOf = currentUserIdStr2;
            }
            Observable<C1430760nE7<Object, Extra>> observablePublishAnnouncementOpt = announcementApi.publishAnnouncementOpt(strValueOf, j);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.G = observablePublishAnnouncementOpt.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Function1) AFLambdaS388S0000000_30.get$arr$(75), 90), new AConsumerS130S0100000_43((Function1) AFLambdaS388S0000000_30.get$arr$(76), 90));
            return;
        }
        if (action instanceof C18AA) {
            AnnouncementDataSource announcementDataSource6 = this.h;
            if (announcementDataSource6 != null && (c09b56 = announcementDataSource6.b) != null && (value6 = c09b56.getValue()) != null && (l3 = value6.expireTime) != null) {
                long jLongValue = l3.longValue();
                if (jLongValue == 0) {
                    jLongValue = C303360Bo3.LIZ(new Date());
                }
                Date date = new Date();
                Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
                calendar.setTime(date);
                Integer value12 = new SSettingKey<Integer>() { // from class: X.04V8
                }.getValue();
                Intrinsics.checkNotNull(value12);
                calendar.add(5, value12.intValue());
                long j2 = 1000;
                long timeInMillis = calendar.getTimeInMillis() / j2;
                Date date2 = new Date();
                Calendar calendar2 = Calendar.getInstance(TimeZone.getDefault());
                calendar2.setTime(date2);
                calendar2.add(5, 1);
                long timeInMillis2 = calendar2.getTimeInMillis() / j2;
                if (jLongValue < timeInMillis2) {
                    jLongValue = timeInMillis2;
                }
                C189Q c189q = AnnounceExpireDateSettingDialog.Companion;
                C212803189m c212803189m = new C212803189m(this.b, this.i, timeInMillis2, timeInMillis, jLongValue);
                c189q.getClass();
                C189Q.LIZ(c212803189m);
                return;
            }
            return;
        }
        if (action instanceof C18A8) {
            if (this.C) {
                ((InterfaceC1616790s4A) this.l.LIZ(this, M[0])).LIZ(Boolean.TRUE);
                return;
            }
            InterfaceC1616790s4A<String> interfaceC1616790s4AZk1 = Zk1();
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118fde);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            interfaceC1616790s4AZk1.LIZ(strLJJIII);
            return;
        }
        if (action instanceof C18A6) {
            if (this.C) {
                ((InterfaceC1616790s4A) this.f5662m.LIZ(this, M[1])).LIZ(Boolean.TRUE);
                return;
            }
            InterfaceC1616790s4A<String> interfaceC1616790s4AZk12 = Zk1();
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f118fde);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            interfaceC1616790s4AZk12.LIZ(strLJJIII2);
            return;
        }
        String str2 = "";
        if (action instanceof C212804189n) {
            Editable editable = ((C212804189n) action).LIZ;
            if (editable == null) {
                tl1("");
                return;
            }
            int length = this.D - editable.length();
            if (length <= 10) {
                InterfaceC1162204Zt<C19899712mm> interfaceC1162204ZtMl1 = ml1();
                C19899712mm value13 = ml1().getValue();
                if (length > 0) {
                    strValueOf = String.valueOf(length);
                }
                interfaceC1162204ZtMl1.setValue(C19899712mm.LIZ(value13, strValueOf, 0));
            } else {
                ml1().setValue(C19899712mm.LIZ(ml1().getValue(), "", 8));
            }
            tl1(editable.toString());
            return;
        }
        if (action instanceof C18A7) {
            C1487900oiH.LJIILL("", "");
            Disposable disposable = this.E;
            if (disposable != null && !disposable.isDisposed()) {
                gl1();
                return;
            }
            AnnouncementDataSource announcementDataSource7 = this.h;
            if (announcementDataSource7 != null && (c09b55 = announcementDataSource7.b) != null && (value5 = c09b55.getValue()) != null && value5.reachMaxUpdateLimit) {
                Zk1().LIZ("已达今日修改次数上限");
                return;
            }
            AnnouncementApi announcementApi2 = (AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class);
            AnnouncementDataSource announcementDataSource8 = this.h;
            if (announcementDataSource8 != null && (c09b54 = announcementDataSource8.b) != null && (value4 = c09b54.getValue()) != null && (str = value4.content) != null) {
                str2 = str;
            }
            Observable<C1430760nE7<AnnouncementRandomContent, Extra>> randomRecommendAnnouncementContent = announcementApi2.getRandomRecommendAnnouncementContent(str2);
            C1637570sbg c1637570sbg2 = RxUtil.LIZ;
            this.E = randomRecommendAnnouncementContent.compose(new C945080aal()).doOnSubscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS914S0100000_30(this, 293), 90)).doFinally(new AActionS602S0100000_43(this, 6)).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS914S0100000_30(this, 294), 90), new AConsumerS130S0100000_43((Function1) new ALambdaS914S0100000_30(this, 295), 90));
            return;
        }
        if (action instanceof C18A3) {
            ((InterfaceC1616790s4A) this.n.LIZ(this, M[2])).LIZ(Boolean.TRUE);
            return;
        }
        if (action instanceof C212815189y) {
            new ActionHandler(this) { // from class: X.189K
                @Override // com.bytedance.android.live.broadcast.utils.ActionHandler
                public final String LIZ() {
                    return "save";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this.H, this);
                    Intrinsics.checkNotNullParameter(this, "vm");
                }

                /* JADX WARN: Removed duplicated region for block: B:57:0x017c  */
                @Override // com.bytedance.android.live.broadcast.utils.ActionHandler
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(com.bytedance.android.livesdk.announcement.AnnouncementApi.AppointmentActionResponse r18) {
                    /*
                        Method dump skipped, instructions count: 464
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C189K.LIZIZ(com.bytedance.android.livesdk.announcement.AnnouncementApi$AppointmentActionResponse):void");
                }
            }.LIZJ(al1().getValue(), ((C212815189y) action).LIZ, 0L);
            return;
        }
        if (action instanceof C212814189x) {
            if (ql1().getValue().LIZ) {
                AnnouncementDataSource announcementDataSource9 = this.h;
                if (announcementDataSource9 != null && (c09b53 = announcementDataSource9.b) != null && (value3 = c09b53.getValue()) != null && (l2 = value3.announcementId) != null) {
                    new ActionHandler(this) { // from class: X.189M
                        @Override // com.bytedance.android.live.broadcast.utils.ActionHandler
                        public final String LIZ() {
                            return "save_and_publish";
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(this.I, this);
                            Intrinsics.checkNotNullParameter(this, "vm");
                        }

                        @Override // com.bytedance.android.live.broadcast.utils.ActionHandler
                        public final void LIZIZ(AnnouncementApi.AppointmentActionResponse resp) {
                            C09B5<AnnouncementInfo> c09b511;
                            AnnouncementInfo value14;
                            C182W c182w;
                            Intrinsics.checkNotNullParameter(resp, "resp");
                            AnnounceSettingViewModel announceSettingViewModel = this.LIZIZ;
                            InterfaceC1616790s4A<String> interfaceC1616790s4AZk13 = announceSettingViewModel.Zk1();
                            String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f118fc3);
                            Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
                            interfaceC1616790s4AZk13.LIZ(strLJJIII3);
                            announceSettingViewModel.kl1().LIZ(IAnnouncementService.CloseAction.ANNOUNCE_CHANGED);
                            AnnouncementDataSource announcementDataSource10 = announceSettingViewModel.h;
                            if (announcementDataSource10 != null && (c09b511 = announcementDataSource10.b) != null && (value14 = c09b511.getValue()) != null && (c182w = value14.dateInfo) != null) {
                                Map mapMutableMapOf4 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("button_type", "edit"), TuplesKt.to("verify_result", "success"));
                                C189F.LIZLLL(announceSettingViewModel.i, mapMutableMapOf4);
                                C189F.LJ(mapMutableMapOf4, c182w);
                                C189F.LIZIZ(mapMutableMapOf4, announceSettingViewModel.C);
                                C189F.LIZJ(announceSettingViewModel.i, mapMutableMapOf4);
                                C189F.LJI("livesdk_live_announce_setting_submit_click", mapMutableMapOf4);
                            }
                        }
                    }.LIZJ(al1().getValue(), ((C212814189x) action).LIZ, l2.longValue());
                    return;
                }
                return;
            }
            InterfaceC1616790s4A<String> interfaceC1616790s4AZk13 = Zk1();
            String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f118fe3);
            Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
            interfaceC1616790s4AZk13.LIZ(strLJJIII3);
            return;
        }
        if (action instanceof C18A9) {
            ((InterfaceC1616790s4A) this.o.LIZ(this, M[3])).LIZ(Boolean.TRUE);
            return;
        }
        if (!(action instanceof C212813189w) || !((C212813189w) action).LIZ) {
            return;
        }
        AnnouncementDataSource announcementDataSource10 = this.h;
        if (announcementDataSource10 != null && (c09b5 = announcementDataSource10.b) != null && (value = c09b5.getValue()) != null && (l = value.announcementId) != null && l.longValue() != 0) {
            Disposable disposable2 = this.F;
            if (disposable2 != null && !disposable2.isDisposed()) {
                gl1();
                return;
            }
            AnnouncementDataSource announcementDataSource11 = this.h;
            if (announcementDataSource11 != null && (c09b52 = announcementDataSource11.b) != null && (value2 = c09b52.getValue()) != null && Intrinsics.areEqual(value2.isHighlightOn, Boolean.TRUE)) {
                long jLongValue2 = l.longValue();
                AnnouncementApi announcementApi3 = (AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class);
                IUserService iUserService2 = (IUserService) ServiceManager.getService(IUserService.class);
                if (iUserService2 != null && (interfaceC1485280oe3User = iUserService2.user()) != null && (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) != null) {
                    strValueOf = currentUserIdStr;
                }
                Observable<C1430760nE7<Object, Extra>> observableUnPublishAnnouncementOpt = announcementApi3.unPublishAnnouncementOpt(strValueOf, jLongValue2);
                C1637570sbg c1637570sbg3 = RxUtil.LIZ;
                this.F = observableUnPublishAnnouncementOpt.compose(new C945080aal()).doOnSubscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS914S0100000_30(this, 296), 90)).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS56S0100100_30(this, jLongValue2, 10), 90), new AConsumerS130S0100000_43((Function1) new ALambdaS914S0100000_30(this, 297), 90));
                return;
            }
            jl1(l.longValue());
            return;
        }
        InterfaceC1616790s4A<String> interfaceC1616790s4AZk14 = Zk1();
        String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f118fd9);
        Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
        interfaceC1616790s4AZk14.LIZ(strLJJIII4);
        ALogger.e(N, "delete failed! error !");
    }

    public final void sl1(AnnouncementInfo announcementInfo, boolean z) {
        if (announcementInfo == null) {
            return;
        }
        if (z) {
            C1488400oj5 value = ll1().getValue();
            String content = announcementInfo.content;
            Intrinsics.checkNotNullExpressionValue(content, "content");
            value.getClass();
            value.LIZ = content;
        }
        if (announcementInfo.reachMaxUpdateLimit) {
            ml1().getValue().LIZ = 8;
            ml1().getValue().LIZJ = 8;
        }
    }

    public final void rl1(boolean z, Long l, int i) {
        AnnouncePage announcePage;
        if (this.h == null) {
            return;
        }
        this.C = z;
        this.i = i;
        if (z) {
            ql1().setValue(new C20299914Ok(false, 0, 8));
        } else {
            ql1().setValue(new C20299914Ok(false, 8, 0));
        }
        AnnouncementDataSource announcementDataSource = this.h;
        if (announcementDataSource != null) {
            if (this.C) {
                announcePage = AnnouncePage.CREATE;
            } else {
                announcePage = AnnouncePage.UPDATE;
            }
            announcementDataSource.Zk1(announcePage, new ALambdaS516S0200000_43(this, l, 10), AFLambdaS402S0000000_43.get$arr$(15), new ALambdaS914S0100000_30(this, 292), new ALambdaS861S0100000_30(this, ReportExperiment.MASK_REPORT), l);
        }
        Context context = this.b;
        if (context != null) {
            new CalendarManager(context);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v63, types: [X.189O] */
    public AnnounceSettingViewModel(Context context, AnnounceSettingDialog lifeOwner, OpenAnnounceSettingConfig config) {
        super(context, lifeOwner);
        Intrinsics.checkNotNullParameter(lifeOwner, "lifeOwner");
        Intrinsics.checkNotNullParameter(config, "config");
        this.k = config;
        this.l = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.f5662m = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.n = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.o = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.p = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.q = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.r = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.s = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.f5663t = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));
        this.u = C1606420rnR.LIZ(this, new C1488400oj5(0), AFLambdaS390S0000000_32.get$arr$(332));
        this.v = C1606420rnR.LIZ(this, new C19899712mm(0), AFLambdaS390S0000000_32.get$arr$(332));
        this.w = C1606420rnR.LIZ(this, new C212794189d(0), AFLambdaS390S0000000_32.get$arr$(332));
        this.x = C1606420rnR.LIZ(this, new C405950Fp8(0), AFLambdaS390S0000000_32.get$arr$(332));
        this.y = C1606420rnR.LIZ(this, new C20299914Ok(0), AFLambdaS390S0000000_32.get$arr$(332));
        this.z = C1606420rnR.LIZ(this, new C189V(0), AFLambdaS390S0000000_32.get$arr$(332));
        this.A = new C189V("", 8, "", -1);
        this.B = new JsEventSubscriber() { // from class: X.189O
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String str;
                String str2;
                C09B5<AnnouncementInfo> c09b5;
                C09B5<AnnouncementInfo> c09b52;
                AnnouncementInfo value;
                List<RedPacket> list;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    AnnounceSettingViewModel announceSettingViewModel = this.a;
                    Object obj = params.toMap().get("orderNo");
                    AnnouncementInfo value2 = null;
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    ToastUtil.centerToast("红包已关联，开播后自动发送");
                    Object obj2 = params.toMap().get("prompt");
                    if (obj2 instanceof String) {
                        str2 = (String) obj2;
                    } else {
                        str2 = null;
                    }
                    String str3 = "";
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (str != null) {
                        str3 = str;
                    }
                    C189V c189vLIZ = C212802189l.LIZ(str2, str3);
                    announceSettingViewModel.pl1().setValue(c189vLIZ);
                    Intrinsics.checkNotNullParameter(c189vLIZ, "<set-?>");
                    announceSettingViewModel.A = c189vLIZ;
                    AnnouncementDataSource announcementDataSource = announceSettingViewModel.h;
                    if (announcementDataSource != null && (c09b52 = announcementDataSource.b) != null && (value = c09b52.getValue()) != null && (list = value.redPackets) != null) {
                        RedPacket redPacket = new RedPacket();
                        redPacket.orderNo = str;
                        list.add(redPacket);
                    }
                    AnnouncementDataSource announcementDataSource2 = announceSettingViewModel.h;
                    if (announcementDataSource2 != null && (c09b5 = announcementDataSource2.b) != null) {
                        value2 = c09b5.getValue();
                    }
                    announceSettingViewModel.vl1(value2);
                }
                EventCenter.unregisterJsEventSubscriber("live.luckyMoneyDidCreateMessage", this);
            }
        };
        this.C = true;
        this.D = 40;
        this.H = 1;
        this.I = 2;
        this.f5661J = 3;
        this.K = 4003109;
    }
}
