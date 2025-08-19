package X;

import Y.AConsumerS116S0100000_29;
import android.text.TextUtils;
import androidx.collection.RenamedLruCache;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.interaction.api.barrage.widget.model.FamiliarBarrageResponse;
import com.ss.android.ugc.aweme.interaction.barrage.api.FamiliarBarrageApi;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS3S2210000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m0z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1384180m0z extends AbstractC1383960m0d {
    public static final /* synthetic */ int h = 0;
    public boolean c;
    public final Map<String, VideoItemParams> d = new LinkedHashMap();
    public final ConcurrentHashMap<String, RenamedLruCache<String, List<C1384110m0s>>> e = new ConcurrentHashMap<>();
    public final List<String> f = new ArrayList();
    public final Map<String, Map<String, Disposable>> g = new LinkedHashMap();

    public final void Zk1(String eventType, String awemeId, String str) {
        RenamedLruCache<String, List<C1384110m0s>> renamedLruCache;
        List<C1384110m0s> list;
        List<C1384110m0s> mutableList;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        if (!TextUtils.isEmpty(eventType) && !TextUtils.isEmpty(awemeId) && !TextUtils.isEmpty(str) && (renamedLruCache = this.e.get(eventType)) != null && (list = renamedLruCache.get(awemeId)) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) != null) {
            Iterator it = mutableList.iterator();
            while (true) {
                String cid = null;
                if (it.hasNext()) {
                    Object next = it.next();
                    C1384110m0s c1384110m0s = (C1384110m0s) next;
                    if (c1384110m0s.LIZIZ() == 1) {
                        Comment commentLJ = c1384110m0s.LJ();
                        if (commentLJ != null) {
                            cid = commentLJ.getCid();
                        }
                        if (TextUtils.equals(cid, str)) {
                            if (next != null) {
                                mutableList.remove(next);
                                RenamedLruCache<String, List<C1384110m0s>> renamedLruCache2 = this.e.get(eventType);
                                if (renamedLruCache2 != null) {
                                    renamedLruCache2.put(awemeId, mutableList);
                                }
                                this.b.setValue(new Triple<>(1, awemeId, next));
                                return;
                            }
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final void bl1(FamiliarBarrageResponse familiarBarrageResponse, Aweme aweme, String str) {
        List<C1384110m0s> arrayList;
        int i;
        List<C1384130m0u> listLJJLIIIJLJLI;
        List<C1384110m0s> list;
        if (aweme == null) {
            return;
        }
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        RenamedLruCache<String, List<C1384110m0s>> renamedLruCache = this.e.get(str);
        if (renamedLruCache == null || (list = renamedLruCache.get(aid)) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
            arrayList = new ArrayList<>();
        }
        C1384110m0s c1384110m0s = new C1384110m0s();
        if (!this.c && !C21629519e6.LJIJI(aweme)) {
            i = 0;
        } else {
            i = 9;
        }
        c1384110m0s.LIZJ(i);
        c1384110m0s.LJII = aweme;
        c1384110m0s.LIZIZ = (QModel) ((LinkedHashMap) this.d).get(aid);
        arrayList.add(0, c1384110m0s);
        if (!C21629519e6.LJJJJJL(aweme) && familiarBarrageResponse != null && (listLJJLIIIJLJLI = familiarBarrageResponse.LJJLIIIJLJLI()) != null) {
            for (C1384130m0u c1384130m0u : listLJJLIIIJLJLI) {
                if (Integer.valueOf(c1384130m0u.LJ()) != null) {
                    C1384110m0s c1384110m0s2 = new C1384110m0s(c1384130m0u);
                    c1384110m0s2.LIZIZ = (QModel) ((LinkedHashMap) this.d).get(aid);
                    arrayList.add(c1384110m0s2);
                }
            }
        }
        RenamedLruCache<String, List<C1384110m0s>> renamedLruCache2 = this.e.get(str);
        if (renamedLruCache2 == null) {
            renamedLruCache2 = new RenamedLruCache<>(100);
        }
        renamedLruCache2.put(aid, arrayList);
        this.e.put(str, renamedLruCache2);
        this.a.setValue(TuplesKt.to(aid, arrayList));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Yk1(java.lang.String r6, com.ss.android.ugc.aweme.feed.model.Aweme r7, X.C1384110m0s r8, int r9, boolean r10) {
        /*
            r5 = this;
            java.lang.String r0 = "eventType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto Lc5
            boolean r0 = X.C21629519e6.LJJJJJL(r7)
            if (r0 != 0) goto Lc5
            r3 = 0
            if (r7 == 0) goto L87
            java.lang.String r0 = r7.getAid()
        L18:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lc5
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r8.LJ()
            boolean r0 = X.C1044620dBJ.LJJJJ(r0)
            if (r0 != 0) goto Lc5
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r8.LJ()
            boolean r0 = X.C1044620dBJ.LJJJJIZL(r0)
            if (r0 != 0) goto Lc5
            if (r10 == 0) goto Lc5
            java.util.concurrent.ConcurrentHashMap<java.lang.String, androidx.collection.RenamedLruCache<java.lang.String, java.util.List<X.0m0s>>> r0 = r5.e
            java.lang.Object r1 = r0.get(r6)
            androidx.collection.RenamedLruCache r1 = (androidx.collection.RenamedLruCache) r1
            java.lang.String r4 = ""
            if (r1 == 0) goto L57
            if (r7 == 0) goto L48
            java.lang.String r0 = r7.getAid()
            if (r0 != 0) goto L49
        L48:
            r0 = r4
        L49:
            java.lang.Object r0 = r1.get(r0)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L57
            java.util.List r2 = kotlin.collections.CollectionsKt.toMutableList(r0)
            if (r2 != 0) goto L5c
        L57:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L5c:
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r8.LJ()
            if (r0 == 0) goto L89
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r2, r9)
            X.0m0s r0 = (X.C1384110m0s) r0
            if (r0 == 0) goto L85
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r0.LJ()
            if (r0 == 0) goto L85
            java.lang.String r1 = r0.getCid()
        L74:
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r8.LJ()
            if (r0 == 0) goto L7e
            java.lang.String r3 = r0.getCid()
        L7e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r0 == 0) goto L89
            return
        L85:
            r1 = r3
            goto L74
        L87:
            r0 = r3
            goto L18
        L89:
            int r0 = r2.size()
            if (r9 < r0) goto Lc1
            r2.add(r8)
        L92:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, androidx.collection.RenamedLruCache<java.lang.String, java.util.List<X.0m0s>>> r0 = r5.e
            java.lang.Object r1 = r0.get(r6)
            androidx.collection.RenamedLruCache r1 = (androidx.collection.RenamedLruCache) r1
            if (r1 == 0) goto La8
            if (r7 == 0) goto La4
            java.lang.String r0 = r7.getAid()
            if (r0 != 0) goto La5
        La4:
            r0 = r4
        La5:
            r1.put(r0, r2)
        La8:
            androidx.lifecycle.MutableLiveData<kotlin.Triple<java.lang.Integer, java.lang.String, X.0m0s>> r3 = r5.b
            kotlin.Triple r2 = new kotlin.Triple
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            if (r7 == 0) goto Lba
            java.lang.String r0 = r7.getAid()
            if (r0 == 0) goto Lba
            r4 = r0
        Lba:
            r2.<init>(r1, r4, r8)
            r3.setValue(r2)
            return
        Lc1:
            r2.add(r9, r8)
            goto L92
        Lc5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1384180m0z.Yk1(java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, X.0m0s, int, boolean):void");
    }

    public final void al1(String eventType, Aweme aweme, Long l, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        String aid;
        List<C1384110m0s> list;
        String aid2;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (aweme == null || (aid = aweme.getAid()) == null || ((ArrayList) this.f).contains(aid)) {
            return;
        }
        RenamedLruCache<String, List<C1384110m0s>> renamedLruCache = this.e.get(eventType);
        if (renamedLruCache != null && (list = renamedLruCache.get(aid)) != null) {
            MutableLiveData<Pair<String, List<C1384110m0s>>> mutableLiveData = this.a;
            for (C1384110m0s c1384110m0s : list) {
                Aweme aweme2 = c1384110m0s.LJII;
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                } else {
                    aid2 = null;
                }
                if (TextUtils.equals(aid2, aid)) {
                    c1384110m0s.LJII = aweme;
                }
            }
            mutableLiveData.setValue(TuplesKt.to(aid, list));
            return;
        }
        ((ArrayList) this.f).add(aid);
        C1384190m10 c1384190m10 = new C1384190m10(aid, Integer.valueOf(C19343610fH.LIZIZ.LIZIZ().LIZIZ()), Integer.valueOf(C1294110jfi.LIZIZ()), 1, l, i, z, z2, z3, z4, C21629519e6.LJJJZ(aweme));
        FamiliarBarrageApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(FamiliarBarrageApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        Observable<FamiliarBarrageResponse> observableSubscribeOn = ((FamiliarBarrageApi) objCreate).fetchBarrageList(c1384190m10.LIZ, c1384190m10.LIZIZ, c1384190m10.LIZJ, c1384190m10.LIZLLL, c1384190m10.LJ, c1384190m10.LJFF, c1384190m10.LJI, c1384190m10.LJII, c1384190m10.LJIIIIZZ, c1384190m10.LJIIIZ, 0, true).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        Disposable disposableSubscribe = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS3S2210000_29(this, aweme, eventType, aid, z5, 0), 93), new AConsumerS116S0100000_29((Function1) new ALambdaS3S2210000_29(this, aweme, eventType, aid, z5, 1), 93));
        if (z5) {
            Map<String, Map<String, Disposable>> map = this.g;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Intrinsics.checkNotNull(disposableSubscribe);
            linkedHashMap.put(aid, disposableSubscribe);
            map.put(eventType, linkedHashMap);
        }
    }
}
