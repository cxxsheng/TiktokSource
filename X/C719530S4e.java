package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.subtitle.work.InfiniSubtitleDataComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.vesdk.VEEditor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0S4e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C719530S4e implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final EditStickerAdaptApi LIZLLL() {
        return (EditStickerAdaptApi) this.b.getValue(this, d[0]);
    }

    public final InfiniSubtitleDataComponent LJ() {
        return (InfiniSubtitleDataComponent) this.c.getValue(this, d[1]);
    }

    public final void LJII() {
        LIZLLL().jy().getEditor().LJJJJZ(null);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C719530S4e.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C719530S4e.class, "infiniSubtitleDataApi", "getInfiniSubtitleDataApi()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/work/InfiniSubtitleDataComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        d = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final int LIZIZ() {
        return LIZLLL().jy().getEditor().LJLLL(LJ().x0().getData().getUuid());
    }

    public final int LIZJ() {
        return LIZLLL().jy().getEditor().LJJLIIIJ(LJ().x0().getData().getUuid());
    }

    public final boolean LJI() {
        if (LIZLLL().jy().getEditor().LJJIIJZLJL(LJ().x0().getData().getUuid()) == VEEditor.VEState.STARTED) {
            return true;
        }
        return false;
    }

    public final void LJIIIZ() {
        LIZLLL().jy().getEditor().LJLZ(0, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek, LJ().x0().getData().getUuid());
    }

    public final boolean LJFF() {
        if (LIZLLL().jy().getEditor() == null) {
            return true;
        }
        VEEditor.VEState vEStateLJJIIJZLJL = LIZLLL().jy().getEditor().LJJIIJZLJL(LJ().x0().getData().getUuid());
        if (vEStateLJJIIJZLJL != VEEditor.VEState.INITIALIZED && vEStateLJJIIJZLJL != VEEditor.VEState.PREPARED && vEStateLJJIIJZLJL != VEEditor.VEState.STARTED && vEStateLJJIIJZLJL != VEEditor.VEState.PAUSED && vEStateLJJIIJZLJL != VEEditor.VEState.SEEKING && vEStateLJJIIJZLJL != VEEditor.VEState.COMPLETED) {
            return true;
        }
        return false;
    }

    public C719530S4e(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniSubtitleDataComponent.class);
    }

    public final void LIZ(String slotUUID) {
        Intrinsics.checkNotNullParameter(slotUUID, "slotUUID");
        LIZLLL().jy().getEditor().LJJZ(null, slotUUID);
    }

    public final void LJIIIIZZ(C715290Ruu op) {
        VEEditor.SEEK_MODE seek_mode;
        Intrinsics.checkNotNullParameter(op, "op");
        if (op.LIZ == 2) {
            seek_mode = VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_OnGoing;
        } else {
            seek_mode = VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek;
        }
        LIZLLL().jy().getEditor().LJLZ((int) op.LIZIZ, seek_mode, LJ().x0().getData().getUuid());
    }
}
