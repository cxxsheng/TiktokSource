package Y;

import X.C0HQ8;
import X.C0IFA;
import X.C1715600udX;
import X.C1715670ude;
import X.C1736060vAX;
import X.C1737230vCQ;
import X.C1900090zR6;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.abtest.IMLazyDownloadResources;
import com.ss.android.ugc.aweme.im.sdk.chat.MagicTextResourceDownloadManager;
import com.ss.android.ugc.aweme.im.sdk.resource.SpecialInfo;
import com.ss.android.ugc.aweme.im.sdk.resource.SpecialKeywordConf;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class ACallableS0S0110100_34 implements Callable {
    public final int $t;
    public long j2;
    public Object l0;
    public boolean z1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS0S0110100_34 aCallableS0S0110100_34) {
        Collection<C1715670ude> collectionValues = ((C1715600udX) aCallableS0S0110100_34.l0).LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        boolean z = aCallableS0S0110100_34.z1;
        long j = aCallableS0S0110100_34.j2;
        for (C1715670ude c1715670ude : collectionValues) {
            if (!c1715670ude.LJFF || z) {
                c1715670ude.LIZJ = 0L;
                c1715670ude.LIZLLL = 0L;
                c1715670ude.LJ = 0L;
                c1715670ude.LJFF = false;
                c1715670ude.LIZIZ = j;
            }
            c1715670ude.LJFF = z;
        }
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS0S0110100_34 aCallableS0S0110100_34) {
        List list = (List) aCallableS0S0110100_34.l0;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                List<SpecialInfo> listLIZJ = ((SpecialKeywordConf) it.next()).LIZJ();
                if (listLIZJ == null) {
                    listLIZJ = CollectionsKt__CollectionsKt.emptyList();
                }
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, listLIZJ);
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(C1736060vAX.LIZIZ((SpecialInfo) it2.next()));
            }
            List list2 = (List) aCallableS0S0110100_34.l0;
            if (list2 != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : list2) {
                    SpecialKeywordConf specialKeywordConf = (SpecialKeywordConf) obj;
                    ConcurrentHashSet<String> concurrentHashSet = MagicTextResourceDownloadManager.LIZ;
                    if (IMLazyDownloadResources.LIZ() && StringExtKt.isNotNullOrEmpty(specialKeywordConf.LIZLLL()) && !Intrinsics.areEqual(specialKeywordConf.LIZLLL(), "when_use")) {
                        arrayList3.add(obj);
                    } else {
                        boolean zAreEqual = Intrinsics.areEqual(specialKeywordConf.LIZ(), Boolean.TRUE);
                        if (zAreEqual) {
                            arrayList3.add(obj);
                        }
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    List<SpecialInfo> listLIZJ2 = ((SpecialKeywordConf) it3.next()).LIZJ();
                    if (listLIZJ2 == null) {
                        listLIZJ2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList4, listLIZJ2);
                }
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                Iterator it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    arrayList5.add(C1736060vAX.LIZIZ((SpecialInfo) it4.next()));
                }
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("MagicTextResourceDownloadManager reverse files--->  ");
                    sb.append(arrayList2);
                    IMLog.LIZ(StringBuilderCache.release(sb));
                    ConcurrentHashSet<String> concurrentHashSet2 = MagicTextResourceDownloadManager.LIZ;
                    String strLIZJ = C1737230vCQ.LIZJ("special_magic_text");
                    Intrinsics.checkNotNullExpressionValue(strLIZJ, "getResourcesFatherDir(...)");
                    File[] fileArrListFiles = new File(strLIZJ).listFiles();
                    if (fileArrListFiles != null) {
                        boolean z = aCallableS0S0110100_34.z1;
                        long j = aCallableS0S0110100_34.j2;
                        ArrayList arrayList6 = new ArrayList();
                        for (File file : fileArrListFiles) {
                            if (arrayList2.contains(file.getName())) {
                                if (!arrayList5.contains(file.getName())) {
                                    ConcurrentHashSet<String> concurrentHashSet3 = MagicTextResourceDownloadManager.LIZ;
                                    Intrinsics.checkNotNull(file);
                                    ArrayList<File> arrayListLJII = C1900090zR6.LJII(file);
                                    if (arrayListLJII != null && !arrayListLJII.isEmpty()) {
                                        Iterator<File> it5 = arrayListLJII.iterator();
                                        while (it5.hasNext()) {
                                            File next = it5.next();
                                            float f = C0IFA.LIZ;
                                            Intrinsics.checkNotNull(next);
                                            if (C0IFA.LIZ(j, next, z)) {
                                                arrayList6.add(file);
                                                break;
                                                break;
                                            }
                                        }
                                    }
                                }
                            } else {
                                arrayList6.add(file);
                                break;
                            }
                        }
                        Iterator it6 = arrayList6.iterator();
                        while (it6.hasNext()) {
                            File file2 = (File) it6.next();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("MagicTextResourceDownloadManager delete file--->   ");
                            sb2.append(file2.getName());
                            IMLog.LIZ(StringBuilderCache.release(sb2));
                            C0HQ8.LJI(file2);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.MagicTextResourceDownloadManager$tryDeleteExpiredSpecialInfoFile$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    IMLog.LIZJ("MagicTextResourceDownloadManager delete file error! ".concat(message));
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r1 I:Y.ACallableS0S0110100_34) (LINE:67239936) Y.ACallableS0S0110100_34.$t int, block:B:2:0x0000 */
    public ACallableS0S0110100_34(Object obj, List<SpecialKeywordConf> list, boolean z, long j) {
        int i;
        this.$t = i;
        this.l0 = obj;
        this.z1 = list;
        this.j2 = z ? 1L : 0L;
    }
}
