package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.sticker.CustomizedPropInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0TLE, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TLE {
    /* JADX WARN: Removed duplicated region for block: B:19:0x005e A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZJ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r5) {
        /*
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt.LJLIL(r5)
            r3 = 1
            if (r0 == 0) goto L32
            X.16av r1 = X.C20845416av.LIZIZ
            java.lang.String r0 = "Single Canvas To Video"
            X.C1G59.LJIILIIL(r1, r0)
        L13:
            r4 = 1
        L14:
            X.16av r2 = X.C20845416av.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Single photo mode is"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1G59.LJIILIIL(r2, r0)
            if (r4 == 0) goto L5e
            com.ss.android.ugc.aweme.shortvideo.model.ImageTemplateModel r0 = r5.getImageTemplateModel()
            if (r0 == 0) goto L5e
            return r3
        L32:
            com.ss.android.ugc.aweme.images.ImageAlbumData r0 = r5.getImageAlbumData()
            if (r0 == 0) goto L5c
            com.ss.android.ugc.aweme.images.ImageAlbumData r0 = r5.getImageAlbumData()
            java.util.List r0 = r0.getImageAlbumItems()
            int r0 = r0.size()
            if (r0 != r3) goto L5c
            X.16av r1 = X.C20845416av.LIZIZ
            java.lang.String r0 = "Single Canvas To Image"
            X.C1G59.LJIILIIL(r1, r0)
            com.ss.android.ugc.aweme.images.ImageAlbumData r0 = r5.getImageAlbumData()
            java.util.List r0 = r0.getImageAlbumItems()
            int r0 = r0.size()
            if (r0 != r3) goto L5c
            goto L13
        L5c:
            r4 = 0
            goto L14
        L5e:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TLE.LIZJ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):boolean");
    }

    public static final String LIZIZ(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !Intrinsics.areEqual(Constants.ACCEPT_TIME_SEPARATOR_SP, str2) && !Intrinsics.areEqual("0", str2)) {
            if (!TextUtils.isEmpty(str) && !Intrinsics.areEqual(Constants.ACCEPT_TIME_SEPARATOR_SP, str) && !Intrinsics.areEqual("0", str)) {
                if (str != null && !StringsKt__StringsKt.isBlank(str) && str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                    Intrinsics.checkNotNull(str);
                    Intrinsics.checkNotNull(str2);
                    if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str2);
                        sb.append(',');
                        sb.append(str);
                        return StringBuilderCache.release(sb);
                    }
                    return str;
                }
                return str;
            }
            return str2;
        }
        return str;
    }

    public static final void LIZ(LinkedHashMap linkedHashMap, List list) {
        AVUploadMiscInfoStruct aVUploadMiscInfoStruct;
        JSONObject jSONObject;
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            Iterator it = list.iterator();
            boolean z = true;
            while (it.hasNext()) {
                CustomizedPropInfo customizedPropInfo = (CustomizedPropInfo) it.next();
                if (z) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("template_id", customizedPropInfo.getTemplatePropId());
                        jSONObject2.put("custom_id", customizedPropInfo.getCustomizedPropId());
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.exp6.anc40", "apcuspro4i", "org/json/JSONException", ProfileManager.VERSION);
                        C0GHI c0ghi = C0GHI.LIZIZ;
                        StringBuilder sb2 = new StringBuilder("AnchorHelperKt#writePropsDataToMap:");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        sb2.append(Unit.INSTANCE);
                        C1G59.LJI(c0ghi, sb2.toString());
                    }
                    linkedHashMap.put("first_custom_sticker", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    if (jSONObject2.optInt("is_answer_to_question") == 1) {
                        try {
                            CharSequence charSequence = (CharSequence) linkedHashMap.get("misc_info");
                            if (charSequence != null && !StringsKt__StringsKt.isBlank(charSequence)) {
                                aVUploadMiscInfoStruct = (AVUploadMiscInfoStruct) C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().fromJson((String) linkedHashMap.get("misc_info"), AVUploadMiscInfoStruct.class);
                            } else {
                                aVUploadMiscInfoStruct = new AVUploadMiscInfoStruct();
                            }
                            String str = aVUploadMiscInfoStruct.activityFeedJson;
                            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                                jSONObject = new JSONObject(aVUploadMiscInfoStruct.activityFeedJson);
                            } else {
                                jSONObject = new JSONObject();
                            }
                            jSONObject.put("first_custom_sticker", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                            aVUploadMiscInfoStruct.activityFeedJson = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            linkedHashMap.put("misc_info", C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().toJson(aVUploadMiscInfoStruct));
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.exp6.anc40", "apcuspro4i", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    z = false;
                } else {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.append(customizedPropInfo.getCustomizedPropId());
            }
            linkedHashMap.put("custom_sticker_ids", sb.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZLLL(com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider r13, java.util.LinkedHashMap<java.lang.String, java.lang.String> r14, java.util.List<com.ss.android.ugc.aweme.sticker.data.CreateAnchorInfo> r15) {
        /*
            Method dump skipped, instructions count: 613
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TLE.LIZLLL(com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, java.util.LinkedHashMap, java.util.List):void");
    }
}
