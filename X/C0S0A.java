package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0S0A, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S0A implements InterfaceC737660Spt, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final CreationData LJ() {
        return (CreationData) this.b.getValue(this, d[0]);
    }

    @Override // X.InterfaceC737660Spt
    public final List<AVChallenge> nf() {
        return LJ().getEditChallengeModel().getChallengeList();
    }

    @Override // X.InterfaceC737660Spt
    public final boolean LIZ() {
        return ((InfiniWindowsPreviewApi) this.c.getValue(this, d[1])).r5().getData().getStickerData().getHasChallengeHashTagAutoAdded();
    }

    @Override // X.InterfaceC737660Spt
    public final void LIZLLL() {
        ((InfiniWindowsPreviewApi) this.c.getValue(this, d[1])).r5().getData().getStickerData().setHasChallengeHashTagAutoAdded(true);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0S0A.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0S0A.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        d = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC737660Spt
    public final ChallengeCenter LJJIIZ() {
        ChallengeCenter challengeCenter = LJ().getEditChallengeModel().getChallengeCenter();
        if (challengeCenter == null) {
            ChallengeCenter challengeCenter2 = new ChallengeCenter(new ArrayList(), new HashMap());
            LJ().getEditChallengeModel().setChallengeCenter(challengeCenter2);
            return challengeCenter2;
        }
        return challengeCenter;
    }

    @Override // X.InterfaceC737660Spt
    public final void LIZIZ(AVChallenge aVChallenge) {
        CreationReviewerExtKt.a0(LJ(), aVChallenge);
    }

    public C0S0A(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
    }

    @Override // X.InterfaceC737660Spt
    public final void LIZJ(List<? extends AVChallenge> list) {
        if (list == null) {
            LJ().getEditChallengeModel().getChallengeList().clear();
        } else {
            LJ().getEditChallengeModel().getChallengeList().clear();
            LJ().getEditChallengeModel().getChallengeList().addAll(list);
        }
    }
}
