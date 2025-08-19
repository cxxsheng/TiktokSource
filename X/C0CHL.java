package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CHL, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CHL implements C0CHU {
    public final LifecycleOwner LIZ;
    public final ILinkUserInfoCenter<ILinkPlayerInfoBridge> LIZIZ;
    public final InterfaceC315330CHo LIZJ;
    public final DataCenter LIZLLL;
    public final CopyOnWriteArrayList<C0CHM> LJ;
    public C315630CIs LJFF;
    public final BehaviorSubject<List<C0CI6>> LJI;

    @Override // X.C0CHU
    public LifecycleOwner getLifeCycleOwner() {
        return this.LIZ;
    }

    public final void LJIJJLI() {
        Iterator<C0CHM> it = this.LJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().detach();
        }
    }

    @Override // X.C0CHU
    public final List<C0CI6> LJJLJLI() {
        List<C0CI6> value = this.LJI.getValue();
        if (value != null) {
            return value;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public final void LJIJJ() {
        ArrayList arrayList = new ArrayList();
        C315630CIs c315630CIs = new C315630CIs(this.LIZJ);
        this.LJFF = c315630CIs;
        c315630CIs.LIZJ(this);
        arrayList.add(c315630CIs);
        C315320CHn c315320CHn = new C315320CHn(this.LIZJ);
        c315320CHn.LIZJ(this);
        arrayList.add(c315320CHn);
        C309870ByY c309870ByY = new C309870ByY(this.LIZLLL);
        c309870ByY.LIZJ(this);
        arrayList.add(c309870ByY);
        C0CJ9 c0cj9 = new C0CJ9(this.LIZIZ);
        c0cj9.LIZJ(this);
        arrayList.add(c0cj9);
        this.LJ.addAllAbsent(arrayList);
        CopyOnWriteArrayList<C0CHM> copyOnWriteArrayList = this.LJ;
        C310020Byn c310020Byn = new C310020Byn(arrayList, this.LIZIZ);
        c310020Byn.LIZJ(this);
        copyOnWriteArrayList.add(c310020Byn);
        Iterator<C0CHM> it = this.LJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
    }

    @Override // X.C0CHU
    public final void LJIIZILJ(C315210CHc updateResult) {
        Intrinsics.checkNotNullParameter(updateResult, "updateResult");
        C307660Buz.LIZ(null, "notifyUpdateResult", false);
        if (updateResult.LIZ) {
            this.LJI.onNext(updateResult.LIZIZ);
        }
    }

    public C0CHL(LifecycleOwner lifeCycleOwner, ILinkUserInfoCenter linkUserCenter, InterfaceC315330CHo rtcManagerForDataMerge, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(linkUserCenter, "linkUserCenter");
        Intrinsics.checkNotNullParameter(rtcManagerForDataMerge, "rtcManagerForDataMerge");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = lifeCycleOwner;
        this.LIZIZ = linkUserCenter;
        this.LIZJ = rtcManagerForDataMerge;
        this.LIZLLL = dataCenter;
        this.LJ = new CopyOnWriteArrayList<>();
        BehaviorSubject<List<C0CI6>> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.LJI = behaviorSubjectCreateDefault;
    }
}
