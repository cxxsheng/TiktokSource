package X;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.interfaces.ActivityEvent;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0R3K, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R3K extends LogicComponent<C0R3M> implements C0R3M, C0R3P, C0S0R, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C0R3K b;
    public boolean c;
    public final C680150QfK d;
    public final Map<ActivityEvent, List<C0R3Q>> e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0R3K.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C0R3O c0r3o;
        super.onCreate();
        ComponentCallbacks2 componentCallbacks2LJ = C2274291DtI.LJ(this);
        if ((componentCallbacks2LJ instanceof C0R3O) && (c0r3o = (C0R3O) componentCallbacks2LJ) != null) {
            c0r3o.LLLLZ(this);
        }
    }

    public C0R3K(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.d = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.e = new ConcurrentHashMap();
    }

    @Override // X.C0S0R
    public final VEVideoPublishEditActivity e(Boolean bool) {
        boolean zBooleanValue;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.c = zBooleanValue;
        Activity activityLJ = C2274291DtI.LJ(this);
        if (activityLJ instanceof VEVideoPublishEditActivity) {
            return (VEVideoPublishEditActivity) activityLJ;
        }
        return null;
    }

    @Override // X.C0R3M
    public final void u50(ActivityEvent event, C0R3Q listener) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(listener, "listener");
        List list = (List) ((ConcurrentHashMap) this.e).get(event);
        if (list != null) {
            list.remove(listener);
        }
    }

    @Override // X.C0R3M
    public final void qc0(ActivityEvent event, C0R3Q listener) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((ConcurrentHashMap) this.e).get(event) == null) {
            ((ConcurrentHashMap) this.e).put(event, CollectionsKt__CollectionsKt.mutableListOf(listener));
        } else {
            List list = (List) ((ConcurrentHashMap) this.e).get(event);
            if (list == null) {
                return;
            }
            list.add(listener);
        }
    }

    @Override // X.C0R3N
    public final boolean LLLL(MotionEvent ev, C0R3N c0r3n) {
        C0R3L c0r3l;
        Intrinsics.checkNotNullParameter(ev, "ev");
        List<C0R3Q> list = (List) ((ConcurrentHashMap) this.e).get(ActivityEvent.DISPATCH_TOUCH_EVENT);
        if (list != null) {
            for (C0R3Q c0r3q : list) {
                if ((c0r3q instanceof C0R3L) && (c0r3l = (C0R3L) c0r3q) != null) {
                    c0r3l.onDispatchTouchEvent(ev);
                }
            }
        }
        if (ev.getAction() == 0 && ((BaseShortVideoContext) this.d.getValue(this, f[0])).getSocialData().getExtraSocialExpressType() == 5) {
            Activity activityLJ = C2274291DtI.LJ(this);
            Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            ((C0R3J) C697650RIa.LIZ((FragmentActivity) activityLJ).LIZ(C0R3J.class)).GA0();
        }
        boolean z = this.c;
        if (!z) {
            if (c0r3n == null) {
                return false;
            }
            return c0r3n.LLLL(ev, null);
        }
        return z;
    }
}
