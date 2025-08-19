package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.BtnPropertyStruct;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.GuideBtnStruct;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0koa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338050koa {
    public static final /* synthetic */ int LIZ = 0;

    public static InteractStickerStruct LIZ(Aweme aweme) {
        List<BtnPropertyStruct> list;
        BtnPropertyStruct btnPropertyStruct;
        String str;
        String str2;
        List<BtnPropertyStruct> list2;
        BtnPropertyStruct btnPropertyStruct2;
        List<BtnPropertyStruct> list3;
        BtnPropertyStruct btnPropertyStruct3;
        String queryParameter;
        InteractStickerStruct[] interactStickerStructArr;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        GuideBtnStruct guideBtnStruct = aweme.guideBtnDump;
        String str3 = null;
        if (guideBtnStruct == null || (list = guideBtnStruct.buttons) == null || (btnPropertyStruct = (BtnPropertyStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0)) == null || (str = btnPropertyStruct.btnSchema) == null || StringsKt__StringsKt.isBlank(str)) {
            return null;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                queryParameter = uri.getQueryParameter("sync_stickers");
            } else {
                queryParameter = null;
            }
            interactStickerStructArr = (InteractStickerStruct[]) GsonUtil.fromJson(queryParameter, InteractStickerStruct[].class);
        } catch (Exception e) {
            e = e;
            interactStickerStruct = null;
        }
        if (interactStickerStructArr != null) {
            for (InteractStickerStruct interactStickerStruct : interactStickerStructArr) {
                if (interactStickerStruct.getType() == 24) {
                    try {
                        FlashMobInfoStruct flashMobInfoStruct = interactStickerStruct.flashMobInfo;
                        if (flashMobInfoStruct != null) {
                            flashMobInfoStruct.memeFlash = true;
                            return interactStickerStruct;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ut.fla40", "pafla1mp", "java/lang/Exception", ProfileManager.VERSION);
                        C418520GMl c418520GMl = C418520GMl.LIZIZ;
                        StringBuilder sb = new StringBuilder("[FeedButtonFlashMob4ServerPresenter#parseFlashMobParams] aweme id: ");
                        sb.append(aweme.getAid());
                        sb.append(", mAweme?.guideBtnDump=");
                        sb.append(aweme.guideBtnDump);
                        sb.append(", text=");
                        GuideBtnStruct guideBtnStruct2 = aweme.guideBtnDump;
                        if (guideBtnStruct2 != null && (list3 = guideBtnStruct2.buttons) != null && (btnPropertyStruct3 = (BtnPropertyStruct) CollectionsKt___CollectionsKt.getOrNull(list3, 0)) != null) {
                            str2 = btnPropertyStruct3.btnText;
                        } else {
                            str2 = null;
                        }
                        sb.append(str2);
                        sb.append(", schema=");
                        GuideBtnStruct guideBtnStruct3 = aweme.guideBtnDump;
                        if (guideBtnStruct3 != null && (list2 = guideBtnStruct3.buttons) != null && (btnPropertyStruct2 = (BtnPropertyStruct) CollectionsKt___CollectionsKt.getOrNull(list2, 0)) != null) {
                            str3 = btnPropertyStruct2.btnSchema;
                        }
                        sb.append(str3);
                        ToolsLogUtil.e(c418520GMl, sb.toString());
                        return interactStickerStruct;
                    }
                    return interactStickerStruct;
                }
            }
        }
        return null;
    }
}
