package X;

import com.bytedance.ies.nle.editor_jni.INLEListenerSeek;
import com.bytedance.ies.nle.editor_jni.NLESeekFlag;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SMU, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SMU extends C724330SMq implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] v;
    public final ObjectContainer r;
    public final C0SHZ s;

    /* renamed from: t, reason: collision with root package name */
    public final C680150QfK f2174t;
    public final C680150QfK u;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.r;
    }

    public final InfiniWindowsPreviewApi LJIJJ() {
        return (InfiniWindowsPreviewApi) this.f2174t.getValue(this, v[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0SMU.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0SMU.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        v = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.C724330SMq
    public final String LJIJI() {
        InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
        String creationId = ((BaseShortVideoContext) this.u.getValue(this, v[1])).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        return fileProvider.LIZJ(creationId);
    }

    @Override // X.C724330SMq, X.InterfaceC723030SHq
    public final void seek(long j) {
        if (this.s.getHasInitialized()) {
            this.d = false;
            this.k = false;
            if (!C181600g7.LIZ()) {
                LJIJJ().tt0(C721520SBv.LJJ(j), "adv_editor", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
            } else {
                LJIJJ().dC(C721520SBv.LJJ(j), "adv_editor", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
            }
        }
    }

    @Override // X.C724330SMq, X.InterfaceC723030SHq
    public final void LJIIIZ(long j) {
        if (j >= 0 && this.s.getHasInitialized()) {
            this.d = false;
            this.k = false;
            C722920SHf.LJIJI(this.s, "move_track_to_position", Long.valueOf(j));
            if (!C181600g7.LIZ()) {
                LJIJJ().tt0(j, "adv_editor", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
            } else {
                LJIJJ().dC(j, "adv_editor", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, null, null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0SMU(ObjectContainer diContainer, NLEEditorContext editorContext) {
        super(editorContext);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(editorContext, "editorContext");
        this.r = diContainer;
        this.s = editorContext;
        this.f2174t = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.u = C680170QfM.LIZ(diContainer, CreationData.class);
    }

    @Override // X.C724330SMq, X.InterfaceC723030SHq
    public final void LIZ(long j, INLEListenerSeek listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.s.getHasInitialized()) {
            this.d = false;
            this.k = false;
            if (!C181600g7.LIZ()) {
                if (LJIJJ().tt0(C721520SBv.LJJ(j), "adv_editor", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, listener, null) != 0) {
                    listener.LIZ(-1);
                    return;
                }
                return;
            }
            LJIJJ().dC(C721520SBv.LJJ(j), "adv_editor", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, listener, null);
        }
    }

    @Override // X.C724330SMq, X.InterfaceC723030SHq
    public final void LIZLLL(long j, final Boolean bool, final Function0<Unit> function0) {
        if (this.s.getHasInitialized()) {
            if (!C181600g7.LIZ()) {
                LJIJJ().tt0(C721520SBv.LJJ(j), "adv_editor", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, new INLEListenerSeek() { // from class: X.0SMk
                    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerSeek
                    public final void LIZ(int i) {
                        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                            C724590SNq.LIZIZ.LIZ("key_mainViewModel").postValue(3);
                            Function0<Unit> function02 = function0;
                            if (function02 != null) {
                                function02.invoke();
                            }
                        }
                    }
                }, null);
                return;
            }
            LJIJJ().dC(C721520SBv.LJJ(j), "adv_editor", NLESeekFlag.EDITOR_SEEK_FLAG_LastSeek, null, new INLEListenerSeek() { // from class: X.0SMl
                @Override // com.bytedance.ies.nle.editor_jni.INLEListenerSeek
                public final void LIZ(int i) {
                    if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                        C724590SNq.LIZIZ.LIZ("key_mainViewModel").postValue(3);
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }
                }
            }, null);
        }
    }

    @Override // X.C724330SMq, X.InterfaceC723030SHq
    public final void K0(long j, NLESeekFlag nLESeekFlag, float f, float f2) {
        if (this.s.getHasInitialized()) {
            this.d = false;
            this.k = false;
            C0SMV c0smv = new C0SMV(f, f2);
            if (!C181600g7.LIZ()) {
                LJIJJ().tt0(C721520SBv.LJJ(j), "adv_editor", nLESeekFlag, c0smv, null, null);
            } else {
                LJIJJ().dC(C721520SBv.LJJ(j), "adv_editor", nLESeekFlag, c0smv, null, null);
            }
        }
    }
}
