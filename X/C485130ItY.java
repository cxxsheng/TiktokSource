package X;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.interact_game.params_convert.ParamsCoverTerFactory;
import com.bytedance.android.interact_game.schema.LiveSchemaInfo;
import com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpAppInstanceEventListener;
import com.bytedance.bdp.bdpbase.core.BdpResultListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.IBdpAppInstance;
import com.bytedance.bdp.bdpbase.core.container.BdpAppContainer;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ItY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C485130ItY {
    public static void LIZ(LiveSchemaInfo schemaInfo, Map map, InterfaceC485140ItZ interfaceC485140ItZ) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        ParamsCoverTerFactory.Builder builder = new ParamsCoverTerFactory.Builder();
        ((ParamsCoverTerFactory) builder.LIZ.getValue()).LIZ.put("container", new InterfaceC485110ItW() { // from class: X.0ItV
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC485110ItW
            public final <T> void LIZ(BdpStartUpParam startUpParam, String paramKey, T t2) {
                Triple triple;
                Intrinsics.checkNotNullParameter(startUpParam, "startUpParam");
                Intrinsics.checkNotNullParameter(paramKey, "paramKey");
                if ((t2 instanceof Triple) && (triple = (Triple) t2) != null) {
                    ViewGroup viewGroup = (ViewGroup) triple.getFirst();
                    FragmentActivity fragmentActivity = (FragmentActivity) triple.getSecond();
                    boolean zBooleanValue = ((Boolean) triple.getThird()).booleanValue();
                    BdpAppContainer bdpAppContainer = new BdpAppContainer(viewGroup, fragmentActivity);
                    bdpAppContainer.setWindow(fragmentActivity.getWindow());
                    if (zBooleanValue) {
                        bdpAppContainer.setKeyboardStyle(1);
                    }
                    startUpParam.setAppContainer(bdpAppContainer);
                }
            }
        });
        ((ParamsCoverTerFactory) builder.LIZ.getValue()).LIZ.put("start_mode", new InterfaceC485110ItW() { // from class: X.0ItX
            @Override // X.InterfaceC485110ItW
            public final <T> void LIZ(BdpStartUpParam startUpParam, String paramKey, T t2) {
                Intrinsics.checkNotNullParameter(startUpParam, "startUpParam");
                Intrinsics.checkNotNullParameter(paramKey, "paramKey");
                startUpParam.setStartMode(String.valueOf(t2));
            }
        });
        ParamsCoverTerFactory paramsCoverTerFactory = (ParamsCoverTerFactory) builder.LIZ.getValue();
        BdpStartUpParam bdpStartUpParam = new BdpStartUpParam();
        paramsCoverTerFactory.getClass();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                InterfaceC485110ItW interfaceC485110ItW = (InterfaceC485110ItW) ((LinkedHashMap) paramsCoverTerFactory.LIZ).get(str);
                if (interfaceC485110ItW == null) {
                    bdpStartUpParam.put(str, value);
                } else {
                    try {
                        interfaceC485110ItW.LIZ(bdpStartUpParam, str, value);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.int19.par30.par31", "injp", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1869exceptionOrNullimpl(objCreateFailure);
                }
            }
        }
        String string = schemaInfo.a.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (interfaceC485140ItZ != null) {
            interfaceC485140ItZ.LIZ(string);
        } else {
            ((BdpPlatformService) BdpManager.getInst().getService(BdpPlatformService.class)).open(string, bdpStartUpParam, new AbsBdpAppStatusListener() { // from class: X.1Gsm
                public final /* synthetic */ InterfaceC2350421Gsn LIZ = null;

                @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                public final void onLaunchProgress(int i) {
                    InterfaceC2350421Gsn interfaceC2350421Gsn = this.LIZ;
                    if (interfaceC2350421Gsn != null) {
                        interfaceC2350421Gsn.LIZIZ();
                    }
                }

                @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                public final void onAppExit(int i) {
                    InterfaceC2350431Gso interfaceC2350431Gso;
                    InterfaceC2350421Gsn interfaceC2350421Gsn = this.LIZ;
                    if ((interfaceC2350421Gsn instanceof InterfaceC2350431Gso) && (interfaceC2350431Gso = (InterfaceC2350431Gso) interfaceC2350421Gsn) != null) {
                        interfaceC2350431Gso.onExit();
                    }
                }

                @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                public final void onAppCreate(IBdpAppInstance instance) {
                    InterfaceC2350431Gso interfaceC2350431Gso;
                    Intrinsics.checkNotNullParameter(instance, "instance");
                    InterfaceC2350421Gsn interfaceC2350421Gsn = this.LIZ;
                    if ((interfaceC2350421Gsn instanceof InterfaceC2350431Gso) && (interfaceC2350431Gso = (InterfaceC2350431Gso) interfaceC2350421Gsn) != null) {
                        new IBdpAppInstance(instance) { // from class: X.1GsT
                            public final IBdpAppInstance LIZ;

                            @Override // com.bytedance.bdp.bdpbase.core.IBdpAppInstance
                            public final void finish() {
                                this.LIZ.finish();
                            }

                            @Override // com.bytedance.bdp.bdpbase.core.IBdpAppInstance
                            public final BdpAppContainer getAppContainer() {
                                return this.LIZ.getAppContainer();
                            }

                            @Override // com.bytedance.bdp.bdpbase.core.IBdpAppInstance
                            public final String getSchema() {
                                String schema = this.LIZ.getSchema();
                                Intrinsics.checkNotNullExpressionValue(schema, "getSchema(...)");
                                return schema;
                            }

                            {
                                Intrinsics.checkNotNullParameter(instance, "instance");
                                this.LIZ = instance;
                                new LinkedHashMap();
                            }

                            @Override // com.bytedance.bdp.bdpbase.core.IBdpAppInstance
                            public final Bundle executeCommand(String str2, Bundle bundle) {
                                return this.LIZ.executeCommand(str2, bundle);
                            }

                            @Override // com.bytedance.bdp.bdpbase.core.IBdpAppInstance
                            public final void sendCustomEvent(String str2, Bundle bundle) {
                                this.LIZ.sendCustomEvent(str2, bundle);
                            }

                            @Override // com.bytedance.bdp.bdpbase.core.IBdpAppInstance
                            public final void addEventListener(String event, BdpAppInstanceEventListener listener) {
                                Intrinsics.checkNotNullParameter(event, "event");
                                Intrinsics.checkNotNullParameter(listener, "listener");
                                this.LIZ.addEventListener(event, listener);
                            }

                            @Override // com.bytedance.bdp.bdpbase.core.IBdpAppInstance
                            public final void removeEventListener(String event, BdpAppInstanceEventListener listener) {
                                Intrinsics.checkNotNullParameter(event, "event");
                                Intrinsics.checkNotNullParameter(listener, "listener");
                                this.LIZ.removeEventListener(event, listener);
                            }

                            @Override // com.bytedance.bdp.bdpbase.core.IBdpAppInstance
                            public final void executeCommandAsync(String str2, Bundle bundle, BdpResultListener<Bundle> bdpResultListener) {
                                this.LIZ.executeCommandAsync(str2, bundle, bdpResultListener);
                            }
                        };
                        interfaceC2350431Gso.LIZ();
                    }
                }

                @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                public final void onLaunchFinish(int i, String msg, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (i == 0) {
                        InterfaceC2350421Gsn interfaceC2350421Gsn = this.LIZ;
                        if (interfaceC2350421Gsn != null) {
                            interfaceC2350421Gsn.success();
                            return;
                        }
                        return;
                    }
                    InterfaceC2350421Gsn interfaceC2350421Gsn2 = this.LIZ;
                    if (interfaceC2350421Gsn2 == null) {
                        return;
                    }
                    interfaceC2350421Gsn2.fail();
                }
            });
        }
    }
}
