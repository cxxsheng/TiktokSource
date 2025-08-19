package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* renamed from: X.0euP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1111020euP {

    @SerializedName("pass_all_enter_from")
    public final ArrayList<C811970VmS> LIZ;

    public final ArrayList<C811970VmS> LIZ() {
        return this.LIZ;
    }

    public C1111020euP() {
        ArrayList<C811970VmS> arrayList = new ArrayList<>();
        arrayList.add(new C811970VmS("search_business", "search_result_page"));
        arrayList.add(new C811970VmS("micro_game", "user_setting"));
        arrayList.add(new C811970VmS("micro_game", "user_exit"));
        arrayList.add(new C811970VmS("micro_game", "api"));
        arrayList.add(new C811970VmS("im_streak_pet_widget", "im_streak_pet_widget_guide_lynx"));
        arrayList.add(new C811970VmS("im_streak_pet_widget", "im_streak_pet_widget_guide"));
        arrayList.add(new C811970VmS("micro_app", "user_setting"));
        arrayList.add(new C811970VmS("micro_app", "api"));
        this.LIZ = arrayList;
    }
}
