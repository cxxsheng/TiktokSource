package X;

import Y.ACallableS399S0100000_12;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.bean.AnimateIcon;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.SpecialResources;
import com.ss.android.ugc.aweme.emoji.experiment.AbInteractiveEmojiLoadOpt;
import com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader;
import com.ss.android.ugc.aweme.emoji.interactive.SpecialResourceLoader;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.model.InteractiveEmojiResource;
import com.ss.android.ugc.aweme.emoji.resources.BlockBirthWishInPanelSetting;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceImpl;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS161S1200000_34;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vCS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737250vCS {
    public static final InteractiveResourceLoader LIZ = new InteractiveResourceLoader();
    public static final SpecialResourceLoader LIZIZ = new SpecialResourceLoader();
    public static boolean LIZJ;

    public static Pair LIZIZ() {
        Iterable iterableLJIILL;
        InteractiveResourceLoader interactiveResourceLoader = LIZ;
        if (interactiveResourceLoader.LJIILJJIL) {
            if (((Number) AbInteractiveEmojiLoadOpt.LIZ.getValue()).intValue() == 1) {
                iterableLJIILL = interactiveResourceLoader.LJIILL();
            } else {
                iterableLJIILL = interactiveResourceLoader.LIZ;
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterableLJIILL, 10));
            Iterator it = iterableLJIILL.iterator();
            while (it.hasNext()) {
                arrayList.add(InteractiveResourceLoader.LIZIZ((InteractiveEmojiResource) it.next(), false));
            }
            List<Emoji> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            if (!mutableList.isEmpty()) {
                EmojiServiceImpl.LJJJJI().LJJIL();
                List<Emoji> emojiList = C1737240vCR.LIZ.LIZIZ(mutableList);
                C1737300vCX c1737300vCX = BlockBirthWishInPanelSetting.LIZ;
                Intrinsics.checkNotNullParameter(emojiList, "emojiList");
                if (((C1737300vCX) BlockBirthWishInPanelSetting.LIZIZ.getValue()).LIZIZ()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : emojiList) {
                        Emoji emoji = (Emoji) obj;
                        List<String> listLIZ = ((C1737300vCX) BlockBirthWishInPanelSetting.LIZIZ.getValue()).LIZ();
                        if (listLIZ == null || !CollectionsKt___CollectionsKt.contains(listLIZ, emoji.getDisplayName())) {
                            arrayList2.add(obj);
                        }
                    }
                    emojiList = arrayList2;
                }
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) emojiList);
            }
            return new Pair(interactiveResourceLoader.LJIIIZ, mutableList);
        }
        return new Pair(interactiveResourceLoader.LJIIIZ, CollectionsKt__CollectionsKt.emptyList());
    }

    public static Emoji LIZ(String str, boolean z) {
        Object next;
        List<InteractiveEmojiResource> listLJIIZILJ = LIZ.LJIIZILJ();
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
        return InteractiveResourceLoader.LIZIZ(interactiveEmojiResource, z);
    }

    public static void LIZJ(boolean z, boolean z2, List resources, List resources2, String str, AnimateIcon animateIcon, String str2) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4 = null;
        if (z) {
            LIZJ = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadRemoteInteractiveResource start, interactiveResource ");
            if (resources != null) {
                numValueOf3 = Integer.valueOf(resources.size());
            } else {
                numValueOf3 = null;
            }
            sb.append(numValueOf3);
            sb.append("  specialResource ");
            if (resources2 != null) {
                numValueOf4 = Integer.valueOf(resources2.size());
            }
            sb.append(numValueOf4);
            sb.append(' ');
            IMLog.i(StringBuilderCache.release(sb));
            if (resources != null && (!resources.isEmpty())) {
                InteractiveResourceLoader interactiveResourceLoader = LIZ;
                interactiveResourceLoader.LJIJI(str, animateIcon);
                Intrinsics.checkNotNullParameter(resources, "resources");
                interactiveResourceLoader.LJFF = resources;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadRemoteResources start, isColdStartRequest ");
                sb2.append(z2);
                IMLog.i(StringBuilderCache.release(sb2));
                if (!z2) {
                    final ALambdaS559S0200000_34 aLambdaS559S0200000_34 = new ALambdaS559S0200000_34(interactiveResourceLoader, (InteractiveResourceLoader) resources, (List<InteractiveEmojiResource>) 3);
                    if (interactiveResourceLoader.LJIIIIZZ) {
                        aLambdaS559S0200000_34.invoke();
                    } else {
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        Task.callInBackground(new ACallableS399S0100000_12(interactiveResourceLoader, 11)).continueWith(new Continuation() { // from class: X.02dt
                            @Override // bolts.Continuation
                            public final Object then(Task task) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("handleResourceTask finish,cost ");
                                sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                sb3.append(' ');
                                IMLog.i(StringBuilderCache.release(sb3));
                                aLambdaS559S0200000_34.invoke();
                                return Unit.INSTANCE;
                            }
                        }, Task.UI_THREAD_EXECUTOR);
                    }
                }
            }
            if (resources2 != null && (!resources2.isEmpty())) {
                SpecialResourceLoader specialResourceLoader = LIZIZ;
                specialResourceLoader.getClass();
                Intrinsics.checkNotNullParameter(resources2, "resources");
                specialResourceLoader.LIZJ = resources2;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("loadRemoteResources,isColdStartRequest ");
                sb3.append(z2);
                sb3.append(" ,size ");
                sb3.append(resources2.size());
                IMLog.i(StringBuilderCache.release(sb3));
                if (!z2) {
                    final ALambdaS161S1200000_34 aLambdaS161S1200000_34 = new ALambdaS161S1200000_34(specialResourceLoader, (SpecialResourceLoader) resources2, (List<SpecialResources>) str2, (String) 0);
                    if (specialResourceLoader.LJII) {
                        aLambdaS161S1200000_34.invoke();
                        return;
                    } else {
                        final long jCurrentTimeMillis2 = System.currentTimeMillis();
                        Task.callInBackground(new ACallableS399S0100000_12(specialResourceLoader, 12)).continueWith(new Continuation() { // from class: X.02du
                            @Override // bolts.Continuation
                            public final Object then(Task task) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("handleSpecialResourceTask finish,cost ");
                                sb4.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                                sb4.append(' ');
                                IMLog.i(StringBuilderCache.release(sb4));
                                aLambdaS161S1200000_34.invoke();
                                return Unit.INSTANCE;
                            }
                        }, Task.UI_THREAD_EXECUTOR);
                        return;
                    }
                }
                return;
            }
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("loadLocalInteractiveResource start, interactiveResource ");
        if (resources != null) {
            numValueOf = Integer.valueOf(resources.size());
        } else {
            numValueOf = null;
        }
        sb4.append(numValueOf);
        sb4.append("  specialResource ");
        if (resources2 != null) {
            numValueOf2 = Integer.valueOf(resources2.size());
        } else {
            numValueOf2 = null;
        }
        sb4.append(numValueOf2);
        sb4.append(' ');
        IMLog.i(StringBuilderCache.release(sb4));
        LIZJ = false;
        if (resources != null && (!resources.isEmpty())) {
            InteractiveResourceLoader interactiveResourceLoader2 = LIZ;
            interactiveResourceLoader2.LJIJI(str, animateIcon);
            Intrinsics.checkNotNullParameter(resources, "resources");
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("loadLocalResource start ");
            sb5.append(resources.size());
            IMLog.i(StringBuilderCache.release(sb5));
            interactiveResourceLoader2.LJFF = null;
            InteractiveResourceLoader.LJIILLIIL = true;
            interactiveResourceLoader2.LJ = resources;
            interactiveResourceLoader2.LJFF(resources);
            interactiveResourceLoader2.LJIJJ(resources);
        }
        if (resources2 == null || !(!resources2.isEmpty())) {
            return;
        }
        SpecialResourceLoader specialResourceLoader2 = LIZIZ;
        specialResourceLoader2.getClass();
        Intrinsics.checkNotNullParameter(resources2, "resources");
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("loadLocalResource,size ");
        sb6.append(resources2.size());
        IMLog.i(StringBuilderCache.release(sb6));
        specialResourceLoader2.LIZJ = null;
        specialResourceLoader2.LIZIZ = resources2;
    }
}
