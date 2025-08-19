package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.familiar.story.consumers.FamiliarEditBegForStayWorker;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rvq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715870Rvq implements InterfaceC715850Rvo {
    public final VideoPublishEditModel LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public Function0<Unit> LIZLLL;
    public Function0<Unit> LJ;
    public Function0<Unit> LJFF;
    public Function0<Unit> LJI;
    public C744800T3j LJII;

    public C715870Rvq() {
        throw null;
    }

    @Override // X.InterfaceC715850Rvo
    public final List<AbstractC715900Rvt<? extends InterfaceC715850Rvo>> LIZ(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FamiliarEditBegForStayWorker(diContainer));
        return arrayList;
    }

    public C715870Rvq(VideoPublishEditModel model) {
        AFLambdaS315S0000000_17 reEdit = AFLambdaS315S0000000_17.get$arr$(49);
        AFLambdaS315S0000000_17 publishStory = AFLambdaS315S0000000_17.get$arr$(50);
        AFLambdaS315S0000000_17 continueRecord = AFLambdaS315S0000000_17.get$arr$(51);
        AFLambdaS315S0000000_17 saveDraft = AFLambdaS315S0000000_17.get$arr$(52);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(reEdit, "reEdit");
        Intrinsics.checkNotNullParameter(publishStory, "publishStory");
        Intrinsics.checkNotNullParameter(continueRecord, "continueRecord");
        Intrinsics.checkNotNullParameter(saveDraft, "saveDraft");
        this.LIZ = model;
        this.LIZIZ = false;
        this.LIZJ = false;
        this.LIZLLL = reEdit;
        this.LJ = publishStory;
        this.LJFF = continueRecord;
        this.LJI = saveDraft;
        this.LJII = null;
    }
}
