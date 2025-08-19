package X;

import android.content.Context;
import android.net.Uri;
import com.aweme.im.platform.host.business.crossplatform.HunterPosition;
import com.aweme.im.platform.host.business.crossplatform.jsruntime.IMJsRuntimeAbilityImpl;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0vTA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1747610vTA {
    void LIZ(Context context, String str, Conversation conversation, String str2, Message message, String str3, JSONObject jSONObject, List<String> list);

    void LIZIZ(Context context, Uri uri, String str, JSONObject jSONObject);

    void LIZJ(String str, Map map, JSONObject jSONObject);

    void LIZLLL(String str);

    void LJ(HunterPosition hunterPosition);

    void LJFF(String str, Conversation conversation, String str2, Message message, String str3, JSONObject jSONObject, List<String> list);

    JSONObject LJI(Conversation conversation, String str, Message message, JSONObject jSONObject, Uri uri, List<String> list);

    boolean LJII();

    IMJsRuntimeAbilityImpl LJIIIIZZ();

    List<IHunterAbility> LJIIIZ();

    JSONObject LJIIJ(HunterDynamicData hunterDynamicData, JSONObject jSONObject);
}
