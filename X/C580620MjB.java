package X;

import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ShareMergeMsgDbModel;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.cleanstoragepage.model.AttachmentType;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.OnlyPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeItem;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0MjB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C580620MjB {
    public static final int[] LIZ = {27, 111, 91, 2, 150, 30, 92, 136};
    public static final int[] LIZIZ = {27, 111, 91, 2, 136};
    public static final int[] LIZJ = {30, 92, 136};
    public static final int[] LIZLLL = {150};

    public static InterfaceC536180Kth LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        int msgType = message.getMsgType();
        if (msgType != 2) {
            if (msgType != 27) {
                if (msgType != 30) {
                    if (msgType != 111) {
                        if (msgType != 136) {
                            if (msgType != 150) {
                                if (msgType != 91) {
                                    if (msgType != 92) {
                                        return null;
                                    }
                                }
                            } else {
                                return new InterfaceC536180Kth() { // from class: X.0Ktg
                                    @Override // X.InterfaceC536180Kth
                                    public final Map<AttachmentType, List<C1480405k7>> LIZ(Message message2, int[] filterMagType) {
                                        Pair pair;
                                        Intrinsics.checkNotNullParameter(message2, "message");
                                        Intrinsics.checkNotNullParameter(filterMagType, "filterMagType");
                                        ArrayList arrayList = new ArrayList();
                                        FileDownloader.LIZ.getClass();
                                        AbstractC525330KcC abstractC525330KcCLIZ = FileDownloader.LIZ(message2);
                                        if (abstractC525330KcCLIZ instanceof C525350KcE) {
                                            C525350KcE c525350KcE = (C525350KcE) abstractC525330KcCLIZ;
                                            pair = new Pair(c525350KcE.LIZIZ, Long.valueOf(c525350KcE.LIZ.getFileSize()));
                                        } else if (abstractC525330KcCLIZ instanceof C525340KcD) {
                                            C525340KcD c525340KcD = (C525340KcD) abstractC525330KcCLIZ;
                                            pair = new Pair(c525340KcD.LIZIZ, Long.valueOf(c525340KcD.LIZ.getFileSize()));
                                        } else {
                                            pair = new Pair("", 0L);
                                        }
                                        String str = (String) pair.getFirst();
                                        long jLongValue = ((Number) pair.getSecond()).longValue();
                                        if (str.length() > 0 && jLongValue > 0) {
                                            arrayList.add(new C1480405k7(new File(str), jLongValue));
                                        }
                                        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(AttachmentType.FILE, arrayList));
                                    }
                                };
                            }
                        } else {
                            return new InterfaceC536180Kth() { // from class: X.0Mj7
                                @Override // X.InterfaceC536180Kth
                                public final Map<AttachmentType, List<C1480405k7>> LIZ(Message message2, int[] filterMagType) {
                                    ShareMergeContent shareMergeContent;
                                    InterfaceC536180Kth interfaceC536180KthLIZ;
                                    int msgType2;
                                    Intrinsics.checkNotNullParameter(message2, "message");
                                    Intrinsics.checkNotNullParameter(filterMagType, "filterMagType");
                                    BaseContent baseContentLIZ = C576640Mcl.LIZ(message2);
                                    if ((baseContentLIZ instanceof ShareMergeContent) && (shareMergeContent = (ShareMergeContent) baseContentLIZ) != null) {
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        List<ShareMergeItem> msgids = shareMergeContent.getMsgids();
                                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(msgids, 10));
                                        Iterator<T> it = msgids.iterator();
                                        while (it.hasNext()) {
                                            arrayList.add(Long.valueOf(((ShareMergeItem) it.next()).getMsgId()));
                                        }
                                        int i = 0;
                                        while (i <= arrayList.size()) {
                                            int i2 = i + 100;
                                            List listLIZ = C02AA.LIZ(i, i2, arrayList);
                                            int i3 = ShareMergeDataManager.LIZLLL;
                                            List listLIZIZ = C574760MZj.LIZIZ(listLIZ, message2);
                                            ArrayList arrayList2 = new ArrayList();
                                            for (Object obj : listLIZIZ) {
                                                Message msg = ((ShareMergeMsgDbModel) obj).getMsg();
                                                if (msg != null) {
                                                    msgType2 = msg.getMsgType();
                                                } else {
                                                    msgType2 = 0;
                                                }
                                                if (ArraysKt___ArraysKt.contains(filterMagType, msgType2)) {
                                                    arrayList2.add(obj);
                                                }
                                            }
                                            System.gc();
                                            Iterator it2 = arrayList2.iterator();
                                            while (it2.hasNext()) {
                                                Message msg2 = ((ShareMergeMsgDbModel) it2.next()).getMsg();
                                                if (msg2 != null && (interfaceC536180KthLIZ = C580620MjB.LIZ(msg2)) != null) {
                                                    for (Map.Entry<AttachmentType, List<C1480405k7>> entry : interfaceC536180KthLIZ.LIZ(msg2, filterMagType).entrySet()) {
                                                        List arrayList3 = (List) linkedHashMap.get(entry.getKey());
                                                        if (arrayList3 == null) {
                                                            arrayList3 = new ArrayList();
                                                        }
                                                        if (TypeIntrinsics.isMutableList(arrayList3)) {
                                                            arrayList3.addAll(entry.getValue());
                                                        }
                                                        linkedHashMap.put(entry.getKey(), arrayList3);
                                                    }
                                                }
                                            }
                                            i = i2;
                                        }
                                        return linkedHashMap;
                                    }
                                    return MapsKt__MapsKt.emptyMap();
                                }
                            };
                        }
                    }
                }
                return new InterfaceC536180Kth() { // from class: X.0MjD
                    public static final boolean LIZIZ = C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache();
                    public static final boolean LIZJ = C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache();

                    @Override // X.InterfaceC536180Kth
                    public final Map<AttachmentType, List<C1480405k7>> LIZ(Message message2, int[] filterMagType) {
                        StoryVideoContent storyVideoContent;
                        Intrinsics.checkNotNullParameter(message2, "message");
                        Intrinsics.checkNotNullParameter(filterMagType, "filterMagType");
                        BaseContent baseContentLIZ = C576640Mcl.LIZ(message2);
                        if ((baseContentLIZ instanceof StoryVideoContent) && (storyVideoContent = (StoryVideoContent) baseContentLIZ) != null) {
                            UrlModel urlModelLJ = C0MGX.LJ(storyVideoContent.getDisplayPoster("medium"), storyVideoContent.getLocalPoster());
                            ArrayList arrayList = new ArrayList();
                            boolean z = LIZIZ;
                            boolean z2 = LIZJ;
                            Iterator<T> it = ImFrescoHelper.LJJ(C1740710vI2.LIZJ().getApplicationContext(), ImFrescoHelper.LJJII(urlModelLJ, z, z2), z, z2).iterator();
                            while (it.hasNext()) {
                                Pair pair = (Pair) it.next();
                                String str = (String) pair.getFirst();
                                long jLongValue = ((Number) pair.getSecond()).longValue();
                                if (!TextUtils.isEmpty(str) && jLongValue > 0) {
                                    arrayList.add(new C1480405k7(new File(str), jLongValue));
                                }
                            }
                            StoryVideoContent.Companion.updateContentLocal(storyVideoContent, message2);
                            String localVideo = storyVideoContent.getLocalVideo();
                            if (localVideo != null && localVideo.length() > 0) {
                                File file = new File(localVideo);
                                if (file.exists()) {
                                    arrayList.add(new C1480405k7(file, file.length()));
                                }
                            }
                            String localPoster = storyVideoContent.getLocalPoster();
                            if (localPoster != null && localPoster.length() > 0) {
                                File file2 = new File(localPoster);
                                if (file2.exists()) {
                                    arrayList.add(new C1480405k7(file2, file2.length()));
                                }
                            }
                            if (storyVideoContent.isSendRaw()) {
                                String strLJ = C1752010vaG.LJ(message2, ".mp4");
                                if (!TextUtils.isEmpty(strLJ)) {
                                    Intrinsics.checkNotNull(strLJ);
                                    File file3 = new File(strLJ);
                                    if (file3.exists()) {
                                        arrayList.add(new C1480405k7(file3, C473780IbF.LIZIZ(file3)));
                                    }
                                }
                            }
                            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(AttachmentType.VIDEO, arrayList));
                        }
                        return MapsKt__MapsKt.emptyMap();
                    }
                };
            }
            return new InterfaceC536180Kth() { // from class: X.0MjC
                public static final boolean LIZIZ = C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache();
                public static final boolean LIZJ = C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache();

                @Override // X.InterfaceC536180Kth
                public final Map<AttachmentType, List<C1480405k7>> LIZ(Message message2, int[] filterMagType) {
                    StoryPictureContent storyPictureContent;
                    Intrinsics.checkNotNullParameter(message2, "message");
                    Intrinsics.checkNotNullParameter(filterMagType, "filterMagType");
                    BaseContent baseContentLIZ = C576640Mcl.LIZ(message2);
                    if ((baseContentLIZ instanceof StoryPictureContent) && (storyPictureContent = (StoryPictureContent) baseContentLIZ) != null) {
                        ArrayList arrayList = new ArrayList();
                        LruCache<String, String> lruCache = C0MGX.LIZ;
                        String strLIZLLL = C0MGX.LIZLLL(storyPictureContent, message2, true);
                        if (strLIZLLL != null) {
                            File file = new File(strLIZLLL);
                            if (file.exists()) {
                                arrayList.add(new C1480405k7(file, C473780IbF.LIZIZ(file)));
                            }
                        }
                        boolean z = LIZIZ;
                        boolean z2 = LIZJ;
                        List listLIZIZ = LIZIZ(storyPictureContent, "medium", z, z2);
                        if (listLIZIZ != null && (!listLIZIZ.isEmpty())) {
                            arrayList.addAll(listLIZIZ);
                        }
                        List listLIZIZ2 = LIZIZ(storyPictureContent, "large", z, z2);
                        if (listLIZIZ2 != null && (!listLIZIZ2.isEmpty())) {
                            arrayList.addAll(listLIZIZ2);
                        }
                        List listLIZIZ3 = LIZIZ(storyPictureContent, "", z, z2);
                        if (listLIZIZ3 != null && (!listLIZIZ3.isEmpty())) {
                            arrayList.addAll(listLIZIZ3);
                        }
                        List listLIZIZ4 = LIZIZ(storyPictureContent, "long", z, z2);
                        if (listLIZIZ4 != null && (!listLIZIZ4.isEmpty())) {
                            arrayList.addAll(listLIZIZ4);
                        }
                        List listLIZIZ5 = LIZIZ(storyPictureContent, "thumb", z, z2);
                        if (listLIZIZ5 != null && (!listLIZIZ5.isEmpty())) {
                            arrayList.addAll(listLIZIZ5);
                        }
                        List listLIZIZ6 = LIZIZ(storyPictureContent, "still", z, z2);
                        if (listLIZIZ6 != null && (!listLIZIZ6.isEmpty())) {
                            arrayList.addAll(listLIZIZ6);
                        }
                        if (storyPictureContent.isSendRaw()) {
                            String strLIZIZ = C1752010vaG.LIZIZ(message2);
                            if (!TextUtils.isEmpty(strLIZIZ)) {
                                Intrinsics.checkNotNull(strLIZIZ);
                                File file2 = new File(strLIZIZ);
                                if (file2.exists()) {
                                    arrayList.add(new C1480405k7(file2, C473780IbF.LIZIZ(file2)));
                                }
                            }
                        }
                        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(AttachmentType.IMAGE, arrayList));
                    }
                    return MapsKt__MapsKt.emptyMap();
                }

                public static List LIZIZ(StoryPictureContent storyPictureContent, String str, boolean z, boolean z2) {
                    UrlModel url = storyPictureContent.getUrl(str);
                    if (url == null) {
                        return null;
                    }
                    List<Pair<String, Long>> listLJJ = ImFrescoHelper.LJJ(C1740710vI2.LIZJ().getApplicationContext(), ImFrescoHelper.LJJII(url, z, z2), z, z2);
                    if (listLJJ.isEmpty()) {
                        return CollectionsKt__CollectionsKt.emptyList();
                    }
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = listLJJ.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        String str2 = (String) pair.getFirst();
                        long jLongValue = ((Number) pair.getSecond()).longValue();
                        if (str2.length() <= 0 || jLongValue <= 0) {
                            return null;
                        }
                        arrayList.add(new C1480405k7(new File(str2), jLongValue));
                    }
                    return arrayList;
                }
            };
        }
        return new InterfaceC536180Kth() { // from class: X.0MjA
            public static final boolean LIZIZ = C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache();
            public static final boolean LIZJ = C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache();

            @Override // X.InterfaceC536180Kth
            public final Map<AttachmentType, List<C1480405k7>> LIZ(Message message2, int[] filterMagType) {
                OnlyPictureContent onlyPictureContent;
                Intrinsics.checkNotNullParameter(message2, "message");
                Intrinsics.checkNotNullParameter(filterMagType, "filterMagType");
                BaseContent baseContentLIZ = C576640Mcl.LIZ(message2);
                if ((baseContentLIZ instanceof OnlyPictureContent) && (onlyPictureContent = (OnlyPictureContent) baseContentLIZ) != null) {
                    UrlModel urlModelLJ = C0MGX.LJ(onlyPictureContent.getUrl(), onlyPictureContent.getPicturePath());
                    boolean z = LIZIZ;
                    boolean z2 = LIZJ;
                    Iterator<T> it = ImFrescoHelper.LJJ(C1740710vI2.LIZJ().getApplicationContext(), ImFrescoHelper.LJJII(urlModelLJ, z, z2), z, z2).iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        String str = (String) pair.getFirst();
                        long jLongValue = ((Number) pair.getSecond()).longValue();
                        if (!TextUtils.isEmpty(str) && jLongValue > 0) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(new C1480405k7(new File(str), jLongValue));
                            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(AttachmentType.IMAGE, arrayList));
                        }
                    }
                    return MapsKt__MapsKt.emptyMap();
                }
                return MapsKt__MapsKt.emptyMap();
            }
        };
    }
}
