package X;

import Y.AObjectS159S0100000_21;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.CachalotDataHandleModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C888600Yml extends CachalotDataHandleModule {
    public InterfaceC891850Ys0<?> g;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.CachalotDataHandleModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.SearchDataHandleModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z4H) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof C0Z4H) {
            obj = next;
        }
        C0Z4H c0z4h = (C0Z4H) obj;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 263));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC891850Ys0) {
            obj = next;
        }
        this.g = (InterfaceC891850Ys0) obj;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.CachalotDataHandleModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.SearchDataHandleModule
    public final void K0(RequestType requestType, ResponseType responseType, C898510Z6o result) {
        Fragment fragment;
        Aweme awemeLIZ;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(result, "result");
        super.K0(requestType, responseType, result);
        CopyOnWriteArrayList<BusinessDataItem> businessData = result.getBusinessData();
        int size = 0;
        if (businessData != null) {
            Iterator<BusinessDataItem> it = businessData.iterator();
            while (it.hasNext()) {
                Object data = it.next().getData();
                if ((data instanceof C0Y0L) && (awemeLIZ = ((C869740XxR) data).LIZ()) != null) {
                    IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                    if (iAwemeServiceLJIJI != null) {
                        iAwemeServiceLJIJI.LLIIIZ(awemeLIZ);
                    }
                    IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                    if (iRequestIdServiceLJ != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        String aid = awemeLIZ.getAid();
                        String str = "";
                        if (aid == null) {
                            aid = "";
                        }
                        sb.append(aid);
                        sb.append('9');
                        String strRelease = StringBuilderCache.release(sb);
                        String str2 = result.a;
                        if (str2 != null) {
                            str = str2;
                        }
                        iRequestIdServiceLJ.LIZJ(0, strRelease, str);
                    }
                }
            }
        }
        String strLIZ = C1972707hK.LIZ.LIZ(result.getLogPb());
        InterfaceC891850Ys0<?> interfaceC891850Ys0 = this.g;
        if (interfaceC891850Ys0 != null) {
            interfaceC891850Ys0.A("log_pb", strLIZ);
        }
        C0ZHL c0zhlB0 = B0();
        SearchResultParam searchResultParam = null;
        if (c0zhlB0 != null) {
            fragment = c0zhlB0.LIZIZ;
        } else {
            fragment = null;
        }
        C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
        if (c0z14LIZ != null) {
            searchResultParam = c0z14LIZ.a;
        }
        C1184960gpf c1184960gpfLIZIZ = C1184950gpe.LIZIZ(searchResultParam);
        CopyOnWriteArrayList<BusinessDataItem> businessData2 = result.getBusinessData();
        if (businessData2 != null) {
            size = businessData2.size();
        }
        c1184960gpfLIZIZ.LIZJ(size);
        c1184960gpfLIZIZ.LIZ();
    }
}
