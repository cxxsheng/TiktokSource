package com.bytedance.android.livesdk.authorize;

import X.C1484990oda;
import X.C1485090odk;
import X.C1485100odl;
import X.C1485110odm;
import X.C1485120odn;
import X.C1485130odo;
import X.C1634230sWI;
import X.InterfaceC1419000mv9;
import X.InterfaceC918970Zue;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS67S0100000_30;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.BaseDialogFragmentV2;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.VcdAuthorizationSource;
import com.bytedance.android.livesdk.authorize.AuthorizeGuideService;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.SingleSubject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AuthorizeGuideService {
    public static VcdAuthorizationSource LIZ;
    public static SingleSubject<Boolean> LIZIZ;
    public static AuthorizeGuideDialog LIZJ;

    public static final class AuthorizeGuideDialog extends BaseDialogFragmentV2 {
        public static final C1485090odk Companion = new Object() { // from class: X.0odk
        };
        public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
        public C1485110odm contentAuthorizeItem;
        public C1485130odo nameVerifyItem;
        public C1485120odn relationshipAuthorizeItem;
        public boolean taskCompleted;
        public AuthorizeGuideViewModel viewModel;

        public void _$_clearFindViewByIdCache() {
            this._$_findViewCache.clear();
        }

        @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
        public void onDestroyView() {
            super.onDestroyView();
            _$_clearFindViewByIdCache();
        }

        @Override // androidx.fragment.app.DialogFragment
        public Dialog onCreateDialog(Bundle bundle) {
            Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
            Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
            dialogOnCreateDialog.requestWindowFeature(1);
            Window window = dialogOnCreateDialog.getWindow();
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.windowAnimations = R.style.__res_0x7f120c90;
                window.setAttributes(attributes);
            }
            return dialogOnCreateDialog;
        }

        public View _$_findCachedViewById(int i) {
            if (this._$_findViewCache == null) {
                this._$_findViewCache = new LinkedHashMap();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                View view = getView();
                if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                    this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                } else {
                    return null;
                }
            }
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }

        @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            SingleSubject<Boolean> singleSubject;
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            super.onDismiss(dialog);
            SingleSubject<Boolean> singleSubject2 = AuthorizeGuideService.LIZIZ;
            if (singleSubject2 != null) {
                if ((singleSubject2.a.get() == SingleSubject.f && singleSubject2.c != null) || (singleSubject = AuthorizeGuideService.LIZIZ) == null) {
                    return;
                }
                singleSubject.onSuccess(Boolean.FALSE);
            }
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityCreated(Bundle bundle) {
            String string;
            Window window;
            super.onActivityCreated(bundle);
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = -1;
                attributes.height = -1;
                window.setAttributes(attributes);
                window.setBackgroundDrawable(new ColorDrawable(0));
            }
            Bundle arguments = getArguments();
            if (arguments == null || (string = arguments.getString("source")) == null) {
                string = "";
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ss0), new ACListenerS40S0100000_2(this, 537));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.unx), new ACListenerS40S0100000_2(this, 538));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.a2a), new ACListenerS67S0100000_30(this, 49));
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            AuthorizeGuideViewModel authorizeGuideViewModel = new AuthorizeGuideViewModel(string, string, this, activity);
            C1485100odl c1485100odl = AuthorizeGuideViewModel.r;
            PublishSubject<C1484990oda> publishSubject = authorizeGuideViewModel.n;
            c1485100odl.getClass();
            ((InterfaceC918970Zue) C1485100odl.LIZ(publishSubject).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1045), 452));
            ((InterfaceC918970Zue) C1485100odl.LIZ(authorizeGuideViewModel.k).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS916S0100000_32(this, 146), 452));
            ((InterfaceC918970Zue) C1485100odl.LIZ(authorizeGuideViewModel.e).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, authorizeGuideViewModel, BuildConfig.VERSION_CODE), 452));
            ((InterfaceC918970Zue) C1485100odl.LIZ(authorizeGuideViewModel.f).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, authorizeGuideViewModel, 122), 452));
            ((InterfaceC918970Zue) C1485100odl.LIZ(authorizeGuideViewModel.g).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, authorizeGuideViewModel, 123), 452));
            BehaviorSubject<Boolean> behaviorSubject = authorizeGuideViewModel.l;
            c1485100odl.getClass();
            ((InterfaceC918970Zue) C1485100odl.LIZ(behaviorSubject).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1046), 452));
            BehaviorSubject<Boolean> behaviorSubject2 = authorizeGuideViewModel.l;
            c1485100odl.getClass();
            Single singleFirstOrError = C1485100odl.LIZ(behaviorSubject2).firstOrError();
            final AFLambdaS388S0000000_30 aFLambdaS388S0000000_30 = AFLambdaS388S0000000_30.get$arr$(265);
            ((InterfaceC1419000mv9) singleFirstOrError.filter(new Predicate(aFLambdaS388S0000000_30) { // from class: X.0odi
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS388S0000000_30, "function");
                    this.a = aFLambdaS388S0000000_30;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).LJFF(C1634230sWI.LIZLLL(this))).LIZJ(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(266), 452), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(95), 452));
            ((InterfaceC918970Zue) C1485100odl.LIZ(authorizeGuideViewModel.f6235m).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1044), 452));
            this.viewModel = authorizeGuideViewModel;
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3936, viewGroup, false);
        }
    }

    public static SingleSubject LIZ(VcdAuthorizationSource vcdAuthorizationSource) {
        LIZ = vcdAuthorizationSource;
        AuthorizeGuideDialog authorizeGuideDialog = new AuthorizeGuideDialog();
        Bundle bundle = new Bundle();
        bundle.putString("source", vcdAuthorizationSource.getSource());
        authorizeGuideDialog.setArguments(bundle);
        LIZJ = authorizeGuideDialog;
        SingleSubject<Boolean> singleSubject = new SingleSubject<>();
        LIZIZ = singleSubject;
        return singleSubject;
    }

    public static Single LIZIZ(FragmentActivity fragmentActivity) {
        VcdAuthorizationSource vcdAuthorizationSource;
        SingleSubject<Boolean> singleSubject;
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(fragmentActivity) != 1 || !LiveFlavorUtils.isDouyin || (vcdAuthorizationSource = LIZ) == null || (singleSubject = LIZIZ) == null) {
            return null;
        }
        return LIZJ(singleSubject, fragmentActivity).map(new AFunctionS463S0100000_30((Function1) new ALambdaS887S0100000_3(vcdAuthorizationSource, 159), 39));
    }

    public static Single LIZJ(SingleSubject singleSubject, FragmentActivity fragmentActivity) {
        AuthorizeGuideDialog authorizeGuideDialog = LIZJ;
        if (authorizeGuideDialog != null) {
            authorizeGuideDialog.showNow(fragmentActivity.getSupportFragmentManager(), AuthorizeGuideDialog.class.getName());
        }
        Single singleObserveOn = singleSubject.doOnDispose(new Action() { // from class: X.0odj
            @Override // io.reactivex.functions.Action
            public final void run() {
                AuthorizeGuideService.AuthorizeGuideDialog authorizeGuideDialog2 = AuthorizeGuideService.LIZJ;
                if (authorizeGuideDialog2 != null) {
                    authorizeGuideDialog2.dismissAllowingStateLoss();
                }
                AuthorizeGuideService.LIZJ = null;
                AuthorizeGuideService.LIZIZ = null;
                AuthorizeGuideService.LIZ = null;
            }
        }).doOnSuccess(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(267), 452)).doOnError(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(268), 452)).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "observeOn(...)");
        return singleObserveOn;
    }
}
