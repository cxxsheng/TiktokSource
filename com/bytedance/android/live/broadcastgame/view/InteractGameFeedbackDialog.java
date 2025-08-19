package com.bytedance.android.live.broadcastgame.view;

import X.C0C6T;
import X.C1254790ieI;
import X.C12M5;
import X.C1505605oB;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2478709gk;
import X.C288100BAv;
import X.C297070Bdu;
import X.C945080aal;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS94S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.network.BroadcastGameApi;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS478S0200000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* loaded from: classes52.dex */
public final class InteractGameFeedbackDialog extends CommonBottomDialog {
    public static final C297070Bdu Companion = new Object() { // from class: X.0Bdu
    };
    public C288100BAv adapter;
    public Disposable disposable;
    public final long gameId;
    public final boolean isLandSpace;
    public final int playKind;
    public final long roomId;
    public final Set<String> selectTags;
    public Disposable submitDisposable;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        fetchTagFromServer();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(18);
            return R.layout.__res_0x7f0d39b4;
        }
        return R.layout.__res_0x7f0d39b4;
    }

    public final void onSubmitFinish() {
        Disposable disposable = this.submitDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        this.submitDisposable = null;
        dismiss();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.submitDisposable;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, X.C06QI
    public void show() {
        ContextThemeWrapper contextThemeWrapper;
        if (!this.isLandSpace) {
            Context context = getContext();
            if ((context instanceof ContextThemeWrapper) && (contextThemeWrapper = (ContextThemeWrapper) context) != null) {
                contextThemeWrapper.setTheme(R.style.__res_0x7f120bb7);
            }
        }
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_view_InteractGameFeedbackDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    public final void setSubmitBtnEnable() {
        String str;
        ((TextView) findViewById(R.id.zd__res_0x7f0aa5c4)).setEnabled(!this.selectTags.isEmpty());
        if (!this.selectTags.isEmpty()) {
            str = "#ffffff";
        } else {
            str = "#57ffffff";
        }
        ((TextView) findViewById(R.id.zd__res_0x7f0aa5c4)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
    }

    private final void fetchTagFromServer() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("不理解规则");
        arrayList.add("画面卡顿延迟");
        arrayList.add("玩法无趣");
        arrayList.add("违法违禁");
        arrayList.add("政治敏感");
        arrayList.add("淫秽色情");
        arrayList.add("广告欺骗");
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable<C12M5<C2478709gk>> gameFeedbackTagList = ((BroadcastGameApi) LiveClient.get().getService(BroadcastGameApi.class)).getGameFeedbackTagList(this.gameId, this.roomId, this.playKind);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.disposable = gameFeedbackTagList.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 23), 23), new AConsumerS94S0100000_6((Function1) new ALambdaS478S0200000_5(this, (InteractGameFeedbackDialog) arrayList, (List<String>) 4), 23));
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_view_InteractGameFeedbackDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(CommonBottomDialog commonBottomDialog) {
        super.show();
        DialogLancet.injectIfEnable(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_view_InteractGameFeedbackDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(CommonBottomDialog commonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_view_InteractGameFeedbackDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonBottomDialog);
        C1254790ieI.LIZ(commonBottomDialog);
    }

    public final void log(String str) {
        ALogger.i("GameFeedbackDialog", str);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_view_InteractGameFeedbackDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(CommonBottomDialog commonBottomDialog) {
        Intrinsics.checkNotNull(commonBottomDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(commonBottomDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(commonBottomDialog);
        }
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_view_InteractGameFeedbackDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_view_InteractGameFeedbackDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(CommonBottomDialog commonBottomDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_live_broadcastgame_view_InteractGameFeedbackDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonBottomDialog);
        } else {
            ModalEventMonitor.record(3, commonBottomDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_live_broadcastgame_view_InteractGameFeedbackDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonBottomDialog);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (this.isLandSpace && z) {
            C1505605oB.LIZJ(getWindow());
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_view_InteractGameFeedbackDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(CommonBottomDialog commonBottomDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_view_InteractGameFeedbackDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(commonBottomDialog);
        if (commonBottomDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((commonBottomDialog instanceof BottomSheetDialog) || (commonBottomDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (commonBottomDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(commonBottomDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_broadcastgame_view_InteractGameFeedbackDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(CommonBottomDialog commonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_live_broadcastgame_view_InteractGameFeedbackDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(commonBottomDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((commonBottomDialog instanceof Dialog) && commonBottomDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(commonBottomDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (commonBottomDialog instanceof Dialog) && commonBottomDialog != null) {
                c2252541CzJ.LJIIIIZZ(commonBottomDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (commonBottomDialog instanceof Dialog) && commonBottomDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(commonBottomDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (commonBottomDialog instanceof Dialog) && commonBottomDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(commonBottomDialog));
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewTreeObserver viewTreeObserver;
        WindowManager.LayoutParams attributes;
        super.onCreate(bundle);
        this.adapter = new C288100BAv(new ACListenerS40S0100000_2(this, 297));
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.urg);
        C288100BAv c288100BAv = this.adapter;
        GradientDrawable gradientDrawable = null;
        if (c288100BAv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c288100BAv = null;
        }
        recyclerView.setAdapter(c288100BAv);
        ((RecyclerView) findViewById(R.id.urg)).setLayoutManager(new GridLayoutManager(getContext(), 3, 1, false));
        ((RecyclerView) findViewById(R.id.urg)).addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Uv
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view) % 3 != 0) {
                    outRect.set(24, 0, 0, 0);
                }
                if (parent.getChildAdapterPosition(view) >= 3) {
                    outRect.top = 24;
                }
            }
        });
        if (this.isLandSpace) {
            Window window2 = getWindow();
            if (window2 != null && (attributes = window2.getAttributes()) != null) {
                attributes.width = C1621630sBy.LIZJ(390.0f);
            }
            Window window3 = getWindow();
            if (window3 != null) {
                window3.setGravity(5);
            }
            Drawable background = findViewById(R.id.il__res_0x7f0a3b75).getBackground();
            if (background instanceof GradientDrawable) {
                gradientDrawable = (GradientDrawable) background;
            }
            LayoutParamExtensionsKt.LJIIJ(findViewById(R.id.il__res_0x7f0a3b75), C1621630sBy.LJIILL(getContext()).heightPixels);
            float fLIZIZ = C1621630sBy.LIZIZ(12.0f);
            if (gradientDrawable != null) {
                gradientDrawable.setCornerRadii(new float[]{fLIZIZ, fLIZIZ, 0.0f, 0.0f, 0.0f, 0.0f, fLIZIZ, fLIZIZ});
            }
            C1505605oB.LIZJ(getWindow());
        }
        setSubmitBtnEnable();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.zd__res_0x7f0aa5c4), new ACListenerS40S0100000_2(this, 298));
        if (!this.isLandSpace && (window = getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewTreeObserver = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.05LU
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
                    View rootView;
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3;
                    Rect rect = new Rect();
                    Window window4 = this.a.getWindow();
                    if (window4 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window4)) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView3, rect);
                    }
                    Window window5 = this.a.getWindow();
                    if (window5 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window5)) != null && (rootView = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.getRootView()) != null) {
                        int height = rootView.getHeight() - rect.bottom;
                        float bottom = (this.a.findViewById(R.id.zd__res_0x7f0aa5c4).getBottom() - this.a.findViewById(R.id.urd).getBottom()) + C1621630sBy.LIZJ(5.0f);
                        if (height > 0) {
                            if (this.a.findViewById(R.id.il__res_0x7f0a3b75).getParent() instanceof View) {
                                Object parent = this.a.findViewById(R.id.il__res_0x7f0a3b75).getParent();
                                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                                ((View) parent).setTranslationY(bottom);
                                return;
                            }
                            return;
                        }
                        if (!(this.a.findViewById(R.id.il__res_0x7f0a3b75).getParent() instanceof View)) {
                            return;
                        }
                        Object parent2 = this.a.findViewById(R.id.il__res_0x7f0a3b75).getParent();
                        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
                        ((View) parent2).setTranslationY(0.0f);
                    }
                }
            });
        }
    }

    public final void logError(String str, Throwable th) {
        ALogger.e("GameFeedbackDialog", str, th);
    }

    public final void submitFeedback(Set<String> set, String str) {
        if (this.submitDisposable != null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append("|");
        }
        sb.append(str);
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("text/plain"), sb.toString());
        BroadcastGameApi broadcastGameApi = (BroadcastGameApi) LiveClient.get().getService(BroadcastGameApi.class);
        Intrinsics.checkNotNull(requestBodyCreate);
        Observable<C0C6T> observablePostGameFeedback = broadcastGameApi.postGameFeedback(requestBodyCreate);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.submitDisposable = observablePostGameFeedback.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 60), 23), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 61), 23));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractGameFeedbackDialog(Context context, long j, long j2, int i, boolean z) {
        super(context, z, false);
        Intrinsics.checkNotNullParameter(context, "context");
        this.roomId = j;
        this.gameId = j2;
        this.playKind = i;
        this.isLandSpace = z;
        this.selectTags = new LinkedHashSet();
    }
}
