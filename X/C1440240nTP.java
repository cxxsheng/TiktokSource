package X;

import Y.ADListenerS714S0100000_30;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.cameramovement.LiveCameraMovementDialog;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nTP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1440240nTP extends PreviewSimpleToolbarItem {
    public final Context L;
    public final StartLiveEventViewModel M;

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final void LJJIFFI() {
        NextLiveData<Integer> nextLiveDataBl1;
        super.LJJIFFI();
        StartLiveEventViewModel startLiveEventViewModel = this.M;
        if (startLiveEventViewModel != null && (nextLiveDataBl1 = startLiveEventViewModel.bl1()) != null) {
            nextLiveDataBl1.postValue(2);
        }
        LiveCameraMovementDialog liveCameraMovementDialog = new LiveCameraMovementDialog(LiveEffectContextFactoryDelegate$Type.DEFAULT, LiveEffectScene.Preview);
        Context context = this.L;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        liveCameraMovementDialog.show(supportFragmentManager, "PreviewCameraMovementToolbarItem");
        liveCameraMovementDialog.setOnDismissListener(new ADListenerS714S0100000_30(this, 8));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1440240nTP(Context context, RoomCreateInfo.ConfigItem config, PreviewWidgetContext dataContext) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.L = context;
        LJIIJ(config.j, false);
        this.q = config.k;
        LJIJ(false);
        PreviewDataContext.c.getClass();
        this.M = (StartLiveEventViewModel) C302980BnR.LIZ(StartLiveEventViewModel.class);
    }
}
