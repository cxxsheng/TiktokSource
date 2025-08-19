package X;

import O.O;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.utils.GeckoExecutors;
import com.bytedance.iesgurd.IESGurdUpdatePriority;
import com.bytedance.iesgurd.core.ReqType;
import com.bytedance.iesgurd.meta.ChannelMeta;
import com.bytedance.iesgurd.meta.PrepareMeta;
import com.bytedance.iesgurd.meta.PrepareMetaManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qa8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1559730qa8 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(C1559740qa9 c1559740qa9) {
        PrepareMeta prepareMetaLIZIZ;
        Long id;
        String str = c1559740qa9.LJI;
        if (str == null) {
            Intrinsics.throwNpe();
        }
        String str2 = c1559740qa9.LJIIIIZZ;
        List<String> list = c1559740qa9.LJII;
        boolean z = true;
        boolean z2 = false;
        if (c1559740qa9.LJIIIZ) {
            ArrayList arrayList = new ArrayList();
            if (str2 == null || str2.length() == 0) {
                z2 = true;
            }
            String str3 = null;
            if (!z2 && (!Intrinsics.areEqual("default", str2))) {
                Map mapLIZ = PrepareMetaManager.LIZ(str);
                if (mapLIZ != null) {
                    Iterator it = mapLIZ.entrySet().iterator();
                    while (it.hasNext()) {
                        PrepareMeta prepareMeta = (PrepareMeta) ((Map.Entry) it.next()).getValue();
                        List<String> groups = prepareMeta.getGroups();
                        if (groups != null && groups.contains(str2) && prepareMeta.getOnDemand()) {
                            prepareMeta.setGroupName(str2);
                            arrayList.add(prepareMeta);
                            String channel = prepareMeta.getChannel();
                            if (c1559740qa9.LJIIJJI != null) {
                                Map<String, Boolean> map = c1559740qa9.LJ;
                                if (map == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("channelFinish");
                                }
                                map.put(channel, Boolean.FALSE);
                            }
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    GeckoUpdateListener geckoUpdateListener = c1559740qa9.LIZJ;
                    if (geckoUpdateListener != null) {
                        geckoUpdateListener.onCheckServerVersionFail(null, new IllegalStateException(O.C("no update meta for group: ", str2)));
                    }
                    c1559740qa9.LIZ(O.C("no update meta for group: ", str2));
                    return true;
                }
            }
            if (list != null) {
                for (String str4 : list) {
                    PrepareMeta prepareMetaLIZIZ2 = PrepareMetaManager.LIZIZ(str, str4);
                    if (prepareMetaLIZIZ2 != null) {
                        if (prepareMetaLIZIZ2.getOnDemand()) {
                            arrayList.add(prepareMetaLIZIZ2);
                        } else {
                            C1531890prE.LIZ(c1559740qa9.LIZJ, prepareMetaLIZIZ2.getPack(), new IllegalArgumentException("Not on demand channel"));
                            c1559740qa9.LIZIZ(str4, "Not on demand channel");
                        }
                    } else {
                        ChannelMeta channelMetaLIZJ = C1560340qb7.LIZJ(str, str4);
                        if (channelMetaLIZJ != null && (id = channelMetaLIZJ.getId()) != null) {
                            C1531890prE.LIZIZ(c1559740qa9.LIZJ, str, str4, id.longValue());
                            long jLongValue = id.longValue();
                            if (c1559740qa9.LJIIJJI != null) {
                                c1559740qa9.LIZJ(str4, new C404600Fmx(z, jLongValue, str3));
                            }
                        } else {
                            C1531890prE.LIZ(c1559740qa9.LIZJ, new UpdatePackage(str, str4, 0L), new IllegalStateException("No update meta for the channel"));
                            c1559740qa9.LIZIZ(str4, "No update meta for the channel");
                        }
                    }
                    z = true;
                    str3 = null;
                }
            }
            LIZ(arrayList, c1559740qa9);
            return z;
        }
        if ((str2 != null && str2.length() != 0 && (!Intrinsics.areEqual(str2, "default"))) || list == null || list.size() != 1 || (prepareMetaLIZIZ = PrepareMetaManager.LIZIZ(str, list.get(0))) == null || !prepareMetaLIZIZ.getOnDemand()) {
            return false;
        }
        LIZ(CollectionsKt__CollectionsJVMKt.listOf(prepareMetaLIZIZ), c1559740qa9);
        return true;
    }

    public static void LIZ(final List list, final C1559740qa9 c1559740qa9) {
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PrepareMeta prepareMeta = (PrepareMeta) it.next();
            prepareMeta.setReqType(ReqType.LAZY);
            prepareMeta.ignoreBlocks();
        }
        ((ThreadPoolExecutor) GeckoExecutors.LIZ.getValue()).execute(new Runnable() { // from class: X.0qaC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1560060qaf.LIZ(list, c1559740qa9);
            }
        });
    }

    public static C1559740qa9 LIZIZ(OptionCheckUpdateParams optionCheckUpdateParams, String str, String str2, List list) {
        String tag = optionCheckUpdateParams.getTag();
        if (tag == null || tag.length() == 0) {
            tag = "gecko_client_default";
        }
        IESGurdUpdatePriority iESGurdUpdatePriority = IESGurdUpdatePriority.MIDDLE;
        int channelUpdatePriority = optionCheckUpdateParams.getChannelUpdatePriority();
        if (channelUpdatePriority != 0) {
            if (channelUpdatePriority != 1) {
                if (channelUpdatePriority != 2) {
                    if (channelUpdatePriority == 3) {
                        iESGurdUpdatePriority = IESGurdUpdatePriority.USE_INTERACTION;
                    }
                } else {
                    iESGurdUpdatePriority = IESGurdUpdatePriority.HIGH;
                }
            }
        } else {
            iESGurdUpdatePriority = IESGurdUpdatePriority.LOW;
        }
        C1559740qa9 c1559740qa9 = new C1559740qa9(tag, str, list, str2, optionCheckUpdateParams.isLazyUpdate(), iESGurdUpdatePriority, null, optionCheckUpdateParams.isEnableDownloadAutoRetry(), 704);
        c1559740qa9.LIZ = optionCheckUpdateParams.isEnableThrottle();
        c1559740qa9.LIZIZ = false;
        c1559740qa9.LIZJ = optionCheckUpdateParams.getListener();
        return c1559740qa9;
    }
}
