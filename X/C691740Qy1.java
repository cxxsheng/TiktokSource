package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivityKotlinAdapterKt;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import com.ss.ugc.aweme.creative.PublishModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qy1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C691740Qy1 extends LogicComponent<InterfaceC688720Qt9> implements InterfaceC688720Qt9, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer a;
    public final AbstractC684070Qle b;
    public final MutableLiveData<Pair<AbstractC684070Qle, C688820QtJ>> c;
    public final MutableLiveData<Pair<AbstractC684070Qle, Boolean>> d;
    public boolean e;
    public final C680150QfK f;
    public final C680150QfK g;
    public RecordPresetResource h;
    public C688800QtH i;
    public C691750Qy2 j;
    public C691750Qy2 k;
    public volatile boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final C691740Qy1 f2048m;

    @Override // X.InterfaceC688720Qt9
    public final C691750Qy2 DH() {
        return this.j;
    }

    @Override // X.InterfaceC688720Qt9
    public final MutableLiveData Fo() {
        return this.d;
    }

    @Override // X.InterfaceC688720Qt9
    public final MutableLiveData Tl() {
        return this.c;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.f2048m;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC688720Qt9
    public final boolean ut() {
        return this.l;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.g.getValue(this, n[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        Ly0(this.b);
    }

    public final InterfaceC690560Qw7 t0() {
        return (InterfaceC690560Qw7) this.f.getValue(this, n[0]);
    }

    @Override // X.InterfaceC688720Qt9
    public final AbstractC684070Qle Q1() {
        AbstractC684070Qle first;
        Pair<AbstractC684070Qle, C688820QtJ> value = this.c.getValue();
        if (value == null || (first = value.getFirst()) == null) {
            return C684080Qlf.LIZ;
        }
        return first;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C691740Qy1.class, "cameraApiComponent", "getCameraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C691740Qy1.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC688720Qt9
    public final void GM0(C691750Qy2 c691750Qy2) {
        this.k = c691750Qy2;
    }

    @Override // X.InterfaceC688720Qt9
    public final void kU0(RecordPresetResource recordPresetResource) {
        Intrinsics.checkNotNullParameter(recordPresetResource, "recordPresetResource");
        this.h = recordPresetResource;
    }

    @Override // X.InterfaceC688720Qt9
    public final void lj1(C688800QtH switchExtra) {
        Intrinsics.checkNotNullParameter(switchExtra, "switchExtra");
        this.i = switchExtra;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s0(ObjectContainer objectContainer) {
        C692300Qyv c692300QyvLu;
        FilterBean filterBean;
        InterfaceC690900Qwf function;
        Object objLJII = objectContainer.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC688860QtN interfaceC688860QtN = (InterfaceC688860QtN) ((InterfaceC419010GOi) objLJII).B41(InterfaceC688860QtN.class);
        if (interfaceC688860QtN != null && (function = interfaceC688860QtN.getFunction()) != null) {
            function.P();
        }
        Object objLJII2 = objectContainer.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        C0R23 c0r23 = (C0R23) ((InterfaceC419010GOi) objLJII2).B41(C0R23.class);
        if (c0r23 != null && (c692300QyvLu = c0r23.Lu()) != null && (filterBean = (FilterBean) c692300QyvLu.getValue()) != null) {
            t0().j40(filterBean);
        }
    }

    @Override // X.InterfaceC688720Qt9
    public final void Ly0(AbstractC684070Qle root) {
        ChallengeCenter challengeCenterDeepCopyNew;
        ArrayList<String> hashTags;
        Creation creation;
        RecordPresetResource recordPresetResource;
        String str;
        ChallengeCenter challengeCenter;
        AVChallenge aVChallenge;
        String str2;
        List<TextExtraStruct> list;
        ShareContext shareContext;
        CameraShootMode cameraShootMode;
        Intrinsics.checkNotNullParameter(root, "root");
        this.l = true;
        if (this.e) {
            Creation creation2 = getShortVideoContext().U6;
            CameraShootMode cameraShootMode2 = getShortVideoContext().C2;
            String str3 = getShortVideoContext().C1;
            RecordPresetResource recordPresetResource2 = getShortVideoContext().L1;
            InteractStickerStruct flashMobStruct = getShortVideoContext().getEditReportModel().getFlashMobStruct();
            FlashMobExtraData flashMobExtraData = getShortVideoContext().getEditReportModel().getFlashMobExtraData();
            ChallengeCenter challengeCenter2 = getShortVideoContext().P0;
            if (challengeCenter2 != null) {
                challengeCenterDeepCopyNew = challengeCenter2.deepCopyNew();
            } else {
                challengeCenterDeepCopyNew = null;
            }
            AVChallenge aVChallenge2 = C701580RXd.LIZ;
            ShareContext shareContext2 = getShortVideoContext().f12355O;
            if (shareContext2 != null) {
                hashTags = shareContext2.getHashTags();
            } else {
                hashTags = null;
            }
            this.j = new C691750Qy2(creation2, cameraShootMode2, str3, recordPresetResource2, flashMobStruct, flashMobExtraData, challengeCenterDeepCopyNew, aVChallenge2, hashTags, getShortVideoContext().getPublishModel().getText(), getShortVideoContext().getPublishModel().getTextExtra());
            C691750Qy2 c691750Qy2 = this.k;
            ShortVideoContext shortVideoContext = getShortVideoContext();
            if (c691750Qy2 != null) {
                creation = c691750Qy2.LIZ;
            } else {
                creation = null;
            }
            shortVideoContext.U6 = creation;
            ShortVideoContext shortVideoContext2 = getShortVideoContext();
            if (c691750Qy2 != null) {
                recordPresetResource = c691750Qy2.LIZLLL;
            } else {
                recordPresetResource = null;
            }
            shortVideoContext2.L1 = recordPresetResource;
            ShortVideoContext shortVideoContext3 = getShortVideoContext();
            if (c691750Qy2 != null) {
                str = c691750Qy2.LIZJ;
            } else {
                str = null;
            }
            shortVideoContext3.C1 = str;
            if (c691750Qy2 != null && (cameraShootMode = c691750Qy2.LIZIZ) != null) {
                getShortVideoContext().C2 = cameraShootMode;
            }
            ThreadExtensionKt.postOnUiThread(new ALambdaS541S0200000_16(this, c691750Qy2, 76));
            ShortVideoContext shortVideoContext4 = getShortVideoContext();
            if (c691750Qy2 != null) {
                challengeCenter = c691750Qy2.LJI;
            } else {
                challengeCenter = null;
            }
            shortVideoContext4.P0 = challengeCenter;
            if (c691750Qy2 != null) {
                ArrayList<String> arrayList = c691750Qy2.LJIIIIZZ;
                if (arrayList != null && (shareContext = getShortVideoContext().f12355O) != null) {
                    shareContext.setHashTags(arrayList);
                }
                aVChallenge = c691750Qy2.LJII;
            } else {
                aVChallenge = null;
            }
            C701580RXd.LIZ = aVChallenge;
            PublishModel publishModel = getShortVideoContext().getPublishModel();
            if (c691750Qy2 != null) {
                str2 = c691750Qy2.LJIIIZ;
            } else {
                str2 = null;
            }
            publishModel.setText(str2);
            if (c691750Qy2 != null && (list = c691750Qy2.LJIIJ) != null) {
                getShortVideoContext().getPublishModel().setTextExtra(list);
            }
            VideoRecordNewActivityKotlinAdapterKt.LIZLLL(getShortVideoContext().U6);
            IEffectController effectController = t0().l0().getEffectController();
            VEEffectFilterParam vEEffectFilterParam = new VEEffectFilterParam();
            vEEffectFilterParam.effectPath = "";
            vEEffectFilterParam.useLongId = true;
            vEEffectFilterParam.longStickerId = 0L;
            vEEffectFilterParam.longRequestId = 0L;
            vEEffectFilterParam.needReload = false;
            effectController.LJIJJLI(vEEffectFilterParam);
            t0().l0().getEffectController().LJJLIL(null, null, null);
            ThreadExtensionKt.postOnUiThread(new ALambdaS847S0100000_16(this, 718));
        }
        this.d.setValue(TuplesKt.to(root, Boolean.valueOf(!this.e)));
        this.c.setValue(TuplesKt.to(root, new C688820QtJ(!this.e, this.h, this.i)));
        this.h = null;
        this.i = null;
        this.e = true;
        t0().l0().getCameraController().LLJJL(C691760Qy3.LIZ(getShortVideoContext()));
        this.l = false;
    }

    public C691740Qy1(ObjectContainer diContainer, AbstractC684070Qle initState) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(initState, "initState");
        this.a = diContainer;
        this.b = initState;
        MutableLiveData<Pair<AbstractC684070Qle, C688820QtJ>> mutableLiveData = new MutableLiveData<>();
        this.c = mutableLiveData;
        this.d = new MutableLiveData<>();
        this.f = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        this.g = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.f2048m = this;
        mutableLiveData.setValue(TuplesKt.to(initState, new C688820QtJ(true, null, null)));
    }
}
