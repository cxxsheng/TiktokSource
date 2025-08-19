package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.popup.IPopupConfig;
import com.bytedance.android.shopping.abscontainer.arch.core.data.RefreshProtocolSource;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Dpk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public interface InterfaceC355370Dpk {
    YaTaInstance LIZ();

    Object LIZIZ(String str);

    Map<String, Object> LIZJ(C0E62 c0e62);

    boolean LIZLLL(InterfaceC354600DoV interfaceC354600DoV);

    String LJ(C0E62 c0e62);

    int LJFF(InterfaceC354600DoV interfaceC354600DoV);

    void LJI(IPopupConfig iPopupConfig, int i);

    void LJII(View view, String str, String str2, Map<String, ? extends Object> map, String str3);

    void LJIIIIZZ(C02MT c02mt, RefreshProtocolSource refreshProtocolSource, C356430DrS c356430DrS);

    boolean LJIIIZ();

    List<InterfaceC354600DoV> getNodeListFilterFields(Function1<? super InterfaceC354600DoV, Boolean> function1);

    RecyclerView getPopupView(String str);

    View getViewByCode(String str);
}
