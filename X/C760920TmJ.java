package X;

import X.C1879630yu6;
import X.C1G59;
import X.C703450Rbo;
import X.C703520Rbv;
import X.C761940Tnx;
import X.InterfaceC760980TmP;
import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.album.infini.clipbuilder.DefaultClipComposerBuilderCreator;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesSource;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.ugc.aweme.EditorInstancesShowType;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS38S0301000_18;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS4S0211000_18;
import kotlin.jvm.internal.ALambdaS69S1000000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TmJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760920TmJ {
    public final LifecycleOwner LIZ;
    public final InfiniComposer LIZIZ;
    public final CompositeDisposable LIZJ;

    public static void LIZIZ(C760920TmJ c760920TmJ, final List tarotModelList) {
        Object next;
        boolean z;
        final boolean z2;
        final C424860GeX c424860GeX = null;
        Intrinsics.checkNotNullParameter(tarotModelList, "tarotModelList");
        System.currentTimeMillis();
        int size = ((ArrayList) tarotModelList).size();
        Iterator it = tarotModelList.iterator();
        while (it.hasNext() && !((C1879630yu6) it.next()).LJI().LJFF) {
        }
        Iterator it2 = tarotModelList.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (!((C1879630yu6) next).LJI().LJFF) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        final int i = 0;
        if (next != null) {
            z = true;
        } else {
            z = false;
        }
        if (size > 1) {
            if ((z || EditorInstancesShowType.INSTANCES_TO_SINGLE_VIDEO == null) && EditorInstancesShowType.INSTANCES_TO_SLIDES != null) {
                if (!tarotModelList.isEmpty()) {
                    Iterator it3 = tarotModelList.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        if (((C1879630yu6) it3.next()).LJI().LJII != null) {
                            if (!tarotModelList.isEmpty()) {
                                Iterator it4 = tarotModelList.iterator();
                                while (it4.hasNext()) {
                                    if (!((C1879630yu6) it4.next()).LJI().LJFF) {
                                    }
                                }
                            }
                        }
                    }
                }
                z2 = false;
            }
            z2 = true;
        } else {
            z2 = false;
        }
        InfiniComposer infiniComposer = c760920TmJ.LIZIZ;
        final int iLIZJ = C702620RaT.LIZJ(null, null, 1);
        if (size != 1 && !z2) {
            infiniComposer.pack(new ALambdaS4S0211000_18(tarotModelList, (List<? extends C1879630yu6>) z2, (boolean) null, (C424860GeX) iLIZJ, 0));
            infiniComposer.setEnterFrom("memories");
        } else {
            for (Object obj : tarotModelList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                final C1879630yu6 c1879630yu6 = (C1879630yu6) obj;
                infiniComposer.pack(new Function1<PackComposer, Unit>() { // from class: com.ss.android.ugc.aweme.memories.publish.MemoriesImportBuilder$buildMedias$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PackComposer packComposer) {
                        PackComposer pack = packComposer;
                        Intrinsics.checkNotNullParameter(pack, "$this$pack");
                        C703520Rbv c703520Rbv = new C703520Rbv(i, c1879630yu6, z2, tarotModelList.size(), true, false, c424860GeX, Integer.valueOf(iLIZJ), null);
                        InterfaceC760980TmP interfaceC760980TmPLIZ = DefaultClipComposerBuilderCreator.LIZ(c703520Rbv);
                        C761940Tnx c761940Tnx = C761940Tnx.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("context:");
                        sb.append(c703520Rbv);
                        sb.append(" builder:");
                        sb.append(interfaceC760980TmPLIZ.getID());
                        C1G59.LJIILIIL(c761940Tnx, StringBuilderCache.release(sb));
                        Iterator<T> it5 = interfaceC760980TmPLIZ.LIZ(c703520Rbv).iterator();
                        while (it5.hasNext()) {
                            pack.addClip((ClipComposer) it5.next());
                        }
                        if (pack.getClips().get(0).getType() == InfiniResourceMode.VIDEO) {
                            pack.setType(InfiniPackMode.SINGLE_VIDEO);
                        } else {
                            pack.setType(InfiniPackMode.SINGLE_IMAGE);
                        }
                        C703450Rbo c703450Rbo = c1879630yu6.LJI().LJII;
                        if (c703450Rbo != null) {
                            C1879630yu6 c1879630yu62 = c1879630yu6;
                            int i3 = iLIZJ;
                            if (c703520Rbv.LJIIIIZZ == LivePhotoMode.STATIC) {
                                pack.setType(InfiniPackMode.SINGLE_IMAGE);
                            }
                            pack.livePhoto(new ALambdaS38S0301000_18(c703450Rbo, c1879630yu62, c703520Rbv, i3, 1));
                        }
                        return Unit.INSTANCE;
                    }
                });
                i = i2;
            }
            infiniComposer.setEnterFrom("memories");
        }
        System.currentTimeMillis();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C760920TmJ(long j, Activity activity, LifecycleOwner lifecycleOwner) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = lifecycleOwner;
        InfiniComposer infiniComposer = new InfiniComposer();
        this.LIZIZ = infiniComposer;
        this.LIZJ = new CompositeDisposable();
        infiniComposer.setFirstFrameStartTime(j);
        boolean z = lifecycleOwner instanceof Activity;
        LifecycleOwner lifecycleOwnerCompatV1 = lifecycleOwner;
        if (z) {
            Activity activity2 = (Activity) lifecycleOwner;
            lifecycleOwnerCompatV1 = lifecycleOwner;
            if (activity2 != null) {
                InterfaceC2273981Dsn interfaceC2273981DsnLIZ = C429830GmY.LIZ(activity2);
                lifecycleOwnerCompatV1 = lifecycleOwner;
                if (interfaceC2273981DsnLIZ != null) {
                    lifecycleOwnerCompatV1 = lifecycleOwner;
                    if (interfaceC2273981DsnLIZ.LJJJJZI()) {
                        lifecycleOwnerCompatV1 = C2268221DjV.LIZ().LJJLJLI().getLifecycleOwnerCompatV1(lifecycleOwner);
                    }
                }
            }
        }
        if (lifecycleOwnerCompatV1 != null && (lifecycle = lifecycleOwnerCompatV1.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0TmM
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    this.a.LIZJ.dispose();
                }
            });
        }
    }

    public final void LIZ(LaunchConfig playerConfig, ArrayList mementos, MemoriesSource memoriesSource) {
        String musicId;
        Intrinsics.checkNotNullParameter(playerConfig, "playerConfig");
        Intrinsics.checkNotNullParameter(mementos, "mementos");
        if (C0L89.LIZJ(mementos)) {
            this.LIZIZ.audio(new ALambdaS485S0200000_12(memoriesSource, playerConfig, 177));
            return;
        }
        if (C0L89.LIZIZ(mementos)) {
            this.LIZIZ.audio(AFLambdaS375S0000000_18.get$arr$(25));
            return;
        }
        if (mementos.size() > 1) {
            if (memoriesSource == null || (musicId = memoriesSource.getMusicId()) == null) {
                return;
            }
            this.LIZIZ.audio(new ALambdaS69S1000000_18(musicId, 1));
            return;
        }
        this.LIZIZ.audio(AFLambdaS375S0000000_18.get$arr$(26));
    }
}
