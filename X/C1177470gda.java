package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientOptimizeSettings;
import com.ss.android.ugc.aweme.helper.ambient.lifecycle.AmbientAppearStatus;
import com.ss.android.ugc.aweme.helper.ambient.lifecycle.AmbientLifeCycleParams;
import com.ss.android.ugc.aweme.helper.ambient.lifecycle.AmbientShowParams;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gda, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1177470gda implements InterfaceC1177820ge9 {
    public boolean b;
    public final Set<InterfaceC1177820ge9> a = new HashSet();
    public AmbientAppearStatus c = AmbientAppearStatus.IDLE;

    @Override // X.InterfaceC1177820ge9
    public final void L51(AmbientLifeCycleParams lifeCycleParams) {
        Intrinsics.checkNotNullParameter(lifeCycleParams, "lifeCycleParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AmbientLifeCycleDispatcher] onBind size=");
        sb.append(((HashSet) this.a).size());
        C1177920geJ.LIZIZ(StringBuilderCache.release(sb));
        Iterator it = ((HashSet) this.a).iterator();
        while (it.hasNext()) {
            ((InterfaceC1177820ge9) it.next()).L51(lifeCycleParams);
        }
    }

    @Override // X.InterfaceC1177820ge9
    public final void sS0(AmbientLifeCycleParams lifeCycleParams) {
        Intrinsics.checkNotNullParameter(lifeCycleParams, "lifeCycleParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AmbientLifeCycleDispatcher] onReset size=");
        sb.append(((HashSet) this.a).size());
        C1177920geJ.LIZIZ(StringBuilderCache.release(sb));
        Iterator it = ((HashSet) this.a).iterator();
        while (it.hasNext()) {
            ((InterfaceC1177820ge9) it.next()).sS0(lifeCycleParams);
        }
    }

    @Override // X.InterfaceC1177820ge9
    public final void bX0(AmbientShowParams showParams) {
        Intrinsics.checkNotNullParameter(showParams, "showParams");
        if (SearchAmbientOptimizeSettings.LJ) {
            AmbientAppearStatus ambientAppearStatus = this.c;
            AmbientAppearStatus ambientAppearStatus2 = AmbientAppearStatus.DISAPPEAR;
            if (ambientAppearStatus == ambientAppearStatus2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[AmbientLifeCycleDispatcher] ambientDisappaeared return size=");
                sb.append(((HashSet) this.a).size());
                C1177920geJ.LIZIZ(StringBuilderCache.release(sb));
                return;
            }
            this.c = ambientAppearStatus2;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[AmbientLifeCycleDispatcher] onAmbientDisappear size=");
            sb2.append(((HashSet) this.a).size());
            C1177920geJ.LIZIZ(StringBuilderCache.release(sb2));
            Iterator it = ((HashSet) this.a).iterator();
            while (it.hasNext()) {
                ((InterfaceC1177820ge9) it.next()).bX0(showParams);
            }
            return;
        }
        if (!this.b) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[AmbientLifeCycleDispatcher] ambientDisappaeared return size=");
            sb3.append(((HashSet) this.a).size());
            C1177920geJ.LIZIZ(StringBuilderCache.release(sb3));
            return;
        }
        this.b = false;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[AmbientLifeCycleDispatcher] onAmbientDisappear size=");
        sb4.append(((HashSet) this.a).size());
        C1177920geJ.LIZIZ(StringBuilderCache.release(sb4));
        Iterator it2 = ((HashSet) this.a).iterator();
        while (it2.hasNext()) {
            ((InterfaceC1177820ge9) it2.next()).bX0(showParams);
        }
    }

    @Override // X.InterfaceC1177820ge9
    public final void nN0(AmbientShowParams showParams) {
        Intrinsics.checkNotNullParameter(showParams, "showParams");
        if (SearchAmbientOptimizeSettings.LJ) {
            AmbientAppearStatus ambientAppearStatus = this.c;
            AmbientAppearStatus ambientAppearStatus2 = AmbientAppearStatus.APPEAR;
            if (ambientAppearStatus == ambientAppearStatus2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[AmbientLifeCycleDispatcher] ambientAppaeared return size=");
                sb.append(((HashSet) this.a).size());
                C1177920geJ.LIZIZ(StringBuilderCache.release(sb));
                return;
            }
            this.c = ambientAppearStatus2;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[AmbientLifeCycleDispatcher] onAmbientAppear size=");
            sb2.append(((HashSet) this.a).size());
            C1177920geJ.LIZIZ(StringBuilderCache.release(sb2));
            Iterator it = ((HashSet) this.a).iterator();
            while (it.hasNext()) {
                ((InterfaceC1177820ge9) it.next()).nN0(showParams);
            }
            return;
        }
        if (this.b) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[AmbientLifeCycleDispatcher] ambientAppaeared return size=");
            sb3.append(((HashSet) this.a).size());
            C1177920geJ.LIZIZ(StringBuilderCache.release(sb3));
            return;
        }
        this.b = true;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[AmbientLifeCycleDispatcher] onAmbientAppear size=");
        sb4.append(((HashSet) this.a).size());
        C1177920geJ.LIZIZ(StringBuilderCache.release(sb4));
        Iterator it2 = ((HashSet) this.a).iterator();
        while (it2.hasNext()) {
            ((InterfaceC1177820ge9) it2.next()).nN0(showParams);
        }
    }
}
