package X;

import Y.ACallableS403S0100000_16;
import android.os.Handler;
import android.util.Pair;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.google.gson.Gson;
import com.ss.android.ugc.asve.recorder.effect.composer.ComposerInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.StickerWrapper;
import com.ss.android.ugc.aweme.sticker.download.ResourceDownloadManager;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.sticker.repository.internals.downloader.StickerDownloaderExtensionKt;
import com.ss.android.ugc.aweme.sticker.types.mimoji.PersonalEffectUpdateHelper;
import com.ss.android.ugc.aweme.sticker.types.mimoji.scanface.ScanFaceViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchResourceListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.ResourceListModel;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RTQ, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RTQ implements InterfaceC700170RRs, StickerViewStateListener, InterfaceC679160Qdj, C0RTP, InterfaceC681430QhO, C0ROB, InterfaceC431810Gpk, InterfaceC1826580xWX {
    public StickerWrapper A;
    public C681470QhS B;
    public StickerWrapper C;
    public final Lazy D;
    public final Lazy E;
    public final HashMap<String, Effect> F;
    public final AppCompatActivity a;
    public final ObjectContainer b;
    public final InterfaceC700130RRo c;
    public final String d;
    public final String e;
    public final List<StickerWrapper> f;
    public final FrameLayout g;
    public final InterfaceC700540RTd h;
    public final C0RBT i;
    public final InterfaceC681450QhQ j;
    public final C0GDR k;
    public final InterfaceC700510RTa l;

    /* renamed from: m, reason: collision with root package name */
    public final C0RTW f2078m;
    public final C0RTU n;
    public final C1827240xXb o;
    public final Function0<Gson> p;
    public final Function4<String, String, Function1<? super String, Unit>, Function2<? super String, ? super Exception, Unit>, Unit> q;
    public boolean r;
    public String[] s;

    /* renamed from: t, reason: collision with root package name */
    public final Map<String, List<StickerWrapper>> f2079t;
    public String u;
    public boolean v;
    public List<StickerWrapper> w;
    public Effect x;
    public int y;
    public String z;

    @Override // X.InterfaceC679160Qdj
    public final void LJ() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJI(StickerViewStateListener.AnimateState state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJIILLIIL() {
    }

    @Override // X.InterfaceC1826580xWX
    public final void LJJIIZ() {
        C681470QhS c681470QhS = this.B;
        if (c681470QhS != null) {
            c681470QhS.LIZ();
        }
    }

    @Override // X.InterfaceC700170RRs
    public final int getPriority() {
        return C700190RRu.LIZ();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        Disposable disposable = LJJJJJ().LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC681430QhO
    public final void LJIILIIL() {
        this.y = -1;
        this.z = "add";
        LJJJJL();
    }

    public final C679150Qdi LJJJJJ() {
        return (C679150Qdi) this.E.getValue();
    }

    @Override // X.InterfaceC1826580xWX
    public final boolean isShow() {
        C681470QhS c681470QhS = this.B;
        if (c681470QhS != null) {
            return c681470QhS.b;
        }
        return false;
    }

    @Override // X.InterfaceC1826580xWX
    public final void LJIL() {
        C681470QhS c681470QhS;
        if (Intrinsics.areEqual(this.x, this.c.getCurrentEffect()) && (c681470QhS = this.B) != null) {
            c681470QhS.LJIL();
        }
    }

    public final void LJJJJL() {
        this.r = true;
        if (this.s != null) {
            this.h.beginComposerTransition().LIZJ().commit();
            this.s = null;
        }
        ((Handler) this.D.getValue()).post(new Runnable() { // from class: X.0RTZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0RTQ c0rtq = this.a;
                Effect effect = c0rtq.x;
                if (effect != null) {
                    c0rtq.i.LIZJ(effect, false);
                }
            }
        });
        C681470QhS c681470QhS = this.B;
        if (c681470QhS != null) {
            c681470QhS.LIZ();
        }
        LJJJJJ().LIZIZ();
    }

    @Override // X.InterfaceC681430QhO
    public final void LJIJI(int i) {
        this.y = i;
        this.z = "modify";
        LJJJJL();
    }

    @Override // X.InterfaceC679160Qdj
    public final void LJIJJ(String faceId) {
        Intrinsics.checkNotNullParameter(faceId, "faceId");
        this.k.LJFF(faceId, new IFetchResourceListener() { // from class: X.0RTS
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchResourceListener
            public final void onFail(ExceptionResult exceptionResult) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f111ffb, this.LIZ.a);
                this.LIZ.LJJJJJ().LIZ(false, false);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(ResourceListModel resourceListModel) {
                String effectId;
                final ResourceListModel resourceListModel2 = resourceListModel;
                if (resourceListModel2 != null) {
                    final C0RTQ c0rtq = this.LIZ;
                    final Effect effect = c0rtq.x;
                    final String id = null;
                    if (effect != null) {
                        effectId = effect.getEffectId();
                    } else {
                        effectId = null;
                    }
                    if (Intrinsics.areEqual(effectId, c0rtq.u)) {
                        if (effect != null) {
                            id = effect.getId();
                        }
                        Intrinsics.checkNotNull(id);
                        final String strLJI = c0rtq.n.LJI(id);
                        File file = new File(strLJI);
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        final List<C0RQZ> task = C0RQX.LIZIZ(strLJI, resourceListModel2);
                        ResourceDownloadManager resourceDownloadManager = new ResourceDownloadManager(new C700730RTw(c0rtq.n, c0rtq.q), new C0RUH<C0RQZ, Void>() { // from class: X.0RTR
                            @Override // X.C0RUH
                            public final void onSuccess() {
                                String effectId2;
                                String str;
                                Effect effect2 = c0rtq.x;
                                if (effect2 != null) {
                                    effectId2 = effect2.getEffectId();
                                } else {
                                    effectId2 = null;
                                }
                                if (Intrinsics.areEqual(effectId2, c0rtq.u)) {
                                    C0RTU c0rtu = c0rtq.n;
                                    ResourceListModel resourceListModel3 = resourceListModel2;
                                    List<C0RQZ> list = task;
                                    Intrinsics.checkNotNull(list);
                                    Effect effectLIZJ = c0rtu.LIZJ(resourceListModel3, list);
                                    c0rtq.A = new StickerWrapper(null, 1, effectLIZJ);
                                    C0RTQ c0rtq2 = c0rtq;
                                    int i = c0rtq2.y;
                                    if (i != -1) {
                                        c0rtq2.n.LIZLLL(i, c0rtq2.A, c0rtq2.w, strLJI);
                                    } else {
                                        List<StickerWrapper> list2 = c0rtq2.w;
                                        StickerWrapper stickerWrapper = c0rtq2.A;
                                        Intrinsics.checkNotNull(stickerWrapper);
                                        list2.add(stickerWrapper);
                                    }
                                    C0RTQ c0rtq3 = c0rtq;
                                    c0rtq3.n.LJIIIIZZ(id, strLJI, c0rtq3.w, c0rtq3.A);
                                    C0RTQ c0rtq4 = c0rtq;
                                    c0rtq4.f2079t.put(id, c0rtq4.w);
                                    C0RTQ c0rtq5 = c0rtq;
                                    StickerWrapper stickerWrapper2 = c0rtq5.A;
                                    Intrinsics.checkNotNull(stickerWrapper2);
                                    c0rtq5.LJJJJLI(stickerWrapper2);
                                    C0RTQ c0rtq6 = c0rtq;
                                    ((LiveData) ((ScanFaceViewModel) C0R63.LIZ(c0rtq6.g, c0rtq6.a, null).get(ScanFaceViewModel.class)).a.getValue()).postValue(new Pair(16, null));
                                    C0RTQ c0rtq7 = c0rtq;
                                    Effect effect3 = effect;
                                    int size = c0rtq7.y;
                                    if (size == -1) {
                                        size = c0rtq7.w.size() - 1;
                                        str = "add";
                                    } else {
                                        str = "modify";
                                    }
                                    InterfaceC700510RTa interfaceC700510RTa = c0rtq7.l;
                                    String id2 = effect3.getId();
                                    if (size < 0) {
                                        size = 0;
                                    }
                                    interfaceC700510RTa.LIZJ(id2, effectLIZJ, str, Integer.valueOf(size));
                                }
                            }

                            @Override // X.C0RUH
                            public final void LIZ(C0RQZ c0rqz, Integer num, String str, Exception exc) {
                                String str2;
                                Effect effect2;
                                C0RQZ param = c0rqz;
                                Intrinsics.checkNotNullParameter(param, "param");
                                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f111ffb, c0rtq.a);
                                int i = 0;
                                c0rtq.LJJJJJ().LIZ(false, false);
                                c0rtq.l.LIZIZ(param, num, str);
                                C0RTQ c0rtq2 = c0rtq;
                                Effect effect3 = effect;
                                Intrinsics.checkNotNull(num);
                                int iIntValue = num.intValue();
                                Intrinsics.checkNotNull(str);
                                int size = c0rtq2.y;
                                if (size == -1) {
                                    size = c0rtq2.w.size() - 1;
                                    str2 = "add";
                                } else {
                                    str2 = "modify";
                                }
                                StickerWrapper stickerWrapper = c0rtq2.A;
                                if (stickerWrapper != null) {
                                    effect2 = stickerWrapper.a;
                                } else {
                                    effect2 = null;
                                }
                                InterfaceC700510RTa interfaceC700510RTa = c0rtq2.l;
                                String id2 = effect3.getId();
                                if (size >= 0) {
                                    i = size;
                                }
                                interfaceC700510RTa.LIZ(id2, effect2, str2, Integer.valueOf(i), Integer.valueOf(iIntValue), str);
                            }
                        }, new C0RUG<C0RQZ, Void>() { // from class: X.0RTY
                            @Override // X.C0RUG, X.C0RUC
                            public final void LIZ(C0RUD<C0RQZ, Void> task2) {
                                Intrinsics.checkNotNullParameter(task2, "task");
                                c0rtq.l.LIZLLL(task2.LIZ);
                                if (c0rtq.n.LJII(task2.LIZ)) {
                                    return;
                                }
                                c0rtq.n.LJ(task2.LIZ);
                            }
                        });
                        Intrinsics.checkNotNull(task);
                        Intrinsics.checkNotNullParameter(task, "task");
                        ((LinkedList) resourceDownloadManager.LIZLLL).addAll(task);
                        Task.callInBackground(new ACallableS403S0100000_16(resourceDownloadManager, 16));
                    }
                }
            }
        });
    }

    @Override // X.C0RTP
    public final void LJJIJIL(StickerWrapper stickerWrapper) {
        Intrinsics.checkNotNullParameter(stickerWrapper, "stickerWrapper");
        LJJJJLI(stickerWrapper);
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LIZIZ(View stickerView) {
        Intrinsics.checkNotNullParameter(stickerView, "stickerView");
        if (this.B != null) {
            return;
        }
        AppCompatActivity appCompatActivity = this.a;
        InterfaceC681450QhQ interfaceC681450QhQ = this.j;
        this.B = new C681470QhS(stickerView, appCompatActivity, this.o, this.c, interfaceC681450QhQ, this, this, this.d, this.p);
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJII(StickerViewStateListener.AnimateState state) {
        C681470QhS c681470QhS;
        C681470QhS c681470QhS2;
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.x != null && (c681470QhS = this.B) != null && !c681470QhS.b && !this.r && (!this.w.isEmpty()) && (c681470QhS2 = this.B) != null) {
            c681470QhS2.LJIL();
        }
    }

    @Override // X.InterfaceC431810Gpk
    public final boolean LJJIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (!effect.getTypes().contains("Adaptive") || !this.h.LIZIZ() || this.F.containsKey(effect.getId()) || StickerDownloaderExtensionKt.isEffectDownloaded(this.c, effect, false, false) || !this.n.LIZ(effect.getId())) {
            return false;
        }
        return true;
    }

    public final void LJJJJLI(StickerWrapper stickerWrapper) {
        List<String> composerPath;
        String extra;
        String str;
        Effect effect = stickerWrapper.a;
        if (effect == null) {
            return;
        }
        if (!Intrinsics.areEqual("modify", this.z) && !Intrinsics.areEqual("add", this.z) && (str = this.z) != null && !Intrinsics.areEqual(str, effect.getEffectId())) {
            return;
        }
        this.C = stickerWrapper;
        List<String> composerPath2 = effect.getComposerPath();
        if (composerPath2 != null) {
            for (String str2 : composerPath2) {
                C418520GMl c418520GMl = C418520GMl.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("memoji: current Effect composer Path");
                sb.append(str2);
                C1G59.LIZJ(c418520GMl, StringBuilderCache.release(sb));
                if (!FileUtils.LIZJ(str2)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("memoji: current path not exist: ");
                    sb2.append(str2);
                    C1G59.LJI(c418520GMl, StringBuilderCache.release(sb2));
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        String str3 = "";
        if (!Intrinsics.areEqual(this.x, FaceStickerBean.NONE) && (composerPath = effect.getComposerPath()) != null) {
            for (String str4 : composerPath) {
                Effect effect2 = this.x;
                if (effect2 == null || (extra = effect2.getExtra()) == null) {
                    extra = "";
                }
                String str5 = null;
                arrayList.add(new ComposerInfo(str4, extra, str5, str5, 12));
            }
        }
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ComposerInfo) it.next()).a);
            }
            this.s = (String[]) arrayList2.toArray(new String[0]);
            C1762470vr8 c1762470vr8LIZJ = this.h.beginComposerTransition().LIZJ();
            c1762470vr8LIZJ.LIZLLL(arrayList);
            c1762470vr8LIZJ.commit();
        }
        String extra2 = effect.getExtra();
        if (extra2 != null) {
            str3 = extra2;
        }
        this.h.LIZ(str3);
    }

    @Override // X.InterfaceC431810Gpk
    public final void LJIJ(final Effect effect, final InterfaceC700690RTs onUpdate) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(onUpdate, "onUpdate");
        onUpdate.LJJJZ();
        this.F.put(effect.getId(), effect);
        final List<StickerWrapper> list = (List) ((LinkedHashMap) this.f2079t).get(effect.getId());
        if (list != null && (!list.isEmpty())) {
            if (this.v) {
                return;
            }
            InterfaceC700620RTl interfaceC700620RTl = new InterfaceC700620RTl() { // from class: X.0RTT
                @Override // X.InterfaceC700620RTl
                public final void LIZIZ(ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    onUpdate.LLLLL();
                    this.LIZ.v = false;
                }

                @Override // X.InterfaceC700620RTl
                public final void LIZJ(ResourceListModel model, List stickerWrapper) {
                    Intrinsics.checkNotNullParameter(stickerWrapper, "stickerWrapper");
                    Intrinsics.checkNotNullParameter(model, "model");
                    onUpdate.LLLLL();
                    this.LIZ.v = false;
                }

                @Override // X.InterfaceC700620RTl
                public final void LIZ(String id, Effect oldEffect, ResourceListModel model) {
                    Intrinsics.checkNotNullParameter(id, "id");
                    Intrinsics.checkNotNullParameter(oldEffect, "oldEffect");
                    Intrinsics.checkNotNullParameter(model, "model");
                    C0RTQ c0rtq = this.LIZ;
                    c0rtq.y = 0;
                    c0rtq.f2078m.LIZIZ(effect.getId(), oldEffect, list, this.LIZ.y, model, this);
                }

                @Override // X.InterfaceC700620RTl
                public final void LIZLLL(String id, List<StickerWrapper> list2, StickerWrapper stickerWrapper, Exception exc) {
                    Intrinsics.checkNotNullParameter(id, "id");
                    onUpdate.LLLLL();
                    this.LIZ.v = false;
                }
            };
            this.v = true;
            this.f2078m.reset();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                this.f2078m.LIZ(this.k, effect.getId(), list.get(i), i, list, interfaceC700620RTl);
            }
            return;
        }
        onUpdate.LLLLL();
    }

    @Override // X.InterfaceC679160Qdj
    public final void LJIILL(boolean z, boolean z2) {
        String effectId;
        Effect effect;
        String extra;
        Effect effect2;
        this.r = false;
        if (!z2) {
            Effect effect3 = this.x;
            String id = null;
            if (effect3 != null) {
                effectId = effect3.getEffectId();
            } else {
                effectId = null;
            }
            if (Intrinsics.areEqual(effectId, this.u)) {
                ((Handler) this.D.getValue()).post(new Runnable() { // from class: X.0RTc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.i.LIZIZ();
                    }
                });
                if (z && (effect = this.x) != null) {
                    InterfaceC681450QhQ interfaceC681450QhQ = this.j;
                    int size = this.y;
                    if (size == -1) {
                        size = this.w.size() - 1;
                    }
                    StickerWrapper stickerWrapper = this.A;
                    if (stickerWrapper == null || (effect2 = stickerWrapper.a) == null || (extra = effect2.getExtra()) == null) {
                        extra = "";
                    }
                    interfaceC681450QhQ.LJ(effect, extra, size);
                }
                Map<String, List<StickerWrapper>> map = this.f2079t;
                Effect effect4 = this.x;
                if (effect4 != null) {
                    id = effect4.getId();
                }
                List<StickerWrapper> arrayList = (List) ((LinkedHashMap) map).get(id);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                this.w = arrayList;
                if (arrayList.isEmpty()) {
                    return;
                }
                List<StickerWrapper> list = this.w;
                int size2 = this.y;
                if (size2 == -1) {
                    size2 = list.size() - 1;
                }
                LJJJJJL(size2, list);
                return;
            }
        }
        C681470QhS c681470QhS = this.B;
        if (c681470QhS != null) {
            c681470QhS.LIZ();
        }
    }

    @Override // X.InterfaceC700170RRs
    public final StickerHandleResponse LJJIJLIJ(C0RFV chain, C0R8K session) {
        C700330RSi c700330RSiLIZJ;
        Effect effect;
        String effectId;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(chain, "chain");
        int i = 0;
        if ((session instanceof C700330RSi) && (effect = (c700330RSiLIZJ = (C700330RSi) session).LIZ) != null && effect.getTypes().contains("Adaptive")) {
            Effect effect2 = c700330RSiLIZJ.LIZ;
            this.x = effect2;
            if (effect2 == null || (effectId = effect2.getEffectId()) == null) {
                effectId = "";
            }
            this.u = effectId;
            this.y = -1;
            List<StickerWrapper> arrayList = (List) ((LinkedHashMap) this.f2079t).get(c700330RSiLIZJ.LIZ.getId());
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            this.w = arrayList;
            if (true ^ arrayList.isEmpty()) {
                int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends StickerWrapper>) this.w, this.C);
                if (iIndexOf != -1) {
                    i = iIndexOf;
                }
                this.i.LIZIZ();
                LJJJJJL(i, this.w);
                LJJJJLI(this.w.get(i));
                c700330RSiLIZJ = C700330RSi.LIZJ(c700330RSiLIZJ);
            } else {
                LJJJJJ().LIZIZ();
            }
            return chain.LIZ(c700330RSiLIZJ);
        }
        if (this.x != null) {
            this.x = null;
            this.C = null;
            LJJJJJ().LIZ(false, true);
            C681470QhS c681470QhS = this.B;
            if (c681470QhS != null) {
                c681470QhS.LIZ();
            }
            if (this.s != null) {
                this.h.beginComposerTransition().LIZJ().commit();
                this.s = null;
            }
        }
        return chain.LIZ(session);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJJJL(int i, List list) {
        C681470QhS c681470QhS = this.B;
        if (c681470QhS != null) {
            if (list != null) {
                C681460QhR c681460QhR = c681470QhS.a;
                c681460QhR.getClass();
                C0RTL c0rtl = c681460QhR.LJI;
                c0rtl.getClass();
                c0rtl.j = list;
                c0rtl.notifyDataSetChanged();
                if (list.isEmpty()) {
                    TextView textView = c681460QhR.LIZLLL;
                    if (textView != null) {
                        textView.setVisibility(4);
                    }
                    View view = c681460QhR.LJ;
                    if (view != null) {
                        view.setVisibility(4);
                    }
                } else {
                    TextView textView2 = c681460QhR.LIZLLL;
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                    }
                    View view2 = c681460QhR.LJ;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Effect effect = ((StickerWrapper) it.next()).a;
                    if (effect != null && !c681460QhR.LJII.contains(effect.getEffectId())) {
                        c681460QhR.LJII.add(effect.getEffectId());
                        Effect effect2 = (Effect) c681460QhR.LIZIZ.stickerChanges().LJIJJ().getValue();
                        if (effect2 != null) {
                            c681460QhR.LIZ.LIZLLL(effect2);
                        }
                    }
                }
            }
            c681470QhS.b = true;
            C681460QhR c681460QhR2 = c681470QhS.a;
            View view3 = c681460QhR2.LJFF;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            c681460QhR2.LJI.LLLLIL(i);
        }
    }

    @Override // X.C0RTP
    public final void LJJI(StickerWrapper stickerWrapper, ResourceListModel resourceListModel, int i, final C0RTN listener) {
        Intrinsics.checkNotNullParameter(stickerWrapper, "stickerWrapper");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.y = i;
        this.z = stickerWrapper.a.getEffectId();
        Effect effect = this.x;
        if (effect == null) {
            return;
        }
        C0RTW c0rtw = this.f2078m;
        String id = effect.getId();
        if (id == null) {
            id = "";
        }
        c0rtw.LIZIZ(id, stickerWrapper.a, this.w, i, resourceListModel, new C0RTX() { // from class: X.0RTV
            @Override // X.C0RTX, X.InterfaceC700620RTl
            public final void LIZLLL(String id2, List<StickerWrapper> list, StickerWrapper stickerWrapper2, Exception exc) {
                boolean z;
                String effectId;
                Effect effect2;
                Intrinsics.checkNotNullParameter(id2, "id");
                C0RTQ c0rtq = this.LIZ;
                boolean z2 = false;
                if (!Intrinsics.areEqual("modify", c0rtq.z) && !Intrinsics.areEqual("add", c0rtq.z)) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    String str = this.LIZ.z;
                    if (stickerWrapper2 != null && (effect2 = stickerWrapper2.a) != null) {
                        effectId = effect2.getEffectId();
                    } else {
                        effectId = null;
                    }
                    if (Intrinsics.areEqual(str, effectId)) {
                        z2 = true;
                    }
                }
                if (stickerWrapper2 != null) {
                    listener.LIZ(id2, stickerWrapper2, z2);
                } else {
                    listener.LIZIZ();
                }
                this.LIZ.z = null;
            }
        });
    }

    @Override // X.C0ROB
    public final void onMessageReceived(int i, int i2, int i3, String str) {
        if (i == 8192) {
            ((LiveData) ((ScanFaceViewModel) C0R63.LIZ(this.g, this.a, null).get(ScanFaceViewModel.class)).a.getValue()).postValue(new Pair(Integer.valueOf(i2), str));
        }
    }

    public C0RTQ(AppCompatActivity activity, ObjectContainer diContainer, InterfaceC700130RRo stickerDataManager, String panel, String str, List list, FrameLayout containerView, C0RSE effectController, C0RBT stickerLoader, C0RSD mobHelper, C0GU1 mEffectPlatform, C1827240xXb configure, Function0 gsonSupplier, Function1 postUiTaskRunner, Function4 downloadRunner) {
        C700610RTk personalEffectMonitor = C700610RTk.LIZ;
        PersonalEffectUpdateHelper personalEffectUpdateHelper = PersonalEffectUpdateHelper.LIZ;
        C700600RTj resourceFileManager = C700600RTj.LIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(effectController, "effectController");
        Intrinsics.checkNotNullParameter(stickerLoader, "stickerLoader");
        Intrinsics.checkNotNullParameter(mobHelper, "mobHelper");
        Intrinsics.checkNotNullParameter(mEffectPlatform, "mEffectPlatform");
        Intrinsics.checkNotNullParameter(personalEffectMonitor, "personalEffectMonitor");
        Intrinsics.checkNotNullParameter(personalEffectUpdateHelper, "personalEffectUpdateHelper");
        Intrinsics.checkNotNullParameter(resourceFileManager, "resourceFileManager");
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(gsonSupplier, "gsonSupplier");
        Intrinsics.checkNotNullParameter(postUiTaskRunner, "postUiTaskRunner");
        Intrinsics.checkNotNullParameter(downloadRunner, "downloadRunner");
        this.a = activity;
        this.b = diContainer;
        this.c = stickerDataManager;
        this.d = panel;
        this.e = str;
        this.f = list;
        this.g = containerView;
        this.h = effectController;
        this.i = stickerLoader;
        this.j = mobHelper;
        this.k = mEffectPlatform;
        this.l = personalEffectMonitor;
        this.f2078m = personalEffectUpdateHelper;
        this.n = resourceFileManager;
        this.o = configure;
        this.p = gsonSupplier;
        this.q = downloadRunner;
        this.f2079t = new LinkedHashMap();
        this.w = new ArrayList();
        this.y = -1;
        this.z = "add";
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 890));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 891));
        postUiTaskRunner.invoke(new Runnable() { // from class: X.0RTb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0RTQ c0rtq = this.a;
                c0rtq.getClass();
                Task.callInBackground(new ACallableS403S0100000_16(c0rtq, 18));
            }
        });
        this.F = new HashMap<>();
    }
}
