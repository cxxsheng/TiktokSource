package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.liveinteract.multianchor.model.IMicDress;
import com.bytedance.android.liveinteract.multianchor.model.IVoiceWave;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pv4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664430Pv4 {
    public static final /* synthetic */ int LJII = 0;
    public final String LIZ;
    public final C664440Pv5 LIZIZ;
    public final List<ILinkPlayerInfoBridge> LIZJ;
    public final List<AbstractC664820Pvh> LIZLLL;
    public final C666080Pxj LJ;
    public final JsonObject LJFF;
    public final String LJI;

    public C664430Pv4() {
        this(null, null, null, null, null, null, NitaOptAB.OPEN_ALL);
    }

    public final JsonObject LIZIZ() {
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        int i;
        String activeName;
        IVoiceWave voiceWave;
        IImageModel mediumImg;
        List<String> urls;
        String str;
        int i2;
        JsonObject jsonObject = new JsonObject();
        JsonArray jsonArray = new JsonArray();
        List<ILinkPlayerInfoBridge> list = this.LIZJ;
        if (list != null) {
            int i3 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = (ILinkPlayerInfoBridge) obj;
                if (!C1020003s3.LIZIZ(iLinkPlayerInfoBridge2.getInteractId()) && iLinkPlayerInfoBridge2.getUser() != null) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty("position", Integer.valueOf(i3));
                jsonObject2.addProperty("type", Integer.valueOf(i2));
                jsonObject2.addProperty("name", iLinkPlayerInfoBridge2.getActiveName());
                jsonObject2.addProperty("status", Integer.valueOf(iLinkPlayerInfoBridge2.getStats()));
                if (i2 == 1) {
                    jsonObject2.add("list_user", C0C38.LIZIZ(iLinkPlayerInfoBridge2));
                }
                jsonArray.add(jsonObject2);
                i3 = i4;
            }
        }
        List<AbstractC664820Pvh> list2 = this.LIZLLL;
        if (list2 != null) {
            int i5 = 0;
            for (Object obj2 : list2) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                AbstractC664820Pvh abstractC664820Pvh = (AbstractC664820Pvh) obj2;
                JsonObject jsonObject3 = new JsonObject();
                jsonObject3.addProperty("position", Integer.valueOf(i5));
                String str2 = "";
                if (abstractC664820Pvh instanceof C664550PvG) {
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge3 = ((C664550PvG) abstractC664820Pvh).LJIIJ.LIZ;
                    jsonObject3.addProperty("name", iLinkPlayerInfoBridge3.getActiveName());
                    jsonObject3.addProperty("status", Integer.valueOf(iLinkPlayerInfoBridge3.getStats()));
                    jsonObject3.add("list_user", C0C38.LIZIZ(iLinkPlayerInfoBridge3));
                    IMicDress micDress = iLinkPlayerInfoBridge3.getMicDress();
                    if (micDress != null && (voiceWave = micDress.getVoiceWave()) != null && (mediumImg = voiceWave.getMediumImg()) != null && (urls = mediumImg.getUrls()) != null && (str = urls.get(0)) != null) {
                        str2 = str;
                    }
                    jsonObject3.addProperty("voice_wave", str2);
                } else {
                    if (abstractC664820Pvh instanceof C663070Pss) {
                        LinkmicPositionItem linkmicPositionItemLIZJ = ((C663070Pss) abstractC664820Pvh).LIZJ();
                        if (linkmicPositionItemLIZJ != null && (activeName = linkmicPositionItemLIZJ.getActiveName()) != null) {
                            str2 = activeName;
                        }
                        jsonObject3.addProperty("name", str2);
                    } else if (abstractC664820Pvh instanceof C663620Ptl) {
                        jsonObject3.addProperty("status", Integer.valueOf(((C663620Ptl) abstractC664820Pvh).LJIIJJI));
                    } else if ((abstractC664820Pvh instanceof C308760Bwl) && (iLinkPlayerInfoBridge = ((C308760Bwl) abstractC664820Pvh).LJIIJ) != null) {
                        jsonObject3.addProperty("name", iLinkPlayerInfoBridge.getActiveName());
                        jsonObject3.addProperty("status", Integer.valueOf(iLinkPlayerInfoBridge.getStats()));
                        jsonObject3.add("list_user", C0C38.LIZIZ(iLinkPlayerInfoBridge));
                    }
                    i = 0;
                    jsonObject3.addProperty("type", Integer.valueOf(i));
                    jsonArray.add(jsonObject3);
                    i5 = i6;
                }
                i = 1;
                jsonObject3.addProperty("type", Integer.valueOf(i));
                jsonArray.add(jsonObject3);
                i5 = i6;
            }
        }
        jsonObject.add("seat_list", jsonArray);
        return jsonObject;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.gson.JsonObject LIZ() {
        /*
            Method dump skipped, instructions count: 1162
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C664430Pv4.LIZ():com.google.gson.JsonObject");
    }

    public C664430Pv4(String eventType, C664440Pv5 c664440Pv5, List list, C666080Pxj c666080Pxj, JsonObject jsonObject, String str, int i) {
        eventType = (i & 1) != 0 ? "" : eventType;
        c664440Pv5 = (i & 2) != 0 ? null : c664440Pv5;
        list = (i & 8) != 0 ? null : list;
        c666080Pxj = (i & 16) != 0 ? null : c666080Pxj;
        jsonObject = (i & 32) != 0 ? null : jsonObject;
        str = (i & 64) != 0 ? null : str;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = eventType;
        this.LIZIZ = c664440Pv5;
        this.LIZJ = null;
        this.LIZLLL = list;
        this.LJ = c666080Pxj;
        this.LJFF = jsonObject;
        this.LJI = str;
    }
}
