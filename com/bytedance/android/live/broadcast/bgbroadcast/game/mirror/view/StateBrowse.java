package com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view;

import X.C1020003s3;
import X.C1099804Bt;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C301360Bkp;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class StateBrowse implements IMirrorState {
    public final View LIZ;
    public final ArrayList<String> LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState
    public final void LIZ() {
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState
    public final int getType() {
        return 6;
    }

    public final RecyclerView LIZIZ() {
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState
    public final void hide() {
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((View) value).setVisibility(8);
        LIZIZ().setVisibility(8);
        Object value2 = this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((View) value2).setVisibility(8);
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState
    public final void show() {
        ArrayList<String> arrayList;
        String deviceNum;
        ArrayList<String> arrayList2;
        String deviceNum2;
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((View) value).setVisibility(0);
        LIZIZ().setVisibility(0);
        Object value2 = this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((View) value2).setVisibility(0);
        C2359291HGy.LIZLLL().sendLog("livesdk_wireless_cast_screen_result", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("back_result", "fail")), new Object[0]);
        Context context = null;
        if (C301360Bkp.LIZ.getValue().booleanValue()) {
            if (LiveFlavorUtils.isDouyin) {
                IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
                if (iBroadcastService == null || (arrayList2 = iBroadcastService.getDeviceNumList("new")) == null) {
                    arrayList2 = new ArrayList<>();
                }
                this.LIZIZ.clear();
                IBroadcastService iBroadcastService2 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
                if (iBroadcastService2 != null) {
                    deviceNum2 = iBroadcastService2.getDeviceNum("new");
                } else {
                    deviceNum2 = null;
                }
                if (!C1020003s3.LIZIZ(deviceNum2)) {
                    ArrayList<String> arrayList3 = this.LIZIZ;
                    String strValueOf = String.valueOf(deviceNum2);
                    int iIndexOf = arrayList2.indexOf(strValueOf);
                    if (iIndexOf != -1) {
                        arrayList2.remove(iIndexOf);
                        arrayList2.add(0, strValueOf);
                    }
                    arrayList3.addAll(arrayList2);
                } else {
                    this.LIZIZ.addAll(arrayList2);
                }
            }
        } else if (LiveFlavorUtils.isDouyinOnly) {
            IBroadcastService iBroadcastService3 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
            if (iBroadcastService3 == null || (arrayList = iBroadcastService3.getDeviceNumList("old")) == null) {
                arrayList = new ArrayList<>();
            }
            this.LIZIZ.clear();
            IBroadcastService iBroadcastService4 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
            if (iBroadcastService4 != null) {
                deviceNum = iBroadcastService4.getDeviceNum("old");
            } else {
                deviceNum = null;
            }
            if (!C1020003s3.LIZIZ(deviceNum)) {
                ArrayList<String> arrayList4 = this.LIZIZ;
                String strValueOf2 = String.valueOf(deviceNum);
                int iIndexOf2 = arrayList.indexOf(strValueOf2);
                if (iIndexOf2 != -1) {
                    arrayList.remove(iIndexOf2);
                    arrayList.add(0, strValueOf2);
                }
                arrayList4.addAll(arrayList);
            } else {
                this.LIZIZ.addAll(arrayList);
            }
        }
        C1099804Bt c1099804Bt = new C1099804Bt(this.LIZIZ);
        LIZIZ().setAdapter(c1099804Bt);
        RecyclerView recyclerViewLIZIZ = LIZIZ();
        View view = this.LIZ;
        if (view != null) {
            context = view.getContext();
        }
        recyclerViewLIZIZ.setLayoutManager(new LinearLayoutManager(context));
        ViewGroup.LayoutParams layoutParams = LIZIZ().getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        layoutParams.height = Math.min(C1621630sBy.LIZJ(52.0f) * this.LIZIZ.size(), C1621630sBy.LIZJ(477.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZIZ(), layoutParams);
        c1099804Bt.notifyDataSetChanged();
    }

    public StateBrowse(View containerView) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LIZ = containerView;
        this.LIZIZ = new ArrayList<>();
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 21));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 22));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 20));
    }
}
