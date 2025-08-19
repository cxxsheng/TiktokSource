package com.bytedance.android.livesdk.ktvimpl.mv.opus;

import X.AbstractC654630PfG;
import X.AnonymousClass0417;
import X.C0PWQ;
import X.C0PXA;
import X.C1621630sBy;
import X.C2276608pF;
import X.C442650HHg;
import X.C650640PXf;
import X.C654540Pf7;
import X.C654560Pf9;
import X.C654580PfB;
import X.C654590PfC;
import X.C654600PfD;
import X.C654640PfH;
import X.C654670PfK;
import X.InterfaceC650590PXa;
import X.InterfaceC654650PfI;
import X.InterfaceC654660PfJ;
import Y.ACListenerS42S0100000_4;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment;
import com.bytedance.android.live.ktv.common.view.CommomKtvButton;
import com.bytedance.android.livesdk.ktvimpl.mv.KtvMvPlayer;
import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.bytedance.android.livesdk.message.model.KtvTypetv;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS635S0200000_15;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS952S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes8.dex */
public final class OpusPreviewDialog extends BaseKtvDialogFragment implements InterfaceC654650PfI<KtvMVInfo> {
    public static final C654670PfK Companion = new Object() { // from class: X.0PfK
    };
    public Function3<? super String, ? super Boolean, ? super Boolean, Unit> chooseMvListener;
    public FrameLayout contentArea;
    public FrameLayout controlArea;
    public final InterfaceC650590PXa currentOpusModel;
    public Function2<? super Integer, ? super Boolean, Unit> dialogExposureListener;
    public AnonymousClass0417 errorView;
    public boolean forbidMvSelect;
    public Function0<Unit> lastSelectedCb;
    public final int maxOfficialCount;
    public C654560Pf9<KtvMVInfo> officialMvCoverPreViewList;
    public C654560Pf9<KtvMVInfo> opusMvCoverPreViewList;
    public final ArrayList<C654600PfD> opusPreviewVHList;
    public final C0PXA opusServie;
    public Function1<? super C0PWQ, Boolean> playImmediatelyChecker;
    public final KtvMvPlayer player;
    public AbstractC654630PfG<KtvMVInfo> playingOpusVh;
    public View previewBtn;
    public Function2<? super String, ? super Boolean, Unit> previewExposureListener;
    public final InterfaceC654660PfJ<KtvMVInfo> previewListViewHolderProvider;
    public View selectedBtn;
    public Pair<Integer, KtvMVInfo> selectedOpusPair;
    public AbstractC654630PfG<KtvMVInfo> selectedOpusVh;
    public final C0PWQ songInfo;
    public C650640PXf vm;

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment
    public String getFragmentTag() {
        return "MvCoverPreviewDialog";
    }

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment
    public int getLayoutId() {
        return 0;
    }

    public final Function3<String, Boolean, Boolean, Unit> getChooseMvListener() {
        return this.chooseMvListener;
    }

    public final InterfaceC650590PXa getCurrentOpusModel() {
        return this.currentOpusModel;
    }

    public final Function2<Integer, Boolean, Unit> getDialogExposureListener() {
        return this.dialogExposureListener;
    }

    public final Function0<Unit> getLastSelectedCb() {
        return this.lastSelectedCb;
    }

    public final int getMaxOfficialCount() {
        return this.maxOfficialCount;
    }

    public final C654560Pf9<KtvMVInfo> getOfficialMvCoverPreViewList() {
        return this.officialMvCoverPreViewList;
    }

    public final C654560Pf9<KtvMVInfo> getOpusMvCoverPreViewList() {
        return this.opusMvCoverPreViewList;
    }

    public final C0PXA getOpusServie() {
        return this.opusServie;
    }

    public final Function1<C0PWQ, Boolean> getPlayImmediatelyChecker() {
        return this.playImmediatelyChecker;
    }

    public final KtvMvPlayer getPlayer() {
        return this.player;
    }

    public final Function2<String, Boolean, Unit> getPreviewExposureListener() {
        return this.previewExposureListener;
    }

    public final InterfaceC654660PfJ<KtvMVInfo> getPreviewListViewHolderProvider() {
        return this.previewListViewHolderProvider;
    }

    public final C0PWQ getSongInfo() {
        return this.songInfo;
    }

    public final C650640PXf getVm() {
        C650640PXf c650640PXf = this.vm;
        if (c650640PXf != null) {
            return c650640PXf;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vm");
        return null;
    }

    public final void getNewMvList() {
        C650640PXf.Yk1(getVm(), true, false, new ALambdaS952S0100000_15(this, 82), 2);
    }

    public final C650640PXf initViewModel() {
        return (C650640PXf) ViewModelProviders.of(this, new ViewModelProvider.Factory() { // from class: X.0PY1
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                return new C650640PXf(this.a.getOpusServie(), this.a.getSongInfo());
            }
        }).get(C650640PXf.class);
    }

    public final void showErrorView() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        AnonymousClass0417 anonymousClass0417 = this.errorView;
        if (anonymousClass0417 == null) {
            anonymousClass0417 = new AnonymousClass0417(context);
            FrameLayout frameLayout = this.contentArea;
            if (frameLayout != null) {
                frameLayout.addView(anonymousClass0417, new ViewGroup.LayoutParams(-1, -1));
            }
        }
        this.errorView = anonymousClass0417;
        anonymousClass0417.setVisibility(0);
        AnonymousClass0417 anonymousClass04172 = this.errorView;
        if (anonymousClass04172 != null) {
            anonymousClass04172.setRetryCallback(new ALambdaS846S0100000_15(this, 483));
        }
    }

    @Override // com.bytedance.android.live.ktv.common.view.BaseKtvDialogFragment
    public View getContentView() {
        final Context context = getContext();
        if (context == null) {
            return null;
        }
        setVm(initViewModel());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setBackgroundResource(R.drawable.__res_0x7f084e4e);
        linearLayout.addView(getTitleView(context));
        FrameLayout frameLayout = new FrameLayout(context);
        this.contentArea = frameLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -2));
        C654580PfB c654580PfB = new C654580PfB(context, getVm());
        C654540Pf7 c654540Pf7 = new C654540Pf7(context, c654580PfB.LIZ, this.previewListViewHolderProvider, this, new ALambdaS540S0200000_15(c654580PfB, this, 60));
        this.officialMvCoverPreViewList = c654540Pf7;
        c654580PfB.LIZ(c654540Pf7);
        final InterfaceC654660PfJ<KtvMVInfo> interfaceC654660PfJ = this.previewListViewHolderProvider;
        C654560Pf9<KtvMVInfo> c654560Pf9 = new C654560Pf9<KtvMVInfo>(context, interfaceC654660PfJ, this) { // from class: X.0Pf8
            public FrameLayout LJII;
            public LinearLayout LJIIIIZZ;

            @Override // X.C654560Pf9, X.InterfaceC656580PiP
            public final View LIZJ() {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                FrameLayout frameLayout2 = new FrameLayout(this.LIZ);
                this.LJII = frameLayout2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, new ViewGroup.MarginLayoutParams(-1, -2));
                ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.bottomMargin = C1621630sBy.LIZJ(85.0f);
                }
                frameLayout2.addView(super.LIZJ());
                return frameLayout2;
            }

            @Override // X.C654560Pf9
            public final View LJ() {
                FrameLayout frameLayout2 = this.LJFF;
                if (frameLayout2 == null) {
                    FrameLayout frameLayout3 = new FrameLayout(this.LIZ);
                    this.LJFF = frameLayout3;
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.topMargin = C1621630sBy.LIZJ(8.0f);
                    layoutParams.bottomMargin = C1621630sBy.LIZJ(8.0f);
                    layoutParams.leftMargin = C1621630sBy.LIZJ(10.0f);
                    layoutParams.rightMargin = C1621630sBy.LIZJ(10.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, layoutParams);
                    TextView textView = new TextView(frameLayout3.getContext());
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 19;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
                    textView.setText(R.string.__res_0x7f119e7c);
                    textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                    textView.setTextSize(1, 14.0f);
                    frameLayout3.addView(textView);
                    TextView textView2 = new TextView(frameLayout3.getContext());
                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams3.gravity = 21;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams3);
                    textView2.setText(R.string.__res_0x7f119e7d);
                    textView2.setTextColor(-7829368);
                    textView2.setTextSize(1, 12.0f);
                    frameLayout3.addView(textView2);
                    return frameLayout3;
                }
                return frameLayout2;
            }

            @Override // X.C654560Pf9, X.InterfaceC656580PiP
            public final void LIZIZ(List<KtvMVInfo> list) {
                Integer numValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateMvList:");
                if (list != null) {
                    numValueOf = Integer.valueOf(list.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                ALogger.i("OpusPreViewList", StringBuilderCache.release(sb));
                if (list != null && !list.isEmpty()) {
                    LinearLayout linearLayout2 = this.LJIIIIZZ;
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(8);
                    }
                    C654570PfA<T> c654570PfA = this.LJ;
                    if (c654570PfA != 0) {
                        c654570PfA.d = list;
                        c654570PfA.notifyDataSetChanged();
                        return;
                    }
                    return;
                }
                Context context2 = this.LIZ;
                if (context2 == null) {
                    return;
                }
                LinearLayout linearLayout3 = this.LJIIIIZZ;
                if (linearLayout3 == null) {
                    linearLayout3 = new LinearLayout(context2);
                    linearLayout3.setOrientation(1);
                    FrameLayout frameLayout2 = this.LJII;
                    if (frameLayout2 != null) {
                        frameLayout2.addView(linearLayout3, new ViewGroup.LayoutParams(-1, -2));
                    }
                }
                this.LJIIIIZZ = linearLayout3;
                linearLayout3.setVisibility(0);
                View view = new View(context2);
                view.setBackgroundResource(R.drawable.__res_0x7f086780);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C1621630sBy.LIZJ(155.0f), C1621630sBy.LIZJ(103.0f));
                layoutParams.gravity = 1;
                layoutParams.topMargin = C1621630sBy.LIZJ(10.0f);
                layoutParams.bottomMargin = C1621630sBy.LIZJ(10.0f);
                linearLayout3.addView(view, layoutParams);
                TextView textView = new TextView(context2);
                textView.setTextSize(1, 14.0f);
                textView.setTextColor(-7829368);
                textView.setGravity(17);
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119e7a));
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams2.gravity = 1;
                linearLayout3.addView(textView, layoutParams2);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, interfaceC654660PfJ, this);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(interfaceC654660PfJ, "vhProvider");
            }
        };
        this.opusMvCoverPreViewList = c654560Pf9;
        c654580PfB.LIZ(c654560Pf9);
        NestedScrollView nestedScrollViewLIZIZ = c654580PfB.LIZIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(nestedScrollViewLIZIZ, new ViewGroup.LayoutParams(-1, C1621630sBy.LIZJ(550.0f)));
        FrameLayout frameLayout2 = this.contentArea;
        if (frameLayout2 != null) {
            frameLayout2.addView(nestedScrollViewLIZIZ);
        }
        View controlArea = getControlArea();
        if (controlArea != null) {
            frameLayout.addView(controlArea);
        }
        linearLayout.addView(frameLayout);
        return linearLayout;
    }

    public View getControlArea() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.controlArea = frameLayout;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, C1621630sBy.LIZJ(85.0f));
        layoutParams.gravity = 80;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        frameLayout.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        TextView textView = new TextView(context);
        textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119eac));
        textView.setTextColor(-1);
        this.previewBtn = textView;
        textView.setTextSize(1, 15.0f);
        int iLIZJ = C1621630sBy.LIZJ(5.0f);
        textView.setPadding(iLIZJ, iLIZJ, iLIZJ, iLIZJ);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 19;
        layoutParams2.leftMargin = C1621630sBy.LIZJ(10.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS42S0100000_4(this, 29));
        frameLayout.addView(textView);
        CommomKtvButton commomKtvButton = new CommomKtvButton(context, null);
        commomKtvButton.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119ea8));
        this.selectedBtn = commomKtvButton;
        commomKtvButton.setTextSize(1, 15.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commomKtvButton, new ACListenerS42S0100000_4(this, 30));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(C1621630sBy.LIZJ(140.0f), C1621630sBy.LIZJ(38.0f));
        layoutParams3.gravity = 21;
        layoutParams3.rightMargin = C1621630sBy.LIZJ(10.0f);
        frameLayout.addView(commomKtvButton, layoutParams3);
        return frameLayout;
    }

    public final void setChooseMvListener(Function3<? super String, ? super Boolean, ? super Boolean, Unit> function3) {
        this.chooseMvListener = function3;
    }

    public final void setDialogExposureListener(Function2<? super Integer, ? super Boolean, Unit> function2) {
        this.dialogExposureListener = function2;
    }

    public final void setLastSelectedCb(Function0<Unit> function0) {
        this.lastSelectedCb = function0;
    }

    public final void setOfficialMvCoverPreViewList(C654560Pf9<KtvMVInfo> c654560Pf9) {
        this.officialMvCoverPreViewList = c654560Pf9;
    }

    public final void setOpusMvCoverPreViewList(C654560Pf9<KtvMVInfo> c654560Pf9) {
        this.opusMvCoverPreViewList = c654560Pf9;
    }

    public final void setPlayImmediatelyChecker(Function1<? super C0PWQ, Boolean> function1) {
        this.playImmediatelyChecker = function1;
    }

    public final void setPreviewExposureListener(Function2<? super String, ? super Boolean, Unit> function2) {
        this.previewExposureListener = function2;
    }

    public final void setVm(C650640PXf c650640PXf) {
        Intrinsics.checkNotNullParameter(c650640PXf, "<set-?>");
        this.vm = c650640PXf;
    }

    public final void forbidMvSelected(boolean z) {
        float f;
        if (this.forbidMvSelect == z) {
            return;
        }
        View view = this.previewBtn;
        float f2 = 0.4f;
        if (view != null) {
            if (z) {
                f = 0.4f;
            } else {
                f = 1.0f;
            }
            view.setAlpha(f);
        }
        View view2 = this.selectedBtn;
        if (view2 != null) {
            if (!z) {
                f2 = 1.0f;
            }
            view2.setAlpha(f2);
        }
        this.forbidMvSelect = z;
    }

    public View getTitleView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setHorizontalGravity(17);
        TextView textView = new TextView(context);
        textView.setText(R.string.__res_0x7f11a772);
        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        textView.setTextSize(1, 16.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        layoutParams.topMargin = C1621630sBy.LIZJ(13.0f);
        layoutParams.bottomMargin = C1621630sBy.LIZJ(13.0f);
        linearLayout.addView(textView, layoutParams);
        View view = new View(context);
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E3E3E5"));
        linearLayout.addView(view, new LinearLayout.LayoutParams(-1, 1));
        return linearLayout;
    }

    public void onPreview(KtvMVInfo info) {
        String downloadUrl;
        Intrinsics.checkNotNullParameter(info, "info");
        Context context = getContext();
        if (context == null || (downloadUrl = info.getDownloadUrl()) == null) {
            return;
        }
        C654590PfC c654590PfC = new C654590PfC();
        c654590PfC.LIZJ = new C654640PfH(info.getCoverUrl(), downloadUrl);
        KtvMvPlayer playerClient = this.player;
        Intrinsics.checkNotNullParameter(playerClient, "playerClient");
        c654590PfC.LIZIZ = playerClient;
        c654590PfC.LJ(context, new ALambdaS835S0100000_4(this, 40)).show(context);
        Function2<? super String, ? super Boolean, Unit> function2 = this.previewExposureListener;
        if (function2 != null) {
            function2.invoke(info.getVideoId(), Boolean.valueOf(info.isOfficial()));
        }
    }

    public final void showPlayingCoverUI(boolean z, AbstractC654630PfG<KtvMVInfo> abstractC654630PfG) {
        C654600PfD c654600PfD;
        C654600PfD c654600PfD2;
        AbstractC654630PfG<KtvMVInfo> abstractC654630PfG2 = this.playingOpusVh;
        if ((abstractC654630PfG2 instanceof C654600PfD) && (c654600PfD2 = (C654600PfD) abstractC654630PfG2) != null) {
            c654600PfD2.k2();
        }
        if ((abstractC654630PfG instanceof C654600PfD) && (c654600PfD = (C654600PfD) abstractC654630PfG) != null) {
            c654600PfD.l2(z);
        }
        this.playingOpusVh = abstractC654630PfG;
    }

    @Override // X.InterfaceC654650PfI
    public boolean checkVHSelected(int i, KtvMVInfo info) {
        KtvMVInfo second;
        Intrinsics.checkNotNullParameter(info, "info");
        Pair<Integer, KtvMVInfo> pair = this.selectedOpusPair;
        if (pair != null && pair.getFirst().intValue() == i) {
            Pair<Integer, KtvMVInfo> pair2 = this.selectedOpusPair;
            if (pair2 != null) {
                second = pair2.getSecond();
            } else {
                second = null;
            }
            if (Intrinsics.areEqual(second, info)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public OpusPreviewDialog(C0PXA opusServie, C0PWQ songInfo) {
        Intrinsics.checkNotNullParameter(opusServie, "opusServie");
        Intrinsics.checkNotNullParameter(songInfo, "songInfo");
        this.opusServie = opusServie;
        this.songInfo = songInfo;
        Application applicationLIZ = C442650HHg.LIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
        KtvMvPlayer ktvMvPlayer = new KtvMvPlayer(applicationLIZ, null);
        ktvMvPlayer.setLooping(true);
        ktvMvPlayer.LJIILLIIL().setIsMute(true);
        this.player = ktvMvPlayer;
        this.currentOpusModel = opusServie.LJII(songInfo.LIZ, songInfo.LIZIZ);
        this.opusPreviewVHList = new ArrayList<>();
        this.previewListViewHolderProvider = new InterfaceC654660PfJ<KtvMVInfo>() { // from class: com.bytedance.android.livesdk.ktvimpl.mv.opus.OpusPreviewDialog$previewListViewHolderProvider$1
            @Override // X.InterfaceC654660PfJ
            public final AbstractC654630PfG<KtvMVInfo> LIZ(FrameLayout itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                C654600PfD c654600PfD = new C654600PfD(itemView, new ALambdaS635S0200000_15(this.LIZ, itemView, 2));
                this.LIZ.opusPreviewVHList.add(c654600PfD);
                return c654600PfD;
            }
        };
        this.maxOfficialCount = 3;
    }

    public void onChoosePlay(AbstractC654630PfG<KtvMVInfo> vh, boolean z) {
        KtvMVInfo second;
        Intrinsics.checkNotNullParameter(vh, "vh");
        Pair<Integer, KtvMVInfo> pair = this.selectedOpusPair;
        if (pair != null) {
            second = pair.getSecond();
        } else {
            second = null;
        }
        if (Intrinsics.areEqual(second, this.currentOpusModel.LJII().getValue())) {
            return;
        }
        Function1<? super C0PWQ, Boolean> function1 = this.playImmediatelyChecker;
        boolean z2 = false;
        if (function1 != null && function1.invoke(this.songInfo).booleanValue()) {
            z2 = true;
        }
        if (second != null) {
            this.opusServie.LJIIIZ(this.songInfo, second.getVideoId(), second.getKtvMVType(), z2);
            Function3<? super String, ? super Boolean, ? super Boolean, Unit> function3 = this.chooseMvListener;
            if (function3 != null) {
                function3.invoke(second.getVideoId(), Boolean.valueOf(second.isOfficial()), Boolean.valueOf(z));
            }
        }
        if (z2) {
            dismiss();
        }
    }

    public void onMvInfoListUpdate(List<KtvMVInfo> infoList, int i) {
        Intrinsics.checkNotNullParameter(infoList, "infoList");
        if (i == KtvTypetv.KTVMVType_OFFICIAl.ordinal()) {
            if (!infoList.isEmpty()) {
                List<KtvMVInfo> list = infoList;
                KtvMVInfo value = this.currentOpusModel.LJII().getValue();
                List<KtvMVInfo> list2 = list;
                if (value != null) {
                    list2 = list;
                    if (value.isOfficial()) {
                        list2 = list;
                        if (!infoList.contains(value)) {
                            ArrayList arrayList = new ArrayList(infoList);
                            arrayList.add(0, value);
                            CollectionsKt__MutableCollectionsKt.removeLast(arrayList);
                            list2 = arrayList;
                        }
                    }
                }
                C654560Pf9<KtvMVInfo> c654560Pf9 = this.officialMvCoverPreViewList;
                if (c654560Pf9 != null) {
                    c654560Pf9.LIZIZ(list2.subList(0, Math.min(this.maxOfficialCount, list2.size())));
                    return;
                }
                return;
            }
            return;
        }
        C654560Pf9<KtvMVInfo> c654560Pf92 = this.opusMvCoverPreViewList;
        if (c654560Pf92 == null) {
            return;
        }
        c654560Pf92.LIZIZ(infoList);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        getVm().b.observe(this, new C2276608pF(new ALambdaS899S0100000_15(this, 657)));
        getVm().c.observe(this, new C2276608pF(new ALambdaS899S0100000_15(this, 658)));
        this.currentOpusModel.LJII().observe(this, new C2276608pF(new ALambdaS899S0100000_15(this, 659)));
        getNewMvList();
    }

    @Override // X.InterfaceC654650PfI
    public /* bridge */ /* synthetic */ void onMvClick(int i, KtvMVInfo ktvMVInfo, AbstractC654630PfG<KtvMVInfo> abstractC654630PfG, Function0 function0) {
        onMvClick2(i, ktvMVInfo, abstractC654630PfG, (Function0<Unit>) function0);
    }

    /* renamed from: onMvClick, reason: avoid collision after fix types in other method */
    public void onMvClick2(int i, KtvMVInfo info, AbstractC654630PfG<KtvMVInfo> vh, Function0<Unit> unSelectedCb) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(unSelectedCb, "unSelectedCb");
        Function0<Unit> function0 = this.lastSelectedCb;
        if (function0 != null) {
            function0.invoke();
        }
        this.selectedOpusVh = vh;
        this.lastSelectedCb = unSelectedCb;
        this.selectedOpusPair = new Pair<>(Integer.valueOf(i), info);
        forbidMvSelected(Intrinsics.areEqual(info, this.currentOpusModel.LJII().getValue()));
    }
}
