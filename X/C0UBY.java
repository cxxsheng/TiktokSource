package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.gamora.editor.effectsticker.davinci.DavinciAPI;
import com.ss.android.ugc.gamora.editor.effectsticker.fetcher.NLEImageCloudResType;
import com.ss.ugc.android.davinciresource.jni.ArtistResourceProtocol;
import com.ss.ugc.android.davinciresource.jni.DAVBatchResourceFetchCallback;
import com.ss.ugc.android.davinciresource.jni.DAVResource;
import com.ss.ugc.android.davinciresource.jni.LokiResourceProtocol;
import com.ss.ugc.android.davinciresource.jni.MapStringString;
import com.ss.ugc.android.davinciresource.jni.MediaResourceProtocol;
import com.ss.ugc.android.davinciresource.jni.VecPtrDAVResource;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0UBY, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UBY {
    public static final List<Pair<String, String>> LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    public final List<String> LIZ = CollectionsKt__CollectionsKt.emptyList();

    public static String LIZIZ(String str) {
        String[] list;
        if (str == null || (list = new File(str).list(new FilenameFilter() { // from class: X.0UBj
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                Intrinsics.checkNotNull(str2);
                if (StringsKt__StringsJVMKt.endsWith(str2, ".ttf", true) || StringsKt__StringsJVMKt.endsWith$default(str2, ".otf", false, 2, null) || StringsKt__StringsJVMKt.endsWith$default(str2, ".ttc", false, 2, null)) {
                    return true;
                }
                return false;
            }
        })) == null || list.length == 0) {
            return null;
        }
        return (String) ArraysKt___ArraysKt.first(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [kotlin.jvm.internal.Ref$BooleanRef] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9, types: [com.bytedance.ies.nle.editor_jni.NLEResourceNode] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    public final void LIZ(ArrayList<NLEResourceNode> arrayList, final List<? extends NLEImageCloudResType> resourceTypes, final Function2<? super Integer, ? super Integer, Unit> function2, final Function1<? super C0SYZ<Map<String, String>, Boolean, Integer>, Unit> downloadCallback) {
        boolean z;
        NLEResourceNode nLEResourceNode;
        DAVResource dAVResource;
        Intrinsics.checkNotNullParameter(resourceTypes, "resourceTypes");
        Intrinsics.checkNotNullParameter(downloadCallback, "downloadCallback");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        int i = 1;
        booleanRef.element = true;
        if (arrayList.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            downloadCallback.invoke(new C0SYZ(linkedHashMap, Boolean.valueOf(booleanRef.element), 0));
            return;
        }
        ?? r8 = (ArrayList) resourceTypes;
        if (arrayList.size() != r8.size()) {
            downloadCallback.invoke(new C0SYZ(linkedHashMap, Boolean.valueOf(booleanRef.element), 0));
            return;
        }
        try {
            final VecPtrDAVResource vecPtrDAVResource = new VecPtrDAVResource();
            final ArrayList arrayList2 = new ArrayList();
            final ArrayList arrayList3 = new ArrayList();
            Iterator<NLEResourceNode> it = arrayList.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                NLEResourceNode next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                nLEResourceNode = next;
                int i4 = C0LBR.LIZ[((NLEImageCloudResType) r8.get(i2)).ordinal()];
                if (i4 != i && i4 != 2) {
                    if (i4 != 3) {
                        if (i4 == 4) {
                            dAVResource = new DAVResource(new MediaResourceProtocol(NLEImageSwigJNI.FixedResourceIds_GetMuseId(nLEResourceNode.LIZIZ())).toResourceId());
                        } else {
                            i2 = i3;
                            i = 1;
                        }
                    } else {
                        dAVResource = new DAVResource(new ArtistResourceProtocol(nLEResourceNode.LIZIZ()).toResourceId());
                    }
                } else {
                    dAVResource = new DAVResource(new LokiResourceProtocol(nLEResourceNode.LIZIZ()).toResourceId());
                }
                if (!DavinciAPI.LIZ.LIZ(dAVResource)) {
                    booleanRef.element = false;
                }
                vecPtrDAVResource.add(dAVResource);
                arrayList3.add(dAVResource.getResourceId());
                arrayList2.add(nLEResourceNode.LIZIZ());
                i2 = i3;
                i = 1;
            }
            try {
                if (!vecPtrDAVResource.isEmpty()) {
                    try {
                        C20845416av c20845416av = C20845416av.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("list size = ");
                        sb.append(arrayList3.size());
                        sb.append(", davResourceIDList = ");
                        sb.append(arrayList3);
                        C1G59.LIZJ(c20845416av, StringBuilderCache.release(sb));
                        final AtomicInteger atomicInteger = new AtomicInteger(vecPtrDAVResource.size());
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        final Ref.IntRef intRef = new Ref.IntRef();
                        DAVBatchResourceFetchCallback dAVBatchResourceFetchCallback = new DAVBatchResourceFetchCallback() { // from class: X.0UBW
                            /* JADX WARN: Removed duplicated region for block: B:36:0x0102  */
                            @Override // com.ss.ugc.android.davinciresource.jni.DAVBatchResourceFetchCallback
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void onSuccess(com.ss.ugc.android.davinciresource.jni.DAVResource r10) throws java.lang.NumberFormatException {
                                /*
                                    Method dump skipped, instructions count: 368
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C0UBW.onSuccess(com.ss.ugc.android.davinciresource.jni.DAVResource):void");
                            }

                            @Override // com.ss.ugc.android.davinciresource.jni.DAVBatchResourceFetchCallback
                            public final void onError(DAVResource dAVResource2, int i5) {
                                if (atomicInteger.decrementAndGet() == 0) {
                                    downloadCallback.invoke(new C0SYZ<>(linkedHashMap, Boolean.valueOf(booleanRef.element), Integer.valueOf(intRef.element)));
                                }
                            }
                        };
                        MapStringString mapStringString = new MapStringString();
                        mapStringString.put((Object) "cache_valid_time", (Object) "604800000");
                        DavinciAPI.LIZ.LIZIZ(vecPtrDAVResource, mapStringString, dAVBatchResourceFetchCallback);
                        return;
                    } catch (Exception e) {
                        e = e;
                        nLEResourceNode = booleanRef;
                        r8 = linkedHashMap;
                        linkedHashMap = r8;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.eff.ut.res36", "dowbatres8", "java/lang/Exception", ProfileManager.VERSION);
                        downloadCallback.invoke(new C0SYZ(linkedHashMap, Boolean.valueOf(nLEResourceNode.element), 0));
                    }
                }
                nLEResourceNode = booleanRef;
                try {
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    downloadCallback.invoke(new C0SYZ(linkedHashMap, Boolean.valueOf(booleanRef.element), 0));
                } catch (Exception e3) {
                    e = e3;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.eff.ut.res36", "dowbatres8", "java/lang/Exception", ProfileManager.VERSION);
                    downloadCallback.invoke(new C0SYZ(linkedHashMap, Boolean.valueOf(nLEResourceNode.element), 0));
                }
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Exception e5) {
            e = e5;
            nLEResourceNode = booleanRef;
        }
    }
}
