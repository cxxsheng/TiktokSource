package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import com.bytedance.android.ec.adapter.api.logger.IECExternalRoomLogger;
import com.bytedance.android.ec.adapter.api.model.ECIUser;
import com.bytedance.android.ec.adapter.api.model.ECLoginParams;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0OWP, reason: invalid class name */
/* loaded from: classes7.dex */
public interface C0OWP {
    void LIZ(boolean z);

    void LIZIZ(String str, Bundle bundle, String str2, Map map);

    void LIZJ(InterfaceC2351691Guq<String, String> interfaceC2351691Guq);

    void LIZLLL();

    void attachWindow(Activity activity, String str, Window window, Function2<? super Boolean, ? super Integer, Unit> function2);

    void detachWindow(Activity activity, String str, Window window);

    void fullDialogHoverStateChange(int i);

    <T extends IECExternalRoomLogger> T getLogger(Class<T> cls);

    boolean insertLegalMessage(long j, String str, boolean z);

    boolean isLinkmic();

    void jetDanmaku(String str, long j, String str2, String str3);

    Observable<ECIUser> login(Context context, ECLoginParams eCLoginParams);

    void onCouponMessage(int i, long j, String str, int i2, long j2);

    void onPurchasingIntentionAction();

    Observable<Boolean> previewCompShowEvent();

    void sendLogger(String str, Map<String, String> map);

    void toFullScreen(Activity activity, String str, Window window);

    void toHalfScreen(Activity activity, String str, Window window);
}
