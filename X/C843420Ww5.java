package X;

import androidx.lifecycle.ViewModelLazy;
import com.bytedance.ies.ugc.aweme.classroom.course.ClassroomVideoManagerExtension;
import com.bytedance.ies.ugc.aweme.classroom.course.video.playctrl.PlayerLayerVisibilityDispatcherVM;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomPreloadViewModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0Ww5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C843420Ww5 extends AbstractC843410Ww4 {

    /* renamed from: m, reason: collision with root package name */
    public final ViewModelLazy f2412m = new ViewModelLazy(Reflection.getOrCreateKotlinClass(PlayerLayerVisibilityDispatcherVM.class), new ALambdaS851S0100000_20((QPresenter) this, 202), AFLambdaS318S0000000_20.get$arr$(85), 0);
    public ClassroomVideoManagerExtension n;

    @Override // com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        this.n = null;
        super.onUnBind();
    }

    @Override // X.AbstractC843410Ww4
    public void s0(QModel qModel) {
        if (this.n == null) {
            this.n = new ClassroomVideoManagerExtension((PlayerLayerVisibilityDispatcherVM) this.f2412m.getValue(), i0(), m0(), (ClassroomPreloadViewModel) this.e.getValue(), Z());
        }
    }

    @Override // X.AbstractC843410Ww4
    public void u0(QModel qModel) {
        if (this.n == null) {
            this.n = new ClassroomVideoManagerExtension((PlayerLayerVisibilityDispatcherVM) this.f2412m.getValue(), i0(), m0(), (ClassroomPreloadViewModel) this.e.getValue(), Z());
        }
    }
}
