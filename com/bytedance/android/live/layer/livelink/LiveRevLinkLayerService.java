package com.bytedance.android.live.layer.livelink;

import X.C07VH;
import X.C1486420oft;
import X.C20962316tm;
import X.InterfaceC1610706Cg;
import X.InterfaceC20988416xz;
import Y.AObjectS38S0000000_30;
import Y.AObjectS509S0100000_30;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.layer.api.ILiveRevLinkLayerService;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class LiveRevLinkLayerService implements ILiveRevLinkLayerService, InterfaceC1610706Cg, C07VH {
    @Override // X.C07VH
    public void onStart() {
    }

    @Override // X.C07VH
    public void onStop() {
    }

    @Override // com.bytedance.android.live.layer.api.ILiveRevLinkLayerService
    public Class<? extends Widget> getAnchorLinkWidget() {
        return C1486420oft.class;
    }

    @Override // com.bytedance.android.live.layer.api.ILiveRevLinkLayerService
    public void loadAnchorLinkContextWidget(WidgetManager widgetManager) {
        if (widgetManager != null) {
            widgetManager.load(new LiveWidget() { // from class: X.0oft
                public final CompositeDisposable a = new CompositeDisposable();

                @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
                public final void onDestroy() {
                    super.onDestroy();
                    CompositeDisposable compositeDisposable = this.a;
                    if (compositeDisposable != null) {
                        compositeDisposable.dispose();
                    }
                    Ig(false);
                }

                @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
                public final void onCreate() {
                    C17G4 roomContext;
                    super.onCreate();
                    Ig(true);
                    DataCenter dataCenter = this.dataCenter;
                    if (dataCenter != null && Intrinsics.areEqual(dataCenter.get("data_is_anchor", (String) Boolean.FALSE), Boolean.TRUE)) {
                        Pair pairLIZ = C183P.LIZ(new AObjectS509S0100000_30(this, 8));
                        C183Q.LIZ("connect_data_context", (C1627510sLS) pairLIZ.getFirst());
                        this.a.add((Disposable) pairLIZ.getSecond());
                        Pair pairLIZ2 = C183P.LIZ(new AObjectS38S0000000_30(11));
                        C183Q.LIZ("anchor_linker_rtc_service", (C1627510sLS) pairLIZ2.getFirst());
                        this.a.add((Disposable) pairLIZ2.getSecond());
                        if (C05GZ.LIZ.getValue().booleanValue()) {
                            InterfaceC15980067j.LJJLIL.getClass();
                            InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
                            if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
                                roomContext.bZ0();
                            }
                        }
                    }
                }

                public final void Ig(boolean z) {
                    String str;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("component ");
                    if (z) {
                        str = TrackLoadSettingsAtom.TYPE;
                    } else {
                        str = "unload";
                    }
                    sb.append(str);
                    sb.append(" success, elementType is ");
                    sb.append(getElementType());
                    sb.append(", class is ");
                    sb.append(C1486420oft.class.getSimpleName());
                    Logger.i("InteractionFrameworkTracer", StringBuilderCache.release(sb));
                }
            });
        }
    }

    @Override // com.bytedance.android.live.layer.api.ILiveRevLinkLayerService
    public Observable<ExtraResponse<Object, Extra>> sendSignalV3(long j, String str, int i) {
        return C20962316tm.LIZ(InterfaceC20988416xz.LIZ).sendSignalV3(j, str, i);
    }

    @Override // com.bytedance.android.live.layer.api.ILiveRevLinkLayerService
    public Observable<ExtraResponse<IAnchorLinkUserList, Extra>> getLinkAnchorList(long j, long j2, long j3, long j4, int i, boolean z, String str, long j5) {
        return C20962316tm.LIZ(InterfaceC20988416xz.LIZ).getLinkAnchorList(j, j2, j3, j4, i, z, str, j5);
    }
}
