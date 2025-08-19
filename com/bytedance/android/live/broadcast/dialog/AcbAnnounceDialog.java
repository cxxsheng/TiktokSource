package com.bytedance.android.live.broadcast.dialog;

import X.C0QTN;
import X.C0QTO;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C183P;
import X.C188V;
import X.C188Y;
import X.C830130Wae;
import X.InterfaceC1616790s4A;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS53S0100000_16;
import Y.AConsumerS130S0100000_43;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.viewmodel.AcbAnnounceVM;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AcbAnnounceDialog extends AnnounceBottomDialogFragment {
    public static final C188Y Companion = new C188Y();
    public C0QTO adapter;
    public final CompositeDisposable cd = new CompositeDisposable();
    public C188V config;
    public ImageView ivClose;
    public ImageView ivQuestion;
    public View loadingView;
    public RecyclerView recyclerView;
    public Button shareBtn;
    public AcbAnnounceVM vm;
    public Disposable vmDisposable;

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.vmDisposable;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        this.cd.dispose();
    }

    public final void createViewModel() {
        C188V c188v = this.config;
        if (c188v != null) {
            Pair pairLIZ = C183P.LIZ(new ALambdaS874S0100000_43(c188v, 16));
            this.vm = (AcbAnnounceVM) pairLIZ.getFirst();
            Disposable disposable = this.vmDisposable;
            if (disposable != null && (!disposable.isDisposed())) {
                disposable.dispose();
            }
            this.vmDisposable = (Disposable) pairLIZ.getSecond();
            C183P.LIZLLL("AnnounceAcbVM", (C1627510sLS) pairLIZ.getFirst());
        }
    }

    public final void observeViewModel() {
        AcbAnnounceVM acbAnnounceVM = this.vm;
        if (acbAnnounceVM != null) {
            RxUtilKt.LIZIZ(acbAnnounceVM.Zk1().onValueChanged().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 47), 77)), this.cd);
            ((InterfaceC1616790s4A) acbAnnounceVM.d.LIZ(acbAnnounceVM, AcbAnnounceVM.j[1])).onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 48), 77));
        }
    }

    @Override // com.bytedance.android.live.broadcast.dialog.AnnounceBottomDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.requestFeature(1);
        }
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bb7);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.az__res_0x7f0a0ab1);
        this.ivQuestion = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nep);
        this.ivClose = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mrd);
        this.shareBtn = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.blb);
        this.loadingView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pwz);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(new C830130Wae(C1621630sBy.LIZJ(8.0f)));
        }
        ImageView imageView = this.ivQuestion;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS53S0100000_16(this, 6));
        }
        ImageView imageView2 = this.ivClose;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 181));
        }
        Button button = this.shareBtn;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS53S0100000_16(this, 7));
        }
        createViewModel();
        observeViewModel();
        AcbAnnounceVM acbAnnounceVM = this.vm;
        if (acbAnnounceVM != null) {
            acbAnnounceVM.al1(C0QTN.LIZ);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3796, viewGroup, false);
    }
}
