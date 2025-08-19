package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.livesdk.gift.model.IGift;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class UpdatePanelGiftSearch extends GiftRepoAction {
    public final Map<String, String> eventTrack;
    public final List<IGift> searchResult;

    public final Map<String, String> getEventTrack() {
        return this.eventTrack;
    }

    public final List<IGift> getSearchResult() {
        return this.searchResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UpdatePanelGiftSearch(List<? extends IGift> searchResult, Map<String, String> map) {
        super("UpdatePanelGiftSearch");
        Intrinsics.checkNotNullParameter(searchResult, "searchResult");
        this.searchResult = searchResult;
        this.eventTrack = map;
    }
}
