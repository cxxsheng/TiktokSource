package X;

import android.graphics.PointF;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0fJ8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1126350fJ8 implements InterfaceC1128680fMt, InterfaceC1126160fIp {
    public float a;
    public boolean b;

    @Override // X.InterfaceC1128680fMt
    public final boolean LLFFF() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSkyLightStage ");
        sb.append(this.b);
        ALog.i("AllowanceSkyLightComponent", StringBuilderCache.release(sb));
        return this.b;
    }

    @Override // X.InterfaceC1128680fMt
    public final void LLIIJI() {
        ALog.i("AllowanceSkyLightComponent", "unRegisterSkyLightListener");
        Object obj = C1101980efp.LIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1126520fJP.class));
        if (obj == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getService not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1126520fJP.class).getQualifiedName());
            C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC1126520fJP)) {
            obj = null;
        }
        InterfaceC1126520fJP interfaceC1126520fJP = (InterfaceC1126520fJP) obj;
        if (interfaceC1126520fJP != null) {
            interfaceC1126520fJP.LIZIZ(CollectionsKt__CollectionsKt.arrayListOf("SkylightEvent"), this);
        }
    }

    @Override // X.InterfaceC1128680fMt
    public final void LLZIL() {
        Object objLIZLLL;
        ALog.i("AllowanceSkyLightComponent", "registerSkyLightListener");
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1101980efp.LIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1126520fJP.class));
        if (obj == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getService not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1126520fJP.class).getQualifiedName());
            C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb));
        }
        Object obj2 = null;
        if (!(obj instanceof InterfaceC1126520fJP)) {
            obj = null;
        }
        InterfaceC1126520fJP interfaceC1126520fJP = (InterfaceC1126520fJP) obj;
        if (interfaceC1126520fJP != null) {
            interfaceC1126520fJP.LIZIZ(CollectionsKt__CollectionsKt.arrayListOf("SkylightEvent"), this);
        }
        Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1126520fJP.class));
        if (obj3 == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getService not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1126520fJP.class).getQualifiedName());
            C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb2));
        }
        if (obj3 instanceof InterfaceC1126520fJP) {
            obj2 = obj3;
        }
        InterfaceC1126520fJP interfaceC1126520fJP2 = (InterfaceC1126520fJP) obj2;
        if (interfaceC1126520fJP2 != null && (objLIZLLL = interfaceC1126520fJP2.LIZLLL()) != null) {
            this.b = Intrinsics.areEqual(objLIZLLL, Boolean.TRUE);
        }
        ALog.i("AllowanceSkyLightComponent", "registerSkyLightListener " + this.b);
    }

    public C1126350fJ8(C1126380fJB pContext) {
        Intrinsics.checkNotNullParameter(pContext, "pContext");
    }

    @Override // X.InterfaceC1128680fMt
    public final void LLIIII(float f) {
        this.a = f + UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 8.0f) + UIUtils.getStatusBarHeight(r0.getApplicationContext());
    }

    @Override // X.InterfaceC1126160fIp
    public void onEvent(C1127740fLN event) {
        C1127460fKv currentScene;
        boolean z;
        float f;
        PointF curPosition;
        Intrinsics.checkNotNullParameter(event, "event");
        Object obj = C1101980efp.LIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class));
        if (obj == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getService not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class).getQualifiedName());
            C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC1128070fLu)) {
            obj = null;
        }
        InterfaceC1128070fLu interfaceC1128070fLu = (InterfaceC1128070fLu) obj;
        if (interfaceC1128070fLu != null && (currentScene = interfaceC1128070fLu.getCurrentScene()) != null) {
            Object objLIZ = event.LIZ("SkylightEvent");
            if (objLIZ != null && objLIZ.equals(Boolean.TRUE)) {
                z = true;
            } else {
                z = false;
            }
            this.b = z;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isSkyLightShow ");
            sb2.append(this.b);
            ALog.i("AllowanceSkyLightComponent", StringBuilderCache.release(sb2));
            InterfaceC1126360fJ9 interfaceC1126360fJ9 = (InterfaceC1126360fJ9) C1128380fMP.LIZ(InterfaceC1126360fJ9.class);
            if (interfaceC1126360fJ9 != null) {
                interfaceC1126360fJ9.LLIILZL(!this.b);
            }
            if (Intrinsics.areEqual(currentScene.LIZIZ, "follow") && this.b) {
                InterfaceC1126760fJn interfaceC1126760fJn = (InterfaceC1126760fJn) C1128380fMP.LIZ(InterfaceC1126360fJ9.class);
                if (interfaceC1126760fJn != null && (curPosition = interfaceC1126760fJn.getCurPosition()) != null) {
                    f = curPosition.y;
                } else {
                    f = 0.0f;
                }
                float f2 = this.a;
                if (f <= f2 && f2 > 0.0f) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("updatePosition ");
                    sb3.append(this.a);
                    ALog.i("AllowanceSkyLightComponent", StringBuilderCache.release(sb3));
                    InterfaceC1126760fJn interfaceC1126760fJn2 = (InterfaceC1126760fJn) C1128380fMP.LIZ(InterfaceC1126360fJ9.class);
                    if (interfaceC1126760fJn2 != null) {
                        interfaceC1126760fJn2.LJJLIIIJ(0.0f, this.a);
                    }
                }
            }
        }
    }
}
