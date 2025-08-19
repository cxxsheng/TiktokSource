package com.bytedance.android.livesdk.chatroom.event;

import X.C1954907eS;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSReportAnchorEvent extends C1954907eS {
    public VSReportAnchorEvent(String str, long j, String str2) {
        super(str, j, str2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VSReportAnchorEvent(String str, long j, String str2, String str3, String secAudienceId, String str4, String str5, boolean z) {
        super(str, str2, str3, secAudienceId, j, z, str4, str5);
        Intrinsics.checkNotNullParameter(secAudienceId, "secAudienceId");
    }
}
