package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0lBA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1352050lBA extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public String a = "";
    public boolean b;

    public final void Yk1() {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_method", this.a);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("group_face_to_face_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.face2face.F2fMobViewModel", "com.ss.android.ugc.aweme.face2face.F2fMobViewModel", "mobGroupCellClick", "()V", "0");
    }
}
