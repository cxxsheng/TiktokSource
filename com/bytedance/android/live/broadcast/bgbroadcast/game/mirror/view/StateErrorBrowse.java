package com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view;

import X.C0BIL;
import X.C2359291HGy;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class StateErrorBrowse implements IMirrorState {
    public final View LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState
    public final void LIZ() {
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState
    public final int getType() {
        return 7;
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState
    public final void hide() {
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((ImageView) value).setVisibility(8);
        Object value2 = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((View) value2).setVisibility(8);
        Object value3 = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        ((View) value3).setVisibility(8);
        Object value4 = this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        ((View) value4).setVisibility(8);
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState
    public final void show() {
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((ImageView) value).setVisibility(0);
        Object value2 = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((View) value2).setVisibility(0);
        Object value3 = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        ((View) value3).setVisibility(0);
        Object value4 = this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        ((View) value4).setVisibility(0);
        ImageModel imageModelGenBy = ImageModel.genBy(C0BIL.LIZ.getValue().LIZJ);
        Object value5 = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
        ImageUtil.LJ((ImageView) value5, imageModelGenBy, 0);
        Object value6 = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
        ((TextView) value6).setText(R.string.__res_0x7f11b392);
        Object value7 = this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
        ((TextView) value7).setText(R.string.__res_0x7f11b39a);
        C2359291HGy.LIZLLL().sendLog("livesdk_wireless_cast_screen_result", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("back_result", "fail")), new Object[0]);
    }

    public StateErrorBrowse(View containerView) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LIZ = containerView;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 31));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 32));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 30));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 29));
    }
}
