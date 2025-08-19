package X;

import Y.ACListenerS42S0100000_4;
import Y.ASListenerS0S0101000_7;
import Y.ASListenerS3S0100000_7;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.perf.preload.PdpPreloadController;
import com.bytedance.android.shopping.anchorv4.productlist.ProductListManager;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderMediaModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.container.helper.PreloadLinearLayoutManager;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.container.helper.SnapOnScrollListener;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.HeadVideoAutoPlayController;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.layer.BgDecorLayer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Cqr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330580Cqr extends FrameLayout implements InterfaceC330490Cqi {
    public final InterfaceC330420Cqb a;
    public final C330900CrN b;
    public final C330910CrO c;
    public final C330940CrR d;
    public final C330920CrP e;
    public final C330790CrC f;
    public final C331430CsE g;
    public final View h;
    public Boolean i;
    public final TextView j;
    public View k;
    public final BgDecorLayer l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1472m;

    @Override // X.InterfaceC330490Cqi
    public final void LIZLLL(boolean z) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJ(int i, boolean z) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIIJ(boolean z) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIILJJIL() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIILL() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIIZILJ(int i, ImageInfo imageInfo, boolean z, int i2) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIJ() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIJJ(String str) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJJ() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJJI(int i) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void onDestroy() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void onPageSelected(int i) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void onPause() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void onResume() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIJJLI() {
        this.e.LIZ();
    }

    public final void LIZ() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        boolean z = C331160Crn.LIZ;
        if (C331160Crn.LJ && C331160Crn.LIZLLL) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = this.a.tH();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, marginLayoutParams);
            }
        }
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJJIFFI(boolean z) {
        this.e.LIZJ(z);
        LIZ();
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJFF(float f) {
        this.e.LJFF(f);
        View view = this.h;
        if (view != null) {
            view.setAlpha(1 - f);
        }
        LIZ();
    }

    private final void setIsFullScreenMode(boolean z) {
        if (z) {
            attachToRecyclerView(this.c);
        } else if (this.b.LJIILL()) {
            attachToRecyclerView(null);
        } else {
            attachToRecyclerView(this.c);
        }
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJJIJL(int i) {
        int i2 = ProductListManager.z;
        if (i > 0 && i < ProductListManager.z) {
            if (this.i == null) {
                this.i = Boolean.TRUE;
            }
            if (Intrinsics.areEqual(this.i, Boolean.TRUE)) {
                this.i = Boolean.FALSE;
                if (!this.b.LJIILL()) {
                    this.c.scrollBy(-1, 0);
                    this.c.scrollBy(1, 0);
                    return;
                }
                return;
            }
            return;
        }
        this.i = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.con.AnchorV4HeadV2View", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_container_AnchorV4HeadV2View_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIJI(int i, Boolean bool) {
        boolean z;
        LinearLayoutManager linearLayoutManager;
        if (i >= 0 && i < this.f.getItemCount()) {
            this.a.lL(Integer.valueOf(i));
            if (this.a.L9(null, Integer.valueOf(i))) {
                int iLJIIJJI = this.b.LJIIJJI(i, this.a.isExpanded());
                AnchorV4HeadV2VO anchorV4HeadV2VORS = this.a.rS();
                if (anchorV4HeadV2VORS != null && i == anchorV4HeadV2VORS.getLastScaleIndex()) {
                    z = true;
                } else {
                    z = false;
                }
                RecyclerView.LayoutManager layoutManager = this.c.getLayoutManager();
                if (layoutManager instanceof LinearLayoutManager) {
                    linearLayoutManager = (LinearLayoutManager) layoutManager;
                } else {
                    linearLayoutManager = null;
                }
                if (iLJIIJJI > 0 && iLJIIJJI < this.c.getWidth() && !z) {
                    if (linearLayoutManager != null) {
                        linearLayoutManager.scrollToPositionWithOffset(i, (this.c.getWidth() - iLJIIJJI) / 2);
                        return;
                    }
                    return;
                } else {
                    if (linearLayoutManager == null) {
                        return;
                    }
                    linearLayoutManager.scrollToPositionWithOffset(i, (this.c.getWidth() - iLJIIJJI) - this.b.LJII(i, this.a.isExpanded()));
                    return;
                }
            }
            this.c.scrollToPosition(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Cqu] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0CrR] */
    public C330580Cqr(final Context context, final InterfaceC330420Cqb headAbility) {
        View view;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        this.a = headAbility;
        C330900CrN c330900CrN = new C330900CrN(context, headAbility);
        this.b = c330900CrN;
        final C330910CrO c330910CrO = new C330910CrO(context, headAbility, c330900CrN);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c330910CrO, new FrameLayout.LayoutParams(-1, -2));
        PreloadLinearLayoutManager preloadLinearLayoutManager = new PreloadLinearLayoutManager(context, c330910CrO.getHeadAbility());
        preloadLinearLayoutManager.setOrientation(0);
        c330910CrO.setLayoutManager(preloadLinearLayoutManager);
        ViewCompat.setNestedScrollingEnabled(c330910CrO, false);
        this.c = c330910CrO;
        ?? r6 = new C344320DVb(c330910CrO, headAbility) { // from class: X.0CrR
            public final C330910CrO LIZLLL;

            @Override // X.C344320DVb, androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
            public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
                Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
                if (this.LIZ.LJFF()) {
                    View viewFindSnapView = super.findSnapView(layoutManager);
                    if (this.LIZLLL.LJJ(false) && this.LIZLLL.getChildCount() > 0) {
                        View childAt = this.LIZLLL.getChildAt(r1.getChildCount() - 1);
                        if (childAt.getX() < this.LIZLLL.getWidth() - (childAt.getWidth() / 2.0f)) {
                            return childAt;
                        }
                    }
                    return viewFindSnapView;
                }
                View viewLIZ = LIZ(layoutManager);
                if (this.LIZLLL.LJJ(false) && this.LIZLLL.getChildCount() > 0) {
                    View childAt2 = this.LIZLLL.getChildAt(r1.getChildCount() - 1);
                    if (childAt2.getX() < this.LIZLLL.getWidth() - (childAt2.getWidth() / 2.0f)) {
                        return childAt2;
                    }
                }
                return viewLIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(headAbility);
                Intrinsics.checkNotNullParameter(c330910CrO, "recyclerView");
                Intrinsics.checkNotNullParameter(headAbility, "headAbilityNeeded");
                this.LIZLLL = c330910CrO;
                c330910CrO.setPagerSnapHelper(this);
            }

            @Override // X.C344320DVb, androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
            public final int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View targetView) {
                int lastScaleIndex;
                Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
                Intrinsics.checkNotNullParameter(targetView, "targetView");
                if (this.LIZ.RP() == 1 && !this.LIZ.ob()) {
                    int[] iArr = new int[2];
                    AnchorV4HeadV2VO anchorV4HeadV2VORS = this.LIZ.rS();
                    if (anchorV4HeadV2VORS != null && (lastScaleIndex = anchorV4HeadV2VORS.getLastScaleIndex()) > 0 && (layoutManager instanceof LinearLayoutManager) && layoutManager.getPosition(targetView) == lastScaleIndex) {
                        iArr[0] = (layoutManager.getDecoratedRight(targetView) - UIUtils.getScreenWidth(this.LIZLLL.getContext())) + C357840Dtj.LIZIZ(12);
                        iArr[1] = 0;
                        return iArr;
                    }
                    return super.calculateDistanceToFinalSnap(layoutManager, targetView);
                }
                return super.calculateDistanceToFinalSnap(layoutManager, targetView);
            }
        };
        this.d = r6;
        this.e = new C330920CrP(headAbility, c330910CrO, c330900CrN, r6);
        C330790CrC c330790CrC = new C330790CrC(c330900CrN, headAbility, c330910CrO);
        this.f = c330790CrC;
        C331430CsE c331430CsE = new C331430CsE(context, headAbility);
        this.g = c331430CsE;
        headAbility.setRecyclerView(c330910CrO);
        this.k = c330910CrO.getChildAt(0);
        c330910CrO.addOnScrollListener(new SnapOnScrollListener(r6, new InterfaceC330850CrI() { // from class: X.0Cqu
            @Override // X.InterfaceC330850CrI
            public final void LIZ(int i) {
                C330460Cqf c330460CqfR7 = this.LIZ.a.r7();
                if (this.LIZ.f.getItemViewType(i) == 2 && i > 0) {
                    i--;
                }
                c330460CqfR7.onPageSelected(i);
            }
        }));
        c330910CrO.addOnScrollListener(new ASListenerS3S0100000_7(this, 43));
        addView(c330910CrO);
        c330910CrO.setAdapter(c330790CrC);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c331430CsE, new FrameLayout.LayoutParams(-1, -1));
        addView(c331430CsE);
        headAbility.r7().LJIILLIIL(this);
        setIsFullScreenMode(headAbility.LQ());
        if (!headAbility.LQ() && !C335370Cya.LIZ()) {
            ImageView imageView = new ImageView(context);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C357840Dtj.LIZ(28), C357840Dtj.LIZ(28));
            layoutParams.gravity = 53;
            layoutParams.rightMargin = C357840Dtj.LIZ(12);
            layoutParams.topMargin = C357840Dtj.LIZ(12);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setImageResource(R.drawable.__res_0x7f0810d7);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS42S0100000_4(this, 627));
            this.h = imageView;
            addView(imageView);
        }
        if (C324610ChE.LIZ) {
            TextView textView = new TextView(context);
            this.j = textView;
            textView.setBackgroundColor(-65536);
            C337470D4s.LJIIIIZZ(10, textView);
            textView.setTextColor(-1);
            textView.setAlpha(0.7f);
            textView.setText("NewHead");
            if (C334320Cwt.LJI) {
                textView.setText("NewHead(NSV)");
            }
            int iLIZ = C357840Dtj.LIZ(2);
            textView.setPadding(iLIZ, iLIZ, iLIZ, iLIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(textView, new View.OnLongClickListener() { // from class: X.0B7i
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view2);
                    }
                    OperateMonitor.onLongClick(view2, ViewOnLongClickListenerC287190B7i.class.getName());
                    return LIZ(this, view2);
                }

                public static boolean LIZ(ViewOnLongClickListenerC287190B7i viewOnLongClickListenerC287190B7i, View view2) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC287190B7i.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.con.AnchorV4HeadV2View$5$2", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_container_AnchorV4HeadV2View$5$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    viewOnLongClickListenerC287190B7i.getClass();
                    PdpPreloadController.LJ = !PdpPreloadController.LJ;
                    HeadVideoAutoPlayController headVideoAutoPlayController = HeadVideoAutoPlayController.LIZ;
                    HeadVideoAutoPlayController.LIZJ = 0L;
                    HeadVideoAutoPlayController.LIZLLL.clear();
                    HeadVideoAutoPlayController.LJ();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, "视频缓存已清理", 0));
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 19;
            addView(textView, layoutParams2);
        }
        AnchorV4VM anchorV4VM = headAbility.getAnchorV4VM();
        if (anchorV4VM != null && anchorV4VM.H3 && (view = this.h) != null) {
            view.setVisibility(8);
        }
        if (C331160Crn.LJ) {
            this.l = new BgDecorLayer(headAbility, c330910CrO, true, false, 8);
        }
        final C330570Cqq c330570CqqZB = headAbility.ZB();
        RecyclerView recyclerView = c330570CqqZB.LIZ.getRecyclerView();
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new ASListenerS0S0101000_7(c330570CqqZB, 0));
        }
        c330570CqqZB.LIZ.r7().LJIILLIIL(new InterfaceC330490Cqi() { // from class: X.0Cqh
            public final int a;

            @Override // X.InterfaceC330490Cqi
            public final void LIZLLL(boolean z) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJ(int i, boolean z) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJFF(float f) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJI(boolean z) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIIIIZZ() {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIIJ(boolean z) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIILJJIL() {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIILL() {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIJ() {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIJI(int i, Boolean bool) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIJJ(String str) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIJJLI() {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJJ() {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJJI(int i) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJJIFFI(boolean z) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJJIJL(int i) {
            }

            @Override // X.InterfaceC330490Cqi
            public final void onDestroy() {
            }

            @Override // X.InterfaceC330490Cqi
            public final void onPause() {
            }

            @Override // X.InterfaceC330490Cqi
            public final void onResume() {
            }

            {
                this.a = this.b.LIZ.getCurrentPosition();
            }

            @Override // X.InterfaceC330490Cqi
            public final void onPageSelected(int i) {
                boolean z;
                int i2;
                List<HeaderContentModel> cells;
                HeaderContentModel headerContentModel;
                HeaderMediaModel media;
                ECUrlModel imageUrl;
                String firstUrl;
                if (i > this.a) {
                    z = true;
                } else {
                    z = false;
                }
                int iLJ = C337140D3l.LIZIZ.LJ();
                for (int i3 = 0; i3 < iLJ; i3++) {
                    C330570Cqq c330570Cqq = this.b;
                    if (z) {
                        i2 = i + 1 + i3;
                    } else {
                        i2 = (i - 1) - i3;
                    }
                    AnchorV4HeadV2VO anchorV4HeadV2VORS = c330570Cqq.LIZ.rS();
                    if (anchorV4HeadV2VORS != null && (cells = anchorV4HeadV2VORS.getCells()) != null && (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(cells, i2)) != null && (media = headerContentModel.getMedia()) != null && (imageUrl = media.getImageUrl()) != null && (firstUrl = imageUrl.getFirstUrl()) != null) {
                        C1886380z4z.LJII.getClass();
                        ImageExtensionsKt.LJJIFFI(null, null, C612440NtP.LIZ("ec_product_header_image"), firstUrl, null, Priority.IMMEDIATE, null, null, true);
                    }
                }
            }

            @Override // X.InterfaceC330490Cqi
            public final void LJIIZILJ(int i, ImageInfo imageInfo, boolean z, int i2) throws JSONException {
                C330590Cqs c330590CqsLIZ = this.b.LIZ(i);
                Long lValueOf = Long.valueOf(System.currentTimeMillis());
                if (c330590CqsLIZ.LIZJ == null) {
                    c330590CqsLIZ.LIZJ = lValueOf;
                }
                c330590CqsLIZ.LIZ();
            }
        });
    }
}
