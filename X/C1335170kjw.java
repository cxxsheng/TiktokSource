package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.OriginalMaterial;
import com.ss.android.ugc.aweme.music.service.IMusicAbilityService;
import com.ss.android.ugc.aweme.opensdk.model.OpenPlatformAnchorExtra;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.AwemeAigcStruct;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0kjw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335170kjw {
    public static final List<OriginalMaterial> LIZ(Aweme aweme) {
        boolean z;
        String extra;
        OpenPlatformAnchorExtra.AnchorInfo anchorInfo;
        String url;
        String path;
        boolean z2;
        Object next;
        String str;
        boolean z3;
        String extra2;
        String str2;
        Integer numValueOf;
        List listSplit$default;
        Object next2;
        String str3;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        ArrayList arrayList = new ArrayList();
        String stickerIDs = aweme.getStickerIDs();
        boolean z4 = true;
        if (stickerIDs != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) stickerIDs, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
            Iterator it = listSplit$default.iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    AwemeAigcStruct awemeAigcStruct = aweme.aigcInfo;
                    if (awemeAigcStruct != null) {
                        str3 = awemeAigcStruct.aigcStickerId;
                    } else {
                        str3 = null;
                    }
                    if (!Intrinsics.areEqual(next2, str3)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            String str4 = (String) next2;
            if (str4 != null) {
                arrayList.add(new OriginalMaterial(str4, 1, null, null, null));
            }
        }
        AwemeAigcStruct awemeAigcStruct2 = aweme.aigcInfo;
        if (awemeAigcStruct2 != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (awemeAigcStruct2 != null) {
                str2 = awemeAigcStruct2.aigcStickerId;
            } else {
                str2 = null;
            }
            String strValueOf = String.valueOf(str2);
            AwemeAigcStruct awemeAigcStruct3 = aweme.aigcInfo;
            if (awemeAigcStruct3 != null) {
                numValueOf = Integer.valueOf(awemeAigcStruct3.aigcType);
            } else {
                numValueOf = null;
            }
            arrayList.add(new OriginalMaterial(strValueOf, 2, null, numValueOf, null));
        }
        if (StringExtKt.isNotNullOrEmpty(aweme.duetOriginItemId)) {
            arrayList.add(new OriginalMaterial(String.valueOf(aweme.duetOriginItemId), 3, null, null, null));
        }
        AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
        if (anchorInfo2 != null && (extra2 = anchorInfo2.getExtra()) != null) {
            try {
                JSONObject jSONObject = new JSONObject(extra2);
                String strOptString = jSONObject.optString("mv_id");
                int iOptInt = jSONObject.optInt("mv_type");
                if (StringExtKt.isNotNullOrEmpty(strOptString)) {
                    arrayList.add(new OriginalMaterial(strOptString, 4, Integer.valueOf(iOptInt), null, null));
                } else if (StringExtKt.isNotNullOrEmpty(aweme.getUploadMiscInfoStruct().mvThemeId)) {
                    arrayList.add(new OriginalMaterial(aweme.getUploadMiscInfoStruct().mvThemeId, 4, Integer.valueOf(aweme.getUploadMiscInfoStruct().mvType), null, null));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ut.awe65", "gori1mat1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        List<InteractStickerStruct> interactStickerStructs = aweme.getInteractStickerStructs();
        if (interactStickerStructs != null) {
            Iterator<T> it2 = interactStickerStructs.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (((InteractStickerStruct) next).getType() == 24) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InteractStickerStruct interactStickerStruct = (InteractStickerStruct) next;
            if (interactStickerStruct != null) {
                FlashMobInfoStruct flashMobInfoStruct = interactStickerStruct.flashMobInfo;
                if (flashMobInfoStruct == null || (str = flashMobInfoStruct.id) == null) {
                    str = "";
                }
                arrayList.add(new OriginalMaterial(str, 5, null, null, null));
            }
        }
        Music music = aweme.getMusic();
        if (music != null) {
            ServiceManager serviceManager = ServiceManager.get();
            Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
            IMusicAbilityService iMusicAbilityService = (IMusicAbilityService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IMusicAbilityService.class));
            if (iMusicAbilityService != null && iMusicAbilityService.LIZ(music.convertToMusicModel(), null, false)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                arrayList.add(new OriginalMaterial(music.getMid(), 6, null, null, null));
            }
        }
        AnchorInfo anchorInfo3 = aweme.getAnchorInfo();
        if (anchorInfo3 != null && (extra = anchorInfo3.getExtra()) != null) {
            try {
                OpenPlatformAnchorExtra openPlatformAnchorExtra = (OpenPlatformAnchorExtra) GsonUtil.getGson().fromJson(extra, OpenPlatformAnchorExtra.class);
                if (openPlatformAnchorExtra != null && (anchorInfo = openPlatformAnchorExtra.getAnchorInfo()) != null && (url = anchorInfo.getUrl()) != null) {
                    Uri uri = Uri.parse(url);
                    if (uri == null || (path = uri.getPath()) == null || !StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) "lv-feed", false, 2, (Object) null)) {
                        z4 = false;
                    }
                    if (z4) {
                        String queryParameter = uri.getQueryParameter("template_id");
                        if (StringExtKt.isNotNullOrEmpty(queryParameter)) {
                            arrayList.add(new OriginalMaterial(queryParameter, 7, null, null, null));
                            return arrayList;
                        }
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ut.awe65", "gori1mat1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return arrayList;
    }
}
