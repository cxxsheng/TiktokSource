package X;

import android.view.View;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import io.reactivex.disposables.Disposable;
import java.util.Map;

/* renamed from: X.0Q3m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public interface InterfaceC668390Q3m extends Disposable {
    void FN();

    View GQ();

    void SX0();

    void YN(long j);

    void Z90();

    View getHybridView();

    void registerMethod(String str, BaseStatefulMethod.Provider provider);

    void release();

    void sendJsEvent(String str, Object obj);

    void updateData(Map<String, ? extends Object> map);

    void updateGlobalProps(Map<String, ? extends Object> map);

    Boolean vM0();

    void yp0(Map map, Map map2);
}
