package X;

import Y.ACListenerS26S0200000_13;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MRC, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class C0MRC extends RecyclerView.ViewHolder {
    public final C0MR9 a;
    public final C1841180xu5 b;
    public final InterfaceC1838040xp1 c;
    public boolean d;
    public C1842120xvb e;
    public int f;

    public final void h2(C1842120xvb model, String from) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(from, "from");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map = this.b.LJIIJ;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        linkedHashMap.put("is_new_panel", "2");
        linkedHashMap.put("position", String.valueOf(this.f));
        linkedHashMap.put("click_from", from);
        linkedHashMap.put("action_type", String.valueOf(this.a.LJIIIIZZ()));
        linkedHashMap.put("button_id", model.LJI);
        linkedHashMap.put("is_selected", String.valueOf(model.LJ));
        linkedHashMap.put("is_enable", String.valueOf(model.LJFF));
        C1866710yZG.LJFF("select_panel_cell_click", linkedHashMap);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MRC(View itemView, C0MR9 cellRender, C1841180xu5 params, InterfaceC1838040xp1 interfaceC1838040xp1) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(cellRender, "cellRender");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = cellRender;
        this.b = params;
        this.c = interfaceC1838040xp1;
        this.d = true;
        this.f = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS26S0200000_13(itemView, this, 51));
    }
}
