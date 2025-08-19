package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aigc.AIGCResourceMapKey;
import com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse;
import com.ss.android.ugc.aweme.aigc.LocalAigcResource;
import com.ss.android.ugc.aweme.aigc.model.AigcLocalRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.AigcProcessResponseJson;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaMaterialEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.port.in.common.model.AIGCServerResultFormat;
import com.ss.android.ugc.aweme.property.AigcRefactorMultiModeEnable;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcRemoteResource;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.effectmanager.common.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0GHQ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GHQ {
    public static final C416770GFs LJIIIZ(LocalAigcProcessResponse localAigcProcessResponse) {
        AigcProcessResponseJson aigcProcessResponseJsonLIZJ;
        Intrinsics.checkNotNullParameter(localAigcProcessResponse, "<this>");
        AigcProcessResponse response = localAigcProcessResponse.getResponse();
        if (response != null) {
            aigcProcessResponseJsonLIZJ = C416880GGd.LIZJ(response);
        } else {
            aigcProcessResponseJsonLIZJ = null;
        }
        return new C416770GFs(aigcProcessResponseJsonLIZJ, localAigcProcessResponse);
    }

    public static final AiGenerationTaskMediaEnum LIZLLL(AIGCServerResultFormat aIGCServerResultFormat) {
        Intrinsics.checkNotNullParameter(aIGCServerResultFormat, "<this>");
        int i = C0GGX.LIZIZ[aIGCServerResultFormat.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return AiGenerationTaskMediaEnum.AiGenerationTaskMediaImage;
                    }
                    return AiGenerationTaskMediaEnum.AiGenerationTaskMediaMixed;
                }
                return AiGenerationTaskMediaEnum.AiGenerationTaskMediaLivePhoto;
            }
            return AiGenerationTaskMediaEnum.AiGenerationTaskMediaVideo;
        }
        return AiGenerationTaskMediaEnum.AiGenerationTaskMediaImage;
    }

    public static final AigcResource LJFF(AigcRemoteRefImageResource aigcRemoteRefImageResource) {
        Intrinsics.checkNotNullParameter(aigcRemoteRefImageResource, "<this>");
        return new AigcResource(aigcRemoteRefImageResource.getMediaType(), aigcRemoteRefImageResource.getMaterialType(), aigcRemoteRefImageResource.getUri(), aigcRemoteRefImageResource.getUrl(), (UrlStruct) null, aigcRemoteRefImageResource.getBinaryData(), aigcRemoteRefImageResource.getExtra(), (String) null);
    }

    public static final AigcResource LJI(AigcMedia aigcMedia) {
        Intrinsics.checkNotNullParameter(aigcMedia, "<this>");
        AigcRemoteResource uploadedMedia = aigcMedia.getUploadedMedia();
        if (uploadedMedia != null) {
            Integer numValueOf = Integer.valueOf(uploadedMedia.getMediaType());
            Integer numValueOf2 = Integer.valueOf(uploadedMedia.getMaterialType());
            String uri = uploadedMedia.getUri();
            UrlStruct url = uploadedMedia.getUrl();
            String binaryData = uploadedMedia.getBinaryData();
            String extra = uploadedMedia.getExtra();
            if (extra == null) {
                extra = aigcMedia.getExtra();
            }
            return new AigcResource(numValueOf, numValueOf2, uri, url, (UrlStruct) null, binaryData, extra, (String) null);
        }
        return null;
    }

    public static final AIGCServerResultFormat LIZ(Map<String, ? extends List<AigcMedia>> map) {
        boolean z;
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (!Intrinsics.areEqual(entry.getKey(), "watermark_images") && !Intrinsics.areEqual(entry.getKey(), "cover_images")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.size() > 1) {
            z = true;
        }
        boolean zContainsKey = map.containsKey("images");
        boolean zContainsKey2 = map.containsKey("videos");
        boolean zContainsKey3 = map.containsKey("livephotos");
        if (z) {
            return AIGCServerResultFormat.MIXED;
        }
        if (zContainsKey3) {
            return AIGCServerResultFormat.LIVEPHOTOS;
        }
        if (zContainsKey) {
            return AIGCServerResultFormat.IMAGES;
        }
        if (zContainsKey2) {
            return AIGCServerResultFormat.VIDEOS;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZIZ(com.ss.android.ugc.aweme.aigc.LocalAigcResource r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaEnum r1 = r7.getMediaType()
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaEnum r0 = com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaEnum.AigcMediaImage
            r6 = 1
            if (r1 != r0) goto L18
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaMaterialEnum r1 = r7.getMaterialType()
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaMaterialEnum r0 = com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaMaterialEnum.AigcMediaMaterialUrl
            if (r1 != r0) goto L18
            r5 = 1
            goto L19
        L18:
            r5 = 0
        L19:
            java.lang.String r0 = r7.getExtra()     // Catch: java.lang.Exception -> L3c
            if (r0 == 0) goto L48
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L3c
            java.lang.String r0 = r7.getExtra()     // Catch: java.lang.Exception -> L3c
            r1.<init>(r0)     // Catch: java.lang.Exception -> L3c
            java.lang.String r0 = "ResourceType"
            java.lang.String r1 = r1.optString(r0)     // Catch: java.lang.Exception -> L3c
            com.ss.android.ugc.aweme.aigc.model.AigcResourceExtraType r0 = com.ss.android.ugc.aweme.aigc.model.AigcResourceExtraType.ReferenceImage     // Catch: java.lang.Exception -> L3c
            java.lang.String r0 = r0.getValue()     // Catch: java.lang.Exception -> L3c
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L3c
            if (r0 == 0) goto L48
            r0 = 1
            goto L49
        L3c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.por1.in.com.mo.AigcResponseExtKt"
            java.lang.String r0 = "isref8im"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L48:
            r0 = 0
        L49:
            if (r5 == 0) goto L4e
            if (r0 == 0) goto L4e
            return r6
        L4e:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0GHQ.LIZIZ(com.ss.android.ugc.aweme.aigc.LocalAigcResource):boolean");
    }

    public static final List<AigcMedia> LJII(Map<AIGCResourceMapKey, ? extends List<LocalAigcResource>> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (!AigcRefactorMultiModeEnable.LIZ() && !map.containsKey(AIGCResourceMapKey.LIVE_PHOTOS)) {
            List<LocalAigcResource> list = map.get(AIGCResourceMapKey.IMAGES);
            if (list != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (LocalAigcResource localAigcResource : list) {
                    String path = localAigcResource.getPath();
                    if (path == null) {
                        path = "";
                    }
                    arrayList.add(new AigcMedia("image", path, null, null, localAigcResource.getExtra(), null, null));
                }
                return arrayList;
            }
            List<LocalAigcResource> list2 = map.get(AIGCResourceMapKey.VIDEOS);
            if (list2 != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (LocalAigcResource localAigcResource2 : list2) {
                    String path2 = localAigcResource2.getPath();
                    if (path2 == null) {
                        path2 = "";
                    }
                    arrayList2.add(new AigcMedia(UGCMonitor.TYPE_VIDEO, path2, localAigcResource2.getCoverPath(), null, localAigcResource2.getExtra(), null, null));
                }
                return arrayList2;
            }
            List<LocalAigcResource> list3 = map.get(AIGCResourceMapKey.TEXTS);
            if (list3 != null) {
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                for (LocalAigcResource localAigcResource3 : list3) {
                    arrayList3.add(new AigcMedia("text", "", null, null, localAigcResource3.getExtra(), localAigcResource3.getText(), null));
                }
                return arrayList3;
            }
            List<LocalAigcResource> list4 = map.get(AIGCResourceMapKey.MUSICS);
            if (list4 != null) {
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                for (LocalAigcResource localAigcResource4 : list4) {
                    String path3 = localAigcResource4.getPath();
                    if (path3 == null) {
                        path3 = "";
                    }
                    arrayList4.add(new AigcMedia("music", path3, null, null, localAigcResource4.getExtra(), null, null));
                }
                return arrayList4;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        Map<String, List<AigcMedia>> mapLJIIIIZZ = LJIIIIZZ(map);
        Intrinsics.checkNotNullParameter(mapLJIIIIZZ, "<this>");
        return CollectionsKt__IterablesKt.flatten(((LinkedHashMap) mapLJIIIIZZ).values());
    }

    public static final Map<String, List<AigcMedia>> LJIIIIZZ(Map<AIGCResourceMapKey, ? extends List<LocalAigcResource>> map) {
        String str;
        String data;
        AigcMedia aigcMedia;
        String str2;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Set<Map.Entry<AIGCResourceMapKey, ? extends List<LocalAigcResource>>> setEntrySet = map.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            Object key = ((Map.Entry) obj).getKey();
            if (key != AIGCResourceMapKey.WATERMARK_IMAGES && key != AIGCResourceMapKey.COVER_IMAGES) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            AIGCResourceMapKey aIGCResourceMapKey = (AIGCResourceMapKey) entry.getKey();
            List<LocalAigcResource> list = (List) entry.getValue();
            int i = C0GGX.LIZ[aIGCResourceMapKey.ordinal()];
            if (i == 1) {
                str = "image";
            } else if (i != 2) {
                if (i == 3) {
                    str = "livephotos";
                } else if (i != 4) {
                    if (i != 5) {
                        str = "";
                    } else {
                        str = "music";
                    }
                } else {
                    str = "text";
                }
            } else {
                str = UGCMonitor.TYPE_VIDEO;
            }
            String value = aIGCResourceMapKey.getValue();
            ArrayList arrayList2 = new ArrayList();
            for (LocalAigcResource localAigcResource : list) {
                if (localAigcResource.getMediaType() == AigcMediaEnum.AigcMediaText) {
                    aigcMedia = new AigcMedia("text", "", null, null, null, localAigcResource.getText(), null);
                } else {
                    String path = localAigcResource.getPath();
                    if (path != null && path.length() != 0 && str.length() != 0) {
                        if (Intrinsics.areEqual(str, "livephotos")) {
                            if (localAigcResource.getMediaType() == AigcMediaEnum.AigcMediaImage) {
                                str2 = "image";
                            } else {
                                str2 = UGCMonitor.TYPE_VIDEO;
                            }
                            String path2 = localAigcResource.getPath();
                            if (path2 == null) {
                                path2 = "";
                            }
                            aigcMedia = new AigcMedia(str2, path2, null, null, localAigcResource.getExtra(), null, null);
                        } else {
                            String path3 = localAigcResource.getPath();
                            if (path3 == null) {
                                path3 = "";
                            }
                            aigcMedia = new AigcMedia(str, path3, localAigcResource.getCoverPath(), null, localAigcResource.getExtra(), null, null);
                        }
                    }
                }
                arrayList2.add(aigcMedia);
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                AigcMedia aigcMedia2 = (AigcMedia) next;
                if (aigcMedia2.getPath().length() != 0 || ((data = aigcMedia2.getData()) != null && data.length() != 0)) {
                    arrayList3.add(next);
                }
            }
            Pair pair = TuplesKt.to(value, arrayList3);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            if (!((List) entry2.getValue()).isEmpty()) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        return linkedHashMap2;
    }

    public static final LocalAigcResource LJIIJ(AigcLocalRefImageResource aigcLocalRefImageResource, int i) {
        Intrinsics.checkNotNullParameter(aigcLocalRefImageResource, "<this>");
        return new LocalAigcResource(AigcMediaEnum.AigcMediaImage, AigcMediaMaterialEnum.AigcMediaMaterialUrl, aigcLocalRefImageResource.getPath(), null, aigcLocalRefImageResource.getExtra(), null, null, Integer.valueOf(i));
    }

    public static final List<AigcRefImageResource> LJ(String str, List<String> list) {
        List<AigcResource> listEmptyList;
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            AigcResource[] aigcResourceArr = (AigcResource[]) ((Object[]) GsonProtectorUtils.fromJson(C2325508x8.LIZIZ(), str, AigcResource[].class));
            if (aigcResourceArr == null || (listEmptyList = ArraysKt___ArraysKt.toList(aigcResourceArr)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
            for (AigcResource aigcResource : listEmptyList) {
                arrayList.add(new AigcRefImageResource(AigcRefImageResource.Type.Remote, null, new AigcRemoteRefImageResource(false, aigcResource.getMediaTypeImpl(), aigcResource.getMaterialTypeImpl(), aigcResource.getUriImpl(), aigcResource.getUrlImpl(), aigcResource.getBinaryDataImpl(), aigcResource.getExtraImpl(), list)));
            }
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.por1.in.com.mo.AigcResponseExtKt", "taiglorugref3imres2", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final AigcLocalRefImageResource LIZJ(AigcLocalRefImageResource aigcLocalRefImageResource, int i) throws JSONException {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
        int i2;
        int i3 = i;
        Intrinsics.checkNotNullParameter(aigcLocalRefImageResource, "<this>");
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1FEY.LJIILJJIL);
            sb.append("aigc/");
            String strRelease = StringBuilderCache.release(sb);
            FileUtils fileUtils = FileUtils.INSTANCE;
            fileUtils.ensureDirExists(new File(strRelease));
            if (!fileUtils.checkFileExists(aigcLocalRefImageResource.getPath()) || (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(aigcLocalRefImageResource.getPath())) == null) {
                return aigcLocalRefImageResource;
            }
            int width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth();
            int height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight();
            if (width > 0 && height > 0 && width > i3 && height > i3) {
                if (width <= height) {
                    i2 = (height * i3) / width;
                } else {
                    int i4 = (width * i3) / height;
                    i2 = i3;
                    i3 = i4;
                }
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, i3, i2, true);
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap == null) {
                    return aigcLocalRefImageResource;
                }
            } else {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(Md5Utils.hexDigest(aigcLocalRefImageResource.getPath()));
            sb2.append(".jpg");
            String strRelease2 = StringBuilderCache.release(sb2);
            C540660L2f.LJII(100, Bitmap.CompressFormat.JPEG, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, new File(strRelease2));
            int width2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth();
            int height2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight();
            C540660L2f.LJI(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
            C540660L2f.LJI(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
            JSONObject jSONObject = new JSONObject(aigcLocalRefImageResource.getExtra());
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ReferenceImageInfo");
            if (jSONObjectOptJSONObject != null) {
                jSONObjectOptJSONObject.put("width", width2);
                jSONObjectOptJSONObject.put("height", height2);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("resize ref image, src=");
            sb3.append(aigcLocalRefImageResource.getPath());
            sb3.append(" out=");
            sb3.append(strRelease2);
            sb3.append(", new extra = ");
            sb3.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            C1G59.LJIILJJIL(aIGCSyncEffect, "aigc_sync", StringBuilderCache.release(sb3));
            return aigcLocalRefImageResource.copy(strRelease2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, aigcLocalRefImageResource.petCount, aigcLocalRefImageResource.faceCount, aigcLocalRefImageResource.age, aigcLocalRefImageResource.gender, aigcLocalRefImageResource.contentUri, aigcLocalRefImageResource.contentId);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.por1.in.com.mo.AigcResponseExtKt", "res9", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIIZZ(ToolsLogBusiness.AIGCSyncEffect.INSTANCE, "aigc_sync", e);
            return aigcLocalRefImageResource;
        }
    }
}
