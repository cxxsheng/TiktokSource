package com.bytedance.android.livesdk.ktvimpl.base.view;

import X.C12M5;
import X.C1637570sbg;
import X.C297120Bdz;
import X.C297130Be0;
import X.C945080aal;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS94S0100000_6;
import Y.ADListenerS699S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.model.api.InGroupInfoResponse;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.ktvimpl.base.api.KtvRoomApi;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS34S0100100_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class KtvGroupListDialogFragment extends com.bytedance.android.livesdk.widget.CommonBottomDialog {
    public static final C297130Be0 Companion = new Object() { // from class: X.0Be0
    };
    public final CompositeDisposable compositeDisposable;
    public final long groupIds;
    public TextView mTitleView;
    public RecyclerView mUserList;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3d96;
    }

    public final long getGroupIds() {
        return this.groupIds;
    }

    private final void handleGroupUser() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Observable<C12M5<InGroupInfoResponse>> ktvGroupUser = ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).getKtvGroupUser(String.valueOf(this.groupIds), 2);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(ktvGroupUser.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS34S0100100_5(this, jCurrentTimeMillis, 74), 345), new AConsumerS94S0100000_6((Function1) new ALambdaS34S0100100_5(this, jCurrentTimeMillis, 75), 345)), this.compositeDisposable);
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        handleGroupUser();
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        this.mTitleView = (TextView) findViewById(R.id.n0f);
        TextView textView = (TextView) findViewById(R.id.nz9);
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 793));
            textView.setText("x");
        }
        View viewFindViewById = findViewById(R.id.close);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 794));
        }
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.n0c);
        if (recyclerView != null) {
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            recyclerView.setAdapter(new C297120Bdz(context));
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        } else {
            recyclerView = null;
        }
        this.mUserList = recyclerView;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS699S0100000_6(this, 6));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvGroupListDialogFragment(Context context, long j) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.groupIds = j;
        this.compositeDisposable = new CompositeDisposable();
    }
}
