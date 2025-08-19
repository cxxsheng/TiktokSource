package com.aweme.im.platform.host.business.crossplatform;

import X.C1730160v11;
import android.net.Uri;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class IMHunterContainerViewDelegate implements IIMHunterContainerViewDelegate {
    public static volatile IMHunterContainerViewDelegate LIZ;

    public static IMHunterContainerViewDelegate LIZJ() {
        if (LIZ == null) {
            synchronized (IMHunterContainerViewDelegate.class) {
                if (LIZ == null) {
                    LIZ = new IMHunterContainerViewDelegate();
                }
            }
        }
        return LIZ;
    }

    @Override // com.aweme.im.platform.host.business.crossplatform.IIMHunterContainerViewDelegate
    public final void LIZIZ(HunterContainerView view, Conversation conversation, String str, Message message, String str2, JSONObject jSONObject, List<String> list) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.LJIJI(new HunterDynamicData(str2, C1730160v11.LIZ(conversation, str, message, jSONObject, null, list), null, null, null, null, null, null, 1020));
    }

    @Override // com.aweme.im.platform.host.business.crossplatform.IIMHunterContainerViewDelegate
    public final void LIZ(HunterContainerView view, Uri uri, Conversation conversation, String str, Message message, String str2, JSONObject jSONObject, List<String> list) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(uri, "uri");
        HunterContainerView.bind$default(view, uri, new HunterDynamicData(str2, C1730160v11.LIZ(conversation, str, message, jSONObject, null, list), null, null, null, null, null, null, 1020), null, null, 12, null);
    }
}
