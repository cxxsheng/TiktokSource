package X;

import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.feed.IFeedRepository;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collections;
import java.util.List;

/* renamed from: X.1ENe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2284471ENe extends C0BJH {
    public final IFeedRepository d;
    public final List<C2284211EMe> e;
    public C2284481ENf g;
    public C2284451ENc h;
    public final boolean k;
    public final MutableLiveData<Integer> f = new MutableLiveData<>();
    public boolean i = false;
    public String j = null;

    @Override // X.C0BJH, androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.d.Gp0().LJ(this.g);
        this.d.Gp0().LIZJ(this.h);
        this.g = null;
        super.onCleared();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1ENf] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1ENc] */
    public final void Zk1() {
        if (this.g != null) {
            return;
        }
        this.g = new C1E34() { // from class: X.1ENf
            /* JADX WARN: Removed duplicated region for block: B:112:0x0204  */
            /* JADX WARN: Removed duplicated region for block: B:113:0x020d  */
            /* JADX WARN: Removed duplicated region for block: B:97:0x01d0  */
            @Override // X.C1E34
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.lang.String r17, java.util.List r18, com.bytedance.android.live.base.model.feed.FeedExtra r19, boolean r20) {
                /*
                    Method dump skipped, instructions count: 528
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2284481ENf.LIZ(java.lang.String, java.util.List, com.bytedance.android.live.base.model.feed.FeedExtra, boolean):void");
            }
        };
        this.h = new InterfaceC2284581ENp() { // from class: X.1ENc
            @Override // X.InterfaceC2284581ENp
            public final void LIZ() {
                String queryParameter;
                int i;
                C2284471ENe c2284471ENe = this.LIZ;
                if (!TextUtils.isEmpty(c2284471ENe.j)) {
                    try {
                        queryParameter = Uri.parse(c2284471ENe.j).getQueryParameter("style");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.f.vie1.liv260", "han1drem", "java/lang/Exception", ProfileManager.VERSION);
                        queryParameter = null;
                    }
                    if ("5".equals(queryParameter)) {
                        List<FeedItem> listB2 = c2284471ENe.d.B2();
                        if (!CollectionUtils.isEmpty(listB2)) {
                            int i2 = 0;
                            boolean z = true;
                            while (i2 < listB2.size()) {
                                if (listB2.get(i2).type == 6) {
                                    if (i2 % 2 == 1) {
                                        if (z) {
                                            if (i2 < listB2.size() - 1) {
                                                i = i2 + 1;
                                                Collections.swap(listB2, i2, i);
                                                i2 = i;
                                            } else {
                                                Collections.swap(listB2, i2, i2 - 1);
                                            }
                                        }
                                        z = !z;
                                    } else {
                                        if (!z) {
                                            if (i2 < listB2.size() - 1) {
                                                i = i2 + 1;
                                                Collections.swap(listB2, i2, i);
                                                i2 = i;
                                            } else {
                                                Collections.swap(listB2, i2, i2 - 1);
                                            }
                                        }
                                        z = !z;
                                    }
                                }
                                i2++;
                            }
                        }
                    }
                }
            }
        };
        this.d.Gp0().LIZIZ(this.g);
        this.d.Gp0().LIZLLL(this.h);
    }

    public C2284471ENe(IFeedRepository iFeedRepository, List<C2284211EMe> list, boolean z) {
        this.k = true;
        this.d = iFeedRepository;
        this.e = list;
        this.k = z;
    }
}
