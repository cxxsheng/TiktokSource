package X;

import Y.AObjectS289S0100000_29;
import android.widget.TextView;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.redpacket.RecordGuideType;
import com.ss.android.ugc.aweme.shortvideo.redpacket.RedPacketSettings;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0m3F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385580m3F extends LogicComponent<InterfaceC686460QpV> implements InterfaceC686460QpV, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final Lazy d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final RunnableC1385610m3I g;
    public final C1385580m3F h;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.h;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ThreadExtensionKt.LIZ(this.g);
    }

    public final C1385590m3G s0() {
        return (C1385590m3G) this.d.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((C0R1H) this.e.getValue(this, i[0])).CN().observe(this, new AObjectS289S0100000_29(this, 24));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1385580m3F.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1385580m3F.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0m3I] */
    public C1385580m3F(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id.voj;
        this.c = diContainer;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(533));
        this.e = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.f = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.g = new Runnable() { // from class: X.0m3I
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1385580m3F c1385580m3F = this.a;
                if (c1385580m3F.a.isAdded(c1385580m3F.s0())) {
                    c1385580m3F.a.hide(c1385580m3F.s0());
                }
            }
        };
        this.h = this;
    }

    public final void t0(RecordGuideType type, Object obj) {
        String string;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!this.a.isAdded(s0())) {
            this.a.add(this.b, s0(), "RecordDurationGuideScene");
        } else {
            this.a.show(s0());
        }
        ThreadExtensionKt.LIZ(this.g);
        ThreadExtensionKt.LIZJ(PageSessionHandleDelay.DEFAULT, this.g);
        C1385590m3G c1385590m3GS0 = s0();
        c1385590m3GS0.getClass();
        TextView textView = c1385590m3GS0.a;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView");
            textView = null;
        }
        int i2 = C1385600m3H.LIZ[type.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                string = RedPacketSettings.LIZ().getShootToast();
                if (string == null || string.length() == 0) {
                    string = "发视频，立得现金红包";
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else if (obj != null) {
            string = C765500Tth.LIZIZ().getString(R.string.__res_0x7f110800, obj);
        } else {
            string = "";
        }
        textView.setText(string);
    }
}
