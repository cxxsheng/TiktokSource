package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.ugc.android.editor.components.album.data.model.MediaItem;
import com.ss.ugc.android.editor.components.album.selector.viewmodel.MaterialSelectedState;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ASj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2183901ASj extends ViewModel {
    public final HashMap<String, MaterialSelectedState> a = new HashMap<>();
    public final List<MediaItem> b = new ArrayList();
    public final MutableLiveData<MediaItem> c = new MutableLiveData<>();
    public final MutableLiveData<Boolean> d;
    public final MutableLiveData<Boolean> e;
    public final MutableLiveData<Integer> f;
    public final List<InterfaceC2183931ASm> g;
    public final List<InterfaceC2183921ASl> h;
    public final List<InterfaceC2183911ASk> i;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.clear();
        ((ArrayList) this.i).clear();
        ((ArrayList) this.h).clear();
        ((ArrayList) this.g).clear();
    }

    public C2183901ASj() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.d = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this.e = mutableLiveData2;
        MutableLiveData<Integer> mutableLiveData3 = new MutableLiveData<>();
        this.f = mutableLiveData3;
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        mutableLiveData3.setValue(0);
        mutableLiveData.setValue(Boolean.TRUE);
        mutableLiveData2.setValue(Boolean.FALSE);
    }

    public final MaterialSelectedState Zk1(MediaItem mediaItem) {
        Intrinsics.checkNotNullParameter(mediaItem, "mediaItem");
        MaterialSelectedState materialSelectedState = this.a.get(mediaItem.c);
        if (materialSelectedState == null) {
            return MaterialSelectedState.NON_SELECTED;
        }
        return materialSelectedState;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Yk1(com.ss.ugc.android.editor.components.album.data.model.MediaItem r4) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2183901ASj.Yk1(com.ss.ugc.android.editor.components.album.data.model.MediaItem):void");
    }
}
