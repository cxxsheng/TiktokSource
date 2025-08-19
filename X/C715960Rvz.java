package X;

import Y.ACListenerS1S0220000_17;
import Y.ACListenerS544S0100000_17;
import Y.AObjectS155S0100000_17;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Rvz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C715960Rvz extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] u;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2101m;
    public final AbstractC2274651Dts n;
    public final C680150QfK o;
    public final C680160QfL p;
    public final C680150QfK q;
    public boolean r;
    public final AObjectS155S0100000_17 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS155S0100000_17 f2102t;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f112133;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f08332a;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f112133;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.CUT_OPTIMIZED;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2101m;
    }

    public final VideoPublishEditModel LJJJJ() {
        return (VideoPublishEditModel) this.o.getValue(this, u[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C715960Rvz.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C715960Rvz.class, "editEffectApi", "getEditEffectApi()Lcom/ss/android/ugc/aweme/shortvideo/edit/effect/EditEffectApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C715960Rvz.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/aweme/shortvideo/preview/EditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.CUT_OPTIMIZED;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.s);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.f2102t);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public boolean LJJJI() {
        Intent intent;
        VideoPublishEditModel videoPublishEditModelLJJJJ = LJJJJ();
        if ((videoPublishEditModelLJJJJ != null && !CollectionUtils.isEmpty(C0TMS.LIZIZ(videoPublishEditModelLJJJJ.getMainBusinessContext(), InteractTrackPage.TRACK_PAGE_RECORD))) || this.p.getValue(this, u[1]) == null) {
            return false;
        }
        if ((!LJJJJ().isCutVideoFeature() && ((intent = LJI().getIntent()) == null || !intent.getBooleanExtra("extra_smart_video_show_cut_video", false))) || !this.r) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        ACListenerS544S0100000_17 aCListenerS544S0100000_17 = new ACListenerS544S0100000_17(this, 48);
        if (LJJJJ().mTimeEffect != null && Intrinsics.areEqual(LJJJJ().mTimeEffect.getKey(), ProfileManager.VERSION)) {
            z = true;
        } else {
            z = false;
        }
        AudioEffectParam audioEffectParam = LJJJJ().veAudioEffectParam;
        if (audioEffectParam != null && audioEffectParam.m970isVoiceConversion()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            C0S1H c0s1h = (C0S1H) ((InterfaceC716520Rwt) this.q.getValue(this, u[2])).Ll().getValue();
            if (c0s1h != null) {
                C715310Ruw.LIZLLL("EditRootScene#showAdvancedEditorPage", c0s1h, new ALambdaS901S0100000_17(this, 891));
                return;
            }
            return;
        }
        FragmentActivity fragmentActivityLJI = LJI();
        ArrayList arrayList = new ArrayList();
        if (z) {
            String string = fragmentActivityLJI.getString(R.string.__res_0x7f11213e);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            arrayList.add(string);
        }
        if (z2) {
            String string2 = fragmentActivityLJI.getString(R.string.__res_0x7f11213f);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            arrayList.add(string2);
        }
        String string3 = fragmentActivityLJI.getString(R.string.__res_0x7f11213c);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, string3, null, null, 0, null, null, 62, null);
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZ = fragmentActivityLJI.getString(R.string.__res_0x7f112141, strJoinToString$default);
        c1drd.LIZ(fragmentActivityLJI.getString(R.string.__res_0x7f110cca), null);
        c1drd.LIZIZ(fragmentActivityLJI.getString(R.string.__res_0x7f111e60), new ACListenerS1S0220000_17(z, this, z2, aCListenerS544S0100000_17, 1));
        CreativeStyleDialogFactory.LIZ(fragmentActivityLJI, 1211, c1drd).show();
    }

    public C715960Rvz(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.f2101m = diContainer;
        this.n = parentScene;
        this.o = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC709170Rl2.class);
        this.q = C680170QfM.LIZ(diContainer, InterfaceC716520Rwt.class);
        this.r = true;
        this.s = new AObjectS155S0100000_17(this, 171);
        this.f2102t = new AObjectS155S0100000_17(this, 172);
    }
}
