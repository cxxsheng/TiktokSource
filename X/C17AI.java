package X;

import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.17AI, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17AI extends InterfaceC1610706Cg, InterfaceC210086172z {
    C21092917Zk IC0(Context context, Uri uri, Function1 function1);

    Observable<InterfaceC1640960sh9> JP0(String str);

    C21092917Zk W40(Context context, Uri uri, Object obj, Function1 function1);

    @Override // X.InterfaceC210086172z
    C21142817hn W7(Context context, Uri uri, Function1 function1);

    void addHybridDebugTool(Context context, ViewGroup viewGroup, String str, boolean z);

    String appendFeedCommonParams(String str, IRoom iRoom);

    C21142717hm bD(Context context, Uri uri, Function1 function1);

    C21142817hn eY(Context context, Uri uri, Function1 function1);

    Uri hb(String str);

    void na(Context context, String str);

    void py0(Context context, String str, Function1<? super InterfaceC21094417Zz, Unit> function1);

    void qj0(C17MI c17mi);

    Disposable qk(InterfaceC1417900mtN interfaceC1417900mtN);

    @Override // X.InterfaceC210086172z
    void sendEventToAllJsBridges(String str, Object obj);
}
