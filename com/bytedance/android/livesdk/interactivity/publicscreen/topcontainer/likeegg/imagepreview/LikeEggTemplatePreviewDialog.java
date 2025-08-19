package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.imagepreview;

import X.AbstractC1443570nYm;
import X.AnonymousClass0701;
import X.C07JV;
import X.C0XNL;
import X.C1254790ieI;
import X.C1263904qI;
import X.C1608130rqC;
import X.C1608240rqN;
import X.C1865307Ce;
import X.C21248617yr;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC1162704Zy;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS119S0100000_32;
import Y.ASListenerS21S0100000_32;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.TextView;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.data.TemplatePhotoJumpDetail;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.EasterEggAnimationDialog;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.utils.LikeEggHelper;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LikeEggTemplatePreviewDialog extends CommonStandardBottomDialog {
    public static final C1608240rqN Companion = new C1608240rqN();
    public CompositeDisposable cd;
    public View clickOutside;
    public DataCenter dataCenter;
    public View dialogRoot;
    public boolean hasCreated;
    public boolean hasDismissed;
    public int imageWidth;
    public IImageModel mBackground;
    public View mCloseBtn;
    public int mCurrentImageIndex;
    public HSImageView mDialogBackground;
    public TextView mDialogTitle;
    public TextView mImagePickButton;
    public TextView mImageSaveButton;
    public List<TemplatePhotoJumpDetail.TemplateInfo> mImages;
    public final Lazy mLayoutManager$delegate;
    public Function2<? super Integer, ? super Function0<Unit>, Unit> mPickAction;
    public RecyclerView mRecyclerView;
    public Function2<? super IImageModel, ? super Integer, Unit> mSaveAction;
    public TextView mTemplateAuthor;
    public String mTitle;

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public boolean shouldDisableSlide() {
        return true;
    }

    public final boolean getHasCreated() {
        return this.hasCreated;
    }

    public final boolean getHasDismissed() {
        return this.hasDismissed;
    }

    public final int getImageWidth() {
        return this.imageWidth;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        if (PadConfigUtils.LIZJ()) {
            return R.layout.__res_0x7f0d3ef3;
        }
        return R.layout.__res_0x7f0d3ef2;
    }

    public final LikeEggTemplatePreviewDialog$mLayoutManager$2$1 getMLayoutManager() {
        return (LikeEggTemplatePreviewDialog$mLayoutManager$2$1) this.mLayoutManager$delegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, android.app.Dialog
    public void show() {
        ALogger.d("LikeEggTemplatePreviewDialog", "start show");
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_imagepreview_LikeEggTemplatePreviewDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (!this.hasDismissed) {
            this.hasDismissed = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("likeEggDialogCount decrement: ");
            EasterEggAnimationDialog.Companion.getClass();
            sb.append(EasterEggAnimationDialog.likeEggDialogCount.decrementAndGet());
            ALogger.d("LikeEggTemplatePreviewDialog", StringBuilderCache.release(sb));
        }
        this.cd.dispose();
        super.dismiss();
    }

    private final void initRecyclerView() {
        final RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            C1263904qI c1263904qI = new C1263904qI();
            List<IImageModel> list = c1263904qI.a;
            List<TemplatePhotoJumpDetail.TemplateInfo> list2 = this.mImages;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                Object objLIZLLL = ((TemplatePhotoJumpDetail.TemplateInfo) it.next()).templatePhoto;
                if (objLIZLLL == null) {
                    objLIZLLL = C21248617yr.LIZLLL(IImageModel.class);
                }
                arrayList.add(objLIZLLL);
            }
            ((ArrayList) list).addAll(arrayList);
            c1263904qI.b = new ALambdaS969S0100000_32(this, 96);
            recyclerView.setAdapter(c1263904qI);
            recyclerView.setLayoutManager(getMLayoutManager());
            new PagerSnapHelper().attachToRecyclerView(recyclerView);
            final ALambdaS863S0100000_32 aLambdaS863S0100000_32 = new ALambdaS863S0100000_32(this, 336);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(aLambdaS863S0100000_32) { // from class: X.0BLo
                public final Function0<Integer> a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS863S0100000_32, "viewWidth");
                    this.a = aLambdaS863S0100000_32;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    int itemCount = state.getItemCount();
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    if (childAdapterPosition != 0 && childAdapterPosition != itemCount - 1) {
                        return;
                    }
                    int measuredWidth = (parent.getMeasuredWidth() - this.a.invoke().intValue()) / 2;
                    if (childAdapterPosition == 0) {
                        outRect.left = measuredWidth;
                    } else {
                        if (childAdapterPosition != itemCount - 1) {
                            return;
                        }
                        outRect.right = measuredWidth;
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(recyclerView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0rqO
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(recyclerView.getViewTreeObserver(), this);
                    this.getMLayoutManager().LJIILLIIL();
                }
            });
            recyclerView.addOnScrollListener(new ASListenerS21S0100000_32(this, 3));
        }
    }

    public final void initViewParams() {
        TokenCert tokenCert = LikeEggHelper.LIZ;
        int iLIZ = LikeEggHelper.LIZ(this.dataCenter);
        View view = this.dialogRoot;
        if (view != null) {
            LayoutParamExtensionsKt.LJIIJ(view, iLIZ);
        }
        int iLJIIJ = iLIZ - UtilityKotlinExtentionsKt.LJIIJ(180);
        this.imageWidth = ((int) (iLJIIJ * 0.66d)) + UtilityKotlinExtentionsKt.LJIIJ(14);
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null && iLJIIJ * 3 < recyclerView.getMeasuredWidth()) {
            LayoutParamExtensionsKt.LJIILJJIL(UtilityKotlinExtentionsKt.LJIIJ(38), recyclerView);
            LayoutParamExtensionsKt.LJIIJJI(recyclerView, UtilityKotlinExtentionsKt.LJIIJ(93));
            this.imageWidth = ((int) (((iLIZ - UtilityKotlinExtentionsKt.LJIIJ(38)) - UtilityKotlinExtentionsKt.LJIIJ(93)) * 0.66d)) + UtilityKotlinExtentionsKt.LJIIJ(14);
        }
    }

    private final void initViews() {
        String str;
        TextView textView;
        this.dialogRoot = findViewById(R.id.dialog_root);
        this.clickOutside = findViewById(R.id.dvu);
        this.mImageSaveButton = (TextView) findViewById(R.id.lhk);
        this.mDialogBackground = (HSImageView) findViewById(R.id.d_a);
        this.mImagePickButton = (TextView) findViewById(R.id.lg8);
        this.mRecyclerView = (RecyclerView) findViewById(R.id.lg__res_0x7f0a4df5);
        this.mCloseBtn = findViewById(R.id.bex);
        this.mTemplateAuthor = (TextView) findViewById(R.id.z_3);
        this.mDialogTitle = (TextView) findViewById(R.id.title);
        IImageModel iImageModel = this.mBackground;
        if (iImageModel != null && iImageModel.isValid()) {
            ImageLoader.LJFF(this.mDialogBackground, this.mBackground);
        }
        String str2 = this.mTitle;
        if (str2 != null && str2.length() != 0 && (textView = this.mDialogTitle) != null) {
            textView.setText(this.mTitle);
        }
        TemplatePhotoJumpDetail.TemplateInfo templateInfo = (TemplatePhotoJumpDetail.TemplateInfo) CollectionsKt___CollectionsKt.getOrNull(this.mImages, this.mCurrentImageIndex);
        if (templateInfo != null && (str = templateInfo.authorName) != null && str.length() > 0) {
            TextView textView2 = this.mTemplateAuthor;
            if (textView2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("作者：");
                sb.append(str);
                textView2.setText(StringBuilderCache.release(sb));
            }
        } else {
            TextView textView3 = this.mTemplateAuthor;
            if (textView3 != null) {
                textView3.setText((CharSequence) null);
            }
        }
        TextView textView4 = this.mImageSaveButton;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS40S0100000_2(this, 779));
        }
        TextView textView5 = this.mImagePickButton;
        if (textView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.imagepreview.LikeEggTemplatePreviewDialog.initViews.2

                /* renamed from: com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.imagepreview.LikeEggTemplatePreviewDialog$initViews$2$1, reason: invalid class name */
                public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
                    public AnonymousClass1(Object obj) {
                        super(0, obj, LikeEggTemplatePreviewDialog.class, "dismiss", "dismiss()V", 0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        ((LikeEggTemplatePreviewDialog) this.receiver).dismiss();
                    }
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass2.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass2 anonymousClass2, View view) {
                    String simpleName;
                    LikeEggTemplatePreviewDialog likeEggTemplatePreviewDialog = LikeEggTemplatePreviewDialog.this;
                    Function2<? super Integer, ? super Function0<Unit>, Unit> function2 = likeEggTemplatePreviewDialog.mPickAction;
                    if (function2 != null) {
                        function2.invoke(Integer.valueOf(likeEggTemplatePreviewDialog.mCurrentImageIndex), new AnonymousClass1(LikeEggTemplatePreviewDialog.this));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(anonymousClass2.toString());
                            sb2.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.top4.lik2.imagepreview.LikeEggTemplatePreviewDialog$initViews$2", "com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_imagepreview_LikeEggTemplatePreviewDialog$initViews$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View view = this.mCloseBtn;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 780));
        }
        initRecyclerView();
        getMLayoutManager().smoothScrollToPosition(this.mRecyclerView, new RecyclerView.State(), this.mCurrentImageIndex);
    }

    public final void setHasCreated(boolean z) {
        this.hasCreated = z;
    }

    public final void setHasDismissed(boolean z) {
        this.hasDismissed = z;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_imagepreview_LikeEggTemplatePreviewDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        super.show();
        DialogLancet.injectIfEnable(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_imagepreview_LikeEggTemplatePreviewDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_imagepreview_LikeEggTemplatePreviewDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonStandardBottomDialog);
        C1254790ieI.LIZ(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_imagepreview_LikeEggTemplatePreviewDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        Intrinsics.checkNotNull(commonStandardBottomDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(commonStandardBottomDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(commonStandardBottomDialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_imagepreview_LikeEggTemplatePreviewDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_imagepreview_LikeEggTemplatePreviewDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(CommonStandardBottomDialog commonStandardBottomDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_imagepreview_LikeEggTemplatePreviewDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonStandardBottomDialog);
        } else {
            ModalEventMonitor.record(3, commonStandardBottomDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_imagepreview_LikeEggTemplatePreviewDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonStandardBottomDialog);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LikeEggTemplatePreviewDialog(Context context) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mImages = new ArrayList();
        this.cd = new CompositeDisposable();
        this.mLayoutManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(context, 337));
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_imagepreview_LikeEggTemplatePreviewDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_imagepreview_LikeEggTemplatePreviewDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(commonStandardBottomDialog);
        if (commonStandardBottomDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((commonStandardBottomDialog instanceof BottomSheetDialog) || (commonStandardBottomDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (commonStandardBottomDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(commonStandardBottomDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(commonStandardBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_imagepreview_LikeEggTemplatePreviewDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(CommonStandardBottomDialog commonStandardBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_likeegg_imagepreview_LikeEggTemplatePreviewDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(commonStandardBottomDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(commonStandardBottomDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
                c2252541CzJ.LJIIIIZZ(commonStandardBottomDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(commonStandardBottomDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (commonStandardBottomDialog instanceof Dialog) && commonStandardBottomDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(commonStandardBottomDialog));
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        C07JV c07jvLJIJI;
        InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyLJII;
        Observable<AbstractC1443570nYm<PadOrientation>> observableOnValueChanged;
        Disposable disposableSubscribe;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
            window.setLayout(-1, -1);
        }
        setCanceledOnTouchOutside(false);
        View viewFindViewById = findViewById(R.id._0_p_res_0x7f0ab13d);
        if (viewFindViewById != null) {
            LayoutParamExtensionsKt.LJIIJ(viewFindViewById, -1);
        }
        initViews();
        initViewParams();
        if (PadConfigUtils.LIZJ() && (c07jvLJIJI = AnonymousClass0701.LJIJI(this.dataCenter, null)) != null && (interfaceC1162704ZyLJII = c07jvLJIJI.LJII()) != null && (observableOnValueChanged = interfaceC1162704ZyLJII.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 883), 385))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.cd);
        }
        if (!this.hasCreated) {
            this.hasCreated = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("likeEggDialogCount increment: ");
            EasterEggAnimationDialog.Companion.getClass();
            sb.append(EasterEggAnimationDialog.likeEggDialogCount.incrementAndGet());
            ALogger.d("LikeEggTemplatePreviewDialog", StringBuilderCache.release(sb));
        }
    }

    public final void onCurrentItemChanged(int i, int i2) {
        Object objFirstOrNull;
        String str;
        IImageModel iImageModel;
        List<String> urls;
        String str2;
        if (i != i2 && i2 >= 0 && i2 < this.mImages.size()) {
            this.mCurrentImageIndex = i2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("change template from ");
            sb.append(i);
            sb.append(" to ");
            sb.append(i2);
            ALogger.d("LikeEggTemplatePreviewDialog", StringBuilderCache.release(sb));
            TemplatePhotoJumpDetail.TemplateInfo templateInfo = (TemplatePhotoJumpDetail.TemplateInfo) CollectionsKt___CollectionsKt.getOrNull(this.mImages, i2);
            if (templateInfo != null && (str2 = templateInfo.authorName) != null && str2.length() > 0) {
                TextView textView = this.mTemplateAuthor;
                if (textView != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("作者：");
                    sb2.append(str2);
                    textView.setText(StringBuilderCache.release(sb2));
                }
            } else {
                TextView textView2 = this.mTemplateAuthor;
                if (textView2 != null) {
                    textView2.setText((CharSequence) null);
                }
            }
            TemplatePhotoJumpDetail.TemplateInfo templateInfo2 = (TemplatePhotoJumpDetail.TemplateInfo) CollectionsKt___CollectionsKt.getOrNull(this.mImages, i2);
            String str3 = "";
            if (templateInfo2 == null || (iImageModel = templateInfo2.templatePhoto) == null || (urls = iImageModel.getUrls()) == null || (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urls)) == null) {
                objFirstOrNull = "";
            }
            TemplatePhotoJumpDetail.TemplateInfo templateInfo3 = (TemplatePhotoJumpDetail.TemplateInfo) CollectionsKt___CollectionsKt.getOrNull(this.mImages, i2);
            if (templateInfo3 != null && (str = templateInfo3.templateTitle) != null) {
                str3 = str;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("template_title", str3);
            linkedHashMap.put("template_number", String.valueOf(i2 + 1));
            linkedHashMap.put("template_url", objFirstOrNull);
            C1608130rqC.LIZIZ("livesdk_vs_photo_template_show", linkedHashMap);
        }
    }
}
