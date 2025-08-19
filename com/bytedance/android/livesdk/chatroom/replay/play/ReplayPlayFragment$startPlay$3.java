package com.bytedance.android.livesdk.chatroom.replay.play;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes34.dex */
public /* synthetic */ class ReplayPlayFragment$startPlay$3 extends FunctionReferenceImpl implements Function6<Long, String, Bundle, String, Boolean, Boolean, Unit> {
    public ReplayPlayFragment$startPlay$3(Object obj) {
        super(6, obj, ReplayPlayFragment.class, "jumpToOtherRoom", "jumpToOtherRoom(JLjava/lang/String;Landroid/os/Bundle;Ljava/lang/String;ZZ)V", 0);
    }

    public final void invoke(long j, String str, Bundle bundle, String str2, boolean z, boolean z2) {
        ((ReplayPlayFragment) this.receiver).Sg(j, str, bundle, str2, z, z2);
    }

    @Override // kotlin.jvm.functions.Function6
    public /* bridge */ /* synthetic */ Unit invoke(Long l, String str, Bundle bundle, String str2, Boolean bool, Boolean bool2) {
        invoke(l.longValue(), str, bundle, str2, bool.booleanValue(), bool2.booleanValue());
        return Unit.INSTANCE;
    }
}
