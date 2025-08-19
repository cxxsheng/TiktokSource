package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PageDataParam;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G64, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C0G64<T, K> extends AbstractC1023460cdB<T, K> {
    public CompositeDisposable a = new CompositeDisposable();
    public final List<C0G67> b = new ArrayList();
    public final TransmitHandler c;

    public void LJIILIIL(int i, Aweme newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
    }

    public C0G64() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BaseFeedShareHostModel_<init>_mPageHandler");
        this.c = transmitHandler;
    }

    @Override // X.C0G80
    public final void clearNotifyListener(InterfaceC410620Fwf interfaceC410620Fwf) {
        if (!CollectionUtils.isEmpty(this.b)) {
            ((ArrayList) this.b).clear();
        }
        super.clearNotifyListener(interfaceC410620Fwf);
    }

    public final void LJIIJJI(Boolean bool, List list) {
        if (list != null && !list.isEmpty() && !CollectionUtils.isEmpty(this.b)) {
            final PageDataParam pageDataParam = new PageDataParam();
            pageDataParam.LJFF(Integer.valueOf(this.mListQueryType));
            pageDataParam.LIZLLL(list);
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                pageDataParam.LJ(Boolean.FALSE);
            }
            this.c.post(new Runnable(this) { // from class: X.0G65
                public CallbackRunnable _d_p;
                public final /* synthetic */ C0G64<Object, Object> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int size = ((ArrayList) this.a.b).size();
                    for (int i = 0; i < size; i++) {
                        ((C0G67) ((ArrayList) this.a.b).get(i)).LJJJJL(pageDataParam);
                    }
                }
            });
        }
    }

    public static List LJIILL(C0G64 c0g64, List list, String str) {
        boolean z;
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 != null && anonymousClass1478.LJIJI()) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        c0g64.getClass();
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            int i = 0;
            for (T t2 : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme aweme = (Aweme) t2;
                if (!z2 || !C21629519e6.LJJJIL(aweme)) {
                    Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(aweme);
                    if (awemeLLIIIZ != null) {
                        aweme = awemeLLIIIZ;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(aweme.getAid());
                        sb.append(0);
                        iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), str);
                    }
                    arrayList.add(aweme);
                }
                i = i2;
            }
        }
        return arrayList;
    }
}
