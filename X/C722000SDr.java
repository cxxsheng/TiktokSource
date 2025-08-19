package X;

import Y.AObjectS149S0100000_9;
import Y.AObjectS155S0100000_17;
import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.gamora.editor.toolbar.EditPermissionModule;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SDr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C722000SDr extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] u;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2158m;
    public final LifecycleOwner n;
    public final C680150QfK o;
    public final C680150QfK p;
    public boolean q;
    public EditPermissionModule r;
    public final AObjectS149S0100000_9 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS155S0100000_17 f2159t;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f117b18;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f08331e;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f117b18;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.SETTING;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2158m;
    }

    public final VideoPublishEditModel LJJJJ() {
        return (VideoPublishEditModel) this.o.getValue(this, u[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C722000SDr.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C722000SDr.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/gamora/editor/preview/AwemeEditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.SETTING;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.s);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.f2159t);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public boolean LJJJI() {
        CommentVideoModel commentVideoModel;
        if (!C720690S8q.LIZ() || C701330RWe.LJJIJLIJ(LJJJJ().getEditReportModel().getShootWay()) || !CreativeLoginDSLKt.LJFF() || !this.q || ((commentVideoModel = LJJJJ().commentVideoModel) != null && commentVideoModel.getType() == 5)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        Function3<Boolean, Integer, PopupWindow.OnDismissListener, Unit> function3LIZ;
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        FragmentActivity fragmentActivityLJI = LJI();
        if (this.r == null) {
            this.r = new EditPermissionModule(fragmentActivityLJI, LJJJJ());
        }
        if (VideoPublishEditModelExtKt.LJIIIIZZ(LJJJJ())) {
            EditPermissionModule editPermissionModule = this.r;
            if (editPermissionModule != null && (function3LIZ = editPermissionModule.LIZ(null)) != null) {
                function3LIZ.invoke(Boolean.TRUE, 0, new PopupWindow.OnDismissListener() { // from class: X.0SDt
                    @Override // android.widget.PopupWindow.OnDismissListener
                    public final void onDismiss() {
                    }
                });
                return;
            }
            return;
        }
        EditPermissionModule editPermissionModule2 = this.r;
        if (editPermissionModule2 != null) {
            editPermissionModule2.LIZLLL(new C0TAY() { // from class: X.0SDs
                @Override // X.C0TAY
                public final void LIZ() {
                }

                @Override // X.C0TAY
                public final void LIZIZ() {
                }
            }, null, new ALambdaS848S0100000_17(this, 1058));
        }
        CreativeMonitorExperiment.LJII("click_privacy_setting", new ALambdaS893S0100000_9(this, 1077));
    }

    public C722000SDr(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2158m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.p = C680170QfM.LIZ(diContainer, InterfaceC716300RwX.class);
        this.q = true;
        this.s = new AObjectS149S0100000_9(this, 36);
        this.f2159t = new AObjectS155S0100000_17(this, 146);
    }
}
