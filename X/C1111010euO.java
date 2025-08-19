package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* renamed from: X.0euO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1111010euO {

    @SerializedName("pass_all_enter_from")
    public final ArrayList<C811970VmS> LIZ;

    public final ArrayList<C811970VmS> LIZ() {
        return this.LIZ;
    }

    public C1111010euO() {
        ArrayList<C811970VmS> arrayList = new ArrayList<>();
        arrayList.add(new C811970VmS("live_desktop_business", "panel_desktop_item"));
        arrayList.add(new C811970VmS("ecom_business_scene", "ecom_live_room"));
        arrayList.add(new C811970VmS("search_business", "search_page"));
        arrayList.add(new C811970VmS("ecom_desktop_icon", "panel_ecom_desktop_item"));
        arrayList.add(new C811970VmS("desktop_activity_task_scene", "ecom_lucky_add_1x1_widget_task"));
        arrayList.add(new C811970VmS("search_ai_business", "ai_chat_setting"));
        this.LIZ = arrayList;
    }
}
