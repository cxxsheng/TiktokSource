package X;

import com.bytedance.android.live.liveinteract.linkpanel.fragment.VideoTalkSettingFragment;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BS5, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BS5 {
    public static VideoTalkSettingFragment LIZ(C0BUS dialog, IRoom room, boolean z, boolean z2, int i, DataCenter dataCenter, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(room, "room");
        VideoTalkSettingFragment videoTalkSettingFragment = new VideoTalkSettingFragment();
        videoTalkSettingFragment.c = dialog;
        FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(room);
        Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.IRoom");
        IRoom iRoom = (IRoom) flexOriginInstance;
        Intrinsics.checkNotNullParameter(iRoom, "<set-?>");
        videoTalkSettingFragment.j = iRoom;
        videoTalkSettingFragment.k = z;
        videoTalkSettingFragment.l = z2;
        videoTalkSettingFragment.f5896m = i;
        videoTalkSettingFragment.n = dataCenter;
        videoTalkSettingFragment.o = z3;
        videoTalkSettingFragment.p = z4;
        C293140BUf c293140BUf = videoTalkSettingFragment.w;
        if (c293140BUf != null) {
            c293140BUf.LIZ();
        }
        return videoTalkSettingFragment;
    }
}
