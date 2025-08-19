package X;

import Y.ADListenerS714S0100000_30;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.avadjust.LiveAVAdjustFragment;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nTO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1440230nTO extends PreviewSimpleToolbarItem {
    public final Context L;
    public final CompositeDisposable M;
    public final StartLiveEventViewModel N;

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        this.M.dispose();
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final void LJJIFFI() {
        NextLiveData<Integer> nextLiveDataBl1;
        super.LJJIFFI();
        StartLiveEventViewModel startLiveEventViewModel = this.N;
        if (startLiveEventViewModel != null && (nextLiveDataBl1 = startLiveEventViewModel.bl1()) != null) {
            nextLiveDataBl1.postValue(2);
        }
        List<String> list = LiveEffectContext.LJII;
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        InterfaceC1433310nIE interfaceC1433310nIELIZIZ = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZIZ();
        Context context = this.L;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        LiveAVAdjustFragment liveAVAdjustFragmentLJIJI = interfaceC1433310nIELIZIZ.LJIJI((FragmentActivity) context, "live_take_page");
        if (liveAVAdjustFragmentLJIJI != null) {
            liveAVAdjustFragmentLJIJI.setOnDismissListener(new ADListenerS714S0100000_30(this, 7));
        }
        InterfaceC1433380nIL interfaceC1433380nILLJII = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LJII();
        HashMap<String, String> map = new HashMap<>();
        map.put("event_page", "live_take_page");
        interfaceC1433380nILLJII.sendLog("livesdk_anchor_av_adjust_click", map);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1440230nTO(Context context, RoomCreateInfo.ConfigItem config, PreviewWidgetContext dataContext) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.L = context;
        this.M = new CompositeDisposable();
        PreviewDataContext.c.getClass();
        this.N = (StartLiveEventViewModel) C302980BnR.LIZ(StartLiveEventViewModel.class);
        LJIIJ(config.j, false);
        this.q = config.k;
        LJIJ(false);
    }
}
