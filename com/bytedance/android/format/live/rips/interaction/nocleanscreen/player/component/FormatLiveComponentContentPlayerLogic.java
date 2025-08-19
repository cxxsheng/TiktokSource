package com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.component;

import X.C1322390kPK;
import X.C1E10;
import X.C1E23;
import X.C969780bEb;
import com.bytedance.android.format.live.rips.api.IFormatLiveComponentContentPlayerApi;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS159S0110000_49;
import kotlin.jvm.internal.ALambdaS574S0200000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FormatLiveComponentContentPlayerLogic extends BasicRipsLogic<C969780bEb> implements IFormatLiveComponentContentPlayerApi {
    public static final C1E10 Companion = new Object() { // from class: X.1E10
    };
    public Map<String, ? extends Object> currentDisplayContent;
    public C1E23 innerHeadLineView;
    public C1E23 innerOpeningChatView;

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveComponentContentPlayerApi
    public C1E23 getHeadLineView() {
        return this.innerHeadLineView;
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveComponentContentPlayerApi
    public C1E23 getOpeningChatView() {
        return this.innerOpeningChatView;
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveComponentContentPlayerApi
    public boolean isCoverLayerVisible() {
        C969780bEb state = getState();
        if (state != null) {
            return state.a;
        }
        return false;
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveComponentContentPlayerApi
    public void stopOpeningChat() {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS880S0100000_49(this, 51));
    }

    public final void setHeadLineView(C1E23 headLiveView) {
        Intrinsics.checkNotNullParameter(headLiveView, "headLiveView");
        this.innerHeadLineView = headLiveView;
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveComponentContentPlayerApi
    public void setOpeningChatView(C1E23 openingChatView) {
        Intrinsics.checkNotNullParameter(openingChatView, "openingChatView");
        this.innerOpeningChatView = openingChatView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveComponentContentPlayerLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveComponentContentPlayerApi
    public void dismissCoverLayer(boolean z) {
        C969780bEb state = getState();
        if (state != null && !state.a) {
            return;
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS159S0110000_49(this, z, 0));
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveComponentContentPlayerApi
    public void setCoverLayerContent(Map<String, ? extends Object> map) {
        if (Intrinsics.areEqual(this.currentDisplayContent, map)) {
            C1322390kPK.LIZ("VIEW_ACT", "cover same content, return");
        } else {
            this.currentDisplayContent = map;
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS574S0200000_49((Map) map, (Map<String, ? extends Object>) this, (FormatLiveComponentContentPlayerLogic) 8));
        }
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveComponentContentPlayerApi
    public void showCoverLayer(boolean z) {
        C969780bEb state = getState();
        if (state != null && state.a) {
            return;
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS159S0110000_49(this, z, 1));
    }
}
