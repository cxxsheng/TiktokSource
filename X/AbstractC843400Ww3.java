package X;

import com.bytedance.ies.ugc.aweme.classroom.course.ClassroomVideoManagerExtension;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomPreloadViewModel;
import com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIMust;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ww3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC843400Ww3<T extends QModel> extends BasePresenter implements QIMust {

    /* renamed from: m, reason: collision with root package name */
    public final Class<T> f2411m;
    public T n;
    public QUIManager o;
    public boolean p;
    public ClassroomVideoManagerExtension q;

    public void mustUnbind() {
    }

    public abstract void s0(T t2);

    public void u0() {
    }

    public AbstractC843400Ww3(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.f2411m = clazz;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter
    public final void T(QModel qModel) {
        if (qModel != 0 && Intrinsics.areEqual(qModel.getClass(), this.f2411m)) {
            this.n = qModel;
            if (!this.p) {
                if (this.q == null) {
                    this.q = new ClassroomVideoManagerExtension(null, i0(), m0(), (ClassroomPreloadViewModel) this.e.getValue(), Z());
                }
                u0();
                this.p = true;
            }
            s0(this.n);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void mustBind(QModel qModel, QUIManager qUIManager) {
        if (qModel != 0 && Intrinsics.areEqual(qModel.getClass(), this.f2411m)) {
            this.n = qModel;
            this.o = qUIManager;
            if (hasBind()) {
                if (!this.p) {
                    u0();
                    this.p = true;
                }
                s0(this.n);
            }
        }
    }
}
