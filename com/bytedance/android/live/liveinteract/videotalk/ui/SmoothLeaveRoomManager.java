package com.bytedance.android.live.liveinteract.videotalk.ui;

import X.C309360Bxj;
import X.InterfaceC1616790s4A;
import Y.AConsumerS94S0100000_6;
import android.view.View;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class SmoothLeaveRoomManager {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(DataCenter dataCenter) {
        if (dataCenter != null) {
            dataCenter.lambda$put$1("not_multi_video_feed", Boolean.FALSE);
            if (dataCenter != null) {
                dataCenter.lambda$put$1("feed_live_enter_sei_version", 0);
                dataCenter.lambda$put$1("feed_live_enter_ui_layout", 0);
                dataCenter.lambda$put$1("feed_live_seat_list_model", new ArrayList());
                dataCenter.lambda$put$1("feed_live_enter_sei_sub_scene", 0);
            }
        }
        if (dataCenter != null) {
            dataCenter.lambda$put$1("audio_ktv_current_sing_user_id", "");
            if (dataCenter != null) {
                dataCenter.lambda$put$1("audio_ktv_video_state_sei_data", null);
                dataCenter.lambda$put$1("audio_ktv_sei_parse_result_data", null);
                dataCenter.lambda$put$1("video_ktv_sei_model", null);
                dataCenter.lambda$put$1("video_ktv_current_sing_user_id", "");
                dataCenter.lambda$put$1("data_room_enter_info", null);
            }
        }
    }

    public static Disposable LIZIZ(View viewToCapture, DataCenter dataCenter) {
        PublishSubject publishSubjectOnEvent;
        Intrinsics.checkNotNullParameter(viewToCapture, "viewToCapture");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4AD8 = C309360Bxj.LJIIJ().D8();
        if (interfaceC1616790s4AD8 != null && (publishSubjectOnEvent = interfaceC1616790s4AD8.onEvent()) != null) {
            return publishSubjectOnEvent.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(viewToCapture, dataCenter, 44), 197));
        }
        return null;
    }
}
