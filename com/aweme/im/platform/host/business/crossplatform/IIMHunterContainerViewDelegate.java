package com.aweme.im.platform.host.business.crossplatform;

import android.net.Uri;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public interface IIMHunterContainerViewDelegate {
    void LIZ(HunterContainerView hunterContainerView, Uri uri, Conversation conversation, String str, Message message, String str2, JSONObject jSONObject, List<String> list);

    void LIZIZ(HunterContainerView hunterContainerView, Conversation conversation, String str, Message message, String str2, JSONObject jSONObject, List<String> list);
}
