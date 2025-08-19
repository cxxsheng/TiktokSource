package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import Y.AObjectS521S0100000_43;
import Y.AObjectS65S1100000_43;
import Y.ARunnableS379S0100000_43;
import Y.ASListenerS31S0100000_43;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.MediatorLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.revlink.impl.pk.dialog.vm.RevLinkAnchorSubViewModel;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerView;
import com.bytedance.android.live.revlink.impl.pk.utils.FixedForAppBarLayoutManager;
import com.bytedance.android.live.revlink.impl.ui.LiveLoadingLayout;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.link.model.IBaseUserInfo;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.IContent;
import com.bytedance.android.livesdk.link.model.IContentArea;
import com.bytedance.android.livesdk.link.model.IPKRecord;
import com.bytedance.android.livesdk.link.model.IRivalExtraInfo;
import com.bytedance.android.livesdk.link.model.IUser;
import com.bytedance.android.livesdk.link.model.IUserListArea;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.176S, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C176S extends AbstractC210193177c implements InterfaceC210188176x, InterfaceC914730Zno {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f4381t = 0;
    public final InterfaceC210188176x c;
    public Map<Integer, View> d;
    public String e;
    public int f;
    public String g;
    public Integer h;
    public boolean j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public C849740XEz f4382m;
    public AnonymousClass1792 n;
    public DataCenter o;
    public AnonymousClass1789 p;
    public ARunnableS379S0100000_43 q;
    public final Lazy r;
    public boolean s;

    @Override // X.AbstractC210193177c, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/pk/dialog/fragment/RevLinkSubListFragment";
    }

    @Override // X.AbstractC210193177c, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "RevLinkSubListFragment";
    }

    @Override // X.InterfaceC210188176x
    public final boolean isRequesting(IRoom iRoom) {
        return this.c.isRequesting(iRoom);
    }

    @Override // X.InterfaceC210188176x
    public final void onCancel(IRoom iRoom) {
        this.c.onCancel(iRoom);
    }

    @Override // X.InterfaceC210188176x
    public final void onInvite(IRoom iRoom, int i, IRivalExtraInfo iRivalExtraInfo, int i2, IBattleRival iBattleRival, List<IBattleRivalTag> list, int i3, int i4, String str, HashMap<String, String> map, Boolean bool) {
        this.c.onInvite(iRoom, i, iRivalExtraInfo, i2, iBattleRival, list, i3, i4, str, map, bool);
    }

    @Override // X.AbstractC210193177c
    public final String uV() {
        return this.g;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.j = false;
        vV(false);
        ((LinkedHashMap) this.d).clear();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (!this.j) {
            this.j = true;
            RevLinkAnchorSubViewModel revLinkAnchorSubViewModel = (RevLinkAnchorSubViewModel) this.k.getValue();
            if (revLinkAnchorSubViewModel == null) {
                return;
            }
            revLinkAnchorSubViewModel.initData();
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(z);
        }
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        if (recyclerView2 != null) {
            recyclerView2.requestLayout();
        }
    }

    public C176S(C176O inviteListener) {
        Intrinsics.checkNotNullParameter(inviteListener, "inviteListener");
        this.c = inviteListener;
        this.d = new LinkedHashMap();
        this.e = "0";
        this.g = "";
        this.k = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 112));
        this.l = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(176));
        this.r = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01wp
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "RevLinkSubListFragment_mainHandler_delegate$lambda$3");
                return transmitHandler;
            }
        });
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.d.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.d.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void vV(boolean z) {
        if (this.q != null) {
            Handler handler = (Handler) this.r.getValue();
            ARunnableS379S0100000_43 aRunnableS379S0100000_43 = this.q;
            Intrinsics.checkNotNull(aRunnableS379S0100000_43);
            QmiHandler.removeCallbacks2(handler, aRunnableS379S0100000_43);
        }
        if (z) {
            ARunnableS379S0100000_43 aRunnableS379S0100000_432 = new ARunnableS379S0100000_43(this, 18);
            ((Handler) this.r.getValue()).postDelayed(aRunnableS379S0100000_432, 500L);
            this.q = aRunnableS379S0100000_432;
        } else {
            LiveLoadingLayout liveLoadingLayout = (LiveLoadingLayout) _$_findCachedViewById(R.id.tfh);
            if (liveLoadingLayout == null) {
                return;
            }
            liveLoadingLayout.setVisibility(8);
        }
    }

    @Override // X.InterfaceC914730Zno
    public final void Nk(int i, String activityId) {
        Observable observableLJJI;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        AnonymousClass1789 anonymousClass1789 = this.p;
        if (anonymousClass1789 != null && anonymousClass1789.DC()) {
            C21198317qk.LIZ(R.string.__res_0x7f11aa9d, 0);
            C20924616nh c20924616nhLJIILLIIL = C20901916k2.LJIILLIIL();
            if (c20924616nhLJIILLIIL != null) {
                c20924616nhLJIILLIIL.LJIIIZ("sub_tab_select");
                return;
            }
            return;
        }
        RevLinkAnchorSubViewModel revLinkAnchorSubViewModel = (RevLinkAnchorSubViewModel) this.k.getValue();
        if (revLinkAnchorSubViewModel != null && (observableLJJI = C20954316sU.LIZ(InterfaceC20981816wv.LIZ).LJJI(i, activityId)) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable observableCompose = observableLJJI.compose(new C945080aal());
            if (observableCompose != null && (disposableSubscribe = observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS65S1100000_43(revLinkAnchorSubViewModel, activityId, 11), 515), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(revLinkAnchorSubViewModel, 262), 516))) != null) {
                DisposableKt.bind(disposableSubscribe, revLinkAnchorSubViewModel.c);
            }
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RevLinkAnchorSubViewModel revLinkAnchorSubViewModel = (RevLinkAnchorSubViewModel) this.k.getValue();
        if (revLinkAnchorSubViewModel == null) {
            return;
        }
        int i = this.f;
        String activityId = this.e;
        boolean z = this.s;
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        revLinkAnchorSubViewModel.f6107m = i;
        revLinkAnchorSubViewModel.n = activityId;
        revLinkAnchorSubViewModel.l = C20951316s0.LIZ(i, activityId);
        revLinkAnchorSubViewModel.o = z;
        revLinkAnchorSubViewModel.i.observe(getViewLifecycleOwner(), new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 80));
        if (revLinkAnchorSubViewModel.l) {
            _$_findCachedViewById(R.id.recycler_view).setVisibility(8);
            final C177A c177a = (C177A) this.l.getValue();
            Integer num = this.h;
            DataCenter dataCenter = this.o;
            final AnonymousClass1789 anonymousClass1789 = this.p;
            c177a.getClass();
            c177a.LJ = num;
            c177a.LIZJ = view;
            c177a.getClass();
            ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view)).setLayoutManager(new FixedForAppBarLayoutManager(view.getContext()));
            C849740XEz c849740XEz = new C849740XEz();
            c849740XEz.LLLLJI(C946430acw.class, new C0XF0<C946430acw, C946420acv>(this) { // from class: X.0acu
                public final InterfaceC914730Zno b;

                {
                    this.b = this;
                }

                @Override // X.C0XF0
                public final void LJI(RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    holder.getClass();
                }

                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Context context = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C914710Znm c914710Znm = new C914710Znm(context);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c914710Znm, new RecyclerView.LayoutParams(-1, -2));
                    return new C946420acv(c914710Znm, this.b);
                }

                /* JADX WARN: Removed duplicated region for block: B:51:0x00d3  */
                /* JADX WARN: Removed duplicated region for block: B:64:0x00fd  */
                /* JADX WARN: Removed duplicated region for block: B:73:0x014c  */
                /* JADX WARN: Type inference failed for: r2v1, types: [X.0acx] */
                @Override // X.C0XF0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(androidx.recyclerview.widget.RecyclerView.ViewHolder r18, X.C946430acw r19) {
                    /*
                        Method dump skipped, instructions count: 592
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C946410acu.LIZIZ(androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Object):void");
                }
            });
            c849740XEz.LLLLJI(C793110Ux8.class, new C0XF0<C793110Ux8, C793100Ux7>() { // from class: X.0Ux6
                @Override // X.C0XF0
                public final void LJI(RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    holder.getClass();
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder holder, C793110Ux8 c793110Ux8) {
                    C793110Ux8 item = c793110Ux8;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.ho3)).setText(item.LIZ);
                }

                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cfd, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0Ux7
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
                        }
                    };
                }
            });
            c849740XEz.LLLLJI(C05XE.class, new C0XF0<C05XE, C05XD>(anonymousClass1789) { // from class: X.05XC
                public final InterfaceC210194177d b;

                {
                    this.b = anonymousClass1789;
                }

                @Override // X.C0XF0
                public final void LJI(RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    holder.getClass();
                }

                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Context context = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C05XB c05xb = new C05XB(context, null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c05xb, new RecyclerView.LayoutParams(-1, -2));
                    return new C05XD(c05xb, this.b);
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C05XE c05xe) {
                    C05XB c05xb;
                    int size;
                    C05XD holder = (C05XD) viewHolder;
                    C05XE item = c05xe;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    holder.getClass();
                    IUserListArea iUserListArea = item.LIZ;
                    if (iUserListArea != null) {
                        View view2 = holder.itemView;
                        if ((view2 instanceof C05XB) && (c05xb = (C05XB) view2) != null) {
                            c05xb.setUpdataTab(holder.a);
                            List<IUser> users = iUserListArea.getUsers();
                            if (users != null) {
                                size = users.size();
                            } else {
                                size = 0;
                            }
                            if (size > 0) {
                                c05xb.D1(R.id.f83).setVisibility(4);
                                c05xb.D1(R.id.j_3_res_0x7f0a45f0).setVisibility(0);
                                ((TextView) c05xb.D1(R.id.j_y_res_0x7f0a45eb)).setText(iUserListArea.getName());
                                C179E c179e = c05xb.b;
                                if (c179e != null) {
                                    c179e.a = iUserListArea.getUsers();
                                }
                                C179E c179e2 = c05xb.b;
                                if (c179e2 != null) {
                                    c179e2.notifyDataSetChanged();
                                    return;
                                }
                                return;
                            }
                            c05xb.D1(R.id.f83).setVisibility(0);
                            ((TextView) c05xb.D1(R.id.ho3)).setText(iUserListArea.getEmptyTxt());
                            c05xb.D1(R.id.j_3_res_0x7f0a45f0).setVisibility(4);
                        }
                    }
                }
            });
            c849740XEz.LLLLJI(C296490Bcy.class, new C0XF0<C296490Bcy, C296480Bcx>() { // from class: X.0Bcw
                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3b74, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0Bcx
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
                        }
                    };
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder holder, C296490Bcy c296490Bcy) {
                    IContent content;
                    IImageModel image;
                    String title;
                    C296490Bcy item = c296490Bcy;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    holder.getClass();
                    IContentArea iContentArea = item.LIZ;
                    int iIntValue = 0;
                    if (iContentArea != null && (title = iContentArea.getTitle()) != null && title.length() > 0) {
                        UtilityKotlinExtentionsKt.LJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.l2w));
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.tv_title)).setText(title);
                    }
                    IContentArea iContentArea2 = item.LIZ;
                    if (iContentArea2 != null && (content = iContentArea2.getContent()) != null) {
                        Integer type = content.getType();
                        if (type != null) {
                            iIntValue = type.intValue();
                        }
                        if (iIntValue == 0) {
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.tv_content);
                            if (textView != null) {
                                textView.setText(content.getText());
                                textView.setLineSpacing(4.0f, 1.0f);
                                UtilityKotlinExtentionsKt.LJIL(textView);
                            }
                            UtilityKotlinExtentionsKt.LJIJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.j7v));
                            return;
                        }
                        Integer type2 = content.getType();
                        if (type2 == null || type2.intValue() != 1 || (image = content.getImage()) == null) {
                            return;
                        }
                        UtilityKotlinExtentionsKt.LJIJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.tv_content));
                        HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.j7v);
                        ImageLoader.LJFF(hSImageView, image);
                        UtilityKotlinExtentionsKt.LJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.j7v));
                        if (image.getWidth() == 0 || image.getHeight() == 0) {
                            return;
                        }
                        int iLJJI = C1621630sBy.LJJI() - C1621630sBy.LIZJ(32.0f);
                        hSImageView.getLayoutParams().width = iLJJI;
                        hSImageView.getLayoutParams().height = (int) ((iLJJI / image.getWidth()) * image.getHeight());
                        hSImageView.requestLayout();
                    }
                }
            });
            c849740XEz.LLLLJI(C192337106i.class, new C0XF0<C192337106i, C192336106h>() { // from class: X.106g
                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ca9, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new C192336106h(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C192337106i c192337106i) {
                    C192336106h holder = (C192336106h) viewHolder;
                    C192337106i item = c192337106i;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    holder.getClass();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.a, R.id.title).setVisibility(0);
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.a, R.id.title)).setText(item.LIZ);
                    String str = item.LIZIZ;
                    if (str != null && str.length() > 0) {
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.a, R.id.title)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                    }
                }
            });
            c849740XEz.LLLLJI(C210195177e.class, new C0XF0<C210195177e, AnonymousClass1781>() { // from class: X.177i
                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3c6d, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.1781
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
                        }
                    };
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder holder, C210195177e c210195177e) {
                    String nickName;
                    String myScoreText;
                    String oppositeScoreText;
                    IImageModel avatarThumb;
                    IImageModel avatarThumb2;
                    IRoom room;
                    IBaseUser owner;
                    IBattleUserInfo userInfo;
                    IBaseUserInfo userInfo2;
                    IBattleUserInfo userInfo3;
                    IBaseUserInfo userInfo4;
                    C210195177e item = c210195177e;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    holder.getClass();
                    IPKRecord iPKRecord = item.LIZ;
                    Integer numValueOf = null;
                    if (iPKRecord != null) {
                        Long lValueOf = Long.valueOf(iPKRecord.getBattleStartTime());
                        if (lValueOf.longValue() > 0) {
                            long jLongValue = lValueOf.longValue();
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.bq6);
                            String str = new SimpleDateFormat("MM月dd日 HH:mm").format(new Date(jLongValue * 1000));
                            Intrinsics.checkNotNull(str);
                            textView.setText(str);
                        }
                    }
                    Object[] objArr = new Object[1];
                    IPKRecord iPKRecord2 = item.LIZ;
                    if (iPKRecord2 != null && (userInfo3 = iPKRecord2.getUserInfo()) != null && (userInfo4 = userInfo3.getUserInfo()) != null) {
                        nickName = userInfo4.getNickName();
                    } else {
                        nickName = null;
                    }
                    objArr[0] = nickName;
                    SpannableString spannableString = new SpannableString(C1621630sBy.LJJIIJ(R.string.__res_0x7f11971a, objArr));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 1, spannableString.length() - 3, 33);
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.rem)).setText(spannableString);
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.rxo);
                    IPKRecord iPKRecord3 = item.LIZ;
                    if (iPKRecord3 != null) {
                        myScoreText = iPKRecord3.getMyScoreText();
                    } else {
                        myScoreText = null;
                    }
                    textView2.setText(myScoreText);
                    TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.snh);
                    IPKRecord iPKRecord4 = item.LIZ;
                    if (iPKRecord4 != null) {
                        oppositeScoreText = iPKRecord4.getOppositeScoreText();
                    } else {
                        oppositeScoreText = null;
                    }
                    textView3.setText(oppositeScoreText);
                    ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.snf);
                    IPKRecord iPKRecord5 = item.LIZ;
                    if (iPKRecord5 != null && (userInfo = iPKRecord5.getUserInfo()) != null && (userInfo2 = userInfo.getUserInfo()) != null) {
                        avatarThumb = userInfo2.getAvatarThumb();
                    } else {
                        avatarThumb = null;
                    }
                    LiveImageUtils.LJIJJLI(imageView, avatarThumb, R.drawable.__res_0x7f086941);
                    InterfaceC15980067j.LJJLIL.getClass();
                    InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                    if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.getRoom()) != null && (owner = room.getOwner()) != null) {
                        avatarThumb2 = owner.getAvatarThumb();
                    } else {
                        avatarThumb2 = null;
                    }
                    LiveImageUtils.LJIJJLI((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.rw__res_0x7f0a7640), avatarThumb2, R.drawable.__res_0x7f086941);
                    IPKRecord iPKRecord6 = item.LIZ;
                    if (iPKRecord6 != null) {
                        numValueOf = Integer.valueOf(iPKRecord6.getResultType());
                    }
                    if (numValueOf != null && numValueOf.intValue() == 1) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.rxn).setBackgroundResource(R.drawable.__res_0x7f086d72);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.v5_).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086d76));
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.v5_)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b9e));
                    } else if (numValueOf != null && numValueOf.intValue() == 2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.rxn).setBackgroundResource(R.drawable.__res_0x7f086d71);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.v5_).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086d75));
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.v5_)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b9c));
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.rxn).setBackgroundResource(R.drawable.__res_0x7f086d71);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.v5_).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086d75));
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.v5_)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b9a));
                    }
                }
            });
            c849740XEz.LLLLJI(C210148175j.class, new C176X(null, new InterfaceC210188176x() { // from class: X.175r
                @Override // X.InterfaceC210188176x
                public final boolean isRequesting(IRoom iRoom) {
                    return false;
                }

                @Override // X.InterfaceC210188176x
                public final void onCancel(IRoom iRoom) {
                }

                @Override // X.InterfaceC210188176x
                public final void onInvite(IRoom iRoom, int i2, IRivalExtraInfo iRivalExtraInfo, int i3, IBattleRival iBattleRival, List list, int i4, int i5, String str, HashMap logMap, Boolean bool) {
                    String strLIZ;
                    String secUid;
                    IClientAttachedInfo iClientAttachedInfoLIZIZ;
                    String battleAttachedInfo;
                    bool.booleanValue();
                    Intrinsics.checkNotNullParameter(logMap, "logMap");
                    AnonymousClass1789 anonymousClass17892 = anonymousClass1789;
                    if (anonymousClass17892 != null && anonymousClass17892.DC()) {
                        C21198317qk.LIZ(R.string.__res_0x7f11aa9d, 0);
                        C20924616nh c20924616nhLJIILLIIL = C20901916k2.LJIILLIIL();
                        if (c20924616nhLJIILLIIL != null) {
                            c20924616nhLJIILLIIL.LJIIIZ("sub_tab_select");
                            return;
                        }
                        return;
                    }
                    C177A c177a2 = c177a;
                    IPKLinkBizDataService iPKLinkBizDataServiceLJJJI = C20901916k2.LJJJI();
                    if (iPKLinkBizDataServiceLJJJI == null) {
                        return;
                    }
                    long id = iRoom.getId();
                    IBaseUser owner = iRoom.getOwner();
                    String str2 = "";
                    if (owner == null || (strLIZ = C1639270seQ.LIZ(owner)) == null) {
                        strLIZ = "";
                    }
                    IBaseUser owner2 = iRoom.getOwner();
                    if (owner2 == null || (secUid = owner2.getSecUid()) == null) {
                        secUid = "";
                    }
                    String string = C1621630sBy.LJI().getString(R.string.__res_0x7f11a35d);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    IBattleConfigSetting iBattleConfigSetting = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
                    iBattleConfigSetting.setActivityId(c177a2.LIZ);
                    if (iBattleRival != null && (battleAttachedInfo = iBattleRival.getBattleAttachedInfo()) != null) {
                        str2 = battleAttachedInfo;
                    }
                    C20939916qA c20939916qALJII = C20901916k2.LJII();
                    if (c20939916qALJII != null) {
                        iClientAttachedInfoLIZIZ = C20939916qA.LIZIZ(c20939916qALJII, C20932316ow.LIZJ, null, str, String.valueOf(i5 + 1), null, null, 112);
                    } else {
                        iClientAttachedInfoLIZIZ = null;
                    }
                    iPKLinkBizDataServiceLJJJI.mK(iRoom, id, strLIZ, secUid, 0, i2, new C20940916qK(null, string, 0, null, 0, iBattleConfigSetting, str2, 0, 0L, iClientAttachedInfoLIZIZ, null, null, 6973));
                }
            }, dataCenter, false, 48));
            ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view)).setAdapter(c849740XEz);
            c177a.LIZLLL = c849740XEz;
            revLinkAnchorSubViewModel.k.observe(getViewLifecycleOwner(), new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 82));
            return;
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.recycler_view);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
        }
        PkItemExposeRecyclerView pkItemExposeRecyclerView = (PkItemExposeRecyclerView) _$_findCachedViewById(R.id.recycler_view);
        if (pkItemExposeRecyclerView != null) {
            pkItemExposeRecyclerView.setInviteIconPanelType("PK");
        }
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new FixedForAppBarLayoutManager(getContext()));
        }
        RecyclerView recyclerView3 = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        if (recyclerView3 != null) {
            recyclerView3.addOnScrollListener(new ASListenerS31S0100000_43(revLinkAnchorSubViewModel, 8));
        }
        C849740XEz c849740XEz2 = new C849740XEz();
        c849740XEz2.LLLLJI(AnonymousClass1779.class, new C0XF0<AnonymousClass1779, C177J>() { // from class: X.176m
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d22, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C177J(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, AnonymousClass1779 anonymousClass1779) {
                String string;
                C177J holder = (C177J) viewHolder;
                AnonymousClass1779 item = anonymousClass1779;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                CharSequence charSequence = item.LIZ;
                if (charSequence == null || (string = charSequence.toString()) == null) {
                    string = "";
                }
                holder.b = string;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.a, R.id.title).setVisibility(0);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.a, R.id.title)).setText(item.LIZ);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.a, R.id.title)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#c0161823"));
            }
        });
        c849740XEz2.LLLLJI(C178J.class, new C210185176u());
        AnonymousClass1792 anonymousClass1792 = this.n;
        DataCenter dataCenter2 = this.o;
        Intrinsics.checkNotNull(dataCenter2);
        c849740XEz2.LLLLJI(C210148175j.class, new C176X(anonymousClass1792, this, dataCenter2, false, true, this.s));
        RecyclerView recyclerView4 = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        if (recyclerView4 != null) {
            recyclerView4.setAdapter(c849740XEz2);
        }
        this.f4382m = c849740XEz2;
        revLinkAnchorSubViewModel.j.observe(getViewLifecycleOwner(), new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 84));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3be4, viewGroup, false);
    }
}
