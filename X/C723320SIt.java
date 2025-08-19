package X;

import Y.AObjectS155S0100000_17;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarLocalPosition;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarMenu;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SIt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C723320SIt extends AbsBottomBarItemConfig {
    public static final /* synthetic */ KProperty<Object>[] u;
    public final ObjectContainer n;
    public final LifecycleOwner o;
    public final Lazy p;
    public final Lazy q;
    public final AObjectS155S0100000_17 r;
    public final AObjectS155S0100000_17 s;

    /* renamed from: t, reason: collision with root package name */
    public final C680150QfK f2169t;

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final int LJIIJ() {
        return R.drawable.__res_0x7f0825d6;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final boolean LJIILL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final BottomBarLocalPosition LJIIJJI() {
        return BottomBarLocalPosition.VOLUME;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIIL() {
        if (EnableEditKitAudio.LIZ()) {
            return "当前片段未录制原声";
        }
        return "";
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C723320SIt.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        u = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIIIIZZ() {
        if (LIZJ().tN().getValue() == BottomBarMenu.CUT) {
            return "原声音量";
        }
        return "音量";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final int LJIIIZ() {
        return LJIILLIIL(LJFF().f40().getSelectedTrack(), LJFF().f40().getSelectedTrackSlot());
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIILIIL() {
        if (LIZJ().tN().getValue() == BottomBarMenu.CUT) {
            return "原声音量";
        }
        return "音量";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final void LJI() {
        LIZJ().tN().observe(this.o, this.r);
        C722920SHf.LIZIZ(LJFF().f40(), "selected_track_slot_event").observe(this.o, this.s);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final void onClick(View view) throws Exception {
        BottomBarMenu bottomBarMenu = (BottomBarMenu) LIZJ().tN().getValue();
        if (bottomBarMenu != null) {
            int i = C723330SIu.LIZ[bottomBarMenu.ordinal()];
            if (i != 1) {
                if (i == 2 || i == 3 || i == 4) {
                    LIZJ().aT0().LIZIZ((C724500SNh) this.q.getValue());
                }
            } else {
                LIZJ().fB0().LIZIZ((C724500SNh) this.p.getValue());
            }
        }
        ((InfiniWindowsPreviewApi) this.f2169t.getValue(this, u[0])).mj(C2402071Itu.LIZIZ);
    }

    public C723320SIt(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.n = diContainer;
        this.o = lifecycleOwner;
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(248));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(247));
        this.r = new AObjectS155S0100000_17(this, 27);
        this.s = new AObjectS155S0100000_17(this, 28);
        this.f2169t = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIILLIIL(com.bytedance.ies.nle.editor_jni.NLETrack r10, com.bytedance.ies.nle.editor_jni.NLETrackSlot r11) {
        /*
            r9 = this;
            r8 = 2
            if (r10 != 0) goto L6
            if (r11 != 0) goto L6
            return r8
        L6:
            boolean r0 = com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.EnableEditKitAudio.LIZ()
            r7 = 0
            r3 = 1
            r1 = 0
            r2 = 3
            if (r0 == 0) goto Lb8
            if (r10 == 0) goto L16
            com.bytedance.ies.nle.editor_jni.NLETrackType r1 = X.C722920SHf.LJIILJJIL(r10)
        L16:
            com.bytedance.ies.nle.editor_jni.NLETrackType r0 = com.bytedance.ies.nle.editor_jni.NLETrackType.VIDEO
            if (r1 != r0) goto Lec
            if (r11 == 0) goto L2e
            boolean r0 = X.C721520SBv.LJIILL(r11)
            if (r0 != r3) goto L23
            return r2
        L23:
            com.bytedance.ies.nle.editor_jni.NLESegment r0 = r11.LJJLIIIJILLIZJL()
            com.bytedance.ies.nle.editor_jni.NLESegmentMV r0 = com.bytedance.ies.nle.editor_jni.NLESegmentMV.LIZ(r0)
            if (r0 == 0) goto L2e
            r7 = 1
        L2e:
            java.lang.String r5 = "getResourceType(...)"
            java.lang.String r6 = "getResourceFile(...)"
            java.lang.String r4 = ""
            if (r7 == 0) goto L6b
            if (r11 == 0) goto Lb7
            com.bytedance.ies.nle.editor_jni.NLESegment r0 = r11.LJJLIIIJILLIZJL()
            com.bytedance.ies.nle.editor_jni.NLESegmentMV r1 = com.bytedance.ies.nle.editor_jni.NLESegmentMV.LIZ(r0)
            if (r1 == 0) goto L98
            com.bytedance.ies.nle.editor_jni.NLEResourceNode r0 = r1.LIZJ()
            java.lang.String r3 = r0.LJ()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r6)
            com.bytedance.ies.nle.editor_jni.NLEResourceNode r0 = r1.LIZJ()
            com.bytedance.ies.nle.editor_jni.NLEResType r0 = r0.LJIIIIZZ()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            int r0 = X.C766910Tvy.LIZJ(r0)
        L5c:
            if (r0 != r2) goto L98
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r0 != 0) goto L98
            int r0 = com.ss.android.vesdk.VEUtils.checkAudioFile(r3)
            if (r0 != 0) goto L98
            return r8
        L6b:
            boolean r0 = X.C712020Rpd.LJIILL(r11)
            if (r0 == 0) goto L98
            com.bytedance.ies.nle.editor_jni.NLESegmentVideo r1 = X.C712020Rpd.LIZ(r11)
            if (r1 == 0) goto L98
            com.bytedance.ies.nle.editor_jni.NLEResourceAV r0 = r1.getAVFile()
            if (r0 == 0) goto L98
            com.bytedance.ies.nle.editor_jni.NLEResourceAV r0 = r1.getAVFile()
            java.lang.String r3 = r0.LJ()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r6)
            com.bytedance.ies.nle.editor_jni.NLEResourceAV r0 = r1.getAVFile()
            com.bytedance.ies.nle.editor_jni.NLEResType r0 = r0.LJIIIIZZ()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            int r0 = X.C766910Tvy.LIZJ(r0)
            goto L5c
        L98:
            if (r11 == 0) goto Lb7
            com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi r0 = r9.LJFF()
            com.ss.ugc.android.editor.core.NLEEditorContext r0 = r0.f40()
            com.bytedance.ies.nle.editor_jni.NLEModel r0 = X.C722920SHf.LJIIJ(r0)
            int r1 = X.C0SB1.LIZ(r0, r11)
            com.bytedance.ies.nle.editor_jni.NLETrack r0 = X.C721260SAv.LIZ(r0)
            if (r0 == 0) goto Lb6
            com.bytedance.ies.nle.editor_jni.NLETrackSlot r0 = r0.LJJLIIIJL(r1)
            if (r0 != 0) goto Lb7
        Lb6:
            return r2
        Lb7:
            return r8
        Lb8:
            if (r10 == 0) goto Lbe
            com.bytedance.ies.nle.editor_jni.NLETrackType r1 = X.C722920SHf.LJIILJJIL(r10)
        Lbe:
            com.bytedance.ies.nle.editor_jni.NLETrackType r0 = com.bytedance.ies.nle.editor_jni.NLETrackType.VIDEO
            if (r1 != r0) goto Lec
            if (r11 == 0) goto Lcb
            boolean r0 = X.C721520SBv.LJIILL(r11)
            if (r0 != r3) goto Lcb
        Lca:
            return r2
        Lcb:
            boolean r0 = X.C721230SAs.LJIJ
            if (r0 == 0) goto Lca
            kotlin.Lazy r0 = r9.l
            java.lang.Object r0 = r0.getValue()
            X.0SRp r0 = (X.InterfaceC725620SRp) r0
            if (r0 == 0) goto Lec
            X.0ToA r0 = r0.XB()
            if (r0 == 0) goto Lec
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lec
            return r2
        Lec:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C723320SIt.LJIILLIIL(com.bytedance.ies.nle.editor_jni.NLETrack, com.bytedance.ies.nle.editor_jni.NLETrackSlot):int");
    }
}
