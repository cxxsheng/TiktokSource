package com.bytedance.android.gamecp.business.gamedetail.view;

import X.AnonymousClass1208;
import X.C07F2;
import X.C0WPS;
import X.C1478570oTE;
import X.C183P;
import X.C19599911fW;
import X.C1EWE;
import Y.AConsumerS126S0100000_39;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.gamedetail.legacy.viewmodel.BaseGamePromoteDetailViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public abstract class BaseGamePromoteDetailDialogFragment extends DialogFragment implements SceneInterface {
    public final CompositeDisposable compositeDisposable = new CompositeDisposable();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/gamecp/business/gamedetail/view/BaseGamePromoteDetailDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseGamePromoteDetailDialogFragment";
    }

    public final CompositeDisposable getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.compositeDisposable.dispose();
        Dialog dialog = getDialog();
        if (dialog != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialog, null);
        }
    }

    public final void removeWindowFocusChangeListener() {
        if (getDialog() instanceof BaseGamePromoteDetailDialog) {
            Dialog dialog = getDialog();
            Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type com.bytedance.android.gamecp.business.gamedetail.view.BaseGamePromoteDetailDialog");
            ((BaseGamePromoteDetailDialog) dialog).removeWindowFocusChangeListener();
        }
    }

    private final void initLiveEventObserver() {
        Disposable disposableSubscribe = C1478570oTE.LIZ().LIZJ(C19599911fW.class).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 281), 60));
        if (disposableSubscribe != null) {
            AnonymousClass1208.LIZ(disposableSubscribe, this.compositeDisposable);
        }
    }

    public final <T extends BaseGamePromoteDetailViewModel> Lazy<T> getDataContext(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return LazyKt__LazyJVMKt.lazy(new ALambdaS564S0200000_39(this, (BaseGamePromoteDetailDialogFragment) clazz, 30));
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return new BaseGamePromoteDetailDialog(activity, getTheme());
        }
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNull(dialogOnCreateDialog);
        return dialogOnCreateDialog;
    }

    public final void setWindowFocusChangeListener(C07F2 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (getDialog() instanceof BaseGamePromoteDetailDialog) {
            Dialog dialog = getDialog();
            Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type com.bytedance.android.gamecp.business.gamedetail.view.BaseGamePromoteDetailDialog");
            ((BaseGamePromoteDetailDialog) dialog).setWindowFocusChangeListener(listener);
        }
    }

    public static final <T extends BaseGamePromoteDetailViewModel> T getDataContextInternal$defaultContext(Class<T> cls) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get default context for ");
        sb.append(cls.getName());
        C1EWE.LIZIZ(6, "GamePromoteBaseViewModel", StringBuilderCache.release(sb));
        T t2 = (T) C183P.LIZ(new ALambdaS870S0100000_39((Class) cls, (Class<Object>) 133)).getFirst();
        Intrinsics.checkNotNull(t2);
        return t2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        final Dialog dialog;
        super.onActivityCreated(bundle);
        if (C0WPS.LIZ() && (dialog = getDialog()) != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 5894);
                window.setType(1000);
            }
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0BeE
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    Window window2 = dialog.getWindow();
                    if (window2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 8);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2), 5894);
                    }
                }
            });
        }
    }

    public final <T extends BaseGamePromoteDetailViewModel> T getDataContextInternal(Class<T> clazz) {
        if (!BaseGamePromoteDetailViewModel.class.isAssignableFrom(clazz)) {
            C1EWE.LIZIZ(6, "GamePromoteBaseViewModel", "try to getDataContext which is not GamePromoteBaseViewModel");
            return (T) getDataContextInternal$defaultContext(clazz);
        }
        BaseGamePromoteDetailViewModel.c.getClass();
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("com.bytedance.android.gamecp.broadcast.gamedetail");
        sb.append(clazz.getName());
        T t2 = (T) C183P.LJ(clazz, StringBuilderCache.release(sb));
        if (t2 == null && (t2 = (T) C183P.LJ(clazz, clazz)) == null) {
            T t3 = (T) C183P.LIZIZ(this, null).LIZ(clazz);
            t3.share();
            return t3;
        }
        return t2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initLiveEventObserver();
    }
}
