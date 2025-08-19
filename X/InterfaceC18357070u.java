package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;

/* renamed from: X.070u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC18357070u {
    void LJIIZILJ(boolean z);

    boolean LJIJ(DataCenter dataCenter);

    boolean LJIJI(Bundle bundle);

    void LJIJJ(long j);

    void LJIL();

    void LJJ(Context context, String str, String str2);

    void LJJI(Bundle bundle, DataCenter dataCenter);

    DataCenter LJJIFFI(long j, DataCenter dataCenter);

    void LJJII(FragmentActivity fragmentActivity);

    void LJJIIJ(Bundle bundle, Bundle bundle2);

    C909410ZfE LJJIIJZLJL(Context context);

    void LJJIIZ(DataCenter dataCenter);

    void LJJIIZI(FragmentActivity fragmentActivity);

    String appId();

    String currentUserId();

    List<Class<?>> getAllLiveActivity();

    Activity getTopActivity();

    boolean isSaas();

    void registerLiveLifeCycleListener(InterfaceC1269100j1N interfaceC1269100j1N);
}
