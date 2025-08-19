package X;

import Y.AObjectS287S0100000_17;
import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.property.FixComposerRetakeRecreateRecordActivity;
import com.ss.android.ugc.aweme.property.ToolVideoRecordFragment;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ability.ReturnLogicCommonFunctionKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0S8Z, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S8Z implements InterfaceC2397851In6, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final InterfaceC720530S8a b;
    public final InterfaceC720540S8b c;
    public final C705340Rer<Unit> d;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC2397851In6
    public final void LIZ() {
        ReturnLogicCommonFunctionKt.LIZJ(this.a, this.b, this.c);
    }

    @Override // X.InterfaceC2397851In6
    public final void LIZIZ() {
        ReturnLogicCommonFunctionKt.LJ(this.a, this.b, this.c);
    }

    @Override // X.InterfaceC2397851In6
    public final void LIZJ() {
        ReturnLogicCommonFunctionKt.LIZLLL(this.a, this.b, this.c);
    }

    @Override // X.InterfaceC2397851In6
    public final void LJ() {
        ReturnLogicCommonFunctionKt.LIZLLL(this.a, this.b, this.c);
    }

    @Override // X.InterfaceC2397851In6
    public final void LJFF() {
        ReturnLogicCommonFunctionKt.LIZIZ(this.a, this.b, this.c);
    }

    @Override // X.InterfaceC2397851In6
    public final void LJI() {
        C428370GkC.LIZIZ(this);
        ReturnLogicCommonFunctionKt.LIZ(this.a, this.b);
        this.d.LJ(new AObjectS287S0100000_17(this, 93));
    }

    @Override // X.InterfaceC2397851In6
    public final void LJII() {
        AVMusic aVMusic;
        ObjectContainer diContainer = this.a;
        InterfaceC720530S8a onPreLogic = this.b;
        InterfaceC720540S8b onPostLogic = this.c;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(onPreLogic, "onPreLogic");
        Intrinsics.checkNotNullParameter(onPostLogic, "onPostLogic");
        String shootWay = null;
        Activity activity = (Activity) diContainer.LJII(null, FragmentActivity.class);
        CreationData creationData = (CreationData) diContainer.LJII(null, CreationData.class);
        onPreLogic.LIZLLL();
        onPreLogic.Ub(false);
        Intent intent = new Intent();
        MultiEditVideoStatusRecordData multiEditVideoRecordData = creationData.getShootModel().getMultiEditVideoRecordData();
        if (multiEditVideoRecordData != null) {
            C709540Rld.LIZ(intent, multiEditVideoRecordData);
        }
        C701690RXo c701690RXoLJ = C701690RXo.LJ();
        MultiEditVideoStatusRecordData multiEditVideoRecordData2 = creationData.getShootModel().getMultiEditVideoRecordData();
        if (multiEditVideoRecordData2 != null) {
            aVMusic = multiEditVideoRecordData2.recordMusic;
        } else {
            aVMusic = null;
        }
        c701690RXoLJ.LJI(aVMusic, false);
        EditReportModel editReportModel = creationData.getEditReportModel();
        if (editReportModel != null) {
            shootWay = editReportModel.getShootWay();
        }
        C702250RZs.LIZ(intent, shootWay);
        if (Intrinsics.areEqual(Boolean.TRUE, creationData.getRecordModel().isFromFragmentRecordPage()) && ToolVideoRecordFragment.LIZ() && ActivityStack.getMainActivity() != null) {
            C756900Tfp.LIZ().LJI(activity, intent);
        } else if (FixComposerRetakeRecreateRecordActivity.LIZ() && (creationData.getShootModel().getHasRetakeRestartShootPage() || creationData.fromDraft())) {
            creationData.getShootModel().setHasRetakeRestartShootPage(true);
            EventBus.getDefault().post(new C0RIJ(true));
        } else {
            C756900Tfp.LIZ().LJIIJJI(activity, intent);
        }
        ALambdaS848S0100000_17 aLambdaS848S0100000_17 = new ALambdaS848S0100000_17(onPostLogic, 581);
        onPostLogic.LIZIZ(aLambdaS848S0100000_17, aLambdaS848S0100000_17);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C697120RFz c697120RFz) {
        this.c.LIZJ();
    }

    public C0S8Z(ObjectContainer diContainer, InterfaceC720530S8a onPreLogic, InterfaceC720540S8b onPostLogic, C705340Rer<Unit> hostComponentDestroyed) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(onPreLogic, "onPreLogic");
        Intrinsics.checkNotNullParameter(onPostLogic, "onPostLogic");
        Intrinsics.checkNotNullParameter(hostComponentDestroyed, "hostComponentDestroyed");
        this.a = diContainer;
        this.b = onPreLogic;
        this.c = onPostLogic;
        this.d = hostComponentDestroyed;
    }
}
