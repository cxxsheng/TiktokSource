package X;

import Y.ACallableS139S0200000_48;
import android.os.Message;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.following.api.FollowerApi;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.RetrofitService;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1DCe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2256131DCe extends AbstractC1023460cdB<User, FollowerItemList> {
    public FollowerItemList a;
    public final String b;
    public final String c;
    public int d;
    public C2256151DCg e;
    public C2256161DCh g;
    public boolean f = true;
    public final FollowerApi h = (FollowerApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(FollowerApi.class);

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        return true;
    }

    @Override // X.C0G80
    public final Object getData() {
        return this.a;
    }

    @Override // X.AbstractC1023460cdB
    public final List<User> getItems() {
        FollowerItemList followerItemList = this.a;
        if (followerItemList == null) {
            return null;
        }
        return followerItemList.a;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        FollowerItemList followerItemList = this.a;
        if (followerItemList != null && followerItemList.c) {
            return true;
        }
        return false;
    }

    public final C2256141DCf LJIILIIL() {
        C2256141DCf c2256141DCf = new C2256141DCf();
        c2256141DCf.LIZJ = 20;
        c2256141DCf.LIZ = this.b;
        c2256141DCf.LIZIZ = this.c;
        c2256141DCf.LJ = this.d;
        c2256141DCf.LJFF = 2;
        if (!this.f) {
            c2256141DCf.LJFF = 1;
        }
        c2256141DCf.LJI = C19343610fH.LIZIZ.LIZIZ().LIZIZ();
        c2256141DCf.LJII = C1294110jfi.LIZIZ();
        return c2256141DCf;
    }

    public final void LJIIJJI(C2256141DCf c2256141DCf) {
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS139S0200000_48(c2256141DCf, this, 1), 0);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) {
        long j;
        C2256151DCg c2256151DCg = new C2256151DCg();
        this.e = c2256151DCg;
        c2256151DCg.LIZIZ++;
        this.g = null;
        C2256141DCf c2256141DCfLJIILIIL = LJIILIIL();
        FollowerItemList followerItemList = this.a;
        if (followerItemList == null) {
            j = 0;
        } else {
            j = followerItemList.e;
        }
        c2256141DCfLJIILIIL.LIZLLL = j;
        LJIIJJI(c2256141DCfLJIILIIL);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) {
        this.d = 0;
        this.f = true;
        C2256161DCh c2256161DCh = new C2256161DCh();
        this.g = c2256161DCh;
        c2256161DCh.LIZIZ++;
        this.e = null;
        C2256141DCf c2256141DCfLJIILIIL = LJIILIIL();
        c2256141DCfLJIILIIL.LIZLLL = 0L;
        LJIIJJI(c2256141DCfLJIILIIL);
    }

    @Override // X.C0G80
    /* renamed from: LJIILL, reason: merged with bridge method [inline-methods] */
    public final void handleData(FollowerItemList followerItemList) {
        boolean z;
        FollowerItemList followerItemList2;
        boolean z2;
        super.handleData(followerItemList);
        boolean z3 = false;
        if (followerItemList == null) {
            z = true;
        } else {
            z = false;
        }
        this.mIsNewDataEmpty = z;
        if (!z) {
            this.d = followerItemList.g;
            this.f = followerItemList.h;
            int i = this.mListQueryType;
            if (i != 1) {
                if (i == 4) {
                    int size = this.a.a.size();
                    C5672022x.LIZ(this.a.a, followerItemList.a);
                    int size2 = this.a.a.size() - size;
                    C2256151DCg c2256151DCg = this.e;
                    if (c2256151DCg != null) {
                        c2256151DCg.LIZ += size2;
                        if (followerItemList.c && this.a.c) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        c2256151DCg.LIZJ = z2;
                    }
                    FollowerItemList followerItemList3 = this.a;
                    followerItemList3.d = followerItemList.d;
                    followerItemList3.e = followerItemList.e;
                    if (followerItemList.c && followerItemList3.c) {
                        z3 = true;
                    }
                    followerItemList3.c = z3;
                    return;
                }
                return;
            }
            C2256161DCh c2256161DCh = this.g;
            if (c2256161DCh != null && c2256161DCh.LIZIZ > 1 && (followerItemList2 = this.a) != null) {
                int size3 = followerItemList2.a.size();
                C5672022x.LIZ(this.a.a, followerItemList.a);
                int size4 = this.a.a.size() - size3;
                C2256161DCh c2256161DCh2 = this.g;
                c2256161DCh2.LIZ += size4;
                boolean z4 = followerItemList.c;
                c2256161DCh2.LIZJ = z4;
                FollowerItemList followerItemList4 = this.a;
                followerItemList4.d = followerItemList.d;
                followerItemList4.e = followerItemList.e;
                if (z4 && followerItemList4.c) {
                    z3 = true;
                }
                followerItemList4.c = z3;
                return;
            }
            this.a = followerItemList;
            return;
        }
        FollowerItemList followerItemList5 = this.a;
        if (followerItemList5 == null) {
            return;
        }
        followerItemList5.c = false;
    }

    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        C2256161DCh c2256161DCh;
        int i;
        int i2;
        this.mIsLoading = false;
        Object obj = message.obj;
        if (obj instanceof Exception) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
            List<InterfaceC410620Fwf> list = this.mNotifyListeners;
            if (list != null) {
                Iterator<InterfaceC410620Fwf> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onFailed((Exception) message.obj);
                }
            }
            this.e = null;
            this.g = null;
            return;
        }
        handleData((FollowerItemList) obj);
        int i3 = this.mListQueryType;
        long j = 0;
        if (i3 == 4) {
            C2256151DCg c2256151DCg = this.e;
            if (c2256151DCg != null && c2256151DCg.LIZJ && c2256151DCg.LIZ < 5 && (i2 = c2256151DCg.LIZIZ) < 3) {
                c2256151DCg.LIZIZ = i2 + 1;
                C2256141DCf c2256141DCfLJIILIIL = LJIILIIL();
                FollowerItemList followerItemList = this.a;
                if (followerItemList != null) {
                    j = followerItemList.e;
                }
                c2256141DCfLJIILIIL.LIZLLL = j;
                LJIIJJI(c2256141DCfLJIILIIL);
                return;
            }
        } else if (i3 == 1 && (c2256161DCh = this.g) != null && c2256161DCh.LIZJ && (i = c2256161DCh.LIZIZ) < 2 && c2256161DCh.LIZ < 15) {
            c2256161DCh.LIZIZ = i + 1;
            C2256141DCf c2256141DCfLJIILIIL2 = LJIILIIL();
            FollowerItemList followerItemList2 = this.a;
            if (followerItemList2 != null) {
                j = followerItemList2.e;
            }
            c2256141DCfLJIILIIL2.LIZLLL = j;
            LJIIJJI(c2256141DCfLJIILIIL2);
            return;
        }
        this.e = null;
        this.g = null;
        List<InterfaceC410620Fwf> list2 = this.mNotifyListeners;
        if (list2 != null) {
            Iterator<InterfaceC410620Fwf> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().onSuccess();
            }
        }
    }

    public C2256131DCe(String str, String str2) {
        this.b = str;
        this.c = str2;
    }
}
