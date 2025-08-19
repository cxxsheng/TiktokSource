package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.dot.processor.FTDHandlerManager;
import com.ss.android.ugc.aweme.familiar.notice.FTDShowResult;
import com.ss.android.ugc.aweme.familiar.notice.FTDSimpleUser;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D46, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D46 extends C1D48<C1D4J> {
    public C1D3U LJIIIZ;
    public String LJIIJ;
    public C1894850zIe LJIIJJI;
    public List<FTDSimpleUser> LJIIL;
    public int LJIILIIL;

    @Override // X.C1D48
    public final void LJFF() {
        if (this.LIZLLL.length() > 0) {
            getClass();
            C2254131D4m.LIZ.getClass();
            C2254131D4m.LJIIIIZZ("", "show_cache");
            this.LJ = true;
        }
    }

    public final List<String> LJI() {
        List<FTDSimpleUser> list = this.LJIIL;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((FTDSimpleUser) it.next()).getItemId());
        }
        return arrayList;
    }

    @Override // X.C1D4F
    public final void LIZIZ(C1D4W c1d4w) {
        String string;
        this.LIZIZ.LJIIJJI(this);
        this.LJ = false;
        String str = "";
        if (c1d4w != null && (string = c1d4w.LIZ().getString("hide_type")) != null) {
            str = string;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hide-");
        sb.append(str);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1D4H.LIZLLL(this, msg);
        this.LJFF = new ArrayList();
        this.LJIIL = new ArrayList();
        this.LJIILIIL = -1;
        this.LJIIIIZZ = 0L;
        this.LJIIJJI.cancel();
        LJII("resetAvatarList", "clear");
        C1D48.LIZLLL(this, str);
    }

    public final void LJII(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" - ");
        sb.append(str2);
        C1D4H.LIZLLL(this, StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1D46(C2254101D4j mobHelper, FTDHandlerManager processor) {
        super(mobHelper, processor);
        Intrinsics.checkNotNullParameter(mobHelper, "mobHelper");
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.LJIIIZ = new C1D3U(false, false, 0L, false, 0L, NitaOptAB.OPEN_ALL);
        this.LJIIJ = "";
        this.LJIIJJI = new C1894850zIe();
        this.LJIIL = new ArrayList();
        this.LJIILIIL = -1;
    }

    @Override // X.C1D4F
    /* renamed from: LJIIIIZZ, reason: merged with bridge method [inline-methods] */
    public final void LIZJ(C1D4J data, Function1<? super FTDShowResult, Unit> handlerCallback) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(handlerCallback, "handlerCallback");
        this.LJIIJ = C1D4H.LIZ(data);
        this.LJIIIZ = data.LIZJ;
        boolean z = false;
        this.LJ = false;
        List<FTDSimpleUser> list = data.LIZIZ;
        if (list.isEmpty()) {
            C1D4H.LIZLLL(this, "data.showInfo is null");
        } else {
            List<FTDSimpleUser> list2 = this.LJIIL;
            if (list.size() == list2.size()) {
                int size = list.size();
                int i = 0;
                while (true) {
                    if (i < size) {
                        FTDSimpleUser fTDSimpleUser = list.get(i);
                        FTDSimpleUser fTDSimpleUser2 = list2.get(i);
                        if (!Intrinsics.areEqual(fTDSimpleUser.getUid(), fTDSimpleUser2.getUid()) || !Intrinsics.areEqual(fTDSimpleUser.getItemId(), fTDSimpleUser2.getItemId())) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
            }
        }
        if (!z) {
            this.LJIIL = list;
            this.LJIILIIL = -1;
            this.LJFF = new ArrayList();
            LJIIIZ("show", handlerCallback);
            return;
        }
        handlerCallback.invoke(FTDShowResult.AVATAR_FAIL);
        LJII("show", "data.showInfo is same with local");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIZ(java.lang.String r9, kotlin.jvm.functions.Function1<? super com.ss.android.ugc.aweme.familiar.notice.FTDShowResult, kotlin.Unit> r10) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1D46.LJIIIZ(java.lang.String, kotlin.jvm.functions.Function1):boolean");
    }
}
