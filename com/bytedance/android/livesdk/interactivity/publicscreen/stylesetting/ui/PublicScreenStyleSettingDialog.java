package com.bytedance.android.livesdk.interactivity.publicscreen.stylesetting.ui;

import X.AbstractC1592620rRB;
import X.AbstractC1592780rRR;
import X.AbstractC1592790rRS;
import X.AbstractC1592930rRg;
import X.C061M;
import X.C079C;
import X.C1472090oIm;
import X.C1578090r3k;
import X.C15812060x;
import X.C1581580r9N;
import X.C1586890rHw;
import X.C1587540rIz;
import X.C1588990rLK;
import X.C1590890rOO;
import X.C1592520rR1;
import X.C1592570rR6;
import X.C1592910rRe;
import X.C1596180rWv;
import X.C1596190rWw;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C21248617yr;
import X.InterfaceC1419010mvA;
import X.InterfaceC1548905vA;
import X.InterfaceC1585630rFu;
import X.InterfaceC1588880rL9;
import X.InterfaceC1592640rRD;
import X.InterfaceC1596510rXS;
import X.InterfaceC1605620rm9;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS119S0100000_32;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.ui.SmoothLinearLayoutManager;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper;
import com.bytedance.android.livesdk.interactivity.publicscreen.stylesetting.ui.PublicScreenStyleSettingDialog;
import com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.live.richcontent.ResourceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PublicScreenStyleSettingDialog extends DialogFragment implements InterfaceC1548905vA, InterfaceC1592640rRD {
    public static final C1592910rRe Companion = new Object() { // from class: X.0rRe
    };
    public C1592570rR6 adapter;
    public View btnClose;
    public View btnComplete;
    public C061M callback;
    public final DataCenter dataCenter;
    public final int defaultBottomMargin;
    public HSImageView enterAnim;
    public PublicScreenConfigSliderView fontSlider;
    public HSImageView giftTray1;
    public HSImageView giftTray2;
    public PublicScreenConfigSliderView heightSlider;
    public List<C1586890rHw> messages;
    public final AbstractC1592620rRB presenter;
    public RecyclerView recyclerView;
    public C1472090oIm spaceItemDecoration;
    public C1588990rLK textConfig;
    public View toolbar;

    public final void onComplete() {
        dismiss();
        this.presenter.LJII();
        C061M c061m = this.callback;
        if (c061m != null) {
            c061m.onFinish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.messages.clear();
        this.presenter.LIZ = null;
    }

    @Override // X.InterfaceC1548905vA
    public void dismissDialog() {
        try {
            dismissAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.sty3.ui.pub25", "disdi", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere("dismiss AnchorPublicScreenConfigDialog failed", null, e);
        }
    }

    public final void onCancel() {
        dismiss();
        this.presenter.LJI();
        C061M c061m = this.callback;
        if (c061m != null) {
            c061m.onCancel();
        }
    }

    private final void configTrayArea() {
        OfflineImageUtils offlineImageUtils = OfflineImageUtils.INSTANCE;
        HSImageView hSImageView = this.giftTray1;
        HSImageView hSImageView2 = null;
        if (hSImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftTray1");
            hSImageView = null;
        }
        offlineImageUtils.loadOfflineImg(hSImageView, "/publicscreen/mock/ttlive_gift_tray_mock1.png");
        HSImageView hSImageView3 = this.giftTray2;
        if (hSImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftTray2");
            hSImageView3 = null;
        }
        offlineImageUtils.loadOfflineImg(hSImageView3, "/publicscreen/mock/ttlive_gift_tray_mock2.png");
        HSImageView hSImageView4 = this.enterAnim;
        if (hSImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterAnim");
        } else {
            hSImageView2 = hSImageView4;
        }
        offlineImageUtils.loadOfflineImg(hSImageView2, "/publicscreen/mock/ttlive_enter_anim_mock.png");
    }

    private final void configSliderView() {
        int iLIZ;
        int iLIZ2;
        PublicScreenConfigSliderView publicScreenConfigSliderView = this.fontSlider;
        PublicScreenConfigSliderView publicScreenConfigSliderView2 = null;
        if (publicScreenConfigSliderView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fontSlider");
            publicScreenConfigSliderView = null;
        }
        AbstractC1592930rRg abstractC1592930rRgLIZ = this.presenter.LIZ(AbstractC1592780rRR.class);
        if (abstractC1592930rRgLIZ != null) {
            iLIZ = abstractC1592930rRgLIZ.LIZ();
        } else {
            iLIZ = 0;
        }
        publicScreenConfigSliderView.LIZIZ(iLIZ, false);
        PublicScreenConfigSliderView publicScreenConfigSliderView3 = this.fontSlider;
        if (publicScreenConfigSliderView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fontSlider");
            publicScreenConfigSliderView3 = null;
        }
        publicScreenConfigSliderView3.setCallback(new InterfaceC1605620rm9() { // from class: X.0rR8
            @Override // X.InterfaceC1605620rm9
            public final void LIZIZ(float f) {
                PublicScreenStyleSettingDialog publicScreenStyleSettingDialog = this.LIZ;
                publicScreenStyleSettingDialog.changeFontScale(publicScreenStyleSettingDialog.presenter.LIZJ(f));
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
            @Override // X.InterfaceC1605620rm9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(int r7) {
                /*
                    r6 = this;
                    com.bytedance.android.livesdk.interactivity.publicscreen.stylesetting.ui.PublicScreenStyleSettingDialog r0 = r6.LIZ
                    X.0rRB r1 = r0.presenter
                    java.lang.Class<X.0rRR> r0 = X.AbstractC1592780rRR.class
                    r1.LJIIIIZZ(r7, r0)
                    com.bytedance.android.livesdk.interactivity.publicscreen.stylesetting.ui.PublicScreenStyleSettingDialog r0 = r6.LIZ
                    X.0oIm r5 = r0.spaceItemDecoration
                    r4 = 0
                    if (r5 != 0) goto L16
                    java.lang.String r0 = "spaceItemDecoration"
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                    r5 = r4
                L16:
                    r3 = 2
                    r2 = 1
                    if (r7 == r2) goto L58
                    if (r7 == r3) goto L55
                    int r1 = com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper.LIZJ
                L1e:
                    X.0rR2 r0 = com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper.LJIIJ()
                    boolean r0 = r0.LIZJ
                    if (r0 == 0) goto L2d
                    float r1 = (float) r1
                    float r0 = X.C1592520rR1.LJFF(r2)
                    float r1 = r1 * r0
                    int r1 = (int) r1
                L2d:
                    r5.a = r1
                    com.bytedance.android.livesdk.interactivity.publicscreen.stylesetting.ui.PublicScreenStyleSettingDialog r0 = r6.LIZ
                    X.0rR6 r0 = r0.adapter
                    if (r0 != 0) goto L53
                    java.lang.String r0 = "adapter"
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                L3a:
                    if (r7 == 0) goto L50
                    if (r7 == r2) goto L4d
                    if (r7 != r3) goto L50
                    r0 = 16
                L42:
                    r4.getClass()
                    float r0 = (float) r0
                    float r0 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIIZ(r0)
                    r4.c = r0
                    return
                L4d:
                    r0 = 14
                    goto L42
                L50:
                    r0 = 12
                    goto L42
                L53:
                    r4 = r0
                    goto L3a
                L55:
                    int r1 = com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper.LJ
                    goto L1e
                L58:
                    int r1 = com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper.LIZLLL
                    goto L1e
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1592590rR8.LIZ(int):void");
            }
        });
        PublicScreenConfigSliderView publicScreenConfigSliderView4 = this.heightSlider;
        if (publicScreenConfigSliderView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("heightSlider");
            publicScreenConfigSliderView4 = null;
        }
        AbstractC1592930rRg abstractC1592930rRgLIZ2 = this.presenter.LIZ(AbstractC1592790rRS.class);
        if (abstractC1592930rRgLIZ2 != null) {
            iLIZ2 = abstractC1592930rRgLIZ2.LIZ();
        } else {
            iLIZ2 = 0;
        }
        publicScreenConfigSliderView4.LIZIZ(iLIZ2, false);
        PublicScreenConfigSliderView publicScreenConfigSliderView5 = this.heightSlider;
        if (publicScreenConfigSliderView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("heightSlider");
        } else {
            publicScreenConfigSliderView2 = publicScreenConfigSliderView5;
        }
        publicScreenConfigSliderView2.setCallback(new InterfaceC1605620rm9() { // from class: X.0rRC
            @Override // X.InterfaceC1605620rm9
            public final void LIZ(int i) {
                this.LIZ.presenter.LJIIIIZZ(i, AbstractC1592790rRS.class);
            }

            @Override // X.InterfaceC1605620rm9
            public final void LIZIZ(float f) {
                this.LIZ.updatePublicScreenHeight(this.LIZ.presenter.LIZLLL(f));
            }
        });
        this.presenter.LJIIIZ(this.dataCenter);
    }

    private final C1588990rLK getTextConfig() {
        Boolean bool;
        InterfaceC1588880rL9 interfaceC1588880rL9LLJI;
        Boolean bool2;
        InterfaceC1585630rFu interfaceC1585630rFuLJI = C1578090r3k.LJI();
        boolean zBooleanValue = false;
        if (interfaceC1585630rFuLJI != null && (interfaceC1588880rL9LLJI = interfaceC1585630rFuLJI.LLJI()) != null) {
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null && (bool2 = (Boolean) dataCenter.get("data_is_anchor")) != null) {
                zBooleanValue = bool2.booleanValue();
            }
            return C1592520rR1.LIZ(interfaceC1588880rL9LLJI, true, zBooleanValue);
        }
        float fLJJIIZ = C1621630sBy.LJJIIZ() * 14.0f;
        int iLJJIIZ = (int) (C1621630sBy.LJJIIZ() * 24.0f);
        Typeface typeface = Typeface.DEFAULT_BOLD;
        int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(8);
        int iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(3);
        int iLJIIJ3 = UtilityKotlinExtentionsKt.LJIIJ(8);
        int iLJIIJ4 = UtilityKotlinExtentionsKt.LJIIJ(3);
        float f = PublicScreenStyleHelper.LJI;
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null && (bool = (Boolean) dataCenter2.get("data_is_anchor")) != null) {
            zBooleanValue = bool.booleanValue();
        }
        return new C1588990rLK(fLJJIIZ, iLJJIIZ, typeface, iLJIIJ, iLJIIJ2, iLJIIJ3, iLJIIJ4, f, C1592520rR1.LIZJ(zBooleanValue, true));
    }

    private final void adjustPad() {
        ConstraintLayout constraintLayout;
        if (PadConfigUtils.LIZJ()) {
            View view = this.toolbar;
            View view2 = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbar");
                view = null;
            }
            LayoutParamExtensionsKt.LJIIJ(view, this.defaultBottomMargin);
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView = null;
            }
            ViewParent parent = recyclerView.getParent();
            if ((parent instanceof ConstraintLayout) && (constraintLayout = (ConstraintLayout) parent) != null) {
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayout);
                constraintSet.clear(R.id.u4__res_0x7f0a8a6d);
                RecyclerView recyclerView2 = this.recyclerView;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView2 = null;
                }
                constraintSet.constrainWidth(recyclerView2.getId(), (int) (C1621630sBy.LJJI() * 0.4f));
                RecyclerView recyclerView3 = this.recyclerView;
                if (recyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView3 = null;
                }
                constraintSet.connect(recyclerView3.getId(), 1, 0, 1, UtilityKotlinExtentionsKt.LJIIJ(16));
                RecyclerView recyclerView4 = this.recyclerView;
                if (recyclerView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView4 = null;
                }
                int id = recyclerView4.getId();
                View view3 = this.toolbar;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbar");
                } else {
                    view2 = view3;
                }
                constraintSet.connect(id, 4, view2.getId(), 3, UtilityKotlinExtentionsKt.LJIIJ(14));
                constraintSet.applyTo(constraintLayout);
            }
        }
    }

    private final void configViews() {
        SmoothLinearLayoutManager smoothLinearLayoutManager = new SmoothLinearLayoutManager(getContext(), 1);
        smoothLinearLayoutManager.LJIILLIIL(1.0f);
        this.spaceItemDecoration = new C1472090oIm(1, C1592520rR1.LJ(C079C.LIZ(this.dataCenter, false), true), false);
        this.textConfig = getTextConfig();
        C1592570rR6 c1592570rR6 = new C1592570rR6();
        C1588990rLK c1588990rLK = this.textConfig;
        View view = null;
        if (c1588990rLK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textConfig");
            c1588990rLK = null;
        }
        c1592570rR6.b = c1588990rLK;
        this.adapter = c1592570rR6;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(smoothLinearLayoutManager);
        C1592570rR6 c1592570rR62 = this.adapter;
        if (c1592570rR62 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1592570rR62 = null;
        }
        recyclerView.setAdapter(c1592570rR62);
        C1472090oIm c1472090oIm = this.spaceItemDecoration;
        if (c1472090oIm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spaceItemDecoration");
            c1472090oIm = null;
        }
        recyclerView.addItemDecoration(c1472090oIm);
        if (!C1581580r9N.LIZ.getValue().booleanValue()) {
            RecyclerView recyclerView2 = this.recyclerView;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView2 = null;
            }
            recyclerView2.setVerticalFadingEdgeEnabled(false);
        }
        recyclerView.addOnItemTouchListener(new RecyclerView.OnItemTouchListener() { // from class: X.0rRP
            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
                Intrinsics.checkNotNullParameter(rv, "rv");
                Intrinsics.checkNotNullParameter(e, "e");
                return true;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public void onRequestDisallowInterceptTouchEvent(boolean z) {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
            public void onTouchEvent(RecyclerView rv, MotionEvent e) {
                Intrinsics.checkNotNullParameter(rv, "rv");
                Intrinsics.checkNotNullParameter(e, "e");
            }
        });
        View view2 = this.btnClose;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnClose");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 770));
        View view3 = this.btnComplete;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnComplete");
        } else {
            view = view3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 771));
        configTrayArea();
        configSliderView();
        adjustPad();
    }

    private final void initMessageList() {
        IBaseUser iBaseUser = (IBaseUser) ((FlexModel) C21248617yr.LIZLLL(IBaseUser.class));
        iBaseUser.setNickName("用户昵称");
        RenderPiece renderPieceLJII = C1596190rWw.LJII(iBaseUser, null, true, false);
        RenderPiece renderPieceLJII2 = C1596190rWw.LJII(iBaseUser, null, false, false);
        C1587540rIz c1587540rIzLIZ = C1590890rOO.LIZ();
        C1586890rHw c1586890rHw = new C1586890rHw();
        c1586890rHw.LIZIZ(renderPieceLJII);
        c1586890rHw.LIZIZ(C1596190rWw.LJFF("评论内容"));
        c1586890rHw.LIZIZ = c1587540rIzLIZ;
        int i = 0;
        do {
            this.messages.add(c1586890rHw);
            i++;
        } while (i < 17);
        C1586890rHw c1586890rHw2 = new C1586890rHw();
        c1586890rHw2.LIZIZ(renderPieceLJII2);
        c1586890rHw2.LIZIZ(C1596190rWw.LJFF(" 关注了主播"));
        C1587540rIz c1587540rIzLIZ2 = C1590890rOO.LIZ();
        c1587540rIzLIZ2.LIZLLL = C1621630sBy.LJ(R.color.__res_0x7f061ff4);
        c1586890rHw2.LIZIZ = c1587540rIzLIZ2;
        this.messages.add(c1586890rHw2);
        C1586890rHw c1586890rHw3 = new C1586890rHw();
        c1586890rHw3.LIZIZ(renderPieceLJII);
        c1586890rHw3.LIZIZ(C1596190rWw.LJFF("送出摩天大厦 "));
        IImageModel iImageModel = (IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class));
        iImageModel.setUri("webcast/dbdf519c73851373747e13f92b114013.png");
        iImageModel.setUrls(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://p3-webcast.douyinpic.com/img/webcast/public_area_setting_gift.png~tplv-obj.image", "https://p6-webcast.douyinpic.com/img/webcast/public_area_setting_gift.png~tplv-obj.image", "https://p9-webcast.douyinpic.com/img/webcast/public_area_setting_gift.png~tplv-obj.image"}));
        iImageModel.setAvgColor("#DCF4FA");
        c1586890rHw3.LIZIZ(C1596190rWw.LIZJ("$*", iImageModel, UtilityKotlinExtentionsKt.LJIIJ(16), UtilityKotlinExtentionsKt.LJIIJ(16)));
        c1586890rHw3.LIZIZ(C1596190rWw.LJFF(" x1"));
        C1587540rIz c1587540rIzLIZ3 = C1590890rOO.LIZ();
        c1587540rIzLIZ3.LIZLLL = C1621630sBy.LJ(R.color.__res_0x7f061ff7);
        c1586890rHw3.LIZIZ = c1587540rIzLIZ3;
        this.messages.add(c1586890rHw3);
        FlexModel flexModel = (FlexModel) C21248617yr.LIZLLL(IImageModel.class);
        IImageModel iImageModel2 = (IImageModel) flexModel;
        iImageModel2.setUrls(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://p3-webcast.douyinpic.com/img/webcast/public_area_setting_user_grade_level.png~tplv-obj.image", "https://p6-webcast.douyinpic.com/img/webcast/public_area_setting_user_grade_level.png~tplv-obj.image", "https://p9-webcast.douyinpic.com/img/webcast/public_area_setting_user_grade_level.png~tplv-obj.image"}));
        iImageModel2.setImageType(1);
        iImageModel2.setHeight(16);
        iImageModel2.setWidth(32);
        IImageModel.IContent iContent = (IImageModel.IContent) ((FlexModel) C21248617yr.LIZLLL(IImageModel.IContent.class));
        iContent.setLevel(22L);
        iContent.setAccessibilityText("荣誉等级22级勋章");
        iImageModel2.setContent(iContent);
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(flexModel);
        C1586890rHw c1586890rHw4 = new C1586890rHw();
        c1586890rHw4.LIZIZ(C1596190rWw.LJII(iBaseUser, null, true, false));
        c1586890rHw4.LIZIZ(C1596190rWw.LJFF("评论内容"));
        c1586890rHw4.LIZIZ = c1587540rIzLIZ;
        c1586890rHw4.LJ(C1596180rWv.LIZIZ(listListOf));
        this.messages.add(c1586890rHw4);
        C1586890rHw c1586890rHw5 = new C1586890rHw();
        c1586890rHw5.LIZIZ(renderPieceLJII2);
        c1586890rHw5.LIZIZ(C1596190rWw.LJFF(" 来了"));
        C1587540rIz c1587540rIzLIZ4 = C1590890rOO.LIZ();
        c1587540rIzLIZ4.LIZLLL = C1621630sBy.LJ(R.color.__res_0x7f061ff9);
        c1586890rHw5.LIZIZ = c1587540rIzLIZ4;
        this.messages.add(c1586890rHw5);
    }

    @Override // X.InterfaceC1548905vA
    public void setCallback(C061M c061m) {
        this.callback = c061m;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        onCancel();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f120b9d);
        AbstractC1592620rRB abstractC1592620rRB = this.presenter;
        abstractC1592620rRB.LIZ = this;
        abstractC1592620rRB.LJFF();
    }

    public final void changeFontScale(float f) {
        C1588990rLK c1588990rLK = this.textConfig;
        C1588990rLK c1588990rLK2 = null;
        if (c1588990rLK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textConfig");
            c1588990rLK = null;
        }
        c1588990rLK.LJIIIIZZ = f;
        C1592570rR6 c1592570rR6 = this.adapter;
        if (c1592570rR6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1592570rR6 = null;
        }
        C1588990rLK c1588990rLK3 = this.textConfig;
        if (c1588990rLK3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textConfig");
        } else {
            c1588990rLK2 = c1588990rLK3;
        }
        c1592570rR6.b = c1588990rLK2;
        renderMessages(this.messages, new C15812060x(f));
    }

    @Override // X.InterfaceC1548905vA
    public void openDialog(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        try {
            if (!fragmentManager.isDestroyed() && !fragmentManager.isStateSaved()) {
                show(fragmentManager, "AnchorPublicScreenConfigDialog");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.sty3.ui.pub25", "opdi", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere("open AnchorPublicScreenConfigDialog failed", null, e);
        }
    }

    public final void updatePublicScreenHeight(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fake public screen use height: ");
        sb.append(i);
        String string = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(string, "string");
        ALogger.i("PublicScreenStyleSetting", string);
        RecyclerView recyclerView = this.recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i;
            RecyclerView recyclerView3 = this.recyclerView;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView3, layoutParams);
        }
        RecyclerView recyclerView4 = this.recyclerView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView2 = recyclerView4;
        }
        recyclerView2.scrollToPosition(CollectionsKt__CollectionsKt.getLastIndex(this.messages));
    }

    public PublicScreenStyleSettingDialog(DataCenter dataCenter, AbstractC1592620rRB presenter) {
        int iLJIIJ;
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.dataCenter = dataCenter;
        this.presenter = presenter;
        this.messages = new ArrayList();
        if (PadConfigUtils.LIZJ()) {
            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(64);
        } else {
            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(60);
        }
        this.defaultBottomMargin = iLJIIJ;
    }

    private final void renderMessages(final List<C1586890rHw> list, final InterfaceC1596510rXS interfaceC1596510rXS) {
        ((InterfaceC1419010mvA) Single.create(new SingleOnSubscribe() { // from class: X.0rR9
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<List<Spannable>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                final AtomicInteger atomicInteger = new AtomicInteger(list.size());
                C1589490rM8 c1589490rM8 = new C1589490rM8(interfaceC1596510rXS.getScale(), true, 1);
                List<C1586890rHw> list2 = list;
                InterfaceC1596510rXS interfaceC1596510rXS2 = interfaceC1596510rXS;
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    C1589500rM9.LIZJ((C1586890rHw) it.next(), new InterfaceC1589520rMB() { // from class: X.0rRi
                        @Override // X.InterfaceC1589520rMB
                        public final void LIZIZ(C1592980rRl rendResult) {
                            Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                        }

                        @Override // X.InterfaceC1589520rMB
                        public final void LIZ(IImageModel model) {
                            Intrinsics.checkNotNullParameter(model, "model");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("load imageFailed ");
                            sb.append(model);
                            ALogger.e("AnchorPublicScreenConfigDialog", StringBuilderCache.release(sb));
                            if (atomicInteger.decrementAndGet() == 0) {
                                emitter.onSuccess(copyOnWriteArrayList);
                            }
                        }

                        @Override // X.InterfaceC1589520rMB
                        public final void LIZLLL(C1592980rRl rendResult) {
                            Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                            List<ResourceInfo> listLIZ = C1592970rRk.LIZ(rendResult);
                            if (listLIZ != null) {
                                Iterator<ResourceInfo> it2 = listLIZ.iterator();
                                while (it2.hasNext()) {
                                    ALogger.e("AnchorPublicScreenConfigDialog", it2.next().LIZ.toString());
                                }
                            }
                            copyOnWriteArrayList.add(rendResult.LIZ);
                            if (atomicInteger.decrementAndGet() == 0) {
                                emitter.onSuccess(copyOnWriteArrayList);
                            }
                        }

                        @Override // X.InterfaceC1589520rMB
                        public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                            Intrinsics.checkNotNullParameter(spannable, "spannable");
                            Intrinsics.checkNotNullParameter(info, "info");
                            copyOnWriteArrayList.add(spannable);
                            if (atomicInteger.decrementAndGet() == 0) {
                                emitter.onSuccess(copyOnWriteArrayList);
                            }
                        }
                    }, new C1583080rBn(interfaceC1596510rXS2, c1589490rM8), false, 24);
                }
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this))).LIZJ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 854), 379), new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(295), 379));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        configViews();
        Integer num = (Integer) this.presenter.LIZIZ(AbstractC1592790rRS.class, Integer.TYPE);
        if (num != null) {
            updatePublicScreenHeight(num.intValue());
        }
        initMessageList();
        Float f = (Float) this.presenter.LIZIZ(AbstractC1592780rRR.class, Float.TYPE);
        if (f != null) {
            renderMessages(this.messages, new C15812060x(f.floatValue() * C1592520rR1.LIZLLL(true, false)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043 A[PHI: r0
      0x0043: PHI (r0v9 com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView) = 
      (r0v7 com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView)
      (r0v12 com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView)
     binds: [B:12:0x003b, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC1592640rRD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void disableStyleSetting(java.lang.Class<? extends X.AbstractC1592930rRg> r4, X.AbstractC1592930rRg r5, X.C0QQC r6) {
        /*
            r3 = this;
            java.lang.String r0 = "styleType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "defaultStyle"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Class<X.0rRS> r0 = X.AbstractC1592790rRS.class
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            r2 = 0
            if (r0 == 0) goto L31
            com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView r0 = r3.heightSlider
            if (r0 != 0) goto L43
            java.lang.String r0 = "heightSlider"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L21:
            r0 = 1
            r2.setDisable(r0)
            int r1 = r5.LIZ()
            r0 = 0
            r2.LIZIZ(r1, r0)
            r2.setDisableSettingCallback(r6)
        L30:
            return
        L31:
            java.lang.Class<X.0rRR> r0 = X.AbstractC1592780rRR.class
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L30
            com.bytedance.android.livesdk.interactivity.publicscreen.ui.PublicScreenConfigSliderView r0 = r3.fontSlider
            if (r0 != 0) goto L43
            java.lang.String r0 = "fontSlider"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L21
        L43:
            r2 = r0
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.publicscreen.stylesetting.ui.PublicScreenStyleSettingDialog.disableStyleSetting(java.lang.Class, X.0rRg, X.0QQC):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4089, viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bex);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.btnClose = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bgu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.btnComplete = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u4__res_0x7f0a8a6d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ykg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.fontSlider = (PublicScreenConfigSliderView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yki);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.heightSlider = (PublicScreenConfigSliderView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j1__res_0x7f0a443d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.giftTray1 = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j2a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.giftTray2 = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hq__res_0x7f0a35f7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.enterAnim = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.v3q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.toolbar = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
