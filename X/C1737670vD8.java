package X;

import android.view.View;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHelper;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* renamed from: X.0vD8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737670vD8 {
    public static void LIZ(Conversation conversation, String str, View view, AvatarImageView avatarImageView, Map map) {
        String str2;
        String str3;
        Map mapMapOf;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        ActivityStack.getTopActivity();
        c1736950vByLIZJ.getClass();
        if (map != null) {
            str2 = (String) map.get("message_page_from");
        } else {
            str2 = null;
        }
        if (str2 != null && str2.length() > 0) {
            linkedHashMap.put("message_page_from", str2);
        }
        Map<String, Boolean> map2 = ImSceneSayHelloHelper.LIZ;
        EntryLightInteractionConf entryLightInteractionConfLIZ = ImSceneSayHelloHelper.LIZ(conversation);
        String strLJI = entryLightInteractionConfLIZ.LJI();
        if (strLJI != null && strLJI.length() != 0) {
            str3 = "chat_cell_festival_shortcut";
        } else {
            str3 = "chat_cell_shortcut";
        }
        LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
        C1735060v8v c1735060v8v = new C1735060v8v();
        c1735060v8v.LJFF(entryLightInteractionConfLIZ);
        c1735060v8v.LJIILIIL(str);
        C1736950vBy c1736950vByLIZJ2 = C579310Mh4.LIZJ();
        ActivityStack.getTopActivity();
        c1736950vByLIZJ2.getClass();
        if (str2 != null && str2.length() > 0) {
            mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("message_page_from", str2));
        } else {
            mapMapOf = null;
        }
        if (linkedHashMap.isEmpty()) {
            linkedHashMap = null;
        }
        c1735060v8v.LJI(new C1734970v8m(str3, "message", mapMapOf, linkedHashMap, "message", false, false, null, null, false, null, null, null, null, null, null, null, 0, null, null, 1048480));
        c1735060v8v.LIZIZ(new C1737590vD0(view, avatarImageView));
        c1735060v8v.LJII(new C1382170lxk(true, 2));
        C1735050v8u c1735050v8uLIZ = c1735060v8v.LIZ();
        if (view != null) {
            C1744080vNT.LJI(view, c1735050v8uLIZ, LinkScene.LIGHT_INTERACT);
        }
        lightInteractionService.LIZJ(c1735050v8uLIZ);
        ImSceneSayHelloHelper.LJIILJJIL(conversation, 3);
    }
}
