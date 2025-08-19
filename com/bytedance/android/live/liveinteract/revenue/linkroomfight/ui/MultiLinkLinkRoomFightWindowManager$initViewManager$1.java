package com.bytedance.android.live.liveinteract.revenue.linkroomfight.ui;

import com.bytedance.android.live.base.model.data.ILinkRoomFightUpdateContent;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes51.dex */
public /* synthetic */ class MultiLinkLinkRoomFightWindowManager$initViewManager$1 extends FunctionReferenceImpl implements Function1<ILinkRoomFightUpdateContent, Unit> {
    public MultiLinkLinkRoomFightWindowManager$initViewManager$1(Object obj) {
        super(1, obj, MultiLinkLinkRoomFightWindowManager.class, "onRemoteRoomSilenceStatechanged", "onRemoteRoomSilenceStatechanged(Lcom/bytedance/android/live/base/model/data/ILinkRoomFightUpdateContent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ILinkRoomFightUpdateContent iLinkRoomFightUpdateContent) {
        invoke2(iLinkRoomFightUpdateContent);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ILinkRoomFightUpdateContent iLinkRoomFightUpdateContent) {
        this.receiver.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRemoteRoomSilenceStatechanged: updateContent = ");
        sb.append(iLinkRoomFightUpdateContent);
        ALogger.i("link_room_fight", StringBuilderCache.release(sb));
    }
}
