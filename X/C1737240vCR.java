package X;

import Y.ACallableS30S1200000_34;
import Y.ACallableS421S0100000_34;
import Y.ACallableS63S0300000_34;
import Y.AComparatorS78S0000000_25;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.bean.AnimateIcon;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.SpecialResources;
import com.ss.android.ugc.aweme.emoji.experiment.ImInteractiveShowEmojiTypeSetting;
import com.ss.android.ugc.aweme.emoji.experiment.InteractiveResourcesCopySetting;
import com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader;
import com.ss.android.ugc.aweme.emoji.interactive.SpecialResourceLoader;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource;
import com.ss.android.ugc.aweme.emoji.model.Relation;
import com.ss.android.ugc.aweme.emoji.service.IInteractiveEmojiService;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vCR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737240vCR implements IInteractiveEmojiService {
    public static final C1737240vCR LIZ = new C1737240vCR();

    public final String LJIIJ() {
        String absolutePath = C535760Kt1.LIZ("special_resource").getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IInteractiveEmojiService
    public final List<Emoji> getInteractiveEmojiShowData() {
        InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
        return (List) C1737250vCS.LIZIZ().getSecond();
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IInteractiveEmojiService
    public final Resources getInteractiveResource() {
        InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
        return (Resources) C1737250vCS.LIZIZ().getFirst();
    }

    public final boolean LJIILJJIL() {
        InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
        return !((Collection) C1737250vCS.LIZIZ().getSecond()).isEmpty();
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IInteractiveEmojiService
    public final void tryDownloadInteractiveResource() {
        Resources interactiveResource = getInteractiveResource();
        if (interactiveResource != null) {
            C1741050vIa.LIZJ().LIZIZ(8, interactiveResource, true);
        }
    }

    public final void LJIILLIIL() {
        List mutableList;
        SpecialResourceLoader specialResourceLoader = C1737250vCS.LIZIZ;
        List<SpecialResources> list = specialResourceLoader.LIZJ;
        Integer numValueOf = null;
        if (list != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        } else {
            mutableList = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiskOpt 进入会话时下载 tryDownloadSpecialResourceEnterChat start,");
        if (mutableList != null) {
            numValueOf = Integer.valueOf(mutableList.size());
        }
        sb.append(numValueOf);
        IMLog.i(StringBuilderCache.release(sb));
        if (mutableList != null && !mutableList.isEmpty()) {
            Task.callInBackground(new ACallableS30S1200000_34(mutableList, specialResourceLoader, "enter_chat", 3));
        }
    }

    public final boolean LJIIZILJ() {
        InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
        InteractiveResourceLoader interactiveResourceLoader2 = C1737250vCS.LIZ;
        interactiveResourceLoader2.getClass();
        File file = new File(interactiveResourceLoader2.LIZLLL);
        if (file.exists()) {
            boolean zDeleteRecursively = FilesKt__UtilsKt.deleteRecursively(file);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DiskOpt 清理互动表情本地图片资源 it = ");
            sb.append(zDeleteRecursively);
            IMLog.i(StringBuilderCache.release(sb));
            return zDeleteRecursively;
        }
        return true;
    }

    public final Emoji LJ(String str) {
        InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
        return C1737250vCS.LIZ(str, false);
    }

    public final List<Relation> LJIIIZ(List<C1735960vAN> specialEmojiIdConfigList) {
        Intrinsics.checkNotNullParameter(specialEmojiIdConfigList, "specialEmojiIdConfigList");
        InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
        return C1737250vCS.LIZIZ.LJI(specialEmojiIdConfigList);
    }

    @Override // com.ss.android.ugc.aweme.emoji.service.IInteractiveEmojiService
    public final void addInteractiveObserver(InterfaceC1740140vH7 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
        InteractiveResourceLoader interactiveResourceLoader2 = C1737250vCS.LIZ;
        interactiveResourceLoader2.getClass();
        interactiveResourceLoader2.LIZJ.add(observer);
    }

    public final InteractiveEmojiResource LIZJ(String str) {
        InteractiveEmojiResource next;
        InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
        Iterator<InteractiveEmojiResource> it = C1737250vCS.LIZ.LJIIJJI().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                InteractiveEmojiResource interactiveEmojiResource = next;
                if (Intrinsics.areEqual(interactiveEmojiResource.LJI(), str) && !Intrinsics.areEqual(interactiveEmojiResource.LJIIIIZZ(), Boolean.TRUE)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    public final List<Emoji> LIZIZ(List<Emoji> emojiList) {
        Set<Integer> setLIZ;
        C319700CYj c319700CYj;
        Set<Integer> setLIZ2;
        Intrinsics.checkNotNullParameter(emojiList, "emojiList");
        C319700CYj c319700CYj2 = ImInteractiveShowEmojiTypeSetting.LIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : emojiList) {
            Emoji emoji = (Emoji) obj;
            if (Intrinsics.areEqual(emoji.isHide(), Boolean.FALSE)) {
                Lazy lazy = ImInteractiveShowEmojiTypeSetting.LIZIZ;
                if (lazy.getValue() != null && (c319700CYj = (C319700CYj) lazy.getValue()) != null && (setLIZ2 = c319700CYj.LIZ()) != null && !setLIZ2.isEmpty()) {
                    C319700CYj c319700CYj3 = (C319700CYj) lazy.getValue();
                    if (c319700CYj3 != null) {
                        setLIZ = c319700CYj3.LIZ();
                        if (setLIZ == null) {
                        }
                    }
                } else {
                    setLIZ = ImInteractiveShowEmojiTypeSetting.LIZ().LIZ();
                    if (setLIZ == null && setLIZ.contains(Integer.valueOf(emoji.getResourceType()))) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    public final List<Relation> LIZLLL(C1735960vAN c1735960vAN) {
        InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
        SpecialResourceLoader specialResourceLoader = C1737250vCS.LIZIZ;
        specialResourceLoader.getClass();
        if (c1735960vAN != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(c1735960vAN);
            List<Relation> listLJI = specialResourceLoader.LJI(arrayList);
            if (listLJI != null && !((ArrayList) listLJI).isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = ((ArrayList) listLJI).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (((Relation) next).isContinuousShow()) {
                        arrayList2.add(next);
                    }
                }
                return CollectionsKt___CollectionsKt.sortedWith(arrayList2, new AComparatorS78S0000000_25(51));
            }
            return null;
        }
        return null;
    }

    public final Emoji LJFF(String str, boolean z) {
        InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
        return C1737250vCS.LIZ(str, z);
    }

    public final String LJII(String str, String str2) {
        InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
        return C1737250vCS.LIZ.LJIIL(str, str2);
    }

    public final Emoji LJIIJJI(String str, boolean z) {
        Object next;
        List<InteractiveEmojiResource> listLJIIZILJ = C1737250vCS.LIZ.LJIIZILJ();
        if (listLJIIZILJ == null) {
            return null;
        }
        Iterator<T> it = listLJIIZILJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((InteractiveEmojiResource) next).LJI(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InteractiveEmojiResource interactiveEmojiResource = (InteractiveEmojiResource) next;
        if (interactiveEmojiResource == null) {
            return null;
        }
        return InteractiveResourceLoader.LIZIZ(interactiveEmojiResource.LJIJJLI(), z);
    }

    public final void LIZ(String str, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
        if (TextUtils.isEmpty(str)) {
            callback.invoke(Boolean.FALSE);
            return;
        }
        SpecialResourceLoader specialResourceLoader = C1737250vCS.LIZIZ;
        specialResourceLoader.getClass();
        List<SpecialResources> list = specialResourceLoader.LIZJ;
        if (list == null) {
            list = specialResourceLoader.LIZIZ;
        }
        if (list != null) {
            if (list.isEmpty()) {
                specialResourceLoader.LJIIIZ.LIZ("downPlaySpecialResourcesByName", false);
                list = specialResourceLoader.LIZJ;
                if (list == null) {
                    list = specialResourceLoader.LIZIZ;
                }
            }
            Object obj = null;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((SpecialResources) next).getName(), str)) {
                        obj = next;
                        break;
                    }
                }
                SpecialResources specialResources = (SpecialResources) obj;
                if (specialResources != null) {
                    Task.callInBackground(new ACallableS63S0300000_34(specialResourceLoader, specialResources, callback, 0));
                    return;
                }
            }
        }
        callback.invoke(Boolean.FALSE);
    }

    public final Emoji LJI(String str, boolean z) {
        InteractiveEmojiResource next;
        boolean zAreEqual;
        InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
        Iterator<InteractiveEmojiResource> it = interactiveResourceLoader.LJIIJJI().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LJI(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InteractiveEmojiResource interactiveEmojiResource = next;
        if (interactiveEmojiResource != null) {
            if (!Intrinsics.areEqual(interactiveEmojiResource.LJIIIIZZ(), Boolean.TRUE)) {
                return InteractiveResourceLoader.LIZIZ(interactiveEmojiResource, z);
            }
            zAreEqual = Intrinsics.areEqual(interactiveEmojiResource.LJIIIIZZ(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getCacheEmojiByName ");
            sb.append(str);
            sb.append(" is hide");
            IMLog.i(StringBuilderCache.release(sb));
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getCacheEmojiByName ");
        sb2.append(str);
        sb2.append(" fail,try reload");
        IMLog.i(StringBuilderCache.release(sb2));
        interactiveResourceLoader.LJIJJLI(str);
        return null;
    }

    public final Emoji LJIIL(String str, String str2) {
        InteractiveEmojiResource next;
        InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
        Iterator<InteractiveEmojiResource> it = interactiveResourceLoader.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LJI(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InteractiveEmojiResource interactiveEmojiResourceLIZ = next;
        if (interactiveEmojiResourceLIZ == null) {
            interactiveResourceLoader.LJIJJLI(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSubInteractiveEmojiByName ");
            sb.append(str);
            sb.append(" fail,try reload");
            IMLog.i(StringBuilderCache.release(sb));
            return null;
        }
        if (Intrinsics.areEqual(interactiveEmojiResourceLIZ.LJIIIIZZ(), Boolean.TRUE)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getSubInteractiveEmojiByName ");
            sb2.append(str);
            sb2.append(" is hide");
            IMLog.i(StringBuilderCache.release(sb2));
            return null;
        }
        if (str2 != null && (interactiveEmojiResourceLIZ = interactiveEmojiResourceLIZ.LIZ(str2)) == null) {
            return null;
        }
        return InteractiveResourceLoader.LIZIZ(interactiveEmojiResourceLIZ, false);
    }

    public final Emoji LJIILIIL(String str, boolean z) {
        InteractiveEmojiResource next;
        InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
        Iterator<InteractiveEmojiResource> it = interactiveResourceLoader.LJIIJJI().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LJI(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InteractiveEmojiResource interactiveEmojiResource = next;
        if (interactiveEmojiResource == null) {
            interactiveResourceLoader.LJIJJLI(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSubInteractiveEmojiByNameRandomly ");
            sb.append(str);
            sb.append(" fail,try reload");
            IMLog.i(StringBuilderCache.release(sb));
            return null;
        }
        if (Intrinsics.areEqual(interactiveEmojiResource.LJIIIIZZ(), Boolean.TRUE)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getSubInteractiveEmojiByNameRandomly ");
            sb2.append(str);
            sb2.append(" is hide");
            IMLog.i(StringBuilderCache.release(sb2));
            return null;
        }
        return InteractiveResourceLoader.LIZIZ(interactiveEmojiResource.LJIJJLI(), z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIJ(long j, boolean z) {
        ArrayList arrayListLIZLLL;
        SpecialResourceLoader specialResourceLoader = C1737250vCS.LIZIZ;
        if (specialResourceLoader.LIZJ != null && (!r0.isEmpty())) {
            ArrayList arrayList = new ArrayList();
            File[] fileArrListFiles = new File(specialResourceLoader.LIZ).listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    List<SpecialResources> list = specialResourceLoader.LIZJ;
                    SpecialResources specialResources = null;
                    if (list != null) {
                        Iterator<T> it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (Intrinsics.areEqual(((SpecialResources) next).getName(), file.getName())) {
                                specialResources = next;
                                break;
                            }
                        }
                        specialResources = specialResources;
                    }
                    if (specialResources == null) {
                        String absolutePath = file.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        arrayList.add(absolutePath);
                    } else {
                        File[] fileArrListFiles2 = file.listFiles();
                        if (fileArrListFiles2 != null) {
                            for (File file2 : fileArrListFiles2) {
                                if (!Intrinsics.areEqual(String.valueOf(specialResources.getVersion()), file2.getName())) {
                                    String absolutePath2 = file2.getAbsolutePath();
                                    Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                                    arrayList.add(absolutePath2);
                                } else if (specialResources.canClean() && (arrayListLIZLLL = SpecialResourceLoader.LIZLLL(file2)) != null && !arrayListLIZLLL.isEmpty()) {
                                    Iterator it2 = arrayListLIZLLL.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            File file3 = (File) it2.next();
                                            IIMInternalService.Companion.getClass();
                                            boolean zLJIJ = C1844710xzm.LIZ().getExperimentService().LJIJ(j, file3, z);
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("clearSpecialResources fileExpired videoFilePath = ");
                                            sb.append(file3.getAbsolutePath());
                                            IMLog.i(StringBuilderCache.release(sb));
                                            if (zLJIJ) {
                                                String absolutePath3 = file2.getAbsolutePath();
                                                Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
                                                arrayList.add(absolutePath3);
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("clearSpecialResources clearSpecial,clearDirs ");
            sb2.append(arrayList.size());
            IMLog.i(StringBuilderCache.release(sb2));
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                String str = (String) it3.next();
                if (C0HQ8.LJIILL(str)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("clearSpecialResources clearSpecial,path ");
                    sb3.append(str);
                    IMLog.i(StringBuilderCache.release(sb3));
                    C0HQ8.LJIIIIZZ(str);
                }
            }
        }
        if (InteractiveResourcesCopySetting.LIZ(32)) {
            String strLIZJ = C1737230vCQ.LIZJ("special_res");
            if (C0HQ8.LJIILL(strLIZJ)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("clearColdSpecialResources clearOldSpecial,path ");
                sb4.append(strLIZJ);
                IMLog.i(StringBuilderCache.release(sb4));
                C0HQ8.LJIIIIZZ(strLIZJ);
            }
        }
    }

    public final String LJIIIIZZ(String str, boolean z, boolean z2) {
        InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
        if (!TextUtils.isEmpty(str)) {
            SpecialResourceLoader specialResourceLoader = C1737250vCS.LIZIZ;
            List<SpecialResources> list = specialResourceLoader.LIZJ;
            if (list == null) {
                list = specialResourceLoader.LIZIZ;
            }
            if (list != null && list.isEmpty()) {
                specialResourceLoader.LJIIIZ.LIZ("getSpecialResourcePathByName", false);
                list = specialResourceLoader.LIZJ;
                if (list == null) {
                    list = specialResourceLoader.LIZIZ;
                }
            }
            if (z) {
                if (list != null) {
                    for (SpecialResources specialResources : list) {
                        if (Intrinsics.areEqual(specialResources.getName(), str)) {
                            if (z2) {
                                IMInternalProxy.get().getMobService().LJ(str, specialResourceLoader.LJIIIIZZ(specialResources));
                            }
                            specialResourceLoader.LJIIIZ(specialResources);
                            return specialResourceLoader.LJ(specialResources);
                        }
                    }
                    return "";
                }
                return "";
            }
            if (list != null) {
                for (SpecialResources specialResources2 : list) {
                    if (Intrinsics.areEqual(specialResources2.getName(), str) && specialResourceLoader.LJIIIIZZ(specialResources2)) {
                        if (z2) {
                            IMInternalProxy.get().getMobService().LJ(str, true);
                        }
                        specialResourceLoader.LJIIIZ(specialResources2);
                        return specialResourceLoader.LJ(specialResources2);
                    }
                }
            }
            if (z2) {
                IMInternalProxy.get().getMobService().LJ(str, false);
            }
            Task.callInBackground(new ACallableS421S0100000_34(specialResourceLoader, 13));
            return "";
        }
        return "";
    }

    public final void LJIILL(boolean z, boolean z2, List<InteractiveEmojiResource> list, List<SpecialResources> list2, String str, AnimateIcon animateIcon, String str2) {
        InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
        C1737250vCS.LIZJ(z, z2, list, list2, str, animateIcon, str2);
    }
}
