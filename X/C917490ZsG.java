package X;

import Y.AConsumerS109S0100000_22;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.keva.Keva;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.api.LiveDislikeApi;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZsG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C917490ZsG extends VHWidget {
    public final LiveDislikeApi o;
    public Aweme p;
    public final C917500ZsH q;

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LiveReportOptimizationWidget";
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        this.p = null;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
        EventCenter.registerJsEventSubscriber("anchor_live_room_event", this.q);
        C917390Zs6.LIZ = Eh().T;
        C1EWD.LIZJ(3, "LiveReportOptimizationWidget", "register JsEventSubscriber ");
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        EventCenter.unregisterJsEventSubscriber("anchor_live_room_event", this.q);
        C917390Zs6.LIZ = 0L;
        C1EWD.LIZJ(3, "LiveReportOptimizationWidget", "unregister JsEventSubscriber ");
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        EventCenter.unregisterJsEventSubscriber("anchor_live_room_event", this.q);
        C1EWD.LIZJ(3, "LiveReportOptimizationWidget", "unregister JsEventSubscriber ");
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0ZsH] */
    public C917490ZsG() {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        BusinessComponentServiceUtils.getLiveAllService().getClass();
        sb.append(Live.getLiveDomain());
        this.o = (LiveDislikeApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).build().create(LiveDislikeApi.class);
        this.q = new JsEventSubscriber() { // from class: X.0ZsH
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws NumberFormatException {
                String string;
                String string2;
                long roomId;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (TextUtils.equals(jsEvent.getEventName(), "anchor_live_room_event")) {
                    C1EWD.LIZJ(3, "LiveReportOptimizationWidget", "onReceiveJsEvent anchor_live_room_event");
                    Aweme aweme = this.a.p;
                    if (aweme == null) {
                        return;
                    }
                    XReadableMap params = jsEvent.getParams();
                    String str = "";
                    if (params == null || (string = params.getString("room_id")) == null) {
                        string = "";
                    }
                    XReadableMap params2 = jsEvent.getParams();
                    if (params2 == null || (string2 = params2.getString("multi_reason")) == null) {
                        string2 = "";
                    }
                    if (TextUtils.equals(aweme.getAid(), string)) {
                        C917490ZsG c917490ZsG = this.a;
                        c917490ZsG.getClass();
                        Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
                        if (roomLIZ != null) {
                            roomId = roomLIZ.getRoomId();
                        } else {
                            roomId = 0;
                        }
                        String authorUid = aweme.getAuthorUid();
                        Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
                        long j = Long.parseLong(authorUid);
                        String requestId = aweme.getRequestId();
                        if (requestId != null) {
                            str = requestId;
                        }
                        if (!aweme.isAd()) {
                            c917490ZsG.o.dislikeLiveRoomWithMultiReason(roomId, j, str, "", c917490ZsG.Eh().j, "live_cell", string2, c917490ZsG.Eh().T, 0L).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(182), 215), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(183), 215));
                        }
                        XReadableMap params3 = jsEvent.getParams();
                        if (params3 != null && params3.getBoolean("need_remove")) {
                            C1EWD.LIZJ(3, "LiveReportOptimizationWidget", "need_remove is true");
                            if (string.length() != 0) {
                                Keva repo = Keva.getRepo("need_delete_room_after_report");
                                Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
                                String[] stringArray = repo.getStringArray("room_list", new String[0]);
                                if (stringArray == null) {
                                    stringArray = new String[0];
                                }
                                List mutableList = ArraysKt___ArraysKt.toMutableList(stringArray);
                                if (!mutableList.contains(string)) {
                                    if (mutableList.size() >= 10) {
                                        mutableList.remove(0);
                                    }
                                    mutableList.add(string);
                                }
                                repo.storeStringArray("room_list", (String[]) mutableList.toArray(new String[0]));
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("record need deleted room ");
                                sb2.append(string);
                                sb2.append(" in keva");
                                C1EWD.LIZJ(3, "LiveReportOptimizationWidget", StringBuilderCache.release(sb2));
                            }
                            EventBusWrapper.post(new C039V(string));
                        }
                    }
                }
            }
        };
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        C920120ZwV c920120ZwV;
        VHPreviewContext vHPreviewContextEh = Eh();
        Aweme aweme = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        }
        this.p = aweme;
    }
}
