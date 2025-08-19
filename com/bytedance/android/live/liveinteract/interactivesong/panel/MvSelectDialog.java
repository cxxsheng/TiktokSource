package com.bytedance.android.live.liveinteract.interactivesong.panel;

import X.AbstractC654630PfG;
import X.AbstractC658040Pkl;
import X.C0A8P;
import X.C0CID;
import X.C0PXQ;
import X.C0PXZ;
import X.C0XNL;
import X.C12M5;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C274780Aj3;
import X.C307640Bux;
import X.C309290Bxc;
import X.C309360Bxj;
import X.C310290BzE;
import X.C654640PfH;
import X.C656510PiI;
import X.C656610PiS;
import X.C656620PiT;
import X.C656630PiU;
import X.C656650PiW;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC654650PfI;
import X.InterfaceC656590PiQ;
import X.InterfaceC658070Pko;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.IGetMVTabListResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IMVBaseInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IMVTab;
import com.bytedance.android.livesdk.chatroom.model.interact.IMVUrlStruct;
import com.bytedance.android.livesdk.chatroom.model.interact.IOrderSingMVInfo;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvimpl.mv.opus.MVPreViewDialog;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class MvSelectDialog extends BaseKtvDialogFragment implements InterfaceC654650PfI<C656510PiI> {
    public static final C656650PiW Companion = new Object() { // from class: X.0PiW
    };
    public View labelView;
    public Function0<Unit> lastUnSelectedCb;
    public AbstractC658040Pkl<?> mvPreviewPlayer;
    public View operateBg;
    public TextView operateBtn;
    public FrameLayout operateContainer;
    public InterfaceC658070Pko opusService;
    public C656610PiS pagerAdapter;
    public DialogFragment preViewDialog;
    public InterfaceC656590PiQ preViewDialogBuilder;
    public TextView previewBtn;
    public MvSelectTabView tabView;
    public MvSelectViewModel viewModel;
    public ViewPager viewPager;
    public boolean isFirstReportMvPageShow = true;
    public String itemId = "";
    public final View.OnClickListener clickListener = new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectDialog$clickListener$1
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ViewEventTracker.onViewClick(view);
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                LIZ(this, view);
            } else {
                OperateMonitor.onClick(view, MvSelectDialog$clickListener$1.class.getName());
                LIZ(this, view);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:40:0x00be  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00c4 A[PHI: r5
          0x00c4: PHI (r5v3 java.lang.String) = (r5v0 java.lang.String), (r5v6 java.lang.String), (r5v6 java.lang.String) binds: [B:41:0x00c1, B:30:0x0052, B:32:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void LIZ(com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectDialog$clickListener$1 r12, android.view.View r13) {
            /*
                Method dump skipped, instructions count: 395
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectDialog$clickListener$1.LIZ(com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectDialog$clickListener$1, android.view.View):void");
        }
    };

    @Override // X.InterfaceC654650PfI
    public boolean checkVHSelected(int i, C656510PiI c656510PiI) {
        return false;
    }

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment
    public String getFragmentTag() {
        return "MvSelectDialog";
    }

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3c74;
    }

    private final int getHeight() {
        return C1621630sBy.LIZJ(600.0f);
    }

    public final Drawable getOperateButtonColor() {
        int i;
        if (getPreviewButtonStatus() == 3) {
            i = R.drawable.__res_0x7f0863bd;
        } else {
            i = R.drawable.__res_0x7f0863be;
        }
        Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(i);
        Intrinsics.checkNotNullExpressionValue(drawableLJIIJJI, "getDrawable(...)");
        return drawableLJIIJJI;
    }

    public final void setOperateBtn() {
        TextView textView = this.operateBtn;
        if (textView != null) {
            textView.setText(getOperateButtonText());
        }
        View view = this.operateBg;
        if (view != null) {
            view.setBackground(getOperateButtonColor());
        }
    }

    public final String getOperateButtonText() {
        int previewButtonStatus = getPreviewButtonStatus();
        if (previewButtonStatus != 1) {
            if (previewButtonStatus != 3) {
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119d33);
                Intrinsics.checkNotNull(strLJJIII);
                return strLJJIII;
            }
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119d38);
            Intrinsics.checkNotNull(strLJJIII2);
            return strLJJIII2;
        }
        String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f119d3b);
        Intrinsics.checkNotNull(strLJJIII3);
        return strLJJIII3;
    }

    public final int getPreviewButtonStatus() {
        C656510PiI c656510PiI;
        C656510PiI c656510PiI2;
        IOrderSingMVInfo iOrderSingMVInfo;
        MvSelectViewModel mvSelectViewModel = this.viewModel;
        if (mvSelectViewModel != null && (c656510PiI2 = mvSelectViewModel.c) != null && (iOrderSingMVInfo = c656510PiI2.LIZ) != null && iOrderSingMVInfo.isLocked()) {
            return 1;
        }
        MvSelectViewModel mvSelectViewModel2 = this.viewModel;
        if (mvSelectViewModel2 != null) {
            C656510PiI c656510PiI3 = mvSelectViewModel2.c;
            if (c656510PiI3 != null && c656510PiI3.LIZJ == 1) {
                return 3;
            }
            if (mvSelectViewModel2 != null && (c656510PiI = mvSelectViewModel2.c) != null && c656510PiI.LIZJ == 2) {
                return 3;
            }
            return 2;
        }
        return 2;
    }

    private final void initData() {
        C0PXZ c0pxzLIZ;
        MvSelectViewModel mvSelectViewModel = (MvSelectViewModel) ViewModelProviders.of(this).get(MvSelectViewModel.class);
        this.viewModel = mvSelectViewModel;
        if (mvSelectViewModel != null) {
            String str = this.itemId;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            mvSelectViewModel.b = str;
        }
        this.preViewDialogBuilder = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getOpusPreviewDialogBuilder();
        Context context = getContext();
        AbstractC658040Pkl<?> playerClient = null;
        if (context != null) {
            C0PXQ c0pxqCreateOpusMvService = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).createOpusMvService();
            if (c0pxqCreateOpusMvService != null) {
                c0pxzLIZ = c0pxqCreateOpusMvService.LIZ(context);
            } else {
                c0pxzLIZ = null;
            }
            this.opusService = c0pxzLIZ;
        }
        InterfaceC658070Pko interfaceC658070Pko = this.opusService;
        if (interfaceC658070Pko != null) {
            playerClient = interfaceC658070Pko.getPlayerClient();
        }
        this.mvPreviewPlayer = playerClient;
    }

    private final void resetAllMvData() {
        MutableLiveData<C656620PiT> mutableLiveData;
        C656620PiT value;
        List<IMVTab> list;
        Map<String, C656630PiU> map;
        MutableLiveData<C656620PiT> mutableLiveData2;
        C656620PiT value2;
        MvSelectViewModel mvSelectViewModel = this.viewModel;
        if (mvSelectViewModel != null && (mutableLiveData = mvSelectViewModel.e) != null && (value = mutableLiveData.getValue()) != null && value.LIZIZ != null) {
            MvSelectViewModel mvSelectViewModel2 = this.viewModel;
            if (mvSelectViewModel2 != null && (mutableLiveData2 = mvSelectViewModel2.e) != null && (value2 = mutableLiveData2.getValue()) != null) {
                list = value2.LIZIZ;
            } else {
                list = null;
            }
            Intrinsics.checkNotNull(list);
            for (IMVTab iMVTab : list) {
                MvSelectViewModel mvSelectViewModel3 = this.viewModel;
                if (mvSelectViewModel3 != null && (map = mvSelectViewModel3.d) != null) {
                    C656630PiU c656630PiU = (C656630PiU) ((LinkedHashMap) map).get(iMVTab.getName());
                    if (c656630PiU != null) {
                        Iterator<C656510PiI> it = c656630PiU.LIZIZ.iterator();
                        while (it.hasNext()) {
                            it.next().LIZJ = 0;
                        }
                    }
                }
            }
        }
    }

    private final void initObserver() {
        long roomId;
        IRoom value;
        MutableLiveData<C656620PiT> mutableLiveData;
        MutableLiveData<C656620PiT> mutableLiveData2;
        MvSelectTabView mvSelectTabView = this.tabView;
        if (mvSelectTabView != null) {
            mvSelectTabView.setTabSelectedListener(new ALambdaS899S0100000_15(this, 185));
        }
        MvSelectViewModel mvSelectViewModel = this.viewModel;
        if (mvSelectViewModel != null && (mutableLiveData2 = mvSelectViewModel.e) != null) {
            C307640Bux.LIZ(mutableLiveData2, this, new PropertyReference1Impl() { // from class: com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectDialog.initObserver.2
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C656620PiT) obj).LIZIZ;
                }
            }, new AObjectS153S0100000_15(this, 34));
        }
        MvSelectViewModel mvSelectViewModel2 = this.viewModel;
        if (mvSelectViewModel2 != null && (mutableLiveData = mvSelectViewModel2.e) != null) {
            C307640Bux.LIZ(mutableLiveData, this, new PropertyReference1Impl() { // from class: com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectDialog.initObserver.4
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C656620PiT) obj).LIZJ;
                }
            }, new AObjectS153S0100000_15(this, 35));
        }
        ViewPager viewPager = this.viewPager;
        if (viewPager != null) {
            viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0PiR
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                /* JADX WARN: Removed duplicated region for block: B:56:0x00b5  */
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onPageSelected(int r7) {
                    /*
                        r6 = this;
                        r2 = 1
                        r4 = 0
                        if (r7 < 0) goto Lb4
                        com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectDialog r0 = r6.a
                        X.0PiS r0 = r0.pagerAdapter
                        if (r0 == 0) goto Lb4
                        int r0 = r0.getCount()
                        if (r7 >= r0) goto Lb4
                        com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectDialog r0 = r6.a
                        com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectViewModel r0 = r0.viewModel
                        if (r0 == 0) goto L2e
                        androidx.lifecycle.MutableLiveData<X.0PiT> r0 = r0.e
                        if (r0 == 0) goto L2e
                        java.lang.Object r0 = r0.getValue()
                        X.0PiT r0 = (X.C656620PiT) r0
                        if (r0 == 0) goto L2e
                        java.util.List<com.bytedance.android.livesdk.chatroom.model.interact.IMVTab> r0 = r0.LIZIZ
                        if (r0 == 0) goto L2e
                        java.lang.Object r3 = r0.get(r7)
                        com.bytedance.android.livesdk.chatroom.model.interact.IMVTab r3 = (com.bytedance.android.livesdk.chatroom.model.interact.IMVTab) r3
                        if (r3 != 0) goto L36
                    L2e:
                        java.lang.Class<com.bytedance.android.livesdk.chatroom.model.interact.IMVTab> r0 = com.bytedance.android.livesdk.chatroom.model.interact.IMVTab.class
                        X.17yo r3 = X.C21248617yr.LIZLLL(r0)
                        com.bytedance.android.livesdk.chatroom.model.interact.IMVTab r3 = (com.bytedance.android.livesdk.chatroom.model.interact.IMVTab) r3
                    L36:
                        com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectDialog r0 = r6.a
                        r0.updateSelectedTab(r3)
                        com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectDialog r0 = r6.a
                        com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectViewModel r0 = r0.viewModel
                        r5 = 0
                        if (r0 == 0) goto Lb7
                        java.lang.String r1 = r0.b
                    L44:
                        X.0CID r0 = com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext.x
                        r0.getClass()
                        com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext r0 = X.C0CID.LIZIZ()
                        if (r0 == 0) goto L51
                        java.lang.String r5 = r0.f5884t
                    L51:
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
                        if (r0 == 0) goto Lb5
                        com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectDialog r0 = r6.a
                        com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectViewModel r0 = r0.viewModel
                        if (r0 == 0) goto Lb5
                        java.util.Map<java.lang.String, X.0PiU> r1 = r0.d
                        if (r1 == 0) goto Lb5
                        java.lang.String r0 = r3.getName()
                        java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
                        java.lang.Object r0 = r1.get(r0)
                        X.0PiU r0 = (X.C656630PiU) r0
                        if (r0 == 0) goto Lb5
                        java.util.List<X.0PiI> r0 = r0.LIZIZ
                        if (r0 == 0) goto Lb5
                        boolean r0 = r0.isEmpty()
                        if (r0 != 0) goto Lb5
                        com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectDialog r0 = r6.a
                        com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectViewModel r0 = r0.viewModel
                        if (r0 == 0) goto Lb5
                        java.util.Map<java.lang.String, X.0PiU> r1 = r0.d
                        if (r1 == 0) goto Lb5
                        java.lang.String r0 = r3.getName()
                        java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
                        java.lang.Object r0 = r1.get(r0)
                        X.0PiU r0 = (X.C656630PiU) r0
                        if (r0 == 0) goto Lb5
                        java.util.List<X.0PiI> r0 = r0.LIZIZ
                        if (r0 == 0) goto Lb5
                        java.lang.Object r0 = r0.get(r4)
                        X.0PiI r0 = (X.C656510PiI) r0
                        if (r0 == 0) goto Lb5
                        int r0 = r0.LIZJ
                        if (r0 != r2) goto Lb5
                    La1:
                        java.lang.String r1 = r3.getName()
                        com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectDialog r0 = r6.a
                        com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectViewModel r0 = r0.viewModel
                        if (r0 == 0) goto Laf
                        java.lang.String r0 = r0.b
                        if (r0 != 0) goto Lb1
                    Laf:
                        java.lang.String r0 = ""
                    Lb1:
                        X.C309290Bxc.LIZLLL(r2, r1, r0)
                    Lb4:
                        return
                    Lb5:
                        r2 = 0
                        goto La1
                    Lb7:
                        r1 = r5
                        goto L44
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C656600PiR.onPageSelected(int):void");
                }
            });
        }
        MvSelectViewModel mvSelectViewModel3 = this.viewModel;
        if (mvSelectViewModel3 != null) {
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null && (value = room.getValue()) != null) {
                roomId = value.getRoomId();
            } else {
                roomId = 0;
            }
            Observable<C12M5<IGetMVTabListResponse>> mvTab = ((LinkApi) LiveClient.get().getService(LinkApi.class)).getMvTab(roomId);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(mvTab.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(mvSelectViewModel3, 188), 83), new AConsumerS102S0100000_15((Function1) AFLambdaS354S0000000_2.get$arr$(28), 83)), mvSelectViewModel3.a);
        }
    }

    private final void initView() throws Resources.NotFoundException {
        MvSelectTabView mvSelectTabView;
        ViewPager viewPager;
        TextView textView;
        FrameLayout frameLayout;
        TextView textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams;
        View rootView = getRootView();
        ViewGroup viewGroup = null;
        if (rootView != null) {
            mvSelectTabView = (MvSelectTabView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.rwh);
        } else {
            mvSelectTabView = null;
        }
        this.tabView = mvSelectTabView;
        View rootView2 = getRootView();
        if (rootView2 != null) {
            viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id.rwi);
        } else {
            viewPager = null;
        }
        this.viewPager = viewPager;
        View rootView3 = getRootView();
        if (rootView3 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView3, R.id.rwg);
        } else {
            textView = null;
        }
        this.previewBtn = textView;
        View rootView4 = getRootView();
        if (rootView4 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView4, R.id.rwf);
        } else {
            frameLayout = null;
        }
        this.operateContainer = frameLayout;
        View rootView5 = getRootView();
        if (rootView5 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView5, R.id.rwe);
        } else {
            textView2 = null;
        }
        this.operateBtn = textView2;
        View rootView6 = getRootView();
        if (rootView6 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView6, R.id.rwd);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.operateBg = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (this.viewPager != null) {
            C656610PiS c656610PiS = new C656610PiS();
            this.pagerAdapter = c656610PiS;
            ViewPager viewPager2 = this.viewPager;
            if (viewPager2 != null) {
                viewPager2.setAdapter(c656610PiS);
            }
        }
        View rootView7 = getRootView();
        if (rootView7 != null) {
            View rootView8 = getRootView();
            if (rootView8 == null || (layoutParams = rootView8.getLayoutParams()) == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, getHeight());
            }
            layoutParams.height = getHeight();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(rootView7, layoutParams);
        }
        TextView textView3 = this.previewBtn;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new View.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectDialog.initView.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass3.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass3 anonymousClass3, View view) {
                    String str;
                    MVPreViewDialog mVPreViewDialogLJ;
                    InterfaceC656590PiQ interfaceC656590PiQ;
                    String coverUrl;
                    C656510PiI c656510PiI;
                    IOrderSingMVInfo iOrderSingMVInfo;
                    IMVBaseInfo mvBaseInfo;
                    C656510PiI c656510PiI2;
                    IOrderSingMVInfo iOrderSingMVInfo2;
                    IMVBaseInfo mvBaseInfo2;
                    IMVUrlStruct downloadAddr;
                    List<String> urlList;
                    MvSelectViewModel mvSelectViewModel;
                    C656510PiI c656510PiI3;
                    IOrderSingMVInfo iOrderSingMVInfo3;
                    IMVBaseInfo mvBaseInfo3;
                    IMVUrlStruct downloadAddr2;
                    List<String> urlList2;
                    MvSelectDialog mvSelectDialog = MvSelectDialog.this;
                    MvSelectViewModel mvSelectViewModel2 = mvSelectDialog.viewModel;
                    String simpleName = null;
                    if (mvSelectViewModel2 != null && mvSelectViewModel2.c != null) {
                        mvSelectDialog.reportMvClick("preview", "mv_page");
                        MvSelectDialog.this.addMvPreviewInteractView();
                        MvSelectViewModel mvSelectViewModel3 = MvSelectDialog.this.viewModel;
                        if (mvSelectViewModel3 == null || (c656510PiI2 = mvSelectViewModel3.c) == null || (iOrderSingMVInfo2 = c656510PiI2.LIZ) == null || (mvBaseInfo2 = iOrderSingMVInfo2.getMvBaseInfo()) == null || (downloadAddr = mvBaseInfo2.getDownloadAddr()) == null || (urlList = downloadAddr.getUrlList()) == null || urlList.size() <= 0 || (mvSelectViewModel = MvSelectDialog.this.viewModel) == null || (c656510PiI3 = mvSelectViewModel.c) == null || (iOrderSingMVInfo3 = c656510PiI3.LIZ) == null || (mvBaseInfo3 = iOrderSingMVInfo3.getMvBaseInfo()) == null || (downloadAddr2 = mvBaseInfo3.getDownloadAddr()) == null || (urlList2 = downloadAddr2.getUrlList()) == null || (str = urlList2.get(0)) == null) {
                            str = "";
                        }
                        MvSelectDialog mvSelectDialog2 = MvSelectDialog.this;
                        InterfaceC656590PiQ interfaceC656590PiQ2 = mvSelectDialog2.preViewDialogBuilder;
                        if (interfaceC656590PiQ2 != null) {
                            MvSelectViewModel mvSelectViewModel4 = mvSelectDialog2.viewModel;
                            if (mvSelectViewModel4 != null && (c656510PiI = mvSelectViewModel4.c) != null && (iOrderSingMVInfo = c656510PiI.LIZ) != null && (mvBaseInfo = iOrderSingMVInfo.getMvBaseInfo()) != null) {
                                coverUrl = mvBaseInfo.getCoverUrl();
                            } else {
                                coverUrl = null;
                            }
                            interfaceC656590PiQ2.LIZ(new C654640PfH(coverUrl, str));
                        }
                        MvSelectDialog mvSelectDialog3 = MvSelectDialog.this;
                        AbstractC658040Pkl<?> abstractC658040Pkl = mvSelectDialog3.mvPreviewPlayer;
                        if (abstractC658040Pkl != null && (interfaceC656590PiQ = mvSelectDialog3.preViewDialogBuilder) != null) {
                            interfaceC656590PiQ.LIZLLL(abstractC658040Pkl);
                        }
                        Context context = MvSelectDialog.this.getContext();
                        if (context != null) {
                            MvSelectDialog mvSelectDialog4 = MvSelectDialog.this;
                            InterfaceC656590PiQ interfaceC656590PiQ3 = mvSelectDialog4.preViewDialogBuilder;
                            if (interfaceC656590PiQ3 != null) {
                                mVPreViewDialogLJ = interfaceC656590PiQ3.LJ(context, AFLambdaS312S0000000_15.get$arr$(78));
                            } else {
                                mVPreViewDialogLJ = null;
                            }
                            mvSelectDialog4.preViewDialog = mVPreViewDialogLJ;
                        }
                        MvSelectDialog mvSelectDialog5 = MvSelectDialog.this;
                        DialogFragment dialogFragment = mvSelectDialog5.preViewDialog;
                        if (dialogFragment != null) {
                            dialogFragment.show(mvSelectDialog5.requireActivity().getSupportFragmentManager(), "MvSelectDialog");
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass3.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.interactivesong.pa.MvSelectDialog$initView$3", "com_bytedance_android_live_liveinteract_interactivesong_panel_MvSelectDialog$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        setOperateBtn();
        FrameLayout frameLayout2 = this.operateContainer;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, this.clickListener);
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        View rootView9 = getRootView();
        if (rootView9 instanceof ViewGroup) {
            viewGroup = (ViewGroup) rootView9;
        }
        this.labelView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d3c7c, viewGroup, false);
    }

    public final void addMvPreviewInteractView() {
        C656510PiI c656510PiI;
        IOrderSingMVInfo iOrderSingMVInfo;
        C656510PiI c656510PiI2;
        IOrderSingMVInfo iOrderSingMVInfo2;
        View view;
        ImageView imageView;
        ViewGroup viewGroup;
        InterfaceC656590PiQ interfaceC656590PiQ = this.preViewDialogBuilder;
        if (interfaceC656590PiQ != null) {
            interfaceC656590PiQ.LIZJ(new ALambdaS899S0100000_15(this, 183));
        }
        InterfaceC656590PiQ interfaceC656590PiQ2 = this.preViewDialogBuilder;
        if (interfaceC656590PiQ2 != null) {
            interfaceC656590PiQ2.LIZIZ(new ALambdaS899S0100000_15(this, 184));
        }
        View view2 = this.labelView;
        if (view2 == null) {
            return;
        }
        if (view2.getParent() != null) {
            View view3 = this.labelView;
            Intrinsics.checkNotNull(view3);
            ViewParent parent = view3.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.labelView);
            }
        }
        MvSelectViewModel mvSelectViewModel = this.viewModel;
        if (mvSelectViewModel != null && (c656510PiI = mvSelectViewModel.c) != null && (iOrderSingMVInfo = c656510PiI.LIZ) != null && iOrderSingMVInfo.isHighQuality()) {
            InterfaceC656590PiQ interfaceC656590PiQ3 = this.preViewDialogBuilder;
            if (interfaceC656590PiQ3 != null) {
                View view4 = this.labelView;
                Intrinsics.checkNotNull(view4);
                interfaceC656590PiQ3.LJFF(view4);
            }
            MvSelectViewModel mvSelectViewModel2 = this.viewModel;
            if (mvSelectViewModel2 != null && (c656510PiI2 = mvSelectViewModel2.c) != null && (iOrderSingMVInfo2 = c656510PiI2.LIZ) != null && iOrderSingMVInfo2.isLocked() && (view = this.labelView) != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rwm)) != null) {
                imageView.setVisibility(0);
            }
            View view5 = this.labelView;
            if (view5 != null) {
                view5.setVisibility(0);
                return;
            }
            return;
        }
        View view6 = this.labelView;
        if (view6 == null) {
            return;
        }
        view6.setVisibility(8);
    }

    public final void injectPanelParams(String itemId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.itemId = itemId;
    }

    public final int updateCurrentTab(String str) {
        MutableLiveData<C656620PiT> mutableLiveData;
        C656620PiT value;
        List<IMVTab> list;
        MvSelectViewModel mvSelectViewModel = this.viewModel;
        final int i = 0;
        if (mvSelectViewModel != null && (mutableLiveData = mvSelectViewModel.e) != null && (value = mutableLiveData.getValue()) != null && (list = value.LIZIZ) != null) {
            Iterator<IMVTab> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().getName(), str)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
        }
        ViewPager viewPager = this.viewPager;
        if (viewPager != null) {
            TimonTransmit.android_view_View_post(viewPager, new Runnable() { // from class: X.0PiV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    ViewPager viewPager2;
                    ViewPager viewPager3 = this.viewPager;
                    if ((viewPager3 != null && i == viewPager3.getCurrentItem()) || (viewPager2 = this.viewPager) == null) {
                        return;
                    }
                    viewPager2.setCurrentItem(i);
                }
            });
        }
        return i;
    }

    public final void updateMvClickStatus(C656510PiI c656510PiI) {
        String vid;
        String vid2;
        MutableLiveData<C656620PiT> mutableLiveData;
        C656620PiT value;
        C656630PiU c656630PiU;
        IMVTab iMVTab;
        C656510PiI c656510PiI2;
        IOrderSingMVInfo iOrderSingMVInfo;
        IMVBaseInfo mvBaseInfo;
        IMVBaseInfo mvBaseInfo2;
        IOrderSingMVInfo iOrderSingMVInfo2 = c656510PiI.LIZ;
        String name = null;
        if (iOrderSingMVInfo2 != null && (mvBaseInfo2 = iOrderSingMVInfo2.getMvBaseInfo()) != null) {
            vid = mvBaseInfo2.getVid();
        } else {
            vid = null;
        }
        MvSelectViewModel mvSelectViewModel = this.viewModel;
        if (mvSelectViewModel != null && (c656510PiI2 = mvSelectViewModel.c) != null && (iOrderSingMVInfo = c656510PiI2.LIZ) != null && (mvBaseInfo = iOrderSingMVInfo.getMvBaseInfo()) != null) {
            vid2 = mvBaseInfo.getVid();
        } else {
            vid2 = null;
        }
        if (!Intrinsics.areEqual(vid, vid2)) {
            reportMvClick("select", "mv_page");
        }
        MvSelectViewModel mvSelectViewModel2 = this.viewModel;
        if (mvSelectViewModel2 != null) {
            mvSelectViewModel2.c = c656510PiI;
        }
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null) {
            MvSelectViewModel mvSelectViewModel3 = this.viewModel;
            if (mvSelectViewModel3 != null && (mutableLiveData = mvSelectViewModel3.e) != null && (value = mutableLiveData.getValue()) != null && (c656630PiU = value.LIZJ) != null && (iMVTab = c656630PiU.LIZ) != null) {
                name = iMVTab.getName();
            }
            interactiveSongContextLIZIZ.u = new C0A8P(name, c656510PiI.LIZ);
        }
        setOperateBtn();
    }

    public final void updateMvData(int i) {
        MutableLiveData<C656620PiT> mutableLiveData;
        C656620PiT value;
        C656630PiU c656630PiU;
        String vid;
        C656510PiI c656510PiI;
        C656510PiI c656510PiI2;
        IOrderSingMVInfo iOrderSingMVInfo;
        IMVBaseInfo mvBaseInfo;
        IMVBaseInfo mvBaseInfo2;
        MvSelectViewModel mvSelectViewModel = this.viewModel;
        if (mvSelectViewModel != null && (mutableLiveData = mvSelectViewModel.e) != null && (value = mutableLiveData.getValue()) != null && (c656630PiU = value.LIZJ) != null) {
            resetAllMvData();
            for (C656510PiI c656510PiI3 : c656630PiU.LIZIZ) {
                IOrderSingMVInfo iOrderSingMVInfo2 = c656510PiI3.LIZ;
                String vid2 = null;
                if (iOrderSingMVInfo2 != null && (mvBaseInfo2 = iOrderSingMVInfo2.getMvBaseInfo()) != null) {
                    vid = mvBaseInfo2.getVid();
                } else {
                    vid = null;
                }
                MvSelectViewModel mvSelectViewModel2 = this.viewModel;
                if (mvSelectViewModel2 != null && (c656510PiI2 = mvSelectViewModel2.c) != null && (iOrderSingMVInfo = c656510PiI2.LIZ) != null && (mvBaseInfo = iOrderSingMVInfo.getMvBaseInfo()) != null) {
                    vid2 = mvBaseInfo.getVid();
                }
                if (Intrinsics.areEqual(vid, vid2)) {
                    c656510PiI3.LIZJ = i;
                    MvSelectViewModel mvSelectViewModel3 = this.viewModel;
                    if (mvSelectViewModel3 != null && (c656510PiI = mvSelectViewModel3.c) != null) {
                        c656510PiI.LIZJ = i;
                    }
                }
            }
            int iUpdateCurrentTab = updateCurrentTab(c656630PiU.LIZ.getName());
            C656610PiS c656610PiS = this.pagerAdapter;
            if (c656610PiS != null) {
                c656610PiS.LJJ(c656630PiU, iUpdateCurrentTab, true, new ALambdaS540S0200000_15(this, c656630PiU, 20));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0044, code lost:
    
        if (r0.isEmpty() == true) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateSelectedTab(com.bytedance.android.livesdk.chatroom.model.interact.IMVTab r4) {
        /*
            r3 = this;
            com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectTabView r1 = r3.tabView
            if (r1 == 0) goto Lb
            java.lang.String r0 = r4.getName()
            r1.LJIJJLI(r0)
        Lb:
            com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectViewModel r0 = r3.viewModel
            if (r0 == 0) goto L46
            java.util.Map<java.lang.String, X.0PiU> r1 = r0.d
            if (r1 == 0) goto L46
            java.lang.String r0 = r4.getName()
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            X.0PiU r0 = (X.C656630PiU) r0
            if (r0 == 0) goto L46
            java.util.List<X.0PiI> r0 = r0.LIZIZ
            if (r0 == 0) goto L46
            com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectViewModel r0 = r3.viewModel
            if (r0 == 0) goto L4e
            java.util.Map<java.lang.String, X.0PiU> r1 = r0.d
            if (r1 == 0) goto L4e
            java.lang.String r0 = r4.getName()
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            X.0PiU r0 = (X.C656630PiU) r0
            if (r0 == 0) goto L4e
            java.util.List<X.0PiI> r0 = r0.LIZIZ
            if (r0 == 0) goto L4e
            boolean r1 = r0.isEmpty()
            r0 = 1
            if (r1 != r0) goto L4e
        L46:
            com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectViewModel r0 = r3.viewModel
            if (r0 == 0) goto L4d
            r0.Yk1(r4)
        L4d:
            return
        L4e:
            com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectViewModel r0 = r3.viewModel
            if (r0 == 0) goto L4d
            androidx.lifecycle.MutableLiveData<X.0PiT> r2 = r0.e
            if (r2 == 0) goto L4d
            kotlin.jvm.internal.ALambdaS488S0200000_15 r1 = new kotlin.jvm.internal.ALambdaS488S0200000_15
            r0 = 35
            r1.<init>(r3, r4, r0)
            X.C307640Bux.LIZIZ(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.interactivesong.panel.MvSelectDialog.updateSelectedTab(com.bytedance.android.livesdk.chatroom.model.interact.IMVTab):void");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        initData();
        initObserver();
    }

    public final void reportMvClick(String buttonType, String requestPage) {
        IOrderSingMVInfo iOrderSingMVInfo;
        String name;
        String vid;
        boolean zIsHighQuality;
        boolean z;
        boolean z2;
        Object obj;
        Object obj2;
        String str;
        IMVBaseInfo mvBaseInfo;
        MutableLiveData<C656620PiT> mutableLiveData;
        C656620PiT value;
        C656630PiU c656630PiU;
        IMVTab iMVTab;
        C656510PiI c656510PiI;
        MvSelectViewModel mvSelectViewModel = this.viewModel;
        if (mvSelectViewModel != null && (c656510PiI = mvSelectViewModel.c) != null) {
            iOrderSingMVInfo = c656510PiI.LIZ;
        } else {
            iOrderSingMVInfo = null;
        }
        String str2 = "";
        if (mvSelectViewModel == null || (mutableLiveData = mvSelectViewModel.e) == null || (value = mutableLiveData.getValue()) == null || (c656630PiU = value.LIZJ) == null || (iMVTab = c656630PiU.LIZ) == null || (name = iMVTab.getName()) == null) {
            name = "";
        }
        if (iOrderSingMVInfo == null || (mvBaseInfo = iOrderSingMVInfo.getMvBaseInfo()) == null || (vid = mvBaseInfo.getVid()) == null) {
            vid = "";
        }
        if (iOrderSingMVInfo != null) {
            zIsHighQuality = iOrderSingMVInfo.isHighQuality();
        } else {
            zIsHighQuality = false;
        }
        MvSelectViewModel mvSelectViewModel2 = this.viewModel;
        if (mvSelectViewModel2 != null && (str = mvSelectViewModel2.b) != null) {
            str2 = str;
        }
        if (iOrderSingMVInfo != null && !iOrderSingMVInfo.isLocked()) {
            z = true;
        } else {
            z = false;
        }
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null && interactiveSongContextLIZIZ.w) {
            z2 = true;
        } else {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("mv_tab", name);
        String str3 = ProfileManager.VERSION;
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_mv", obj);
        if (!zIsHighQuality) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_privileged_mv", obj2);
        if (!z) {
            str3 = "0";
        }
        linkedHashMap.put("is_mv_available", str3);
        linkedHashMap.put("button_type", buttonType);
        linkedHashMap.put("mv_id", vid);
        linkedHashMap.put("request_page", requestPage);
        linkedHashMap.put("item_id", str2);
        C310290BzE c310290BzELIZ = C309290Bxc.LIZ();
        if (c310290BzELIZ != null) {
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ksong_mv_click", c310290BzELIZ.LIZ(linkedHashMap, false), IRoom.class, C274780Aj3.class);
        }
    }

    @Override // X.InterfaceC654650PfI
    public /* bridge */ /* synthetic */ void onMvClick(int i, C656510PiI c656510PiI, AbstractC654630PfG<C656510PiI> abstractC654630PfG, Function0 function0) {
        onMvClick2(i, c656510PiI, abstractC654630PfG, (Function0<Unit>) function0);
    }

    /* renamed from: onMvClick, reason: avoid collision after fix types in other method */
    public void onMvClick2(int i, C656510PiI panel, AbstractC654630PfG<C656510PiI> vh, Function0<Unit> unSelectedCb) {
        MvSelectViewModel mvSelectViewModel;
        Map<String, C656630PiU> map;
        String name;
        MutableLiveData<C656620PiT> mutableLiveData;
        C656620PiT value;
        List<IMVTab> list;
        C656620PiT value2;
        IMVTab iMVTab;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(unSelectedCb, "unSelectedCb");
        if (this.lastUnSelectedCb == null && (mvSelectViewModel = this.viewModel) != null && (map = mvSelectViewModel.d) != null) {
            MutableLiveData<C656620PiT> mutableLiveData2 = mvSelectViewModel.e;
            if (mutableLiveData2 == null || (value2 = mutableLiveData2.getValue()) == null || (iMVTab = value2.LIZ) == null || (name = iMVTab.getName()) == null) {
                name = "";
            }
            C656630PiU c656630PiU = (C656630PiU) ((LinkedHashMap) map).get(name);
            if (c656630PiU != null) {
                int i2 = 0;
                c656630PiU.LIZIZ.get(0).LIZIZ = false;
                MvSelectViewModel mvSelectViewModel2 = this.viewModel;
                if (mvSelectViewModel2 != null && (mutableLiveData = mvSelectViewModel2.e) != null && (value = mutableLiveData.getValue()) != null && (list = value.LIZIZ) != null) {
                    Iterator<IMVTab> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (Intrinsics.areEqual(it.next().getName(), c656630PiU.LIZ.getName())) {
                                break;
                            } else {
                                i2++;
                            }
                        } else {
                            i2 = -1;
                            break;
                        }
                    }
                }
                C656610PiS c656610PiS = this.pagerAdapter;
                if (c656610PiS != null) {
                    c656610PiS.LJJ(c656630PiU, i2, true, new ALambdaS540S0200000_15(this, c656630PiU, 19));
                }
            }
        }
        Function0<Unit> function0 = this.lastUnSelectedCb;
        if (function0 != null) {
            function0.invoke();
        }
        updateMvClickStatus(panel);
        this.lastUnSelectedCb = unSelectedCb;
    }
}
