package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcPromptStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.inspire.detail.model.TmpMaterialDetail;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.inspire.model.RecordInspireKt;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0GY0, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GY0 {
    public static final LoraUgcPrompt LIZ(NewFaceStickerBean newFaceStickerBean) {
        boolean z;
        Intrinsics.checkNotNullParameter(newFaceStickerBean, "<this>");
        String str = newFaceStickerBean.extra;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            return (LoraUgcPrompt) GsonUtil.fromJson(JSONObjectProtectorUtils.getString(new JSONObject(newFaceStickerBean.extra), "ugc_tags"), LoraUgcPrompt.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ins1.de.ext1.par41", "gugtag1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final List<Aweme> LIZIZ(List<MaterialDetail> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (MaterialDetail materialDetail : list) {
                Aweme awemeLIZLLL = RecordInspireKt.LIZLLL(materialDetail);
                if (awemeLIZLLL != null || (awemeLIZLLL = RecordInspireKt.fakeAweme(materialDetail)) != null) {
                    arrayList.add(awemeLIZLLL);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final List<TmpMaterialDetail> LIZJ(List<MaterialDetail> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (MaterialDetail materialDetail : list) {
                Aweme awemeLIZLLL = RecordInspireKt.LIZLLL(materialDetail);
                if (awemeLIZLLL == null) {
                    awemeLIZLLL = RecordInspireKt.fakeAweme(materialDetail);
                }
                String aid = null;
                if (awemeLIZLLL != null) {
                    int type = materialDetail.getType();
                    NewFaceStickerBean effect = materialDetail.getEffect();
                    TemplateResponseItem template = materialDetail.getTemplate();
                    String logid = materialDetail.getLogid();
                    Aweme aweme = materialDetail.getAweme();
                    if (aweme != null) {
                        aid = aweme.getAid();
                    }
                    arrayList.add(new TmpMaterialDetail(type, effect, template, logid, aid));
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public static final LoraUgcPrompt LIZLLL(NewFaceStickerBean newFaceStickerBean) {
        Intrinsics.checkNotNullParameter(newFaceStickerBean, "<this>");
        try {
            String strLJII = C699860RQn.LJII(newFaceStickerBean.extra, "ugc_prompt");
            if (strLJII != null && strLJII.length() != 0) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLJII, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(new AigcPromptStruct((String) it.next(), 1, null));
                }
                return new LoraUgcPrompt(arrayList, null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ins1.de.ext1.par41", "ugcPrompt", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }
}
