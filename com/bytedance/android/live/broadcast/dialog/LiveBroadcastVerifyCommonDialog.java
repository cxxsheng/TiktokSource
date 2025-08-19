package com.bytedance.android.live.broadcast.dialog;

import X.C0C7G;
import X.C1359405Dp;
import X.C1359505Dq;
import X.C1359705Ds;
import X.C1445270nbW;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS90S0100000_2;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.BroadcastRoomApi;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes23.dex */
public final class LiveBroadcastVerifyCommonDialog extends LiveDialogFragment {
    public static final C1359705Ds Companion = new Object() { // from class: X.05Ds
    };
    public View closeView;
    public RecyclerView contentRecyclerView;
    public TextView descriptionView;
    public TextView leftBtn;
    public TextView rightBtn;
    public View rootView;
    public StartLiveViewModel startLiveViewModel;
    public TextView titleView;
    public HSImageView topImage;
    public C1359505Dq verifyInfo;

    private final void updateWindowSize() {
        Dialog dialog;
        Window window;
        if (getDialog() != null && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            if (isVertical()) {
                window.setGravity(80);
                window.setLayout(-1, -1);
            }
        }
    }

    public final void skipVerify() {
        String strLIZJ;
        C1359505Dq c1359505Dq = this.verifyInfo;
        if (c1359505Dq != null && (strLIZJ = c1359505Dq.LIZJ()) != null) {
            ((BroadcastRoomApi) LiveBroadcastBaseClient.LIZ(BroadcastRoomApi.class)).skipVerify(strLIZJ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(5), 2), new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(6), 2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, X.05Dq] */
    private final void initView() {
        View view = this.rootView;
        if (view == null) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r0 = this.verifyInfo;
        if (r0 == 0) {
            return;
        }
        objectRef.element = r0;
        this.titleView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        this.descriptionView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ehv);
        this.closeView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.close);
        this.topImage = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.top_image);
        this.contentRecyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e5h);
        this.leftBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.os6);
        this.rightBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.right_btn);
        TextView textView = this.titleView;
        if (textView != null) {
            textView.setText(((C1359505Dq) objectRef.element).LJFF());
        }
        TextView textView2 = this.descriptionView;
        if (textView2 != null) {
            textView2.setText(((C1359505Dq) objectRef.element).LJ());
        }
        RecyclerView recyclerView = this.contentRecyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        RecyclerView recyclerView2 = this.contentRecyclerView;
        if (recyclerView2 != null) {
            C1359405Dp c1359405Dp = new C1359405Dp();
            List<String> content = ((C1359505Dq) objectRef.element).LIZ();
            Intrinsics.checkNotNullParameter(content, "content");
            c1359405Dp.a = content;
            recyclerView2.setAdapter(c1359405Dp);
        }
        ImageLoader.LJFF(this.topImage, ((C1359505Dq) objectRef.element).LIZIZ());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ssz);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 202));
        }
        View view2 = this.closeView;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 203));
        }
        TextView textView3 = this.leftBtn;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 204));
        }
        TextView textView4 = this.rightBtn;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS16S0200000_2(this, objectRef, 53));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        updateWindowSize();
        log("show");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            attributes = window.getAttributes();
            if (attributes != null) {
                attributes.windowAnimations = R.style.__res_0x7f120c90;
            }
        } else {
            attributes = null;
        }
        Window window2 = dialogOnCreateDialog.getWindow();
        if (window2 != null) {
            window2.setAttributes(attributes);
        }
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    public final void log(String str) {
        String str2;
        LiveMode value;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String currentUserIdStr;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl12;
        StartLiveViewModel startLiveViewModel = this.startLiveViewModel;
        String str3 = "";
        if (startLiveViewModel == null || (interfaceC1162204ZtVl12 = startLiveViewModel.vl1()) == null || interfaceC1162204ZtVl12.getValue() == null || (str2 = C1445270nbW.LIZ) == null) {
            str2 = "";
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[4];
        StartLiveViewModel startLiveViewModel2 = this.startLiveViewModel;
        if (startLiveViewModel2 != null && (interfaceC1162204ZtVl1 = startLiveViewModel2.vl1()) != null) {
            value = interfaceC1162204ZtVl1.getValue();
        } else {
            value = null;
        }
        pairArr[0] = TuplesKt.to("live_type", C0C7G.LIZ(value));
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) != null) {
            str3 = currentUserIdStr;
        }
        pairArr[1] = TuplesKt.to("user_id", str3);
        pairArr[2] = TuplesKt.to("action_type", str);
        pairArr[3] = TuplesKt.to("shoot_way", str2);
        iLiveLoggerLIZLLL.sendLog("livesdk_live_medical_authendication", MapsKt__MapsKt.mapOf(pairArr), C274780Aj3.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.rootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d38b5, viewGroup, false);
        initView();
        return this.rootView;
    }
}
