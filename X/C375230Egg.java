package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.contactpicker.render.SelectableCellRender$1;
import com.ss.android.ugc.aweme.im.contactpicker.render.SelectableCellRender$cellCheckBoxRender$1;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.render.GroupMemberRemoveCellTagRender;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.util.GroupMemberCommonCellAvatarRender;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;

/* renamed from: X.0Egg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C375230Egg implements C0FDM {
    public final AbstractC375240Egh LIZ;
    public final SharedFlow<IMContact> LIZIZ;
    public final Function2<List<? extends IMContact>, Boolean, Unit> LIZJ;
    public final Function2<Context, Integer, Unit> LIZLLL;
    public final C08U0 LJ;
    public final InterfaceC390790FDu LJFF;
    public final CoroutineScope LJI;
    public final SelectableCellRender$cellCheckBoxRender$1 LJII;

    @Override // X.C0FDM
    public final InterfaceC390770FDs LIZ() {
        return null;
    }

    @Override // X.C0FDM
    public final InterfaceC390670FDi LIZIZ() {
        return null;
    }

    @Override // X.C0FDM
    public final InterfaceC375700EhR LIZJ() {
        return this.LJII;
    }

    @Override // X.C0FDM
    public final InterfaceC390790FDu LIZLLL() {
        return this.LJFF;
    }

    @Override // X.C0FDM
    public final C08U0 LJ() {
        return this.LJ;
    }

    @Override // X.C0FDM
    public final void release() {
        CoroutineScopeKt.cancel$default(this.LJI, null, 1, null);
    }

    public C375230Egg(AbstractC375240Egh selectableRepository, MutableSharedFlow mutableSharedFlow, Function2 function2, Function2 function22, GroupMemberCommonCellAvatarRender groupMemberCommonCellAvatarRender, GroupMemberRemoveCellTagRender groupMemberRemoveCellTagRender) {
        Intrinsics.checkNotNullParameter(selectableRepository, "selectableRepository");
        this.LIZ = selectableRepository;
        this.LIZIZ = mutableSharedFlow;
        this.LIZJ = function2;
        this.LIZLLL = function22;
        this.LJ = groupMemberCommonCellAvatarRender;
        this.LJFF = groupMemberRemoveCellTagRender;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()));
        this.LJI = CoroutineScope;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new SelectableCellRender$1(this, null), 3, null);
        this.LJII = new SelectableCellRender$cellCheckBoxRender$1(this);
    }
}
