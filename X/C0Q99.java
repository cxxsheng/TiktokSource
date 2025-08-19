package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.type.SubtitleMessage;
import com.ss.bytertc.engine.type.SubtitleMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Q99, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q99 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(IRoom iRoom) {
        int iLIZJ = LIZJ(iRoom);
        if (iLIZJ != 1 && iLIZJ != 2 && LIZJ(iRoom) != 3) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(IRoom iRoom) {
        if (C0Q6X.LIZIZ().getGuestCanAdjustPublicScreen() != 0) {
            if (C0Q6X.LIZIZ().getGuestCanAdjustPublicScreen() == 2) {
                return true;
            }
            return false;
        }
        if (LIZJ(iRoom) != 0) {
            return true;
        }
        return false;
    }

    public static int LIZJ(IRoom iRoom) {
        String str;
        IRoom value;
        String anchorAbValue;
        if (iRoom == null) {
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room == null || (value = room.getValue()) == null || (anchorAbValue = value.getAnchorAbValue("audio_room_subtitle_opt")) == null) {
                return 0;
            }
            return Integer.parseInt(anchorAbValue);
        }
        Map<String, String> anchorABMap = iRoom.getAnchorABMap();
        if (anchorABMap == null || (str = anchorABMap.get("audio_room_subtitle_opt")) == null) {
            return 0;
        }
        return Integer.parseInt(str);
    }

    public static boolean LIZLLL(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        if (!StringsKt__StringsKt.contains$default((CharSequence) json, (CharSequence) "audio_subtitle", false, 2, (Object) null) || !StringsKt__StringsKt.contains$default((CharSequence) json, (CharSequence) "subtitles", false, 2, (Object) null) || !StringsKt__StringsKt.contains$default((CharSequence) json, (CharSequence) "user_id", false, 2, (Object) null) || !StringsKt__StringsKt.contains$default((CharSequence) json, (CharSequence) "text", false, 2, (Object) null) || !StringsKt__StringsKt.contains$default((CharSequence) json, (CharSequence) "definite", false, 2, (Object) null) || !StringsKt__StringsKt.contains$default((CharSequence) json, (CharSequence) "sequence", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public static void LJI(List subtitleItemList) {
        Intrinsics.checkNotNullParameter(subtitleItemList, "subtitleItemList");
        StringBuilder sb = new StringBuilder();
        Iterator it = subtitleItemList.iterator();
        while (it.hasNext()) {
            C666310Py6 c666310Py6 = (C666310Py6) it.next();
            sb.append("userId=");
            sb.append(c666310Py6.LIZIZ);
            sb.append(", text=");
            sb.append(c666310Py6.LIZJ);
            sb.append(", definite=");
            sb.append(c666310Py6.LJ);
            sb.append(", sequence=");
            sb.append(c666310Py6.LIZLLL);
            sb.append("\n");
        }
        Intrinsics.checkNotNullExpressionValue(sb.toString(), "toString(...)");
    }

    public static HybridCard LJFF(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        String subtitlePatchUrl = C0Q6X.LIZIZ().getSubtitlePatchUrl();
        if (subtitlePatchUrl.length() == 0) {
            subtitlePatchUrl = "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/audiochat_stage_douyin/pages/subtitle_patch/template.js?business_group=-1";
        }
        sb.append(subtitlePatchUrl);
        sb.append("&width=");
        sb.append(i);
        sb.append("&height=");
        sb.append(C0Q9B.u);
        Uri uriCreateLynxSchemeByUrl = AnnieHelper.createLynxSchemeByUrl(StringBuilderCache.release(sb));
        if (C0Q6X.LIZIZ().getSubtitleEnableEffect()) {
            uriCreateLynxSchemeByUrl = Uri.parse(uriCreateLynxSchemeByUrl.toString()).buildUpon().appendQueryParameter("enable_canvas", ProfileManager.VERSION).build();
            Intrinsics.checkNotNullExpressionValue(uriCreateLynxSchemeByUrl, "build(...)");
        }
        HybridCard hybridCard = ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).getHybridCard(context, uriCreateLynxSchemeByUrl, new CommonLifecycle() { // from class: X.0Q9d
        });
        if (hybridCard != null) {
            hybridCard.load(null, null);
        }
        return hybridCard;
    }

    public static C666310Py6 LJII(SubtitleMessage subtitleMessage, List list) {
        Object next;
        Intrinsics.checkNotNullParameter(subtitleMessage, "subtitleMessage");
        C666310Py6 c666310Py6 = new C666310Py6();
        String userId = subtitleMessage.userId;
        Intrinsics.checkNotNullExpressionValue(userId, "userId");
        c666310Py6.LIZIZ = userId;
        String text = subtitleMessage.text;
        Intrinsics.checkNotNullExpressionValue(text, "text");
        c666310Py6.LIZJ = text;
        c666310Py6.LIZLLL = subtitleMessage.sequence;
        c666310Py6.LJ = subtitleMessage.definite;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((ILinkPlayerInfoBridge) next).getInteractId(), subtitleMessage.userId)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) next;
            if (iLinkPlayerInfoBridge != null) {
                c666310Py6.LIZ = iLinkPlayerInfoBridge.getUser();
            }
        }
        return c666310Py6;
    }

    public static List LJ(String json, List list) {
        IBaseUser owner;
        IRoom value;
        Intrinsics.checkNotNullParameter(json, "json");
        List listLIZ = GsonHelper.LIZ(C0Q9X.class, json);
        Intrinsics.checkNotNullExpressionValue(listLIZ, "fromJsonArray(...)");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((ArrayList) listLIZ).iterator();
        while (it.hasNext()) {
            C0Q9X c0q9x = (C0Q9X) it.next();
            arrayList.add(new SubtitleMessage(c0q9x.LIZLLL(), c0q9x.LIZJ(), "", SubtitleMode.SUBTITLE_MODE_RECOGINTE, c0q9x.LIZIZ(), c0q9x.LIZ()));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C666310Py6 c666310Py6LJII = LJII((SubtitleMessage) it2.next(), list);
            if (C669130Q6i.LIZLLL(C307660Buz.LIZLLL()) && C309430Bxq.LJ() == 0 && c666310Py6LJII.LIZ == null) {
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                if (room != null && (value = room.getValue()) != null) {
                    owner = value.getOwner();
                } else {
                    owner = null;
                }
                c666310Py6LJII.LIZ = owner;
            }
            arrayList2.add(c666310Py6LJII);
        }
        return arrayList2;
    }
}
