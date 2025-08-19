package com.bytedance.android.live.multilink.voicechat.impl.widget;

import X.C0CAV;
import X.C0CCV;
import X.C304500Bpt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public /* synthetic */ class MultiLinkVoiceChatRoomAnchorWidget$registerWindowMangers$1 extends FunctionReferenceImpl implements Function3<Class<? extends C0CAV>, C0CCV, C304500Bpt, C0CAV> {
    public MultiLinkVoiceChatRoomAnchorWidget$registerWindowMangers$1(Object obj) {
        super(3, obj, MultiLinkVoiceChatRoomAnchorWidget.class, "createBaseCommonWindowManager", "createBaseCommonWindowManager(Ljava/lang/Class;Lcom/bytedance/android/live/liveinteract/videotalk/switcher/SwitchLayoutType;Lcom/bytedance/android/live/liveinteract/plantform/commonwindow/GetLayoutConfigResponse;)Lcom/bytedance/android/live/liveinteract/linkbase/api/IWindowManager;", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public final C0CAV invoke(Class<? extends C0CAV> p0, C0CCV c0ccv, C304500Bpt p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p2, "p2");
        return ((MultiLinkVoiceChatRoomAnchorWidget) this.receiver).Di(p0, c0ccv, p2);
    }
}
