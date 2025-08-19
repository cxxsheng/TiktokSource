package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.timon.permission_keeper.scene_store.SceneStore;

/* renamed from: X.0WNx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826580WNx extends ViewModel {
    public final String a = "scene_publish";
    public final String b = "scene_shopping";
    public final String c = "scene_main";
    public final MutableLiveData<Boolean> d;
    public final MutableLiveData<Boolean> e;
    public final MutableLiveData<Boolean> f;

    public C826580WNx() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        mutableLiveData.setValue(bool);
        this.d = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(bool);
        this.e = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        mutableLiveData3.setValue(bool);
        this.f = mutableLiveData3;
        refresh();
    }

    public final void refresh() {
        boolean z;
        boolean z2;
        MutableLiveData<Boolean> mutableLiveData = this.d;
        SceneStore sceneStore = SceneStore.LIZIZ;
        boolean z3 = false;
        if (sceneStore.LIZ(this.b, "android.permission.ACCESS_FINE_LOCATION") != 0 && sceneStore.LIZ(this.b, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            z = false;
        } else {
            z = true;
        }
        mutableLiveData.setValue(Boolean.valueOf(z));
        MutableLiveData<Boolean> mutableLiveData2 = this.e;
        if (sceneStore.LIZ(this.a, "android.permission.ACCESS_FINE_LOCATION") != 0 && sceneStore.LIZ(this.a, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        mutableLiveData2.setValue(Boolean.valueOf(z2));
        MutableLiveData<Boolean> mutableLiveData3 = this.f;
        if (sceneStore.LIZ(this.c, "android.permission.ACCESS_FINE_LOCATION") == 0 || sceneStore.LIZ(this.c, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            z3 = true;
        }
        mutableLiveData3.setValue(Boolean.valueOf(z3));
    }
}
