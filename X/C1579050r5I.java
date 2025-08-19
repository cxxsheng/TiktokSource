package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.platform.depend.im.IMEmoji;
import com.ss.android.ugc.aweme.live.livehostimpl.im.IMServiceWrapper;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r5I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579050r5I {
    public Disposable LIZ;
    public List<IMEmoji> LIZIZ;
    public Map<String, IMEmoji> LIZJ;
    public boolean LIZLLL = true;

    public final List<IMEmoji> LIZJ() {
        List<IMEmoji> list = this.LIZIZ;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    public final IMEmoji LIZ(String str) {
        Map<String, IMEmoji> map = this.LIZJ;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    public final void LIZIZ(String str, Function1<? super String, Unit> callback) {
        InterfaceC1579120r5P hostIMService;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LIZLLL && str != null) {
            IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
            if (iHostBusiness != null && (hostIMService = iHostBusiness.getHostIMService()) != null) {
                ((IMServiceWrapper) hostIMService).LIZJ(str, callback);
                return;
            } else {
                callback.invoke(null);
                return;
            }
        }
        callback.invoke(null);
    }
}
