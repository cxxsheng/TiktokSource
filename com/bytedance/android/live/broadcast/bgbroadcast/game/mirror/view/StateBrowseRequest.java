package com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view;

import X.C0BIL;
import X.C2359291HGy;
import X.C301360Bkp;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class StateBrowseRequest implements IMirrorState {
    public final View LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState
    public final void LIZ() {
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState
    public final int getType() {
        return 5;
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState
    public final void hide() {
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((ImageView) value).setVisibility(8);
        Object value2 = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((View) value2).setVisibility(8);
    }

    @Override // com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState
    public final void show() {
        IBroadcastService iBroadcastService;
        IBroadcastService iBroadcastService2;
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((ImageView) value).setVisibility(0);
        Object value2 = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((View) value2).setVisibility(0);
        ImageModel imageModelGenBy = ImageModel.genBy(C0BIL.LIZ.getValue().LIZ);
        Object value3 = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        ImageUtil.LJ((ImageView) value3, imageModelGenBy, 0);
        Object value4 = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        ((TextView) value4).setText(R.string.__res_0x7f11b389);
        if (C301360Bkp.LIZ.getValue().booleanValue()) {
            if (LiveFlavorUtils.isDouyin && (iBroadcastService2 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) != null) {
                iBroadcastService2.startBrowse("new");
            }
        } else if (LiveFlavorUtils.isDouyinOnly && (iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) != null) {
            iBroadcastService.startBrowse("old");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", "browse");
        linkedHashMap.put("action_name", "browse_request_show");
        linkedHashMap.put("result", "");
        linkedHashMap.put("time_stamp", String.valueOf(SystemClock.elapsedRealtime()));
        C2359291HGy.LIZLLL().sendLog("livesdk_cast_screen", linkedHashMap, new Object[0]);
    }

    public StateBrowseRequest(View containerView) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LIZ = containerView;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 23));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 24));
    }
}
