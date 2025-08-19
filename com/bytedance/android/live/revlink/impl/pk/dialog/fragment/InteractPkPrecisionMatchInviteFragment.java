package com.bytedance.android.live.revlink.impl.pk.dialog.fragment;

import X.AbstractC210088173b;
import X.AnonymousClass1711;
import X.C05FN;
import X.C0XNL;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C15979067i;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C1639270seQ;
import X.C173Z;
import X.C20877716g8;
import X.C20901916k2;
import X.C20903516kI;
import X.C20936016pX;
import X.C210166176b;
import X.C210175176k;
import X.C21198317qk;
import X.C2481609hD;
import X.InterfaceC15980067j;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641580si9;
import X.InterfaceC20867216eR;
import X.InterfaceC20915016m9;
import X.InterfaceC20983416xB;
import X.InterfaceC918970Zue;
import X.ViewOnClickListenerC1274604s1;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS473S0100000_41;
import Y.AObjectS332S0100000_43;
import Y.AObjectS3S0000100_41;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.pk.service.ToolBarPic;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkPrecisionMatchDataContext;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.link.model.IBattlePrecisionMatch;
import com.bytedance.android.livesdk.link.model.IBattlePrecisionMatcher;
import com.bytedance.android.livesdk.link.model.ILinkMicBattlePrecisionMatchMessage;
import com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattlePrecisionMatchMessageBridge;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class InteractPkPrecisionMatchInviteFragment extends AbstractC210088173b implements View.OnClickListener {
    public static final /* synthetic */ int v = 0;
    public C173Z g;
    public String j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public IRoom f6102m;
    public IBattlePrecisionMatch n;
    public IBattlePrecisionMatcher o;
    public IBattlePrecisionMatcher p;
    public final InterfaceC1641580si9 q;
    public final CompositeDisposable r;
    public PkPrecisionMatchDataContext s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f6103t;
    public String u;
    public Map<Integer, View> f = new LinkedHashMap();
    public final ArrayList<IBattlePrecisionMatcher> h = new ArrayList<>();

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/pk/dialog/fragment/InteractPkPrecisionMatchInviteFragment";
    }

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "InteractPkPrecisionMatchInviteFragment";
    }

    @Override // X.AnonymousClass1754
    public final String getTitle() {
        return "";
    }

    @Override // X.AnonymousClass1754
    public final ViewGroup BV() {
        return this.f6103t;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.r.clear();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f.clear();
    }

    @Override // X.AnonymousClass1754
    public final float wV() {
        IBattlePrecisionMatcher iBattlePrecisionMatcher = this.o;
        if (iBattlePrecisionMatcher != null && iBattlePrecisionMatcher.getStatus() == IBattlePrecisionMatcher.Status.StatusReady.ordinal()) {
            return 120.0f;
        }
        return 216.0f;
    }

    public InteractPkPrecisionMatchInviteFragment() {
        InterfaceC15980067j.LJJLIL.getClass();
        this.q = (InterfaceC1641580si9) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641580si9.class);
        this.r = new CompositeDisposable();
        this.u = "";
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.pk.dialog.fragment.InteractPkPrecisionMatchInviteFragment$onViewCreated$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, InteractPkPrecisionMatchInviteFragment.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX p0) {
            List<IBattlePrecisionMatcher> listEmptyList;
            String strLIZ;
            IBaseUser owner;
            List<IBattlePrecisionMatcher> list;
            Intrinsics.checkNotNullParameter(p0, "p0");
            InteractPkPrecisionMatchInviteFragment interactPkPrecisionMatchInviteFragment = (InteractPkPrecisionMatchInviteFragment) this.receiver;
            interactPkPrecisionMatchInviteFragment.getClass();
            if (p0 instanceof ILinkMicBattlePrecisionMatchMessageBridge) {
                ILinkMicBattlePrecisionMatchMessage iLinkMicBattlePrecisionMatchMessage = (ILinkMicBattlePrecisionMatchMessage) ((FlexModel) p0).castTo(ILinkMicBattlePrecisionMatchMessage.class);
                interactPkPrecisionMatchInviteFragment.h.clear();
                ArrayList<IBattlePrecisionMatcher> arrayList = interactPkPrecisionMatchInviteFragment.h;
                IBattlePrecisionMatch precisionMatch = iLinkMicBattlePrecisionMatchMessage.getPrecisionMatch();
                if (precisionMatch == null || (listEmptyList = precisionMatch.getMatcherList()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList.addAll(listEmptyList);
                if (interactPkPrecisionMatchInviteFragment.s != null) {
                    IBattlePrecisionMatch precisionMatch2 = iLinkMicBattlePrecisionMatchMessage.getPrecisionMatch();
                    if (precisionMatch2 == null || (list = precisionMatch2.getMatcherList()) == null) {
                        list = CollectionsKt__CollectionsKt.emptyList();
                    }
                    Intrinsics.checkNotNullParameter(list, "list");
                }
                if (interactPkPrecisionMatchInviteFragment.f6102m != null) {
                    Iterator<IBattlePrecisionMatcher> it = interactPkPrecisionMatchInviteFragment.h.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        IBattlePrecisionMatcher next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        IBattlePrecisionMatcher iBattlePrecisionMatcher = next;
                        String userId = iBattlePrecisionMatcher.getUserId();
                        IRoom iRoom = interactPkPrecisionMatchInviteFragment.f6102m;
                        if (iRoom != null && (owner = iRoom.getOwner()) != null) {
                            strLIZ = C1639270seQ.LIZ(owner);
                        } else {
                            strLIZ = null;
                        }
                        if (Intrinsics.areEqual(userId, strLIZ)) {
                            interactPkPrecisionMatchInviteFragment.o = iBattlePrecisionMatcher;
                        } else {
                            interactPkPrecisionMatchInviteFragment.p = iBattlePrecisionMatcher;
                            PkPrecisionMatchDataContext pkPrecisionMatchDataContext = interactPkPrecisionMatchInviteFragment.s;
                            if (pkPrecisionMatchDataContext != null) {
                                pkPrecisionMatchDataContext.q = iBattlePrecisionMatcher;
                            }
                        }
                    }
                }
                interactPkPrecisionMatchInviteFragment.n = iLinkMicBattlePrecisionMatchMessage.getPrecisionMatch();
                IBattlePrecisionMatcher iBattlePrecisionMatcher2 = interactPkPrecisionMatchInviteFragment.p;
                if (iBattlePrecisionMatcher2 != null) {
                    interactPkPrecisionMatchInviteFragment.IV(iBattlePrecisionMatcher2.getStatus());
                }
            }
        }
    }

    @Override // X.AbstractC210088173b
    public final void EV(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        PkPrecisionMatchDataContext pkPrecisionMatchDataContext = this.s;
        if (pkPrecisionMatchDataContext != null) {
            pkPrecisionMatchDataContext.Gb0();
        }
        AnonymousClass1711.LIZIZ.LIZ().LIZ();
        this.c.dismiss();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            HV(this, view);
        } else {
            OperateMonitor.onClick(view, InteractPkPrecisionMatchInviteFragment.class.getName());
            HV(this, view);
        }
    }

    @Override // X.AbstractC210088173b
    public final void GV(long j) {
        PkPrecisionMatchDataContext pkPrecisionMatchDataContext = this.s;
        if (pkPrecisionMatchDataContext != null) {
            pkPrecisionMatchDataContext.r = j;
        }
        if (!this.mStatusViewValid) {
            return;
        }
        ((TextView) _$_findCachedViewById(R.id.w___res_0x7f0a984e)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119c47, Long.valueOf(j)));
        if (j == 0) {
            logClick("overtime");
            this.c.dismiss();
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.f.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.f.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC210088173b
    public final void FV(int i) {
        if (i != 1) {
            if (i == 2) {
                InterfaceC20915016m9 interfaceC20915016m9LJJJIL = C20901916k2.LJJJIL();
                if (interfaceC20915016m9LJJJIL != null && interfaceC20915016m9LJJJIL.oV0()) {
                    C21198317qk.LIZ(R.string.__res_0x7f119c45, 0);
                }
                PkPrecisionMatchDataContext pkPrecisionMatchDataContext = this.s;
                if (pkPrecisionMatchDataContext != null) {
                    pkPrecisionMatchDataContext.p = false;
                    pkPrecisionMatchDataContext.Gb0();
                }
                AnonymousClass1711.LIZIZ.LIZ().LIZ();
            }
        } else {
            PkPrecisionMatchDataContext pkPrecisionMatchDataContext2 = this.s;
            if (pkPrecisionMatchDataContext2 != null) {
                pkPrecisionMatchDataContext2.p = true;
                long j = pkPrecisionMatchDataContext2.f6130t;
                if (j <= 0) {
                    j = 15;
                }
                pkPrecisionMatchDataContext2.cl1(j);
            }
        }
        this.c.dismiss();
    }

    public final void IV(int i) {
        if (i == IBattlePrecisionMatcher.Status.StatusRejected.ordinal()) {
            this.c.dismiss();
            return;
        }
        IBattlePrecisionMatcher.Status status = IBattlePrecisionMatcher.Status.StatusReady;
        if (i == status.ordinal()) {
            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) _$_findCachedViewById(R.id.snc);
            if (simpleDraweeView != null) {
                C05FN.LIZ(simpleDraweeView, "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_precision_match_waiting_wave_fast.webp");
            }
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.xh6);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setBackgroundResource(R.drawable.__res_0x7f086435);
            }
            TextView textView = (TextView) _$_findCachedViewById(R.id.xh6);
            if (textView != null) {
                textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062169));
            }
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.xh6);
            if (textView2 != null) {
                textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119c48));
            }
            IBattlePrecisionMatcher iBattlePrecisionMatcher = this.o;
            if (iBattlePrecisionMatcher == null || iBattlePrecisionMatcher.getStatus() != status.ordinal()) {
                return;
            }
            this.c.dismiss();
            return;
        }
        SimpleDraweeView simpleDraweeView2 = (SimpleDraweeView) _$_findCachedViewById(R.id.snc);
        if (simpleDraweeView2 != null) {
            C05FN.LIZ(simpleDraweeView2, "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/pk_precision_match_waiting_wave_slow.webp");
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.xh6);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setBackgroundResource(R.drawable.__res_0x7f086436);
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R.id.xh6);
        if (textView3 != null) {
            textView3.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06216a));
        }
        TextView textView4 = (TextView) _$_findCachedViewById(R.id.xh6);
        if (textView4 == null) {
            return;
        }
        textView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119c49));
    }

    public final void logClick(String str) {
        Map<String, String> map;
        String activityId;
        HashMap map2 = new HashMap();
        map2.put("connection_type", "random_pk");
        map2.put("invite_mode", "activity_pk");
        C20903516kI.LIZ(map2);
        IBattlePrecisionMatch iBattlePrecisionMatch = this.n;
        if (iBattlePrecisionMatch != null && (activityId = iBattlePrecisionMatch.getActivityId()) != null && activityId.length() > 0) {
            map2.put("pk_activity_type", activityId);
            map2.put("invitee_list", "flex_activity");
        }
        map2.put("room_status", "live");
        map2.put("source", "");
        map2.put("selection", str);
        C20877716g8 c20877716g8 = C210166176b.s;
        int iOrdinal = IRivalRankRecommendResponse.LoadType.OnlyCommonPanel.ordinal();
        String str2 = this.u;
        c20877716g8.getClass();
        C210175176k c210175176kLIZ = C20877716g8.LIZ(iOrdinal, str2);
        if (c210175176kLIZ != null && (map = c210175176kLIZ.LJFF) != null) {
            map2.putAll(map);
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map2);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_flexible_match_panel_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void HV(InteractPkPrecisionMatchInviteFragment interactPkPrecisionMatchInviteFragment, View view) {
        String simpleName;
        String activityId;
        String activityId2;
        if (view != null) {
            String str = "";
            int source = 0;
            if (Intrinsics.areEqual(view, interactPkPrecisionMatchInviteFragment._$_findCachedViewById(R.id.w___res_0x7f0a984e))) {
                interactPkPrecisionMatchInviteFragment.logClick("cancel");
                C173Z c173z = interactPkPrecisionMatchInviteFragment.g;
                if (c173z != null) {
                    long j = interactPkPrecisionMatchInviteFragment.l;
                    IBattlePrecisionMatch iBattlePrecisionMatch = interactPkPrecisionMatchInviteFragment.n;
                    if (iBattlePrecisionMatch != null) {
                        source = iBattlePrecisionMatch.getSource();
                    }
                    IBattlePrecisionMatch iBattlePrecisionMatch2 = interactPkPrecisionMatchInviteFragment.n;
                    if (iBattlePrecisionMatch2 != null && (activityId2 = iBattlePrecisionMatch2.getActivityId()) != null) {
                        str = activityId2;
                    }
                    c173z.LJ(2, j, source, 0L, str);
                }
            } else if (Intrinsics.areEqual(view, interactPkPrecisionMatchInviteFragment._$_findCachedViewById(R.id._1li_res_0x7f0ab38f))) {
                interactPkPrecisionMatchInviteFragment.logClick("accept");
                C173Z c173z2 = interactPkPrecisionMatchInviteFragment.g;
                if (c173z2 != null) {
                    long j2 = interactPkPrecisionMatchInviteFragment.l;
                    IBattlePrecisionMatch iBattlePrecisionMatch3 = interactPkPrecisionMatchInviteFragment.n;
                    if (iBattlePrecisionMatch3 != null) {
                        source = iBattlePrecisionMatch3.getSource();
                    }
                    IBattlePrecisionMatch iBattlePrecisionMatch4 = interactPkPrecisionMatchInviteFragment.n;
                    if (iBattlePrecisionMatch4 != null && (activityId = iBattlePrecisionMatch4.getActivityId()) != null) {
                        str = activityId;
                    }
                    c173z2.LJ(1, j2, source, 0L, str);
                }
                InterfaceC20983416xB interfaceC20983416xBLJJL = C20901916k2.LJJL();
                if (interfaceC20983416xBLJJL != null) {
                    interfaceC20983416xBLJJL.B3(ToolBarPic.PK_CLOSE_BROADCAST_OLD);
                }
            }
        } else {
            interactPkPrecisionMatchInviteFragment.getClass();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(interactPkPrecisionMatchInviteFragment.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.di.fra.InteractPkPrecisionMatchInviteFragment", "com_bytedance_android_live_revlink_impl_pk_dialog_fragment_InteractPkPrecisionMatchInviteFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        IImageModel avatarThumb;
        Map<String, String> map;
        String userId;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        IImageModel avatarThumb2;
        String nickName;
        IBaseUser owner;
        IBaseUser owner2;
        IImageModel avatarThumb3;
        String nickName2;
        IBaseUser owner3;
        IBaseUser owner4;
        IBaseUser owner5;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        InterfaceC1641580si9 interfaceC1641580si9 = this.q;
        if (interfaceC1641580si9 != null) {
            C2481609hD.LIZIZ.getClass();
            Observable observableI91 = interfaceC1641580si9.i91(C2481609hD.LJIIIIZZ, false, null);
            if (observableI91 != null && (disposableSubscribe = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass1(this), 403))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.r);
            }
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.xq__res_0x7f0a9b2d);
        IRoom iRoom = this.f6102m;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (iRoom != null && (owner5 = iRoom.getOwner()) != null) {
            avatarThumb = owner5.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        ImageUtil.LJIIL(imageView, avatarThumb);
        IBattlePrecisionMatcher iBattlePrecisionMatcher = this.p;
        boolean z = true;
        if (iBattlePrecisionMatcher != null) {
            ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.sne);
            IRoom room = iBattlePrecisionMatcher.getRoom();
            if (room != null && (owner4 = room.getOwner()) != null) {
                avatarThumb3 = owner4.getAvatarThumb();
            } else {
                avatarThumb3 = null;
            }
            ImageUtil.LJIIL(imageView2, avatarThumb3);
            TextView textView = (TextView) _$_findCachedViewById(R.id._2tt_res_0x7f0abb2a);
            IRoom room2 = iBattlePrecisionMatcher.getRoom();
            if (room2 != null && (owner3 = room2.getOwner()) != null) {
                nickName2 = owner3.getNickName();
            } else {
                nickName2 = null;
            }
            textView.setText(nickName2);
            String descText = iBattlePrecisionMatcher.getDescText();
            if (descText != null && descText.length() > 0) {
                ((TextView) _$_findCachedViewById(R.id.snd)).setText(descText);
            }
            IV(iBattlePrecisionMatcher.getStatus());
        }
        IBattlePrecisionMatcher iBattlePrecisionMatcher2 = this.o;
        if (iBattlePrecisionMatcher2 != null) {
            ImageView imageView3 = (ImageView) _$_findCachedViewById(R.id.xq__res_0x7f0a9b2d);
            IRoom room3 = iBattlePrecisionMatcher2.getRoom();
            if (room3 != null && (owner2 = room3.getOwner()) != null) {
                avatarThumb2 = owner2.getAvatarThumb();
            } else {
                avatarThumb2 = null;
            }
            LiveImageUtils.LJIJJLI(imageView3, avatarThumb2, R.drawable.__res_0x7f086941);
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.xrd);
            IRoom room4 = iBattlePrecisionMatcher2.getRoom();
            if (room4 != null && (owner = room4.getOwner()) != null) {
                nickName = owner.getNickName();
            } else {
                nickName = null;
            }
            textView2.setText(nickName);
            String descText2 = iBattlePrecisionMatcher2.getDescText();
            if (descText2 != null && descText2.length() > 0) {
                ((TextView) _$_findCachedViewById(R.id.xq2)).setText(descText2);
            }
        }
        C173Z c173z = this.g;
        if (c173z != null) {
            long j = this.k;
            c173z.LIZLLL = ((InterfaceC918970Zue) C1631590sS2.LIZIZ(0L, 1L, TimeUnit.SECONDS).take(1 + j).map(new AFunctionS473S0100000_41((Object) new AObjectS3S0000100_41(j, 0), 5)).observeOn(AndroidSchedulers.mainThread()).as(c173z.LIZJ.uV())).LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c173z, 214), 441), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c173z, 216), 443));
        }
        IBattlePrecisionMatcher iBattlePrecisionMatcher3 = this.o;
        if (iBattlePrecisionMatcher3 == null || iBattlePrecisionMatcher3.getStatus() != IBattlePrecisionMatcher.Status.StatusReady.ordinal()) {
            z = false;
        }
        if (z) {
            _$_findCachedViewById(R.id.pea).setVisibility(8);
        } else {
            _$_findCachedViewById(R.id.pea).setVisibility(0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.w___res_0x7f0a984e), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._1li_res_0x7f0ab38f), this);
        ViewGroup viewGroup = this.f6103t;
        if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ila)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ViewOnClickListenerC1274604s1(new AObjectS332S0100000_43(this, 198), 500L));
        }
        if (!TextUtils.isEmpty(this.j)) {
            ViewGroup viewGroup2 = this.f6103t;
            if (viewGroup2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.qk1);
            }
            TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            if (textView3 != null) {
                textView3.setText(this.j);
            }
        }
        HashMap map2 = new HashMap();
        map2.put("invite_mode", "activity_pk");
        map2.put("pk_activity_type", this.u);
        map2.put("flex_activity_id", this.u);
        map2.put("activity_id", this.u);
        map2.put("room_status", "live");
        map2.put("invitee_list", "flex_activity");
        map2.put("connection_type", "random_pk");
        String str = "";
        map2.put("source", "");
        IBattlePrecisionMatcher iBattlePrecisionMatcher4 = this.p;
        if (iBattlePrecisionMatcher4 != null && (userId = iBattlePrecisionMatcher4.getUserId()) != null) {
            str = userId;
        }
        map2.put("invitee_id", str);
        C20877716g8 c20877716g8 = C210166176b.s;
        int iOrdinal = IRivalRankRecommendResponse.LoadType.OnlyCommonPanel.ordinal();
        String str2 = this.u;
        c20877716g8.getClass();
        C210175176k c210175176kLIZ = C20877716g8.LIZ(iOrdinal, str2);
        if (c210175176kLIZ != null && (map = c210175176kLIZ.LJFF) != null) {
            map2.putAll(map);
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map2);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_flexible_match_panel_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d42bc, viewGroup, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } else {
            viewGroup2 = null;
        }
        this.f6103t = viewGroup2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bc4, viewGroup, false);
        this.c.setOutsideCancelable(false);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
    }
}
