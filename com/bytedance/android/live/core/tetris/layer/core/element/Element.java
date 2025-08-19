package com.bytedance.android.live.core.tetris.layer.core.element;

import X.AnonymousClass0569;
import X.C067P;
import X.C067Q;
import X.C067R;
import X.C06EX;
import X.C06LG;
import X.C1631206Kd;
import X.C1636906Mi;
import X.C1909707Tg;
import X.InterfaceC1429805bx;
import X.InterfaceC1631406Kf;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.template.IExtraInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class Element<Content> implements InterfaceC1429805bx, IExtraInfo, ByteXGenericLifecycleObserver {
    public final LayerContext a;
    public boolean b;
    public View c;
    public C06LG d;
    public ElementType e;
    public ElementType f;
    public Content g;
    public Map<String, String> h;
    public C1631206Kd i;
    public C067P j;
    public final C1636906Mi k;

    public abstract View LIZLLL(Context context, ViewGroup viewGroup);

    public abstract Content LJIIIIZZ();

    public abstract InterfaceC1631406Kf LJIIIZ();

    public void LJIIJ() {
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_START) {
            onStart();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
            return;
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public abstract void onViewCreated(View view);

    public Lifecycle LJI() {
        return this.k;
    }

    @Override // com.bytedance.android.live.core.tetris.template.IExtraInfo
    public final Map<String, String> getExtraInfo() {
        return this.h;
    }

    public final ElementType getFromElementType() {
        return this.f;
    }

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return this.k;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.k.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        this.k.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        this.k.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
        this.k.handleLifecycleEvent(Lifecycle.Event.ON_START);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        this.k.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
    }

    public final C06EX LJII() {
        View view = this.c;
        if (view == null) {
            return null;
        }
        Intrinsics.checkNotNull(view);
        return new C06EX(view);
    }

    public final void LJ() {
        LJIIJ();
        int i = C1909707Tg.LIZ[getLifecycle().getCurrentState().ordinal()];
        if (i != 3) {
            if (i != 4) {
                if (i == 5) {
                    onPause();
                    onStop();
                    onDestroy();
                }
            } else {
                onStop();
                onDestroy();
            }
        } else {
            onDestroy();
        }
        C1631206Kd c1631206Kd = this.i;
        if (c1631206Kd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventDispatcher");
            c1631206Kd = null;
        }
        c1631206Kd.getClass();
        InterfaceC1631406Kf interfaceC1631406KfLJIIIZ = LJIIIZ();
        if (interfaceC1631406KfLJIIIZ != null) {
            Iterator<T> it = interfaceC1631406KfLJIIIZ.Cc().iterator();
            while (it.hasNext()) {
                HashSet<InterfaceC1631406Kf> hashSet = c1631206Kd.a.get(it.next());
                if (hashSet != null) {
                    hashSet.remove(interfaceC1631406KfLJIIIZ);
                }
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        this.k.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        onViewCreated(this.c);
        C1631206Kd c1631206Kd = this.i;
        if (c1631206Kd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventDispatcher");
            c1631206Kd = null;
        }
        c1631206Kd.getClass();
        c1631206Kd.LIZ(LJIIIZ());
        this.g = LJIIIIZZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onContentReady ");
        sb.append(this);
        sb.append(" -> ");
        sb.append(this.g);
        ALogger.i("【widget】", StringBuilderCache.release(sb));
        Content content = this.g;
        if (content != null && (content instanceof AnonymousClass0569)) {
            Iterator<T> it = ((AnonymousClass0569) content).H2().iterator();
            while (it.hasNext()) {
                C067R c067r = (C067R) it.next();
                C067P c067p = this.j;
                if (c067p == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("processorChains");
                    c067p = null;
                }
                C067Q c067qLIZ = c067p.LIZ(c067r.LIZIZ());
                if (c067qLIZ != null) {
                    Intrinsics.checkNotNull(c067r, "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.event.chain.Processor<kotlin.Any>");
                    if (!((ArrayList) c067qLIZ.LIZ).contains(c067r)) {
                        ((ArrayList) c067qLIZ.LIZ).add(c067r);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.template.IExtraInfo
    public final void setExtraInfo(Map<String, String> map) {
        Map<String, String> map2 = this.h;
        if (map2 == null) {
            this.h = map;
        } else {
            if (map == null) {
                return;
            }
            map2.putAll(map);
        }
    }

    public Element(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        this.a = layerContext;
        this.b = true;
        ElementType elementType = ElementType.LIZJ;
        ElementType elementType2 = ElementType.LIZJ;
        this.e = elementType2;
        this.f = elementType2;
        this.k = new C1636906Mi(this);
    }

    public final <T> T LJFF(Class<T> clz) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        Content content = this.g;
        if (content == null || !clz.isAssignableFrom(content.getClass())) {
            return null;
        }
        return content;
    }
}
