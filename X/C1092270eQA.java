package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.barrage.ChangeSettingSource;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.OptionDescItemLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eQA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1092270eQA extends OptionAction {
    public final ActionsManager h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1092270eQA(ActionsManager actionsManager) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.h = actionsManager;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LIZ(v);
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) throws Resources.NotFoundException {
        InterfaceC1092620eQj previewBarrageService;
        OptionDescItemLayout optionDescItemLayout;
        Resources resources;
        Intrinsics.checkNotNullParameter(v, "v");
        LJ(this.h.o, "livesdk_preview_bullet_comment_icon_click");
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (previewBarrageService = liveService.getPreviewBarrageService()) != null) {
            if (previewBarrageService.LIZJ()) {
                ActionsManager actionsManager = this.h;
                Context context = actionsManager.f;
                if (context != null) {
                    previewBarrageService.LIZ(context, new C04W5(actionsManager.o, actionsManager.y));
                }
                this.h.LJJJJI();
                return;
            }
            previewBarrageService.LIZIZ(ChangeSettingSource.PREVIEW_LONG_PRESS_PANEL);
            CharSequence text = null;
            if ((v instanceof OptionDescItemLayout) && (optionDescItemLayout = (OptionDescItemLayout) v) != null) {
                ImageView imageView = optionDescItemLayout.b;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f0833b7);
                }
                TextView textView = optionDescItemLayout.a;
                if (textView != null) {
                    Context context2 = optionDescItemLayout.getContext();
                    if (context2 != null && (resources = context2.getResources()) != null) {
                        text = resources.getText(R.string.__res_0x7f115278);
                    }
                    textView.setText(text);
                }
            }
            LJ(this.h.o, "livesdk_preview_bullet_comment_icon_show");
        }
    }

    public final void LJ(Room room, String str) {
        boolean zLIZJ;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String idStr;
        String ownerUserIdString;
        InterfaceC1092620eQj previewBarrageService;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (previewBarrageService = liveService.getPreviewBarrageService()) != null) {
            zLIZJ = previewBarrageService.LIZJ();
        } else {
            zLIZJ = false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!zLIZJ) {
            str2 = "bullet_comment_open";
        } else {
            str2 = "bullet_comment_set";
        }
        linkedHashMap.put("icon_status", str2);
        linkedHashMap.put("event_page", "live");
        Map<String, String> map = this.h.y;
        String str7 = "";
        if (map == null || (str3 = map.get("action_type")) == null) {
            str3 = "";
        }
        linkedHashMap.put("action_type", str3);
        Map<String, String> map2 = this.h.y;
        if (map2 == null || (str4 = map2.get("enter_from_merge")) == null) {
            str4 = "";
        }
        linkedHashMap.put("enter_from_merge", str4);
        Map<String, String> map3 = this.h.y;
        if (map3 == null || (str5 = map3.get("enter_method")) == null) {
            str5 = "";
        }
        linkedHashMap.put("enter_method", str5);
        Map<String, String> map4 = this.h.y;
        if (map4 == null || (str6 = map4.get("request_id")) == null) {
            str6 = "";
        }
        linkedHashMap.put("request_id", str6);
        if (room == null || (idStr = room.getIdStr()) == null) {
            idStr = "";
        }
        linkedHashMap.put("room_id", idStr);
        if (room != null && (ownerUserIdString = room.getOwnerUserIdString()) != null) {
            str7 = ownerUserIdString;
        }
        linkedHashMap.put("anchor_id", str7);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, linkedHashMap, "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.LiveDanmakuSettingAction", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.LiveDanmakuSettingAction", "sendLog", "(Ljava/lang/String;Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "0");
    }
}
