package X;

import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G7X, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G7X implements C0G6C {
    public final PublishSubject<C0G7Y> LIZ;
    public InterfaceC414540G7d LIZIZ;

    public C0G7X() {
        PublishSubject<C0G7Y> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZ = publishSubjectCreate;
    }

    @Override // X.C0G6C
    public final Observable<C0G7Y> LIZJ() {
        Observable<C0G7Y> observableHide = this.LIZ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.C0G6C
    public final void LIZ(InterfaceC414540G7d repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.LIZIZ = repository;
    }

    @Override // X.C0G7Z
    public final void LIZIZ(C0G7Y request) {
        String id;
        Intrinsics.checkNotNullParameter(request, "request");
        InterfaceC414540G7d interfaceC414540G7d = this.LIZIZ;
        if (interfaceC414540G7d != null) {
            List<Effect> list = request.LIZ;
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Effect effect = (Effect) obj;
                String parentId = effect.getParentId();
                if (parentId != null && parentId.length() != 0) {
                    id = effect.getParentId();
                } else {
                    id = effect.getId();
                }
                if (hashSet.add(id)) {
                    arrayList.add(obj);
                }
            }
            final List effects = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            int i = request.LIZIZ;
            int i2 = request.LIZJ;
            Map<String, String> map = request.LIZLLL;
            boolean z = request.LJ;
            Intrinsics.checkNotNullParameter(effects, "effects");
            final C0G7Y c0g7y = new C0G7Y(effects, i, i2, map, z);
            boolean z2 = true;
            final int i3 = 0;
            for (Object obj2 : effects) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Effect effect2 = (Effect) obj2;
                String parentId2 = effect2.getParentId();
                if (parentId2 != null && parentId2.length() != 0) {
                    InterfaceC431740Gpd interfaceC431740GpdLJJIIJZLJL = interfaceC414540G7d.LJJIIJZLJL();
                    String parentId3 = effect2.getParentId();
                    Intrinsics.checkNotNull(parentId3);
                    interfaceC431740GpdLJJIIJZLJL.LIZ(CollectionsKt__CollectionsJVMKt.listOf(parentId3), request.LIZLLL, new IFetchEffectListByIdsListener() { // from class: X.0G7W
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                        public final void onFail(ExceptionResult exceptionResult) {
                            this.LIZ.LIZ.onNext(c0g7y);
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(EffectListResponse effectListResponse) {
                            InterfaceC414540G7d interfaceC414540G7d2;
                            C0G6E c0g6eLJIIIZ;
                            InterfaceC414540G7d interfaceC414540G7d3;
                            C0G6E c0g6eLJIIIZ2;
                            EffectListResponse effectListResponse2 = effectListResponse;
                            if (effectListResponse2 != null) {
                                List<Effect> collection = effectListResponse2.getCollection();
                                if (collection != null && (!collection.isEmpty()) && (interfaceC414540G7d3 = this.LIZ.LIZIZ) != null && (c0g6eLJIIIZ2 = interfaceC414540G7d3.LJIIIZ()) != null) {
                                    c0g6eLJIIIZ2.LJIIIIZZ(collection);
                                }
                                List<Effect> bindEffects = effectListResponse2.getBindEffects();
                                if (bindEffects != null && (!bindEffects.isEmpty()) && (interfaceC414540G7d2 = this.LIZ.LIZIZ) != null && (c0g6eLJIIIZ = interfaceC414540G7d2.LJIIIZ()) != null) {
                                    c0g6eLJIIIZ.LJIIZILJ(bindEffects);
                                }
                                List<Effect> data = effectListResponse2.getData();
                                if (data != null && (!data.isEmpty())) {
                                    List<Effect> list2 = effects;
                                    int i5 = i3;
                                    C0G7X c0g7x = this.LIZ;
                                    C0G7Y c0g7y2 = c0g7y;
                                    list2.set(i5, data.get(0));
                                    c0g7x.LIZ.onNext(c0g7y2);
                                }
                            }
                        }
                    });
                    z2 = false;
                }
                i3 = i4;
            }
            if (z2) {
                this.LIZ.onNext(c0g7y);
                return;
            }
            return;
        }
        this.LIZ.onNext(request);
    }
}
