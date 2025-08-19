package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractStickerTracksContext;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SpQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C737370SpQ extends LogicComponent<InterfaceC737690Spw> implements InterfaceC737690Spw, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final Lazy b;
    public final C680150QfK c;
    public final String d;
    public final C737370SpQ e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.d;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final IEditDataDelegate s0() {
        return (IEditDataDelegate) this.c.getValue(this, f[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C737370SpQ.class, "editData", "getEditData()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditDataDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC737690Spw
    public final void LJIIZILJ(Context context) {
        InteractStickerTracksContext interactStickerContext;
        InteractStickerStruct liveTagStruct;
        Intrinsics.checkNotNullParameter(context, "context");
        if (s0().LJZ().LJIIJ() != null) {
            liveTagStruct = s0().LJZ().LJIIJ();
        } else {
            MainBusinessContext mainBusinessContextMo829if = s0().mo829if();
            if (mainBusinessContextMo829if != null && (interactStickerContext = mainBusinessContextMo829if.getInteractStickerContext()) != null) {
                liveTagStruct = interactStickerContext.getLiveTagStruct();
            } else {
                return;
            }
        }
        if (liveTagStruct != null) {
            s0().LJZI(C0TMS.LIZ(s0().qf(), CollectionsKt__CollectionsKt.arrayListOf(liveTagStruct), InteractTrackPage.TRACK_PAGE_EDIT));
            InterfaceC737570Spk interfaceC737570Spk = (InterfaceC737570Spk) this.b.getValue();
            if (interfaceC737570Spk != null) {
                interfaceC737570Spk.bd0(context, liveTagStruct);
            }
        }
    }

    public C737370SpQ(ObjectContainer diContainer, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = diContainer;
        this.b = GamoraAlsExtKt.LIZIZ(this, InterfaceC737570Spk.class);
        this.c = C680170QfM.LIZ(diContainer, IEditDataDelegate.class);
        this.d = "LiveTagStickerRestoreComponent";
        this.e = this;
    }
}
