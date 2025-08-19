package X;

import android.content.Context;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.dpf.session.JatoDDPFConfigAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j6e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1272370j6e extends AbstractC1268270j02 {
    public static int c;
    public Context b;

    @Override // X.AbstractC1268270j02
    public final JsonObject LIZJ() {
        JsonObject jsonObject = JatoDDPFConfigAB.LIZ;
        return (JsonObject) JatoDDPFConfigAB.LIZIZ.getValue();
    }

    @Override // X.AbstractC1268270j02
    public final AbstractC1268410j0G LIZLLL(JsonObject actionJson, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(actionJson, "actionJson");
        C1272020j65 c1272020j65 = new C1272020j65();
        String strLJFF = JsonObjectExtensionKt.LJFF(actionJson, "act_name");
        int iHashCode = strLJFF.hashCode();
        if (iHashCode != -536208430) {
            if (iHashCode != -177835759) {
                if (iHashCode == 2084612566 && strLJFF.equals("gcBlockAdj")) {
                    Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), (JsonElement) actionJson, (Class<Object>) C1272430j6k.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    final C1272430j6k c1272430j6k = (C1272430j6k) objFromJson;
                    c1272020j65.LIZIZ(new Runnable() { // from class: X.0j6l
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (c1272430j6k.LIZIZ() >= 0) {
                                if (c1272430j6k.LIZIZ() == 0) {
                                    JatoXL.setDisableGcBlocker(false);
                                } else if (c1272430j6k.LIZIZ() == 1) {
                                    JatoXL.setDisableGcBlocker(true);
                                }
                            }
                            if (c1272430j6k.LIZ() >= 0) {
                                JatoXL.setMaxGcBlockDuration(c1272430j6k.LIZ());
                            }
                            if (c1272430j6k.LIZJ() >= 0) {
                                JatoXL.setMaxHeapLimit(c1272430j6k.LIZJ());
                            }
                        }
                    });
                }
            } else if (strLJFF.equals("gcBlock")) {
                Object objFromJson2 = GsonProtectorUtils.fromJson(new Gson(), (JsonElement) actionJson, (Class<Object>) C1272400j6h.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
                final C1272400j6h c1272400j6h = (C1272400j6h) objFromJson2;
                c1272020j65.LIZIZ(new Runnable() { // from class: X.0j6g
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (c1272400j6h.LIZIZ() >= 0) {
                            JatoXL.requestBlockGcV2(c1272400j6h.LIZIZ());
                            return;
                        }
                        if (c1272400j6h.LIZ() < 0) {
                            return;
                        }
                        if (c1272400j6h.LIZ() == 0) {
                            JatoXL.stopBlockGcV2("JatoDDPF");
                        } else {
                            if (c1272400j6h.LIZ() != 1) {
                                return;
                            }
                            JatoXL.startBlockGcV2("JatoDDPF");
                        }
                    }
                });
                return c1272020j65;
            }
        } else if (strLJFF.equals("profileinstall")) {
            Object objFromJson3 = GsonProtectorUtils.fromJson(new Gson(), (JsonElement) actionJson, (Class<Object>) C1272410j6i.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson3, "fromJson(...)");
            final C1272410j6i c1272410j6i = (C1272410j6i) objFromJson3;
            c1272020j65.LIZIZ(new Runnable() { // from class: X.0j6f
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    if (c1272410j6i.LIZ() && C1272370j6e.c == 0) {
                        C1272370j6e.c = 1;
                        Context context = this.b;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mContext");
                            context = null;
                        }
                        C1274310j9m.LIZ(context);
                    }
                }
            });
            return c1272020j65;
        }
        return c1272020j65;
    }
}
