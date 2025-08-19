package com.bytedance.android.live.broadcast.category.viewmodel;

import X.C079A;
import X.C0C7G;
import X.C1408870meo;
import X.C1445340nbd;
import X.C2359291HGy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import Y.AObjectS167S0100000_30;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.broadcast.api.model.CategoryNode;
import com.bytedance.android.live.broadcast.api.model.CategoryScene;
import com.bytedance.android.live.broadcast.model.Challenge;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_VIDEO_KTV_ENABLE;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class PreviewGameCategoryWidget extends PreviewCategoryWidget {
    public String LLIZ() {
        return "PreviewGameCategoryWidget";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a221";
    }

    @Override // com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryWidget, com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public PreviewGameCategoryWidget() {
        super(CategoryScene.GAME);
    }

    @Override // com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryWidget, com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        View view;
        super.onCreate();
        Ah().bl1().observe(this, new AObjectS167S0100000_30(this, 9));
        ((LiveData) Ah().q.getValue()).observe(this, new AObjectS167S0100000_30(this, 10));
        Ch().cl1().observe(this, new AObjectS167S0100000_30(this, 11));
        if (C1408870meo.LIZ.getValue().intValue() > 0 && LIVE_VIDEO_KTV_ENABLE.INSTANCE.getValue().booleanValue() && (view = this.contentView) != null) {
            view.setBackground(null);
        }
        UtilityKotlinExtentionsKt.LJIIZILJ(1L, false, false, new ALambdaS861S0100000_30(this, 110));
    }

    @Override // com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryWidget
    public final void Fh(CategoryNode categoryNode) {
        ((C1445340nbd) this.v.getValue()).LJ(categoryNode);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        if (liveMode == LiveMode.SCREEN_RECORD) {
            HashMap<CategoryScene, List<CategoryNode>> value = Ah().Yk1().getValue();
            if (value == null || value.isEmpty()) {
                zh(CategoryScene.GAME);
            }
        }
    }

    @Override // com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryWidget
    public final void Dh(HashMap<CategoryScene, List<CategoryNode>> map) {
        LiveMode value;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1 = Bh().vl1();
        if (interfaceC1162204ZtVl1 != null) {
            value = interfaceC1162204ZtVl1.getValue();
        } else {
            value = null;
        }
        if (value != LiveMode.SCREEN_RECORD) {
            return;
        }
        ((C1445340nbd) this.v.getValue()).LIZ(map, new PreviewGameCategoryWidget$onCategoryFetched$1(this));
    }

    @Override // com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryWidget
    public final void Eh(CategoryNode categoryNode) {
        String currentUserIdStr;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        super.Eh(categoryNode);
        LiveMode value = null;
        if (categoryNode != null && categoryNode.categoryId != null && categoryNode.challengeId != null) {
            ((C1445340nbd) this.v.getValue()).LJFF(categoryNode);
            String str = categoryNode.challengeIdStr;
            String str2 = categoryNode.challengeName;
            if (str != null && str.length() > 0 && str2 != null && str2.length() > 0) {
                Challenge challenge = new Challenge(str, str2);
                challenge.isCategoryBind = true;
                challenge.source = "vertical_record";
                Bh().ll1().setValue(challenge);
            } else {
                Challenge value2 = Bh().ll1().getValue();
                if (value2 != null && value2.isCategoryBind) {
                    Bh().ll1().setValue(null);
                }
            }
            Bh().kl1().setValue(categoryNode);
            if (categoryNode.isOtherCategory && C079A.LIZ()) {
                ((LiveData) Ah().g.getValue()).postValue(categoryNode);
            }
            if (Intrinsics.areEqual(Ah().cl1().getValue(), Boolean.TRUE)) {
                HashMap map = new HashMap();
                InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
                if (interfaceC1485280oe3User != null) {
                    currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
                } else {
                    currentUserIdStr = null;
                }
                map.put("anchor_id", String.valueOf(currentUserIdStr));
                map.put("request_page", "live_start");
                map.put(MiPushMessage.KEY_CONTENT, String.valueOf(categoryNode.title));
                StartLiveViewModel startLiveViewModelBh = Bh();
                if (startLiveViewModelBh != null && (interfaceC1162204ZtVl1 = startLiveViewModelBh.vl1()) != null) {
                    value = interfaceC1162204ZtVl1.getValue();
                }
                map.put("live_type", C0C7G.LIZ(value));
                C2359291HGy.LIZLLL().sendLog("livesdk_room_content_select_click", map, new Object[0]);
            }
        }
    }
}
