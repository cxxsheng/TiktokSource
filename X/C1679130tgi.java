package X;

import X.AbstractC1023460cdB;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tgi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1679130tgi<T extends AbstractC1023460cdB<Aweme, ?>> extends BaseListPresenter<T> {
    public final Fragment a;
    public final String b;
    public boolean c;
    public C0Z31 d;
    public boolean e;

    public void LJJJJZI(List<Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public void onSuccess() {
        if (!this.e) {
            C0Z31 c0z31 = this.d;
            if (c0z31 != null) {
                c0z31.Sn(this.c);
            }
            this.c = false;
        }
        this.e = false;
        super.onSuccess();
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C0Z31 c0z31 = this.d;
        if (c0z31 != null) {
            c0z31.Sn(this.c);
        }
        this.c = false;
        super.onFailed(e);
    }

    @Override // X.C2244551CmQ
    public final boolean sendRequest(Object... params) {
        C1679140tgj c1679140tgj;
        Intrinsics.checkNotNullParameter(params, "params");
        boolean z = false;
        if (params.length == 0) {
            return false;
        }
        if (params.length < 2 && !(params[1] instanceof C1679140tgj)) {
            return false;
        }
        Object obj = params[1];
        if (obj instanceof C1679140tgj) {
            c1679140tgj = (C1679140tgj) obj;
        } else {
            c1679140tgj = null;
        }
        if (Intrinsics.areEqual(params[0], (Object) 1)) {
            ArrayList arrayList = new ArrayList();
            if (c1679140tgj != null) {
                Aweme aweme = c1679140tgj.LIZIZ;
                if (aweme != null) {
                    arrayList.add(aweme);
                }
                Aweme aweme2 = c1679140tgj.LIZ;
                if (aweme2 != null) {
                    if (!C21629519e6.LJJJIL(aweme2) && c1679140tgj.LIZLLL) {
                        z = true;
                    }
                    Aweme awemeHandleInfiniteMixData = FamiliarFeedService.INSTANCE.getFeedMixService().handleInfiniteMixData(this.a, this.b, aweme2, z);
                    if (awemeHandleInfiniteMixData != null) {
                        arrayList.add(awemeHandleInfiniteMixData);
                    }
                }
                Aweme aweme3 = c1679140tgj.LIZJ;
                if (aweme3 != null) {
                    arrayList.add(aweme3);
                }
            }
            LJJJJZI(arrayList);
        }
        return true;
    }

    public C1679130tgi(Fragment fragment, String str) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = str;
        this.e = true;
    }
}
