package com.bytedance.android.gamecp.business.props;

import X.C1504905o4;
import X.C2543909rG;
import X.C826900WPd;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS696S0100000_2;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2;
import com.bytedance.android.gamecp.business.GamePromoteTrack;
import com.bytedance.android.gamecp.business.props.info.PropDetailInfo;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CouponListDialog extends BaseGamePromoteDialogV2 {
    public final Function1<C2543909rG, Unit> confirmAction;
    public final List<C2543909rG> dataList;
    public boolean hasClickConfirm;
    public final PropDetailInfo info;
    public final Map<String, Object> logParams;
    public int originalPosition;
    public RecyclerView rvCouponList;
    public int selectPosition;
    public TextView tvConfirm;

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public boolean enableSlide() {
        return false;
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int getLayoutId() {
        return R.layout.__res_0x7f0d13a8;
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int[] initDialogSize() {
        return new int[]{-1, (C826900WPd.LJII() * 70) / 100, C826900WPd.LIZIZ(393.0f), -1};
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public void initView() {
        String str;
        Integer num;
        String str2;
        int size = this.dataList.size();
        for (int i = 0; i < size; i++) {
            if (Intrinsics.areEqual(this.dataList.get(i).e, Boolean.TRUE)) {
                this.selectPosition = i;
                this.originalPosition = i;
            }
        }
        this.rvCouponList = (RecyclerView) findViewById(R.id.wn3);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        RecyclerView recyclerView = this.rvCouponList;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        final C1504905o4 c1504905o4 = new C1504905o4(this.dataList, this.info, this.logParams, new ALambdaS939S0100000_2(this, 4));
        RecyclerView recyclerView2 = this.rvCouponList;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(c1504905o4);
        }
        RecyclerView recyclerView3 = this.rvCouponList;
        if (recyclerView3 != null) {
            recyclerView3.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: X.05o3
                @Override // android.view.View.OnScrollChangeListener
                public final void onScrollChange(View view, int i2, int i3, int i4, int i5) {
                    c1504905o4.e = false;
                }
            });
        }
        TextView textView = (TextView) findViewById(R.id._11p_res_0x7f0ab61c);
        this.tvConfirm = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 120));
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS696S0100000_2(this, 0));
        PropDetailInfo propDetailInfo = this.info;
        Object obj = this.logParams.get("prop_enter_from");
        String str3 = null;
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Object obj2 = this.logParams.get("promote_scene");
        if (obj2 instanceof Integer) {
            num = (Integer) obj2;
        } else {
            num = null;
        }
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("user_id", GamePromoteTrack.LJIIIZ());
        if (propDetailInfo != null) {
            str2 = propDetailInfo.a;
        } else {
            str2 = null;
        }
        pairArr[1] = TuplesKt.to("game_id", str2);
        if (propDetailInfo != null) {
            str3 = propDetailInfo.b;
        }
        pairArr[2] = TuplesKt.to("game_name", str3);
        pairArr[3] = TuplesKt.to("enter_from", str);
        GamePromoteTrack.LJIJI("livesdk_gcom_user_coupon_show", MapsKt__MapsKt.mutableMapOf(pairArr), str, num);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CouponListDialog(Context mContext, boolean z, List<C2543909rG> dataList, PropDetailInfo info, Map<String, Object> logParams, Function1<? super C2543909rG, Unit> confirmAction) {
        super(mContext, null);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        Intrinsics.checkNotNullParameter(confirmAction, "confirmAction");
        this.dataList = dataList;
        this.info = info;
        this.logParams = logParams;
        this.confirmAction = confirmAction;
        this.selectPosition = -1;
        this.originalPosition = -1;
    }
}
