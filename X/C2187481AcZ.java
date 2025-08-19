package X;

import Y.ACallableS396S0100000_9;
import Y.AConsumerS133S0100000_46;
import Y.AContinuationS690S0100000_46;
import Y.AOSubscribeS762S0100000_9;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1AcZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2187481AcZ extends BaseSideBarCellComponent {
    public InterfaceC828980WXd<C0XF7> p;
    public final C433420GsL q;
    public C0UGM r;
    public final C433400GsJ s;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZI() {
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJIIJIL() {
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).asyncService("navigation_panel", new IExternalService.ServiceLoadCallback() { // from class: X.1FTG
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IExternalService.Companion.ensureReady().draftService().getDataWatcher().unregisterListener(this.LIZ.s);
            }
        });
    }

    public final void LJJJJLI() {
        Task.callInBackground(new ACallableS396S0100000_9(this, 19)).continueWith(new AContinuationS690S0100000_46(this, 4), Task.UI_THREAD_EXECUTOR);
    }

    public final void LJJJJL() {
        String strLIZJ;
        C0XF7 c0xf7 = this.q.LIZIZ;
        if (c0xf7 != null && (strLIZJ = c0xf7.LIZJ()) != null) {
            StringBuilder sb = new StringBuilder(strLIZJ);
            if (!StringsKt__StringsKt.contains$default((CharSequence) strLIZJ, (CharSequence) "enter_from", false, 2, (Object) null)) {
                sb.append("?enter_from=navigation_panel");
            }
            InterfaceC828980WXd<C0XF7> interfaceC828980WXd = this.p;
            if (interfaceC828980WXd != null) {
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                interfaceC828980WXd.LJJLIIIJJIZ(null, string);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIL() {
        this.r = (C0UGM) ViewModelProviders.of(this.a.LIZ).get(C0UGM.class);
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).asyncService("navigation_panel", new IExternalService.ServiceLoadCallback() { // from class: X.1FTF
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IExternalService.Companion.ensureReady().draftService().getDataWatcher().registerListener(this.LIZ.s);
            }
        });
        Disposable disposableSubscribe = Observable.create(new AOSubscribeS762S0100000_9(this, 11)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46(this, 122));
        Intrinsics.checkNotNull(disposableSubscribe);
        LJJJJJ(disposableSubscribe);
        LJJJJLI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0GsJ] */
    public C2187481AcZ(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.q = new C433420GsL(0);
        this.s = new IDraftDataWatcher.DraftDataCallbackAdapter() { // from class: X.0GsJ
            @Override // com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallbackAdapter, com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallback
            public final void onDraftSave(AwemeDraft draft) {
                Intrinsics.checkNotNullParameter(draft, "draft");
                super.onDraftSave(draft);
                this.LIZ.LJJJJLI();
            }

            @Override // com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallbackAdapter, com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallback
            public final void onDraftUpdate(AwemeDraft draft) {
                Intrinsics.checkNotNullParameter(draft, "draft");
                this.LIZ.LJJJJLI();
            }

            @Override // com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallbackAdapter, com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallback
            public final void onDraftDelete(List<? extends AwemeDraft> drafts, boolean z) {
                Intrinsics.checkNotNullParameter(drafts, "drafts");
                this.LIZ.LJJJJLI();
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final View LJJIJIIJI(Bundle bundle, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("module_ui_type", "");
        HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
        Intrinsics.checkNotNull(string);
        InterfaceC828980WXd<C0XF7> interfaceC828980WXdCreateTemplateCellView = homeSideBarServiceProxy.createTemplateCellView(string, this.a);
        this.p = interfaceC828980WXdCreateTemplateCellView;
        if (interfaceC828980WXdCreateTemplateCellView instanceof View) {
            return (View) interfaceC828980WXdCreateTemplateCellView;
        }
        return null;
    }
}
