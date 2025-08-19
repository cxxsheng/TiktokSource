package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import java.util.Map;

/* renamed from: X.0Mv7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public interface InterfaceC588020Mv7 {
    void LIZ(boolean z, boolean z2);

    void LIZIZ(Context context, Lifecycle lifecycle, ViewGroup viewGroup, Map<String, ? extends Object> map, String str, Map<String, String> map2, Map<String, ? extends Object> map3, String str2);

    void LLJJJ(String str);

    void onAppBackground();

    void onAppForeground();

    void onDestroy();

    void onRefresh();
}
