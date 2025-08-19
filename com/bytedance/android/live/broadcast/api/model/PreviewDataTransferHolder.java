package com.bytedance.android.live.broadcast.api.model;

import X.C0C5F;
import X.C1446020ncj;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewDataTransferHolder implements Serializable {
    public static final C1446020ncj Companion = new Object() { // from class: X.0ncj
    };
    public static final long serialVersionUID = 1;
    public PreviewSourceParam previewSourceParam;
    public boolean replayRight;
    public C0C5F previewParameters = new C0C5F();
    public List<Integer> paidLiveCreateRights = new ArrayList();
    public long ownerIdOfSellTicket = -1;

    public final long getOwnerIdOfSellTicket() {
        return this.ownerIdOfSellTicket;
    }

    public final List<Integer> getPaidLiveCreateRights() {
        return this.paidLiveCreateRights;
    }

    public final C0C5F getPreviewParameters() {
        return this.previewParameters;
    }

    public final PreviewSourceParam getPreviewSourceParam() {
        return this.previewSourceParam;
    }

    public final boolean getReplayRight() {
        return this.replayRight;
    }

    public final void setOwnerIdOfSellTicket(long j) {
        this.ownerIdOfSellTicket = j;
    }

    public final void setPreviewSourceParam(PreviewSourceParam previewSourceParam) {
        this.previewSourceParam = previewSourceParam;
    }

    public final void setReplayRight(boolean z) {
        this.replayRight = z;
    }

    public final void setPaidLiveCreateRights(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.paidLiveCreateRights = list;
    }

    public final void setPreviewParameters(C0C5F c0c5f) {
        Intrinsics.checkNotNullParameter(c0c5f, "<set-?>");
        this.previewParameters = c0c5f;
    }
}
